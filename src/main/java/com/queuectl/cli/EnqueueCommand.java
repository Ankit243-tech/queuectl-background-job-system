package com.queuectl.cli;

import picocli.CommandLine;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.queuectl.models.Job;
import com.queuectl.service.JobService;

@CommandLine.Command(name = "enqueue")
public class EnqueueCommand implements Runnable {

    @CommandLine.Parameters(index = "0", description = "Job JSON")
    String jobJson;

    @Override
    public void run() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            Job job = mapper.readValue(jobJson, Job.class);

            new JobService().enqueue(job);

        } catch (Exception e) {
            System.out.println("Invalid job JSON");
        }
    }
}
