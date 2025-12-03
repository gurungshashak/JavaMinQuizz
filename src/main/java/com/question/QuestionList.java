package com.question;

import java.util.ArrayList;
import java.util.List;

public class QuestionList {

    public static List<Question> getQuestions() {
        List<Question> list= new ArrayList<>();

        list.add(new Question("1) In JDBC, which class is used to send SQL commands?",
                new String[]{"A. PreparedStatement, B. ResultSet, C. Statement, D. Driver"},"C"));

        list.add(new Question("2) PreparedStatement is better than Statement because",
                new String[]{"A. It prevents SQL injection, B. It is faster, C. It allows placeholders (?), D. All of the above"},"D"));

        list.add(new Question("3) Which map stores keys in sorted order?",
                new String[]{"A. HashMap, B. TreeMap, C. LinkedHashMap, D. EnumMap"}, "B"));

        list.add(new Question("4) What does the static keyword mean?",
                new String[]{"A. The variable or method belongs to an object, B. The variable or method belongs to the class," +
                        " C. The method cannot be called, D. The method runs slower"}, "B"));

        list.add(new Question("5) What is method overloading?",
                new String[]{"A. Multiple methods with the same name but different parameters, B. Multiple classes with the same name," +
                        " C. A method with too many lines, D. A child class redefining a parent method"}, "A"));

        list.add(new Question("6) throws is used for what purpose?",
                new String[]{"A. To throw an exception manually, B. To declare an exception in a method signature," +
                " C. To catch an exception, D. To ignore an exception"},"B"));

        list.add(new Question("7) What does the final keyword prevent?",
                new String[]{"A. A class from being inherited, B. A method from being overridden, " +
                        "C. A variable from being reassigned, D. All of the above"}, "D"));

        list.add(new Question("8) Which block always runs in try-catch-finally?",
                new String[]{"A. try, B. catch, C. finally, D. none of the above"}, "C"));

        list.add(new Question("9) Which data structure is fastest for inserting at the beginning?",
                new String[]{"A. ArrayList, B. LinkedList, C. HashMap, D. Vector"}, "B"));

        list.add(new Question("10) Why is String immutable?",
                new String[]{"A. Faster execution, B. Security and thread safety, " +
                        "C. Easier memory cleaning, D. It isn’t immutable"}, "B"));

        list.add(new Question("11) What is polymorphism?",
                new String[]{"A. Same object, different classes, B. Many methods behaving as one," +
                        " C. One interface, many implementations, D. Variables changing value"}, "C"));

        list.add(new Question("12) Which Java collection does NOT allow duplicate elements?",
                new String[]{"A. ArrayList, B. HashSet, C. LinkedList, D. Vector"}, "B"));

        list.add(new Question("13) Which interface does every Java collection implement directly or indirectly?",
                new String[]{"A. Iterable, B. List, C. Collection, D. Map"}, "A"));

        list.add(new Question("14) Which of the following best describes encapsulation?",
                new String[]{"A. Hiding implementation details using private fields and getters/setters, " +
                        "B. Using multiple methods with the same name," +
                        " C. Converting primitive types to objects, D. Allowing multiple classes in one file"}, "A"));

        list.add(new Question("15) What is the default value of an uninitialized instance variable of type boolean?",
                new String[]{"A. true, B. false, C. null, D. 0"}, "B"));

        return list;
    }
}
//1) In JDBC, which class is used to send SQL commands?
//A. PreparedStatement
//B. ResultSet
//C. Statement
//D. Driver
//2) PreparedStatement is better than Statement because:
//A. It prevents SQL injection
//B. It is faster
//C. It allows placeholders (?)
//D. All of the above
//3) Which map stores keys in sorted order?
//A. HashMap
//B. TreeMap
//C. LinkedHashMap
//D. EnumMap
//4) What does the static keyword mean?
//A. The variable or method belongs to an object
//B. The variable or method belongs to the class
//C. The method cannot be called
//D. The method runs slower
//5) What is method overloading?
//A. Multiple methods with the same name but different parameters
//B. Multiple classes with the same name
//C. A method with too many lines
//D. A child class redefining a parent method
//6) throws is used for what purpose?
//A. To throw an exception manually
//B. To declare an exception in a method signature
//C. To catch an exception
//D. To ignore an exception
//7) What does the final keyword prevent?
//A. A class from being inherited
//B. A method from being overridden
//C. A variable from being reassigned
//D. All of the above
//8) Which block always runs in try-catch-finally?
//A. try
//B. catch
//C. finally
//D. none of the above
//9) Which data structure is fastest for inserting at the beginning?
//A. ArrayList
//B. LinkedList
//C. HashMap
//D. Vector
//10) Why is String immutable?
//A. Faster execution
//B. Security and thread safety
//C. Easier memory cleaning
//D. It isn’t immutable
//11) What is polymorphism?
//A. Same object, different classes
//B. Many methods behaving as one
//C. One interface, many implementations
//D. Variables changing value
//12) Which Java collection does NOT allow duplicate elements?
//A. ArrayList
//B. HashSet
//C. LinkedList
//D. Vector
//13) Which interface does every Java collection implement directly or indirectly?
//A. Iterable
//B. List
//C. Collection
//D. Map
//14) Which of the following best describes encapsulation?
//A. Hiding implementation details using private fields and getters/setters
//B. Using multiple methods with the same name
//C. Converting primitive types to objects
//D. Allowing multiple classes in one file
//
//15) What is the default value of an uninitialized instance variable of type boolean?
//A. true
//B. false
//C. null
//D. 0
//
//
//

