package pl.AlexFromVelaris.VelarisHotelSystem.dto;

public class KlientDto {

    Integer id;
    String imie;
    String nazwisko;
    String pesel;

    public Integer GetId(){return this.id;}
    public String GetImie(){return this.imie;}
    public String GetNazwisko(){return this.nazwisko;}
    public String GetPesel(){return this.pesel;}

    public void SetId(Integer id){this.id=id;}
    public void SetImie(String imie){this.imie=imie;}
    public void SetNazwisko(String nazwisko){this.nazwisko=nazwisko;}
    public void SetPesel(String pesel){this.pesel=pesel;}
}
