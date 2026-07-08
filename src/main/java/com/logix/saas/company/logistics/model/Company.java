package com.logix.saas.company.logistics.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "COMPANIES")
@Setter
@Getter
public class Company {
    @Id
    @Column(name = "ID")
    private String id;

    @Column(name = "COMPANY_NAME")
    private String companyName;

    @Column(name = "CREATED_AT")
    private Date createdAt;

    @OneToMany(mappedBy = "tenantId", cascade = CascadeType.ALL)
    private List<User> userList= new ArrayList<>();

    public Company() {
    }

    public Company(String s, String s1) {
        this.id= s;
        this.companyName = s1;
    }
}
