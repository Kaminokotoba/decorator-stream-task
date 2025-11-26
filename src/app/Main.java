package app;

import entity.Employee;
import repository.EmployeeRepository;
import stream.MyStream;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println(" СТАРТ ПРОГРАМИ ");

        Integer[] ids = {1, 2, 3, 4};

        // Нічого не виконується в цей момент, ми просто налаштовуємо конвеєр
        MyStream<Employee> stream = MyStream.of(ids)
                .map(id -> EmployeeRepository.findById(id)) // Перетворюємо ID на Employee
                .filter(emp -> emp != null)                 // Відкидаємо null
                .filter(emp -> {                            // Перевіряємо зарплату
                    System.out.println(" Перевіряю зарплату для: " + emp);
                    return emp.getSalary() > 200000;
                });

        System.out.println("\n Стрім налаштовано. Collect... \n");

        // Тільки тут почнуть з'являтися написи з Repository та Filter
        List<Employee> richEmployees = stream.collect();

        System.out.println("\n>>> Результат виконання:");
        for (Employee e : richEmployees) {
            System.out.println(e);
        }

        System.out.println(" КІНЕЦЬ ");
    }
}