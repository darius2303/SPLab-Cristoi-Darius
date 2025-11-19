package commands.impl;

import commands.Command;
import commands.CommandContext;
import commands.CommandResult;
import model.ApiBook;

public class GetBookCommand implements Command<ApiBook> {
    private final CommandContext ctx;
    public GetBookCommand(CommandContext ctx) { this.ctx = ctx; }
    @Override
    public CommandResult<ApiBook> execute() {
        return ctx.booksService.getById(ctx.id)
                .map(b -> CommandResult.ok(b))
                .orElse(CommandResult.fail("Not found"));
    }
}
