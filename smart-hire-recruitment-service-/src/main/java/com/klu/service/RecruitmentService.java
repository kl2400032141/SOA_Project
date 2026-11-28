package com.klu.service;

import com.klu.entity.Recruitment;
import com.klu.repository.RecruitmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecruitmentService {

    private final RecruitmentRepository recruitmentRepository;

    public RecruitmentService(RecruitmentRepository recruitmentRepository) {
        this.recruitmentRepository = recruitmentRepository;
    }

    public Recruitment createRecruitment(Recruitment recruitment) {
        return recruitmentRepository.save(recruitment);
    }

    public List<Recruitment> getAllRecruitments() {
        return recruitmentRepository.findAll();
    }

    public Optional<Recruitment> getRecruitmentById(Long id) {
        return recruitmentRepository.findById(id);
    }

    public Recruitment updateRecruitment(Long id, Recruitment recruitment) {

        Recruitment existingRecruitment = recruitmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recruitment record not found"));

        existingRecruitment.setApplicationId(recruitment.getApplicationId());
        existingRecruitment.setStage(recruitment.getStage());
        existingRecruitment.setInterviewDate(recruitment.getInterviewDate());
        existingRecruitment.setResult(recruitment.getResult());
        existingRecruitment.setUpdatedDate(recruitment.getUpdatedDate());

        return recruitmentRepository.save(existingRecruitment);
    }

    public void deleteRecruitment(Long id) {
        recruitmentRepository.deleteById(id);
    }
}