package pl.AlexFromVelaris.VelarisHotelSystem.dto;

import pl.AlexFromVelaris.VelarisHotelSystem.entity.Klient;

import java.util.Date;

public class RezerwacjaDto {

    Integer id;
    String klient;
    String pokoj;
    Date dataRozpoczecia;
    Date dataWymeldowania;

    public Integer GetId(){return this.id;}
    public String GetKlient(){return this.klient;}
    //ID#NazwaPokoju
    public String GetPokoj(){return this.pokoj;}
    public Date GetDataRozp(){return this.dataRozpoczecia;}
    public Date GetDataWymel(){return this.dataWymeldowania;}

    public void SetId(Integer id){this.id=id;}
    public void SetDataRozp(Date dataRozpoczecia){this.dataRozpoczecia=dataRozpoczecia;}
    public void SetDataWymel(Date dataWymeldowania){this.dataWymeldowania=dataWymeldowania;}
    public void SetKlient(String klient){this.klient=klient;}
    public void SetPokoj(String pokoj){this.pokoj=pokoj;}


}
