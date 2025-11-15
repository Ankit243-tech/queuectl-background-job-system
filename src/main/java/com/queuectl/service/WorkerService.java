package com.queuectl.service;

import com.queuectl.models.Job;
import com.queuectl.repository.JobRepository;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

public class WorkerService {

    private final JobRepository repo = new JobRepository();

    public void start() {
        System.out.println("Worker started…");

        while (true) {
            List<Job> jobs = repo.findPending();

            for (Job job : jobs) {
                process(job);
            }

            try { Thread.sleep(2000); } catch (Exception ignored) {}
        }
    }

    private void process(Job job) {
        System.out.println("Processing job: " + job.id);
        repo.updateState(job.id, "processing");

        try {
            Process p = Runtime.getRuntime().exec(job.command);

            BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            int exit = p.waitFor();
            if (exit == 0) {
                repo.updateState(job.id, "completed");
                System.out.println("Job completed: " + job.id);
            } else {
                repo.updateState(job.id, "failed");
            }

        } catch (Exception e) {
            repo.updateState(job.id, "failed");
        }
    }
}
