package com.abhishek.healthcare.controller;

import com.abhishek.healthcare.entity.Appointment;
import com.abhishek.healthcare.entity.Doctor;
import com.abhishek.healthcare.entity.Patient;
import com.abhishek.healthcare.service.AppointmentService;
import com.abhishek.healthcare.service.DoctorService;
import com.abhishek.healthcare.service.PatientService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final PatientService patientService;
    private final DoctorService doctorService;

    public AppointmentController(AppointmentService appointmentService,
                                   PatientService patientService,
                                   DoctorService doctorService) {
        this.appointmentService = appointmentService;
        this.patientService = patientService;
        this.doctorService = doctorService;
    }

    // List all appointments
    @GetMapping
    public String listAppointments(Model model) {
        model.addAttribute("appointments", appointmentService.getAllAppointments());
        return "appointments"; // appointments.html
    }

    // Show book appointment form
    @GetMapping("/new")
    public String showBookForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "appointment-form"; // appointment-form.html
    }

    // Book appointment
    @PostMapping
    public String bookAppointment(@RequestParam Long patientId,
                                  @RequestParam Long doctorId,
                                  @ModelAttribute Appointment appointment) {
        appointmentService.bookAppointment(patientId, doctorId, appointment);
        return "redirect:/appointments";
    }

    // Cancel appointment
    @GetMapping("/delete/{id}")
    public String cancelAppointment(@PathVariable Long id) {
        appointmentService.cancelAppointment(id);
        return "redirect:/appointments";
    }
}