package repository;

import entity.Employee;

public class EmployeeRepository {

    // Імітація пошуку в базі даних по ID
    public static Employee findById(Integer id) {
        System.out.println("  [Repository] Шукаю в базі працівника з ID: " + id);

        // Тестові дані
        if (id == 1) return new Employee(1, "Ivan", 150000);
        if (id == 2) return null; // Працівника не знайдено
        if (id == 3) return new Employee(3, "Petro", 250000);
        if (id == 4) return new Employee(4, "Oksana", 300000);

        return null;
    }
}