package pl.AlexFromVelaris.VelarisHotelSystem.dto;

import pl.AlexFromVelaris.VelarisHotelSystem.entity.Klient;

import java.util.Date;

public class RezerwacjaDto {

    Integer id;
    String klient;
    String pokoj;
    Date dataRozpoczecia;
    Date dataWymeldowania;

    public Integer getId() { return this.id; }
    public String getKlient() { return this.klient; }
    public String getPokoj() { return this.pokoj; }
    public Date getDataRozp() { return this.dataRozpoczecia; }
    public Date getDataWymel() { return this.dataWymeldowania; }

    public void setId(Integer id) { this.id = id; }
    public void setDataRozp(Date dataRozpoczecia) { this.dataRozpoczecia = dataRozpoczecia; }
    public void setDataWymel(Date dataWymeldowania) { this.dataWymeldowania = dataWymeldowania; }
    public void setKlient(String klient) { this.klient = klient; }
    public void setPokoj(String pokoj) { this.pokoj = pokoj; }
}