package com.interviewprep.patterns.structural.composite;

import java.util.ArrayList;
import java.util.List;

public class CompositeExample {
    public static void main(String[] args) {
        MenuComponent root = new Menu("Root");
        root.add(new MenuItem("Home"));
        Menu admin = new Menu("Admin");
        admin.add(new MenuItem("Users"));
        root.add(admin);
        root.print();
    }
}

interface MenuComponent {
    default void add(MenuComponent c){ throw new UnsupportedOperationException(); }
    void print();
}

class MenuItem implements MenuComponent {
    private final String name;
    MenuItem(String name){ this.name = name; }
    public void print(){ System.out.println("- " + name); }
}

class Menu implements MenuComponent {
    private final String name;
    private final List<MenuComponent> children = new ArrayList<>();
    Menu(String name){ this.name = name; }
    public void add(MenuComponent c){ children.add(c); }
    public void print(){
        System.out.println(name);
        children.forEach(MenuComponent::print);
    }
}
