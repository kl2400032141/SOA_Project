
package com.klu.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.klu.entity.Recruitment;
import com.klu.repository.RecruitmentRepository;

class RecruitmentServiceUnitTest {

    private RecruitmentRepository recruitmentRepository;
    private RecruitmentService recruitmentService;

    @BeforeEach
    void setUp() {
        recruitmentRepository = mock(RecruitmentRepository.class);
        recruitmentService = new RecruitmentService(recruitmentRepository);
    }

    @Test
    void createRecruitment_shouldSaveRecruitment() {
        Recruitment recruitment = new Recruitment();
        recruitment.setApplicationId(1L);
        recruitment.setStage("Interview");
        recruitment.setResult("Pending");

        when(recruitmentRepository.save(recruitment)).thenReturn(recruitment);

        Recruitment result = recruitmentService.createRecruitment(recruitment);

        assertThat(result).isNotNull();
        assertThat(result.getApplicationId()).isEqualTo(1L);
        assertThat(result.getStage()).isEqualTo("Interview");
        assertThat(result.getResult()).isEqualTo("Pending");

        verify(recruitmentRepository).save(recruitment);
    }

    @Test
    void getAllRecruitments_shouldReturnAllRecords() {
        Recruitment r1 = new Recruitment();
        r1.setApplicationId(1L);

        Recruitment r2 = new Recruitment();
        r2.setApplicationId(2L);

        when(recruitmentRepository.findAll()).thenReturn(Arrays.asList(r1, r2));

        var result = recruitmentService.getAllRecruitments();

        assertThat(result).hasSize(2);
        assertThat(result).contains(r1, r2);

        verify(recruitmentRepository).findAll();
    }

    @Test
    void getRecruitmentById_shouldReturnRecordWhenFound() {
        Recruitment recruitment = new Recruitment();
        recruitment.setApplicationId(1L);

        when(recruitmentRepository.findById(1L))
                .thenReturn(Optional.of(recruitment));

        Optional<Recruitment> result =
                recruitmentService.getRecruitmentById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getApplicationId()).isEqualTo(1L);

        verify(recruitmentRepository).findById(1L);
    }

    @Test
    void getRecruitmentById_shouldReturnEmptyWhenNotFound() {
        when(recruitmentRepository.findById(99L))
                .thenReturn(Optional.empty());

        Optional<Recruitment> result =
                recruitmentService.getRecruitmentById(99L);

        assertThat(result).isEmpty();

        verify(recruitmentRepository).findById(99L);
    }

    @Test
    void updateRecruitment_shouldUpdateExistingRecord() {
        Recruitment existing = new Recruitment();
        existing.setApplicationId(1L);
        existing.setStage("Screening");
        existing.setResult("Pending");

        Recruitment updated = new Recruitment();
        updated.setApplicationId(2L);
        updated.setStage("Interview");
        updated.setResult("Selected");

        when(recruitmentRepository.findById(1L))
                .thenReturn(Optional.of(existing));
        when(recruitmentRepository.save(existing)).thenReturn(existing);

        Recruitment result = recruitmentService.updateRecruitment(1L, updated);

        assertThat(result.getApplicationId()).isEqualTo(2L);
        assertThat(result.getStage()).isEqualTo("Interview");
        assertThat(result.getResult()).isEqualTo("Selected");

        verify(recruitmentRepository).save(existing);
    }

    @Test
    void updateRecruitment_shouldThrowExceptionWhenNotFound() {
        Recruitment updated = new Recruitment();

        when(recruitmentRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThatThrownBy(
                () -> recruitmentService.updateRecruitment(99L, updated))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Recruitment record not found");

        verify(recruitmentRepository, never())
                .save(any(Recruitment.class));
    }

    @Test
    void deleteRecruitment_shouldDeleteById() {
        recruitmentService.deleteRecruitment(1L);

        verify(recruitmentRepository).deleteById(1L);
    }
}
