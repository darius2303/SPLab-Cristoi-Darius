package commands.impl;

import commands.Command;
import commands.CommandContext;
import commands.CommandResult;
import model.Book;

public class GetBookCommand implements Command<Book> {
    private final CommandContext ctx;
    public GetBookCommand(CommandContext ctx) { this.ctx = ctx; }
    @Override
    public CommandResult<Book> execute() {
        return ctx.booksService.getById(ctx.id)
                .map(b -> CommandResult.ok(b))
                .orElse(CommandResult.fail("Not found"));
    }
}
