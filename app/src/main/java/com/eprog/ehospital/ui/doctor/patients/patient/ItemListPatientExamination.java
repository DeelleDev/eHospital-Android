package com.eprog.ehospital.ui.doctor.patients.patient;

import com.eprog.ehospital.ui.doctor.patients.ItemListPatient;

import java.util.ArrayList;

public class ItemListPatientExamination {



    public class Liki {
        private String name;
        private String date;
        private String doctor;

        public Liki(String name, String date, String doctor){
            this.name = name;
            this.date = date;
            this.doctor=doctor;
        }
        public String getDoctor(){
            return doctor;
        }
        public String getName(){
            return name;
        }
        public String getDate(){
            return date;
        }
    }
    public class Symptom {
        private String name;
        private String date;
        private String doctor;

        public Symptom(String name, String date, String doctor){
            this.name = name;
            this.date = date;
            this.doctor=doctor;
        }
        public String getDoctor(){
            return doctor;
        }
        public String getName(){
            return name;
        }
        public String getDate(){
            return date;
        }
    }
    public class Diagnose {
        private String name;
        private String date;
        private String doctor;

        public Diagnose(String name, String date, String doctor){
            this.name = name;
            this.date = date;
            this.doctor=doctor;
        }
        public String getDoctor(){
            return doctor;
        }
        public String getName(){
            return name;
        }
        public String getDate(){
            return date;
        }
    }
    private String title;
    private Boolean status = true;
    private String startDate;
    private String endDate = "н/завершений";
    private String doctor;
    private String treatment;
    private String comment;
private String department;
    private Boolean stationar = false;
    private Integer condition;
    private ItemListPatient parent;

    private ArrayList<Symptom> Symptoms = new ArrayList<>();
    private ArrayList<Liki> Liki = new ArrayList<>();
    private ArrayList<Diagnose> Diagnoses = new ArrayList<>();

    public ItemListPatientExamination(ItemListPatient parent, String title, String startDate, String doctor){
        this.doctor= doctor;
        this.title = title;
        this.startDate = startDate;
        this.parent = parent;
    }
    public ItemListPatient getParent(){
        return parent;
    }


    public ArrayList<Symptom> getSymptoms(){
        return Symptoms;
    }
    public ArrayList<Liki> getLiki(){
        return Liki;
    }
    public ArrayList<Diagnose> getDiagnoses(){
        return Diagnoses;
    }
    public void addSymptom(String name, String date, String doctor){
        Symptoms.add(new Symptom(name, date, doctor));
    }
    public void addLiki(String name, String date, String doctor){
        Liki.add(new Liki(name, date, doctor));
    }
    public void addDiagnose(String name, String date, String doctor){
        Diagnoses.add(new Diagnose(name, date, doctor));
    }
    public void setTitle (String title){
        this.title = title;
    }
    public String getTitle(){
        return title;
    }
    public void setStatus (Boolean status){
        this.status = status;
    }
    public Boolean getStatus(){
        return status;
    }
    public Integer getCondition(){
        return condition;
    }
    public void setStationar(Boolean stationar){
        this.stationar = stationar;
    }
    public void activeStationar(String department, Integer condition){
        this.stationar = true;
        this.department = department;
        this.condition = condition;
    }
    public Boolean getStationar(){
        return stationar;
    }
    public String getDepartment(){
        return department;
    }


    public void setStartDate (String startDate){
        this.startDate = startDate;
    }
    public String getStartDate(){
        return startDate;
    }
    public void setEndDate (String endDate){
        this.endDate = endDate;
    }
    public String getEndDate(){
        return endDate;
    }
    public void setDoctor (String doctor){
        this.doctor = doctor;
    }
    public String getDoctor(){
        return doctor;
    }
    public void setTreatment (String treatment){
        this.treatment = treatment;
    }
    public String getTreatment(){
        return treatment;
    }
    public void setComment (String comment){
        this.comment = comment;
    }
    public String getComment(){
        return comment;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public void setCondition(Integer condition) {
        this.condition = condition;
    }
}
