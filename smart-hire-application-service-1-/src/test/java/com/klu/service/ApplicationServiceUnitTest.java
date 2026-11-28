
package com.klu.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.klu.entity.Application;
import com.klu.repository.ApplicationRepository;

class ApplicationServiceUnitTest {

    private ApplicationRepository applicationRepository;
    private ApplicationService applicationService;

    @BeforeEach
    void setUp() {
        applicationRepository = mock(ApplicationRepository.class);
        applicationService = new ApplicationService(applicationRepository);
    }

    @Test
    void createApplication_shouldSaveApplication() {
        Application application = new Application();
        application.setCandidateId(1L);
        application.setJobId(10L);
        application.setStatus("Pending");

        when(applicationRepository.save(application)).thenReturn(application);

        Application result = applicationService.createApplication(application);

        assertThat(result).isNotNull();
        assertThat(result.getCandidateId()).isEqualTo(1L);
        assertThat(result.getJobId()).isEqualTo(10L);
        assertThat(result.getStatus()).isEqualTo("Pending");

        verify(applicationRepository).save(application);
    }

    @Test
    void getAllApplications_shouldReturnAllApplications() {
        Application app1 = new Application();
        app1.setCandidateId(1L);

        Application app2 = new Application();
        app2.setCandidateId(2L);

        when(applicationRepository.findAll())
                .thenReturn(Arrays.asList(app1, app2));

        var result = applicationService.getAllApplications();

        assertThat(result).hasSize(2);
        assertThat(result).contains(app1, app2);

        verify(applicationRepository).findAll();
    }

    @Test
    void getApplicationById_shouldReturnApplicationWhenFound() {
        Application application = new Application();
        application.setCandidateId(1L);

        when(applicationRepository.findById(1L))
                .thenReturn(Optional.of(application));

        Optional<Application> result =
                applicationService.getApplicationById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getCandidateId()).isEqualTo(1L);

        verify(applicationRepository).findById(1L);
    }

    @Test
    void getApplicationById_shouldReturnEmptyWhenNotFound() {
        when(applicationRepository.findById(99L))
                .thenReturn(Optional.empty());

        Optional<Application> result =
                applicationService.getApplicationById(99L);

        assertThat(result).isEmpty();

        verify(applicationRepository).findById(99L);
    }

    @Test
    void updateApplication_shouldUpdateExistingApplication() {
        Application existing = new Application();
        existing.setCandidateId(1L);
        existing.setJobId(10L);
        existing.setStatus("Pending");

        Application updated = new Application();
        updated.setCandidateId(2L);
        updated.setJobId(20L);
        updated.setResume("resume.pdf");
        updated.setStatus("Shortlisted");

        when(applicationRepository.findById(1L))
                .thenReturn(Optional.of(existing));
        when(applicationRepository.save(existing)).thenReturn(existing);

        Application result = applicationService.updateApplication(1L, updated);

        assertThat(result.getCandidateId()).isEqualTo(2L);
        assertThat(result.getJobId()).isEqualTo(20L);
        assertThat(result.getResume()).isEqualTo("resume.pdf");
        assertThat(result.getStatus()).isEqualTo("Shortlisted");

        verify(applicationRepository).save(existing);
    }

    @Test
    void updateApplication_shouldThrowExceptionWhenNotFound() {
        Application updated = new Application();

        when(applicationRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThatThrownBy(
                () -> applicationService.updateApplication(99L, updated))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Application not found");

        verify(applicationRepository, never()).save(any(Application.class));
    }

    @Test
    void deleteApplication_shouldDeleteById() {
        applicationService.deleteApplication(1L);

        verify(applicationRepository).deleteById(1L);
    }
}
