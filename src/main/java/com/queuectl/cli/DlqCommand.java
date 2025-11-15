package com.queuectl.cli;

import picocli.CommandLine;

@CommandLine.Command(name = "dlq")
public class DlqCommand implements Runnable {

    @Override
    public void run() {
        System.out.println("DLQ operations coming soon");
    }
}
