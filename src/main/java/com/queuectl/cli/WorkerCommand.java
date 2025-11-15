package com.queuectl.cli;

import picocli.CommandLine;
import com.queuectl.service.WorkerService;

@CommandLine.Command(name = "worker")
public class WorkerCommand implements Runnable {

    @Override
    public void run() {
        new WorkerService().start();
    }
}
