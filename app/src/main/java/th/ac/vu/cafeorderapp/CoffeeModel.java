package th.ac.vu.cafeorderapp;
import java.io.Serializable;
public class CoffeeModel implements Serializable {
    private String name;
    private String description;
    private double price;
    private String volume;
    private int imageResourceId;

    public CoffeeModel(String name, String description, double price, String volume, int imageResourceId){
        this.name = name;
        this.description = description;
        this.price = price;
        this.volume = volume;
        this.imageResourceId = imageResourceId;
    }

    public String getName(){return name;}
    public String getDescription(){return description;}
    public double getPrice(){return price;}
    public String getVolume(){return volume;}
    public int getImageResourceId(){return imageResourceId;}


}
