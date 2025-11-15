package com.queuectl;

import com.queuectl.cli.*;
import picocli.CommandLine;

@CommandLine.Command(
        name = "queuectl",
        subcommands = {
                EnqueueCommand.class,
                WorkerCommand.class,
                ListCommand.class,
                DlqCommand.class,
                StatusCommand.class,
                ConfigCommand.class
        }
)
public class Main implements Runnable {

    public static void main(String[] args) {
        int exitCode = new CommandLine(new Main()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public void run() {
        System.out.println("queuectl CLI — use commands like:");
        System.out.println("  queuectl enqueue {...}");
        System.out.println("  queuectl worker start");
        System.out.println("  queuectl list --state pending");
    }
}
