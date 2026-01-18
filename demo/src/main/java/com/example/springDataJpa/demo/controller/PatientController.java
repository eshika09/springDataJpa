package com.example.springDataJpa.demo.controller;

import com.example.springDataJpa.demo.dto.BloodGroupCountDto;
import com.example.springDataJpa.demo.entity.Patient;
import com.example.springDataJpa.demo.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@RestController
public class PatientController {
    @Autowired
    private PatientService patientService;
    @GetMapping("/getByName/{name}")
    public Patient getStudentByName(@PathVariable String name){
        return patientService.getStudentByName(name);
    }
    @GetMapping("/getByNameOrdered/{name}")
    public List<Patient> getStudentOrdered(@PathVariable String name){
        return  patientService.getStudentOrdered(name);
    }
    @GetMapping("/bornafterdate/{birthDate}")
    public List<Patient> findByBornAfterDate(@PathVariable LocalDate birthDate){
        return patientService.getDate(birthDate);
    }
//    @GetMapping("/bloodGroupCounts")
//    public List<Object[]> getBloodGroupCount(){
//        return patientService.getBloodGroupCounts();
//    }

    @GetMapping("/bloodGroupCounts")
    public List<BloodGroupCountDto> getBloodGroupCount(){
        return patientService.getBloodGroupCounts();
    }

    @PutMapping("/updateNameWithid")
    public Patient updateNameWithId(@RequestParam String name, @RequestParam Long id){
        return patientService.changeName(name, id);
    }

    @GetMapping("/pagination")
    public Page<Patient> getAllPatients(Pageable pageable){
        return patientService.patients(pageable);
    }
}
