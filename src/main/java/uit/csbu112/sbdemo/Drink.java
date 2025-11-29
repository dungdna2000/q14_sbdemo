package uit.csbu112.sbdemo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="drinks", schema = "public")
public class Drink {
    @Id
    @Column(name="id")
    private int id;
    public int getId() { return id;}
    public void setId(int value) {  id = value; }

    @Column(name="name")    
    private String name;
    public String getName() { return name;}
    public void setName(String value) {  name = value; }

    @Column(name="price")    
    private int price;
    public int getPrice() { return price;}
    public void setPrice(int value) { price = value;}

    public Drink(int id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public Drink() {
        this.id = -1;
        this.name = "";
        this.price = 0;
    }

}
