package ru.schetchik.hcs.service;

import org.springframework.stereotype.Service;
import ru.schetchik.hcs.model.elctricity.Electricity;
import ru.schetchik.hcs.repositoriy.ElectricityRepositoriy;

import java.util.Collection;

@Service
public class ElectricityService {
    private ElectricityRepositoriy electricityRepositoriy;

    public ElectricityService(ElectricityRepositoriy electricityRepositoriy) {
        this.electricityRepositoriy = electricityRepositoriy;
    }

    public Electricity createElectricity(Electricity electricity) {
        return electricityRepositoriy.save(electricity);
    }

    public Collection<Electricity> getAll() {
        return electricityRepositoriy.findAll();
    }
}
