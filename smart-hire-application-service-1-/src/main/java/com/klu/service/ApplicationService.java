package com.klu.service;

import com.klu.entity.Application;
import com.klu.repository.ApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;

    public ApplicationService(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    public Application createApplication(Application application) {
        return applicationRepository.save(application);
    }

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    public Optional<Application> getApplicationById(Long id) {
        return applicationRepository.findById(id);
    }

    public Application updateApplication(Long id, Application application) {

        Application existingApplication = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        existingApplication.setCandidateId(application.getCandidateId());
        existingApplication.setJobId(application.getJobId());
        existingApplication.setResume(application.getResume());
        existingApplication.setStatus(application.getStatus());
        existingApplication.setAppliedDate(application.getAppliedDate());

        return applicationRepository.save(existingApplication);
    }

    public void deleteApplication(Long id) {
        applicationRepository.deleteById(id);
    }
}