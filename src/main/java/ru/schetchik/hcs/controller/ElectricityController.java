package ru.schetchik.hcs.controller;

import org.springframework.web.bind.annotation.*;
import ru.schetchik.hcs.model.elctricity.Electricity;
import ru.schetchik.hcs.service.ElectricityService;

import javax.annotation.processing.Generated;
import java.util.Collection;

@RestController
@RequestMapping("/electricity")
public class ElectricityController {
    private final ElectricityService electricityService;

    public ElectricityController(ElectricityService electricityService) {
        this.electricityService = electricityService;
    }

    @GetMapping
    public Collection<Electricity> getAll() {
        return electricityService.getAll();
    }

    @PostMapping
    public Electricity createelectricity(@RequestBody Electricity electricity) {
        return electricityService.createElectricity(electricity);
    }
}
