package commands.impl;

import commands.Command;
import commands.CommandContext;
import commands.CommandResult;
import model.Book;

public class UpdateBookCommand implements Command<Book> {
    private final CommandContext ctx;
    public UpdateBookCommand(CommandContext ctx) { this.ctx = ctx; }
    @Override
    public CommandResult<Book> execute() {
        return ctx.booksService.update(ctx.id, ctx.book)
                .map(b -> CommandResult.ok(b))
                .orElse(CommandResult.fail("Not found"));
    }
}
