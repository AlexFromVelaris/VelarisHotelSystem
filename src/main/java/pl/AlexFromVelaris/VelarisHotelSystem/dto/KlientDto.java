package pl.AlexFromVelaris.VelarisHotelSystem.dto;

public class KlientDto {

    Integer id;
    String imie;
    String nazwisko;
    String email;

    public Integer GetId(){return this.id;}
    public String GetImie(){return this.imie;}
    public String GetNazwisko(){return this.nazwisko;}
    public String GetEmail(){return this.email;}

    public void SetId(Integer id){this.id=id;}
    public void SetImie(String imie){this.imie=imie;}
    public void SetNazwisko(String nazwisko){this.nazwisko=nazwisko;}
    public void SetEmail(String email){this.email=email;}
}
