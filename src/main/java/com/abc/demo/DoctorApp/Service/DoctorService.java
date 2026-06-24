package com.abc.demo.DoctorApp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.abc.demo.DoctorApp.DTO.DoctorDTO;
import com.abc.demo.DoctorApp.DTO.HospitalDTO;
import com.abc.demo.DoctorApp.Entity.DoctorEntity;
import com.abc.demo.DoctorApp.Repository.DoctorRepository;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private WebClient.Builder webClientBuilder;

    // Create Doctor
    public void createDoctor(DoctorEntity doctorDetails) {
        doctorRepository.save(doctorDetails);
    }

    // Get All Doctors
    public List<DoctorEntity> readAllDoctors() {
        return doctorRepository.findAll();
    }

    // Get Particular Doctor
    public DoctorDTO readParticularDoctor(Integer doctorId) {

        DoctorEntity doctorInfo =
                doctorRepository.findById(doctorId)
                        .orElse(null);

        if (doctorInfo == null) {
            return null;
        }

        Integer receivedHospitalId = doctorInfo.getHospitalId();

        HospitalDTO hospitalDetails =
                webClientBuilder
                        .build()
                        .get()
                        .uri("http://HOSPITALAPP/hospital/" + receivedHospitalId)
                        .retrieve()
                        .bodyToMono(HospitalDTO.class)
                        .block();

        DoctorDTO dto = new DoctorDTO();

        dto.setDoctorId(doctorInfo.getDoctorId());
        dto.setDoctorName(doctorInfo.getDoctorName());
        dto.setDoctorAge(doctorInfo.getDoctorAge());
        dto.setDoctorSpeciality(doctorInfo.getDoctorSpeciality());

        if (hospitalDetails != null) {
            dto.setHospitalId(hospitalDetails.getHospitalId());
            dto.setHospitalName(hospitalDetails.getHospitalName());
            dto.setHospitalLocation(hospitalDetails.getHospitalLocation());
        }

        return dto;
    }

    // Delete Doctor
    public String deleteParticularDoctor(Integer doctorId) {

        doctorRepository.deleteById(doctorId);

        return "Doctor Deleted Successfully";
    }
}