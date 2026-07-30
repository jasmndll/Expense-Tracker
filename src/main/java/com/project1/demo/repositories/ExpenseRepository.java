package com.project1.demo.repositories;

import com.project1.demo.entity.Expense;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByUserId(Long userId);

}

