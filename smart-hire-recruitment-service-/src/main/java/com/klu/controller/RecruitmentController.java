package com.klu.controller;

import com.klu.entity.Recruitment;
import com.klu.service.RecruitmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/recruitments")
public class RecruitmentController {

    private final RecruitmentService recruitmentService;

    public RecruitmentController(RecruitmentService recruitmentService) {
        this.recruitmentService = recruitmentService;
    }

    @PostMapping
    public Recruitment createRecruitment(@RequestBody Recruitment recruitment) {
        return recruitmentService.createRecruitment(recruitment);
    }

    @GetMapping
    public List<Recruitment> getAllRecruitments() {
        return recruitmentService.getAllRecruitments();
    }

    @GetMapping("/{id}")
    public Optional<Recruitment> getRecruitmentById(@PathVariable Long id) {
        return recruitmentService.getRecruitmentById(id);
    }

    @PutMapping("/{id}")
    public Recruitment updateRecruitment(
            @PathVariable Long id,
            @RequestBody Recruitment recruitment) {

        return recruitmentService.updateRecruitment(id, recruitment);
    }

    @DeleteMapping("/{id}")
    public String deleteRecruitment(@PathVariable Long id) {
        recruitmentService.deleteRecruitment(id);
        return "Recruitment record deleted successfully";
    }
}