package ru.magmaout.myapplication;

public class People {
    private int id;

    private String username;
    private int age;
    private String lore;

    public People(int id, String username, int age, String lore) {
        this.id = id;
        this.username = username;
        this.age = age;
        this.lore = lore;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public int getAge() {
        return age;
    }
    public String getAgeString() {
        return age + "Лет";
    }

    public String getLore() {
        return lore;
    }
}
