package com.queuectl.service;

import com.queuectl.models.Job;
import com.queuectl.repository.JobRepository;

public class JobService {

    private final JobRepository repo = new JobRepository();

    public void enqueue(Job job) {
        repo.save(job);
        System.out.println("Job enqueued: " + job.id);
    }
}
