package commands.impl;

import commands.Command;
import commands.CommandContext;
import commands.CommandResult;
import model.ApiBook;

public class UpdateBookCommand implements Command<ApiBook> {
    private final CommandContext ctx;

    public UpdateBookCommand(CommandContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public CommandResult<ApiBook> execute() {
        return ctx.booksService.update(ctx.id, ctx.apiBook)
                .map(CommandResult::ok)
                .orElse(CommandResult.fail("Not found"));
    }
}
