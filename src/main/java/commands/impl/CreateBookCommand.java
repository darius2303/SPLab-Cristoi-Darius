package commands.impl;

import commands.Command;
import commands.CommandContext;
import commands.CommandResult;
import model.Book;

public class CreateBookCommand implements Command<Object> {
    private final CommandContext ctx;
    public CreateBookCommand(CommandContext ctx) { this.ctx = ctx; }
    @Override
    public CommandResult<Object> execute() {
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        Book created = ctx.booksService.create(ctx.book);
        return CommandResult.ok(created);
    }
}
