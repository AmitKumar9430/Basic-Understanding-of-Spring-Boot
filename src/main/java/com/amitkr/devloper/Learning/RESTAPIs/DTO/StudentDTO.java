package com.amitkr.devloper.Learning.RESTAPIs.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data     // this annoation will it self make all the getter setter reduces boler plate
@AllArgsConstructor  //make constructor having all the variables
@NoArgsConstructor //to make model mapper work to make privet
public class StudentDTO {
    private Integer id;
    @NotBlank(message = "Name is required")
    @Size(min = 3,max = 30,message = "name should be of length min to 3 and max to 30")
private String Name;

@Email
@NotBlank(message = "Email is rewuired")
private String Email;

//    public Long getId() {
//        return Id;
//    }
//
//    public void setId(Long id) {
//        Id = id;
//    }
//
//    public String getName() {
//        return Name;
//    }
//
//    public void setName(String name) {
//        Name = name;
//    }
//
//    public String getEmail() {
//        return Email;
//    }
//
//    public void setEmail(String email) {
//        Email = email;
//    }

//    public StudentDTO(Long Id, String Name, String Email){  //done by @@AllArgsConstructor
//        this.Id=Id;
//        this.Name=Name;
//        this.Email=Email;
//    }
//    public StudentDTO(){
//
//    }
//
}
