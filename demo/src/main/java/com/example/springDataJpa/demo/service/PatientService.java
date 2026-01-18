package com.example.springDataJpa.demo.service;

import com.example.springDataJpa.demo.dto.BloodGroupCountDto;
import com.example.springDataJpa.demo.entity.Patient;
import com.example.springDataJpa.demo.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PatientService {

    @Autowired
    public PatientRepository patientRepository;

    public Patient getStudentByName(String name) {
        return patientRepository.findByName(name);
    }

    public List<Patient> getStudentOrdered(String name) {
        return patientRepository.findByNameContainingOrderByIdDesc(name);
    }

    public List<Patient> getDate(LocalDate birthDate) {
        return patientRepository.findByBornAfterDate(birthDate);
    }

//    public List<Object[]> getBloodGroupCounts(){
//        return patientRepository.countEachBloodGroupType();
//    }

    public List<BloodGroupCountDto> getBloodGroupCounts(){
        return patientRepository.countEachBloodGroupType();
    }

    public Patient changeName(String name, Long id){
        int updated= patientRepository.updatePatientWithId(name, id);
        if(updated>0){
            return patientRepository.findById(id).orElse(null);
        }return null;
    }

    public Page<Patient> patients(Pageable pageable){
        return patientRepository.findAllPatients(pageable);
    }
}