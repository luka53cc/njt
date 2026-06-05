/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.si.njt.web.web.klk.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 *
 * @author Luka
 */
public class Task {
    private String naziv;
    private String opis;
    private LocalDateTime datumVreme;
    private Status status;

    public Task() {
    }

    public Task(String naziv, String opis, LocalDateTime datumVreme, Status status) {
        this.naziv = naziv;
        this.opis = opis;
        this.datumVreme = datumVreme;
        this.status = status;
    }

    @Override
    public String toString() {
        return  naziv + " --- " + opis + " --- " + datumVreme.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME) + " --- " + status;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Task other = (Task) obj;
        return Objects.equals(this.naziv, other.naziv);
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public LocalDateTime getDatumVreme() {
        return datumVreme;
    }

    public void setDatumVreme(LocalDateTime datumVreme) {
        this.datumVreme = datumVreme;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
    
    
}
