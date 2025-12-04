//package com.pm.patientservice.controller;
//
//
//import com.pm.patientservice.dto.PatientResponseDTO;
//import com.pm.patientservice.service.PatientService;
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/patients")
//@Tag(name = "Patient" , description = "API endpoint for managing patient")
//public class practice {
//
//    private PatientService patientService;
//    public practice(PatientService patientService){
//        this.patientService = patientService;
//    }
//
//    @GetMapping
//    @Operation(summary = "Get patient")
//    public ResponseEntity<List<PatientResponseDTO>> getPatients(){
//        List<PatientResponseDTO> patients =  patientService.getPatients();
//        return ResponseEntity.ok().body(patients);
//    }
//
//}
