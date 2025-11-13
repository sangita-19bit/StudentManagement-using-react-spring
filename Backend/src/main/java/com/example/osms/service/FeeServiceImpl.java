package com.example.osms.service;

import com.example.osms.model.Student;
import com.example.osms.model.Payment;
import com.example.osms.dao.StudentRepository;
import com.example.osms.dao.PaymentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class FeeServiceImpl implements FeeService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Override
    @Transactional
    public void payFees(Long studentId, BigDecimal amount) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // Deduct amount
        student.setBalance(student.getBalance().subtract(amount));
        studentRepository.save(student);

        // Record payment
        Payment payment = new Payment(student, amount, LocalDateTime.now(), "PAYMENT");
        paymentRepository.save(payment);

        System.out.println("✅ Payment of " + amount + " done for student ID " + studentId);
    }

    @Override
    @Transactional
    public void refundFees(Long studentId, BigDecimal amount) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // Add refund
        student.setBalance(student.getBalance().add(amount));
        studentRepository.save(student);

        // Record refund
        Payment refund = new Payment(student, amount, LocalDateTime.now(), "REFUND");
        paymentRepository.save(refund);

        System.out.println("♻️ Refund of " + amount + " done for student ID " + studentId);
    }
}
