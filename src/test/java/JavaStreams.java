import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class JavaStreams {

    static void main(String[] args) {

        //By using streams,we can perform various aggregate operations on the data returned from
        //collection classes by drastically reduce the complexity of code


        //count the number of names starting with alphabet A in list
        ArrayList<String> names=new ArrayList<String>();
        names.add("Abi");
        names.add("Rahul");
        names.add("Ramu");
        names.add("Sume");
        names.add("Rishi");

        int count=0;

        for (int i=0;i<names.size();i++){
            String actualName=names.get(i);

            if (actualName.startsWith("R")){
                count++;


            }
        }
        System.out.println(count);
    }

    @Test

    public void streamFilter(){

        ArrayList<String> names=new ArrayList<String>();
        names.add("Abi");
        names.add("Rahul");
        names.add("Ramu");
        names.add("Sume");
        names.add("Rishi");

       long c= names.stream().filter(s->s.startsWith("R")).count();
        System.out.println(c);

        //there is no life for interdiate op if there is no terminal op
        //terminal operation will excute only if inter op (filter) return true
        //we can create stream
        //how to use filiter in Stream API

       long b= Stream.of("Abi","Arun","Amal","Azhad","Rishi").filter(s->s.startsWith("R")).count();
        System.out.println(b);

        names.stream().filter(s->s.length()>4).forEach(s-> System.out.println(s));


    }

    @Test
    public  void  streamMap(){

        ArrayList<String> names=new ArrayList<String>();
        names.add("Abi");
        names.add("Rahul");
        names.add("Ramu");
        names.add("Sume");
        names.add("Rishi");

        //print name which have last letter as "a" with Uppercase
        Stream.of("Abi","Arun","Amal","Azhad","Rishi").filter(s -> s.endsWith("i")).map(s->s.toUpperCase()).forEach(s-> System.out.println(s));

        System.out.println("------------------------");
        //print name which have first letter as a with uppercase and sort
        List<String> names1= Arrays.asList("Azayan","Don","Alekhya","Adam","John");
        names1.stream().filter(s -> s.startsWith("A")).sorted().map(s->s.toUpperCase()).forEach(s-> System.out.println(s));

        System.out.println("------------------------");
        //Merge to list
        Stream<String> newStream =Stream.concat(names.stream(),names1.stream());
        //newStream.sorted().forEach(s-> System.out.println(s));
        boolean flag=newStream.anyMatch(s->s.equalsIgnoreCase("Adam"));
        Assert.assertTrue(flag);


    }

    @Test
    public void streamCollect(){

        List<String> ls=Stream.of("Abi","Arun","Amal","Azhad","Rishi").filter(s->s.endsWith("i")).map(s->s.toUpperCase())
                .collect(Collectors.toList());

        System.out.println(ls.get(0));


        List<Integer> number= Arrays.asList(3,2,2,7,5,1,9,7);
        //print unique number from this array
        //sort the array - 3rd index

        number.stream().distinct().forEach(s-> System.out.println(s));
        System.out.println("------------------------");
        List<Integer> li=number.stream().distinct().sorted().collect(Collectors.toList());
        System.out.println(li.get(2));




    }
}
