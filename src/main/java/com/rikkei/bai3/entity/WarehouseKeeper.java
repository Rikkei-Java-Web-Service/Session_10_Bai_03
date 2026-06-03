package com.rikkei.bai3.entity;
import jakarta.persistence.*;
import lombok.Data;
@Entity
@Data
public class WarehouseKeeper {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    private String staffCode;
}
