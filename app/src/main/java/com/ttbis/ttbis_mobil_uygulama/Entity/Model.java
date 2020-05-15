package com.ttbis.ttbis_mobil_uygulama.Entity;

import java.util.ArrayList;

public class Model {

    public enum STATE {
        CLOSED,
        OPENED
    }
    public enum TYPE{
        NOTLAR,
        TESISLER
    }

    public String name;
    public int identifier;
    public int level;
    public STATE state = STATE.CLOSED;
    public String designation;
    public ArrayList<Model> models = new ArrayList<>();
    public TYPE type = TYPE.TESISLER;

    public Model(int identifier,String name, int level , String designation,TYPE type) {
        this.name = name;
        this.level = level;
        this.designation = designation;
        this.identifier = identifier;
        this.type = type;
    }
    public Model(String name, int level , String designation,TYPE type) {
        this.name = name;
        this.level = level;
        this.designation = designation;
        this.type = type;

    }

}
