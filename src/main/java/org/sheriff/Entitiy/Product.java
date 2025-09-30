package org.sheriff.Entitiy;

import org.hibernate.annotations.GenericGenerator;
import jakarta.persistence.*;

@Entity
public class Product {
    @Id
    @GenericGenerator(name = "uuid_generator",strategy = "org.sheriff.Generator.UUIDGenerator")
    @GeneratedValue(generator = "uuid_generator")
    @Column(name = "product_id")
    private String id;
    @Column(name = "product_name",nullable = false)
    private String name;


    public Product(){}
    public Product(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
