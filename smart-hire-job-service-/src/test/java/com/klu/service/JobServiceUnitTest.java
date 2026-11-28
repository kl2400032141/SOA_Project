
package com.klu.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.klu.entity.Job;
import com.klu.repository.JobRepository;

class JobServiceUnitTest {

    private JobRepository jobRepository;
    private JobService jobService;

    @BeforeEach
    void setUp() {
        jobRepository = mock(JobRepository.class);
        jobService = new JobService(jobRepository);
    }

    @Test
    void createJob_shouldSaveJob() {
        Job job = new Job();
        job.setTitle("Java Developer");
        job.setCompany("Google");

        when(jobRepository.save(job)).thenReturn(job);

        Job result = jobService.createJob(job);

        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("Java Developer");
        assertThat(result.getCompany()).isEqualTo("Google");

        verify(jobRepository).save(job);
    }

    @Test
    void getAllJobs_shouldReturnAllJobs() {
        Job job1 = new Job();
        job1.setTitle("Java Developer");

        Job job2 = new Job();
        job2.setTitle("Python Developer");

        when(jobRepository.findAll()).thenReturn(Arrays.asList(job1, job2));

        var result = jobService.getAllJobs();

        assertThat(result).hasSize(2);
        assertThat(result).contains(job1, job2);

        verify(jobRepository).findAll();
    }

    @Test
    void getJobById_shouldReturnJobWhenFound() {
        Job job = new Job();
        job.setTitle("Java Developer");

        when(jobRepository.findById(1L)).thenReturn(Optional.of(job));

        Optional<Job> result = jobService.getJobById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getTitle()).isEqualTo("Java Developer");

        verify(jobRepository).findById(1L);
    }

    @Test
    void getJobById_shouldReturnEmptyWhenNotFound() {
        when(jobRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Job> result = jobService.getJobById(99L);

        assertThat(result).isEmpty();

        verify(jobRepository).findById(99L);
    }

    @Test
    void updateJob_shouldUpdateExistingJob() {
        Job existingJob = new Job();
        existingJob.setTitle("Junior Developer");
        existingJob.setCompany("ABC");

        Job updatedJob = new Job();
        updatedJob.setTitle("Senior Developer");
        updatedJob.setCompany("XYZ");

        when(jobRepository.findById(1L)).thenReturn(Optional.of(existingJob));
        when(jobRepository.save(existingJob)).thenReturn(existingJob);

        Job result = jobService.updateJob(1L, updatedJob);

        assertThat(result.getTitle()).isEqualTo("Senior Developer");
        assertThat(result.getCompany()).isEqualTo("XYZ");

        verify(jobRepository).save(existingJob);
    }

    @Test
    void updateJob_shouldThrowExceptionWhenJobNotFound() {
        Job updatedJob = new Job();
        updatedJob.setTitle("Senior Developer");

        when(jobRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> jobService.updateJob(99L, updatedJob))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Job not found");

        verify(jobRepository, never()).save(any(Job.class));
    }

    @Test
    void deleteJob_shouldDeleteJobById() {
        jobService.deleteJob(1L);

        verify(jobRepository).deleteById(1L);
    }
}
