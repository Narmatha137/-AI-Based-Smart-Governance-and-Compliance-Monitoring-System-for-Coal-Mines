package com.coal;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity
public class Task {
    @Id @GeneratedValue public Long id;
    public String mine;
    public String title;
    public LocalDate dueDate;
    public boolean done;
    public String getStatus() {
        if (done) return "Completed";
        return dueDate != null && dueDate.isBefore(LocalDate.now()) ? "Overdue" : "Pending";
    }
}
