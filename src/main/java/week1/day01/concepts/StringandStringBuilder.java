package week1.day01.concepts;

import java.util.Arrays;

/**
 * Topics: String,String Builder
 */
public class StringandStringBuilder {
    public static void main(String[] args) {

        //   ---String---
        String name = "Hello Java World";
        System.out.println(name.length());
        System.out.println(name.charAt(3));
        System.out.println(name.substring(10));
        System.out.println(name.substring(0, 5));
        System.out.println(name.indexOf("a" ));
        System.out.println(name.indexOf("a", 2));
        System.out.println(name.lastIndexOf("a" ));
        System.out.println(name.contains("z" ));
        System.out.println(name.startsWith("H" ));
        System.out.println(name.endsWith(".pdf" ));
        System.out.println(name.toLowerCase());
        System.out.println(name.toUpperCase());
        System.out.println(name.strip());
        System.out.println(name.trim());
        System.out.println(name.stripTrailing());
        System.out.println(name.stripLeading());
        System.out.println(name.replace("j", "z" ));
        System.out.println(name.replaceAll("a", "o" ));
        String[] names = name.split(" " );
        //name.split("\\s+"); for more than one whitespace
        char[] name1 = names[0].toCharArray();
        System.out.println(Arrays.toString(name1));
        String back = String.valueOf(name1);
        System.out.println(back);
        int num = 555;
        String luckynum = String.valueOf(num);
        System.out.println(luckynum);
        int num1 = Integer.valueOf(luckynum);
        String num2 = String.valueOf(num1);
        System.out.println(num1);
        System.out.println(num2);
        double salary = 85000.50;
        boolean yes = true;
        String msg = String.format("%s, %d,%f,%.2f,%b", name, num1, salary, salary, yes);
        System.out.println(msg);

        //   ---String Builder---
        String name2 = "Shah";
        StringBuilder sb = new StringBuilder(name2);
        System.out.println(sb);

        StringBuilder sb1 = new StringBuilder();
        sb1.append("Hello" );
        sb1.append(" java" );
        System.out.println(sb1);
        System.out.println(sb1.toString());
        sb1.append(true);
        sb1.append(555);
        sb1.append('!');
        System.out.println(sb1.toString());

        System.out.println(sb1.insert(5, " new " ));
        System.out.println(sb1.delete(15, 24));
        System.out.println(sb1.replace(6, 9, "old" ));
        System.out.println(sb1.reverse());
        System.out.println(sb1.reverse());
        System.out.println(sb1.charAt(1));
        int index = sb1.indexOf("java" );
        System.out.println(index);
        System.out.println(sb1.length());


    }
}
