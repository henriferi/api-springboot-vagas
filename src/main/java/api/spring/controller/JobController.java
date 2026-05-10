package api.spring.controller;

import api.spring.dto.CreateJobDTO;
import api.spring.model.Job;
import api.spring.service.JobService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping
    public List<Job> findAll() {
        return jobService.findAll();
    }

    @PostMapping
    public Job create(@RequestBody CreateJobDTO data) {
        return jobService.create(data);
    }
}