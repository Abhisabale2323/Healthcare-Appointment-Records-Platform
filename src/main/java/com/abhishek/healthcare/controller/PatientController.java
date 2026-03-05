package com.abhishek.healthcare.controller;

import com.abhishek.healthcare.entity.Patient;
import com.abhishek.healthcare.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // ✅ List all patients
    @GetMapping
    public String listPatients(Model model) {
        model.addAttribute("patients", patientService.getAllPatients());
        return "patients";
    }

    // ✅ Show add form
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "patient-form";
    }

    // ✅ Save patient
    @PostMapping
    public String savePatient(@Valid @ModelAttribute Patient patient,
                              BindingResult result) {
        if (result.hasErrors()) {
            return "patient-form";
        }
        patientService.savePatient(patient);
        return "redirect:/patients";
    }

    // ✅ Edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("patient", patientService.getPatientById(id));
        return "patient-form";
    }

    // ✅ Delete
    @PostMapping("/delete/{id}")
    public String deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return "redirect:/patients";
    }
}