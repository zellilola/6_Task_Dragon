package org.example;

public class Dragon {
    private String name;
    private int tooth;

    public Dragon(String name, int tooth) {
        this.name = name;
        this.tooth = tooth;

    }

    public String getName() {
        return name;
    }

    public int getTooth() {
        return tooth;
    }
    public void fire (Dragon fires) {
        System.out.println("Дракон " + this.name + ", у которого " + this.tooth + " зубов, ударил дракона " + fires.getName() + ", у которого " + fires.getTooth() + " зубов." );

    }
}