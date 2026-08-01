package com.example.Lab05;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffees")
public class controller {

    private final CoffeeService coffeeservice;

    // Inject Service เข้ามาทำงานแทนการเก็บ List ด้วยตัวเอง
    public controller(CoffeeService coffeeservice) {
        this.coffeeservice = coffeeservice;
    }

    // 1. GET /coffees -> ดูเมนูทั้งหมด
    @GetMapping
    public List<coffee> getAllCoffees() {
        return coffeeservice.getAllCoffees();
    }

    // 2. GET /coffees/{id} -> ดูเมนู 1 รายการตาม id
    @GetMapping("/{id}")
    public ResponseEntity<coffee> getCoffeeById(@PathVariable int id) {
        coffee coffee = coffeeservice       .getCoffeeById(id);
        if (coffee != null) {
            return ResponseEntity.ok(coffee); // 200 OK
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // โบนัส: 404 Not Found
        }
    }

    // 3. POST /coffees -> เพิ่มเมนูใหม่
    @PostMapping
    public ResponseEntity<coffee> addCoffee(@RequestBody coffee coffee) {
        coffee newCoffee = coffeeservice.addCoffee(coffee);
        return ResponseEntity.status(HttpStatus.CREATED).body(newCoffee); // 201 Created
    }

    // 4. PUT /coffees/{id} -> แก้ไขเมนูเดิมตาม id
    @PutMapping("/{id}")
    public ResponseEntity<coffee> updateCoffee(@PathVariable int id, @RequestBody coffee coffee) {
        coffee updated = coffeeservice.updateCoffee(id, coffee);
        if (updated != null) {
            return ResponseEntity.ok(updated); // 200 OK
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // 404 Not Found
        }
    }

    // 5. DELETE /coffees/{id} -> ลบเมนูตาม id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCoffee(@PathVariable int id) {
        boolean isDeleted = coffeeservice.deleteCoffee(id);
        if (isDeleted) {
            return ResponseEntity.noContent().build(); // 204 No Content ตามที่โจทย์แนะนำ
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // 404 Not Found
        }
    }
}