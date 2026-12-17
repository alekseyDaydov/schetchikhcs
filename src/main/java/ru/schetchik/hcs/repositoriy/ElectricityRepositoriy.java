package ru.schetchik.hcs.repositoriy;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.schetchik.hcs.model.elctricity.Electricity;

public interface ElectricityRepositoriy extends JpaRepository<Electricity, Long> {
    @Override
    public Electricity save(Electricity electricity) {
        return electricity;;
    }
}
