package me.smp.perf;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;

import java.util.Collection;
import java.util.List;

final class HealthCommand implements BasicCommand {
    private final Health health;

    HealthCommand(Health health) {
        this.health = health;
    }

    @Override
    public void execute(CommandSourceStack stack, String[] args) {
        health.send(stack.getSender());
    }

    @Override
    public Collection<String> suggest(CommandSourceStack stack, String[] args) {
        return List.of();
    }
}
