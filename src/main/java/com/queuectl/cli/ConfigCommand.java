package com.queuectl.cli;

import picocli.CommandLine;

@CommandLine.Command(name = "config")
public class ConfigCommand implements Runnable {

    @Override
    public void run() {
        System.out.println("Config command");
    }
}
