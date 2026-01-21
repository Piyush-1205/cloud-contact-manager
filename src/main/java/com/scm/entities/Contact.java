package com.scm.entities;

import java.util.*;

import com.cloudinary.Cloudinary;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Contact {
    @Id
    private String id;
    @Column(name="user_name", nullable=false, length = 100)
    private String name;
    @Column(unique = true, nullable = false)
    private String email;
    private String phoneNumber;
    private String address;
    private String picture;
    private String description;
    private boolean favourite = false;
    private String linkedInLink;

    private String cloudinaryImagePublicId; 

    @ManyToOne
    @JsonIgnore
    private User user;

    @OneToMany(mappedBy = "contact", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SocialLink> links = new ArrayList<>() ;

}
