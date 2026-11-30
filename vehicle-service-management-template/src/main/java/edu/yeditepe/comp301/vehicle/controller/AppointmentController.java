package edu.yeditepe.comp301.vehicle.controller;

import edu.yeditepe.comp301.vehicle.dto.AppointmentRequest;
import edu.yeditepe.comp301.vehicle.entity.*;
import edu.yeditepe.comp301.vehicle.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.math.*;

@RestController
@RequestMapping("/api")
public class AppointmentController {
    private final AppointmentService s;

    public AppointmentController(AppointmentService s) {
        this.s = s;
    }

    // TODO: POST /appointments and GET /appointments/{id}.

    @PostMapping("/appointments")
    public AppointmentItem create(@Valid @RequestBody AppointmentRequest r){
        return s.createAppointment(r);
    }

    @GetMapping("/appointments/{id}")
    public AppointmentItem byID(@PathVariable Long id){
        return s.getAppointmentById(id);
    }

    @GetMapping("/customers/{id}/appointments")
    public List<ServiceAppointment> customer(@PathVariable Long id){
        return s.byCustomer(id);
    }

    @GetMapping("/vehicles/{id}/appointments")
    public List<ServiceAppointment> vehicle(@PathVariable Long id){
        return s.byVehicle(id);
    }

    @GetMapping("/customers/{id}/appointments/total")
    public BigDecimal total(@PathVariable Long id){
        return s.totalForCustomer(id);
    }

}