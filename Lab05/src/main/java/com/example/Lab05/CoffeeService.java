package com.example.Lab05;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CoffeeService {
    private List<coffee> coffees = new ArrayList<>();
    private int nextId = 3; // สำหรับ Gen ID ตัวถัดไป

    public CoffeeService() {
        // ใส่ข้อมูลตัวอย่าง 2 รายการตามที่โจทย์กำหนด
        coffees.add(new coffee(1, "Espresso", 45.0));
        coffees.add(new coffee(2, "Latte", 55.0));
    }

    // 1. ดึงข้อมูลทั้งหมด
    public List<coffee> getAllCoffees() {
        return coffees;
    }

    // 2. ดึงข้อมูลตาม ID
    public coffee getCoffeeById(int id) {
        for (coffee c : coffees) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null; // จะคืนค่า null ถ้าไม่เจอ
    }

    // 3. เพิ่มข้อมูลใหม่
    public coffee addCoffee(coffee coffee) {
        coffee.setId(nextId++);
        coffees.add(coffee);
        return coffee;
    }

    // 4. แก้ไขข้อมูล
    public coffee updateCoffee(int id, coffee updatedCoffee) {
        for (coffee c : coffees) {
            if (c.getId() == id) {
                c.setName(updatedCoffee.getName());
                c.setPrice(updatedCoffee.getPrice());
                return c;
            }
        }
        return null;
    }

    // 5. ลบข้อมูล
    public boolean deleteCoffee(int id) {
        return coffees.removeIf(c -> c.getId() == id);
    }
}