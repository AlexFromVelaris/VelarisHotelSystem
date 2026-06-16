package pl.AlexFromVelaris.VelarisHotelSystem.dto;

public class KlientDto {

    Integer id;
    String imie;
    String nazwisko;
    String email;

    public Integer getId(){return this.id;}
    public String getImie(){return this.imie;}
    public String getNazwisko(){return this.nazwisko;}
    public String getEmail(){return this.email;}

    public void setId(Integer id){this.id=id;}
    public void setImie(String imie){this.imie=imie;}
    public void setNazwisko(String nazwisko){this.nazwisko=nazwisko;}
    public void setEmail(String email){this.email=email;}
}
