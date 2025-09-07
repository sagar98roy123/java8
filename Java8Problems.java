package com.sagarroy.java8;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import org.springframework.data.util.Pair;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Collectors.*;

import static java.util.stream.Collectors.*;

public class SteamAPIProblems {
    public static void main(String[] args) {
        // Given a list of Employee, print names of
        // employees older than 30 sorted by age desc, then name asc.
        //Use: filter, sorted(Comparator.comparing(...).reversed()
        // .thenComparing(...)), map, collect/forEach.
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", 35),
                new Employee("Bob", 28),
                new Employee("Charlie", 35),
                new Employee("David", 40),
                new Employee("Eve", 32),
                new Employee("Bob", 33)
        );
        List<Employee> ans1 = employees.stream()
                .filter(e-> e.getAge()> 30)
                .sorted(Comparator.comparingInt(Employee::getAge)
                        .reversed()
                        .thenComparing(Employee::getName))
                .toList();
        System.out.println(ans1);
//        From a list of strings, return a
//        list of unique lowercase words longer than 3 characters.
//      Use: map(String::toLowerCase), filter, distinct, collect(toList).
        List<String> data = Arrays.asList("Apple", "BANANA",
                "fig", "banana", "pear", "Pear", "kiwi", "APPLE", "plum");
        List<String> ans2 = data.stream()
                .map(String::toLowerCase)
                .filter(s-> s.length()>3 )
                .distinct()
                .collect(Collectors.toList());
        System.out.println(ans2);

//        From a list of products, pick top 5 most expensive in category “Electronics”.
//        Use: filter, sorted by price desc, limit(5), collect.
        List<Product> list = Arrays.asList(
                new Product("TV A", "Electronics", 899.99),
                new Product("TV B", "Electronics", 1199.00),
                new Product("Phone X", "Electronics", 999.00),
                new Product("Laptop Z", "Electronics", 1899.00),
                new Product("Blender", "Home", 99.00),
                new Product("Headphones", "Electronics", 199.00),
                new Product("Camera", "Electronics", 1299.00),
                new Product("Console", "Electronics", 499.00),
                new Product("Washer", "Appliances", 799.00)
        );

        List<Product> ans3 = list.stream()
                .filter(p-> p.category.equals("Electronics"))
                .sorted(Comparator.comparingDouble(Product::getPrice)
                        .reversed())
                .limit(5)
                .toList();
        System.out.println(ans3);
//        Group employees by department and count them per department.
//         Use: Collectors.groupingBy(Employee::getDepartment, Collectors.counting()).
        List<Employee> list1 = Arrays.asList(
                new Employee("Alice", "HR"),
                new Employee("Bob", "IT"),
                new Employee("Carol", "IT"),
                new Employee("Dave", "Finance"),
                new Employee("Eve", "IT"),
                new Employee("Frank", "HR")
        );

        Map<String, Long> ans4 =  list1.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        System.out.println(ans4);
        // partition numbers into even and odd lists
        List<Integer> nums = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        Map<Boolean, List<Integer>> ans5
                = nums.stream().collect(Collectors.partitioningBy(n-> n % 2 == 0));
        System.out.println(ans5);
//        For each department, compute average salary and max salary employee.
//        Use: groupingBy(..., summarizingDouble/getting max via Collectors.maxBy(Comparator)).
        List<Employee> list3 = Arrays.asList(
                new Employee("Alice", "HR", 70_000),
                new Employee("Bob", "IT", 90_000),
                new Employee("Carol", "IT", 110_000),
                new Employee("Dave", "Finance", 95_000),
                new Employee("Eve", "IT", 105_000),
                new Employee("Frank", "HR", 80_000)
        );
        System.out.println(
                list3.stream().collect(
                    groupingBy(Employee::getDepartment, maxBy(Comparator.comparingDouble(Employee::getSalary)))
                )
        );
        System.out.println(
                list3.stream().collect(
                        groupingBy(Employee::getDepartment, averagingDouble(Employee::getSalary)))
        );
//        Sum total order amount from a list of orders (each order has List<OrderLine>
//        with price and qty)
//    Use: flatMap(order -> order.getLines().stream()),
//    map(line -> line.getPrice()*line.getQty()), reduce(sum) or mapToDouble(sum).
        List<Order> orders = Arrays.asList(
                new Order(Arrays.asList(new OrderLine(10.0, 2), new OrderLine(5.5, 1))),
                new Order(Arrays.asList(new OrderLine(20.0, 3)))
        );
        System.out.println(orders.stream().flatMap(order -> order.getLines().stream())
                .mapToDouble(line-> line.getPrice()* line.getQty())
                .sum());
        // alternative approach
        System.out.println(orders.stream()
                .flatMap(order-> order.getLines().stream())
                .map(line -> line.getPrice()* line.getQty())
                .reduce(0.0, Double::sum));
        // find the second highest salary in a company
        System.out.println(list3.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
        );
        // find the employee with second highest salary
        System.out.println(
                list3.stream()
                        .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                        .skip(1)
                        .findFirst()
        );
        List<Customer> data1 = Arrays.asList(
                new Customer("Alice", "Berlin"),
                new Customer("Bob", "Paris"),
                new Customer("Carol", "Berlin"),
                new Customer("Dave", "Zurich"),
                new Customer("Eve", "Amsterdam")
        );
        System.out.println(
                data1.stream()
                        .map(Customer::getCity)
                        .filter(Objects::nonNull)
                        .distinct()
                        .sorted()
                        .collect(joining(", "))
        );
        Map<String, List<Employee>> map = new HashMap<>();
        map.put("it", Arrays.asList(new Employee("a@x.com"), new Employee("b@x.com")));
        map.put("hr", Arrays.asList(new Employee("c@x.com")));
        System.out.println(
                map.values().stream()
                .flatMap(List::stream)
                .map(Employee::getEmail)
                .filter(Objects::nonNull)
                        .toList()
        );

        List<String> sentences = Arrays.asList(
                "Hello, world! Hello streams.",
                "Streams split-and-flatMap words; sort them."
        );

        System.out.println(
                sentences.stream().flatMap(s-> Arrays.stream(s.split("\\W+")))
                        .filter(w-> !w.isEmpty())
                        .distinct()
                        .sorted(Comparator.comparingInt(String::length)
                                .thenComparing(Comparator.naturalOrder()))
                        .toList()
        );

        System.out.println(
                list3.stream()
                        .filter(e-> e.getName().equals("Alice") && e.getDepartment().equals("HR"))
                        .findAny().get()
        );
    }
}
class Customer {
    private final String name;
    @Getter
    private final String city;
    public Customer(String name, String city) { this.name = name; this.city = city; }
}
class OrderLine {
    private final double price;
    private final int qty;
    public OrderLine(double price, int qty) { this.price = price; this.qty = qty; }
    public double getPrice() { return price; }
    public int getQty() { return qty; }
}

class Order {
    private final List<OrderLine> lines;
    public Order(List<OrderLine> lines) { this.lines = lines; }
    public List<OrderLine> getLines() { return lines; }
}
@AllArgsConstructor
class DeptStats{
    double avgSalary;
    Employee maxSalaryEmployee;
}
@Data
@AllArgsConstructor
class Employee{
    private String name;
    private int age;
    private String department;
    private double salary;
    private String email;
    public Employee(String name, String department){
        this.name = name;
        this.department = department;
    }
    public Employee(String email) { this.email = email; }
    public Employee(String name, int age){
        this.name = name;
        this.age = age;
    }
    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
}

@Data
@AllArgsConstructor
class Product{
    String name;
    String category;
    double price;
}
