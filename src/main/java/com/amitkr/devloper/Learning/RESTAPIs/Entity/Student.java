package com.amitkr.devloper.Learning.RESTAPIs.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity    //automatic table made
@Getter
@Setter
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    private String Name;

    private String Email;


}
