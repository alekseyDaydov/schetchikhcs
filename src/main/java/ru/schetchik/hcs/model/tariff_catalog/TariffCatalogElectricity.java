package ru.schetchik.hcs.model.tariff_catalog;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.Date;

@Entity
@Table
@Data
public class TariffCatalogElectricity {
    @Id
    private Integer idCiti;

    private Float t1;
    private Float t2;
    private Float t3;
    private Date creatAtT;
    private Date deleteAtT;
    private Float rangeFrom1;
    private Float rangeFrom2;
    private Float rangeFrom3;
    private Float rangeTo1;
    private Float rangeTo2;
    private Float rangeTo3;
    private Date createAtRange;
    private Date deleteAtRange;

}
