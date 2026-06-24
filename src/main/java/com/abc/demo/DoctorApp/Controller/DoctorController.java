package com.abc.demo.DoctorApp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.abc.demo.DoctorApp.DTO.DoctorDTO;
import com.abc.demo.DoctorApp.Entity.DoctorEntity;
import com.abc.demo.DoctorApp.Service.DoctorService;

import java.util.List;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    // Save Doctor
    @PostMapping("/save")
    public void saveDoctor(@RequestBody DoctorEntity doctor) {

        doctorService.createDoctor(doctor);
    }

    // Get All Doctors
    @GetMapping("/all")
    public List<DoctorEntity> getAllDoctors() {

        return doctorService.readAllDoctors();
    }

    // Get Doctor By Id
    @GetMapping("/{doctorId}")
    public DoctorDTO getDoctorById(@PathVariable Integer doctorId) {

        return doctorService.readParticularDoctor(doctorId);
    }

    // Delete Doctor
    @DeleteMapping("/{doctorId}")
    public String deleteDoctor(@PathVariable Integer doctorId) {

        return doctorService.deleteParticularDoctor(doctorId);
    }
    @GetMapping("/test")
    public String test() {
        return "Doctor Service is Working";
    }
}