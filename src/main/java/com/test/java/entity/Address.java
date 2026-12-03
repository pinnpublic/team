package com.test.java.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "tblAddress")
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Address {
    
    @Id
    @SequenceGenerator(name = "seqAddress", allocationSize = 1, sequenceName = "seqAddress")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqAddress")
    private Long seq;
    
    private String name;
    private Integer age;
    private String address;
    private String gender;
    
}






