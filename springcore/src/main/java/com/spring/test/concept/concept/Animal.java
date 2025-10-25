package com.spring.test.concept.concept;

public class Animal {

    private String name;
    private String type;
    private String diet;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDiet() {
        return diet;
    }

    public void setDiet(String diet) {
        this.diet = diet;
    }

    public Animal(String name, String type, String diet) {
        this.name = name;
        this.type = type;
        this.diet = diet;
    }

    public Animal() {
    }
    
    public void eat(String meal)
    {
    	System.out.print(meal);
    }
    
    public void run(Integer speed)
    {
    	System.out.print(speed);
    }
}
