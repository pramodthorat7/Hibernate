package com.telusko;

import jakarta.persistence.*;

@Entity
//@Table(name="alien_table") // It will rename the table in the database
public class Alien {
    @Id
    private int aid;

//    @Column(name="alien_name") // It will rename the column
    private String aname;

//    @Transient // It will skip this column in database
    private String atech;

    private Laptop laptop;

    public Laptop getLaptop() {
        return laptop;
    }

    public void setLaptop(Laptop laptop) {
        this.laptop = laptop;
    }

    public int getAid() {
        return aid;
    }

    public void setAid(int aid) {
        this.aid = aid;
    }

    public String getAname() {
        return aname;
    }

    public void setAname(String aname) {
        this.aname = aname;
    }

    public String getAtech() {
        return atech;
    }

    public void setAtech(String atech) {
        this.atech = atech;
    }

    @Override
    public String toString() {
        return "Alien{" +
                "aid=" + aid +
                ", aname='" + aname + '\'' +
                ", atech='" + atech + '\'' +
                ", laptop=" + laptop +
                '}';
    }
}
