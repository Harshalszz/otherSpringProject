package org.useJarFile;

import org.isValidateadhaar.Adhaar;
import org.isValidateadhaar.Model.Person;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Adhaar> adhaarList = new ArrayList<>();

        adhaarList.add(new Adhaar("9087123412342345"));

        Person person = new Person();

        person.setName("Tony Stark");
        person.setAddress("New York");

        person.setAge(56);
        person.setNumber("837892342");

        System.out.println(person.getName());
        System.out.println(person.getAddress());

    }
}