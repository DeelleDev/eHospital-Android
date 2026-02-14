package com.eprog.ehospital.ui.doctor.patients.patient;

import java.util.ArrayList;

public class ItemListPatientPrescription {
    private String title;
    private String status = "Активний";
    private String Date;
    private String doctor;

    public ItemListPatientPrescription(String title, String Date, String doctor){
        this.doctor= doctor;
        this.title = title;
        this.Date = Date;
    }



    public void setTitle (String title){
        this.title = title;
    }
    public String getTitle(){
        return title;
    }
    public void setStatus (String status){
        this.status = status;
    }
    public String getStatus(){
        return status;
    }
    public void setDate (String startDate){
        this.Date = startDate;
    }
    public String getDate(){
        return Date;
    }
    public void setDoctor (String doctor){
        this.doctor = doctor;
    }
    public String getDoctor(){
        return doctor;
    }
}
