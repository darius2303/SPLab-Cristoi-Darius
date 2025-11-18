package commands.impl;

import commands.Command;
import commands.CommandResult;
import commands.CommandContext;

public class GetAllBooksCommand implements Command<Object> {
    private final CommandContext ctx;
    public GetAllBooksCommand(CommandContext ctx) { this.ctx = ctx; }
    @Override
    public CommandResult<Object> execute() {
        return CommandResult.ok(ctx.booksService.getAll());
    }
}
