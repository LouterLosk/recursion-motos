import java.util.ArrayList;

public class Escuderia {
    private ArrayList<Moto> club;

    public Escuderia(){
        club=new ArrayList<>();
        predefinir();
    }


    public void predefinir(){
        club.add(new Moto("KTM",300,10000f,2025));
        club.add(new Moto("Honda",250,8000f,2022));
        club.add(new Moto("BMW",350,15000,2023));
        club.add(new Moto("Suzuki",100,3000f,2026));
        club.add(new Moto("KTM",300,10000f,2025));
    }

    public Moto getValor(int indice){
        if(indice>=0 && indice<club.size()){
            return club.get(indice);
        }
        throw new IllegalArgumentException("Indice fuera de rango");
    }

    public int size(){
        return club.size();
    }

    public float precioTotal(){
        if(club.isEmpty())
            return 0;
        return precioTotal(0);//primer invocacion
    }

    //mretodo recursivo
    private float precioTotal(int indice){
        if(indice == club.size())
            return 0;
        else
            return club.get(indice).getPrecio()+precioTotal(indice + 1);
    }
}
