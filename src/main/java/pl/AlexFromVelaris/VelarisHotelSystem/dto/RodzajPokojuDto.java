package pl.AlexFromVelaris.VelarisHotelSystem.dto;

public class RodzajPokojuDto {

    Integer id;
    Integer łóżka;

    public Integer GetId(){return this.id;}
    public Integer GetŁóżka(){return this.łóżka;}

    public void SetId(Integer id){this.id=id;}
    public void SetŁóżka(Integer łóżka){this.łóżka = łóżka;}
}
