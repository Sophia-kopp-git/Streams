package org.example;


import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) throws IOException {

        List<Integer> intList = new ArrayList<>(Arrays.asList(1, 12, 2, 13, 19, 3, 4, 5, 6, 7, 8));

        intList.stream().filter(x -> x % 2 == 0)
                .map(x -> x * 2)
                .sorted((x, y) -> y - x)
                .forEach(System.out::println);

        int sum = intList.stream()
                .map(x -> x * 2)
                .reduce(0, (acc, com) -> acc + com);
        System.out.println("sum: " + sum);


        List<Integer> newList = intList.stream()
                //.filter(x -> x % 2 == 0)
                .map(x -> x * 2)
                .sorted((x, y) -> y - x)
                //.toList();
                .collect(Collectors.toList());
        System.out.println("new list: " + newList);

        //Bonus
        String path = "src/main/java/org/example/students.csv";
        Stream<String> files = Files.lines(Path.of(path));

                    //Set<Student> studentsList =
        files.skip(1)
                .filter(x -> !x.isEmpty())
                .map(x ->
                        x.split(","))
                .map(x -> new Student(Integer.parseInt(x[0]), x[1], x[2], Integer.parseInt(x[3])))
                .distinct()
                    //.toList();
                    //.collect(Collectors.toSet());
                .forEach(System.out::println);
                    //System.out.println(studentsList.toString());
    }
}