package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class Book {
    int id;
    String name;
   int  price;
    int pageCount ;

    public Book() {
        this.id = 5;
        this.name = "senan";
        this.price = 12;
        this.pageCount = 320;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", pageCount=" + pageCount +
                '}';
    }
}
