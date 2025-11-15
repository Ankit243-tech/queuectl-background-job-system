package com.queuectl.cli;

import picocli.CommandLine;

@CommandLine.Command(name = "status")
public class StatusCommand implements Runnable {

    @Override
    public void run() {
        System.out.println("Status view coming soon");
    }
}
