package pl.AlexFromVelaris.VelarisHotelSystem.dto;

import pl.AlexFromVelaris.VelarisHotelSystem.entity.Rezerwacja;

import java.util.Date;

public class WymeldowanieDto {

    Integer id;
    Date dataWymeldowania;
    String rezerwacja; // Format: "Imie Naziwsko - ID_Rezerwacji"

    public Integer GetId(){return this.id;}
    public Date GetDataWymeldowania(){return this.dataWymeldowania;}
    public String GetRezerwacja(){return this.rezerwacja;}

    public void SetId(Integer id){this.id=id;}
    public void SetDataWymeldowania(Date dataZameldowania){this.dataWymeldowania=dataZameldowania;}
    public void SetRezerwacja(String rezerwacja){this.rezerwacja=rezerwacja;}
}
