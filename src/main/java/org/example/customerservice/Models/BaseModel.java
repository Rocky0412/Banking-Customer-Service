package org.example.customerservice.Models;

import jakarta.persistence.MappedSuperclass;

import java.sql.Date;
import java.time.LocalDateTime;

@MappedSuperclass
public class BaseModel {

    protected LocalDateTime createdDate;
    protected LocalDateTime updatedDate;
}
