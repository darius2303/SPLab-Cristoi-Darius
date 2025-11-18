package commands.impl;

import commands.Command;
import commands.CommandContext;
import commands.CommandResult;

public class DeleteBookCommand implements Command<Object> {
    private final CommandContext ctx;
    public DeleteBookCommand(CommandContext ctx) { this.ctx = ctx; }
    @Override
    public CommandResult<Object> execute() {
        boolean removed = ctx.booksService.delete(ctx.id);
        if (removed) return CommandResult.ok(null);
        else return CommandResult.fail("Not found");
    }
}
