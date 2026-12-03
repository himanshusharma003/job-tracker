package com.jobtracker.jobtracker;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
public class JobController {

    private final JobRepository jobRepository;

    // Constructor injection
    public JobController(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    // GET: Retrieve all jobs
    @GetMapping("/jobs")
    public List<Job> getJobs() {
        return jobRepository.findAll();
    }

    // POST: Add a new job
    @PostMapping("/jobs")
    public Job addJob(@Valid @RequestBody Job job) {
        job.setId(null);
        return jobRepository.save(job);
    }

    // PUT: Update an existing job
    @PutMapping("/jobs/{id}")
    public ResponseEntity<Job> updateJob(
            @PathVariable Long id,
            @Valid @RequestBody Job updatedJob) {

        Optional<Job> existingJob = jobRepository.findById(id);

        if (existingJob.isPresent()) {
            Job job = existingJob.get();

            job.setCompanyName(updatedJob.getCompanyName());
            job.setJobTitle(updatedJob.getJobTitle());
            job.setStatus(updatedJob.getStatus());

            return ResponseEntity.ok(jobRepository.save(job));
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE: Remove a job
    @DeleteMapping("/jobs/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id) {

        if (jobRepository.existsById(id)) {
            jobRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}