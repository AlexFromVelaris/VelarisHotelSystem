package pl.AlexFromVelaris.VelarisHotelSystem.dto;

public class RodzajPokojuDto {

    Integer id;
    String nazwa;
    Integer lozkaSingle;
    Integer lozkaDouble;

    public Integer GetId(){return this.id;}
    public String GetNazwa(){return this.nazwa;}
    public Integer GetLozkaSingle(){return this.lozkaSingle;}
    public Integer GetLozkaDouble(){return this.lozkaDouble;}

    public void SetId(Integer id){this.id=id;}
    public void SetNazwa(String nazwa){this.nazwa = nazwa;}
    public void SetlozkaSingle(Integer lozkaSingle){this.lozkaSingle = lozkaSingle;}
    public void SetlozkaDouble(Integer lozkaDouble){this.lozkaDouble = lozkaDouble;}
}
