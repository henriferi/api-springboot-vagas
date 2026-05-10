package api.spring.service;

import api.spring.dto.CreateJobDTO;
import api.spring.model.Job;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobService {

    private final List<Job> jobs = new ArrayList<>();
    private Long nextId = 1L;

    public List<Job> findAll() {
        return jobs;
    }

    public Job create(CreateJobDTO data) {
        Job job = new Job(
                nextId,
                data.title(),
                data.description(),
                true
        );

        jobs.add(job);
        nextId++;

        return job;
    }
}