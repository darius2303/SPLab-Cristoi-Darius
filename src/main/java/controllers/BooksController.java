package controllers;

import commands.CommandResult;
import commands.CommandContext;
import commands.impl.*;
import commands.executors.AsyncCommandExecutor;
import commands.executors.CommandExecutor;
import model.ApiBook;
import model.TaskStatus;
import service.BooksService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/books")
public class BooksController {

    private final BooksService booksService;
    private final CommandExecutor syncExecutor;
    private final AsyncCommandExecutor asyncExecutor;

    public BooksController(BooksService booksService,
                           @Qualifier("syncExecutor") CommandExecutor syncExecutor,
                           AsyncCommandExecutor asyncExecutor) {
        this.booksService = booksService;
        this.syncExecutor = syncExecutor;
        this.asyncExecutor = asyncExecutor;
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        CommandResult<?> r = syncExecutor.execute(new GetAllBooksCommand(new CommandContext(booksService, null, null)));
        return r.isSuccess() ? ResponseEntity.ok(r.getPayload()) : ResponseEntity.status(500).body(r.getMessage());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        CommandResult<?> r = syncExecutor.execute(new GetBookCommand(new CommandContext(booksService, id, null)));
        return r.isSuccess() ? ResponseEntity.ok(r.getPayload()) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody ApiBook apiBook) {
        CommandResult<?> createCommand = new CreateBookCommand(new CommandContext(booksService, null, apiBook)).execute() ;
        String taskId = asyncExecutor.submit(new CreateBookCommand(new CommandContext(booksService, null, apiBook)));
        URI location = URI.create("/books/tasks/" + taskId);
        return ResponseEntity.accepted().location(location).body("taskId=" + taskId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ApiBook apiBook) {
        CommandResult<?> r = syncExecutor.execute(new UpdateBookCommand(new CommandContext(booksService, id, apiBook)));
        return r.isSuccess() ? ResponseEntity.ok(r.getPayload()) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        CommandResult<?> r = syncExecutor.execute(new DeleteBookCommand(new CommandContext(booksService, id, null)));
        return r.isSuccess() ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/tasks/{taskId}")
    public ResponseEntity<?> getTaskStatus(@PathVariable String taskId) {
        TaskStatus status = asyncExecutor.getStatus(taskId);
        if (status == null) return ResponseEntity.notFound().build();
        if (status.getStatus() == TaskStatus.Status.SUCCESS) {
            CommandResult<?> res = asyncExecutor.getResultIfDone(taskId);
            return ResponseEntity.ok(res != null ? res.getPayload() : status);
        } else {
            return ResponseEntity.accepted().body(status);
        }
    }
}
