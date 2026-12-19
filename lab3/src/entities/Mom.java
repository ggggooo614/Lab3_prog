package entities;

import enums.Size;


//мама упоменается в тексте и она евляется владельцом некоторых обьектов так что дабавлена но не помещена не в какое пространство
public class Mom extends Person {

    public Mom(String name) {
        super(name, Size.MEDIUM);
    }

    @Override
    public String describe() {
        return "мама Малыша";
    }
}
