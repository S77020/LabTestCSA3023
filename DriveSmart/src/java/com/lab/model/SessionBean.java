/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lab.model;

/**
 *
 * @author MP3 LECT
 */
public class SessionBean {
    
    private int id;
    private String name;
    private String branch;
    private String lessonType;
    private String status;
    
    // Constructor Kosong (Wajib untuk JavaBean)
    public SessionBean() {
    }

    // Constructor dengan ID (Untuk Update & Delete)
    public SessionBean(int id, String name, String branch, String lessonType, String status) {
        this.id = id;
        this.name = name;
        this.branch = branch;
        this.lessonType = lessonType;
        this.status = status;
    }

    // Constructor tanpa ID (Untuk Insert)
    public SessionBean(String name, String branch, String lessonType, String status) {
        this.name = name;
        this.branch = branch;
        this.lessonType = lessonType;
        this.status = status;
    }

    // Getter dan Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getLessonType() {
        return lessonType;
    }

    public void setLessonType(String lessonType) {
        this.lessonType = lessonType;
    }
    
     public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
}
