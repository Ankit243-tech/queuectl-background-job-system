package com.queuectl.cli;

import picocli.CommandLine;

@CommandLine.Command(name = "list")
public class ListCommand implements Runnable {

    @CommandLine.Option(names = "--state", description = "Job state", required = true)
    String state;

    @Override
    public void run() {
        System.out.println("Listing jobs: " + state);
        // TODO add repository listing
    }
}
