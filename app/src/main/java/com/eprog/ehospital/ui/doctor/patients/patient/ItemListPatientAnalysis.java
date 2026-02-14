package com.eprog.ehospital.ui.doctor.patients.patient;

public class ItemListPatientAnalysis {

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
    private int status = 0;
    private String Date;

    public ItemListPatientAnalysis(String title, String Date ){
        this.title = title;
        this.Date = Date;
    }



    public void setTitle (String title){
        this.title = title;
    }
    public String getTitle(){
        return title;
    }
    public void setDate (String startDate){
        this.Date = startDate;
    }
    public String getDate(){
        return Date;
    }
}
