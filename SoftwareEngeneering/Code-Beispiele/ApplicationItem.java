package com.sema_backend.entities;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.*;

/**
*
* @author karl-heinz.rau
*/
@Entity
public class ApplicationItem implements Serializable {

   private static final long serialVersionUID = 8326994025842934045L;

   private boolean admitted;

   @ManyToOne
   private Application application;
   
   @ManyToOne
   private HostUniversity hostUniversity;
   
   @Id
   private String id;
   
   @OneToOne(mappedBy = "applicationItem", cascade = CascadeType.ALL)
   private LearningAgreement learningAgreement;
   
   private int posNumber;
   private int priority;

   public ApplicationItem() {
       id = UUID.randomUUID().toString();
   }

   public ApplicationItem( int posNo, int priority, HostUniversity hostUniversity, Application application ) {
       this();
       this.posNumber = posNo;
       this.priority = priority;
       this.hostUniversity = hostUniversity;
       this.application = application;
   }

   public Application getApplication() {
       return application;
   }

   public void setApplication( Application application ) {
       this.application = application;
   }

   public List<HomeCourse> getHomeCourses() {
       return getStudent().getHomeCourses();
   }

   public List<HostCourse> getHostCourses() {
       return hostUniversity.getCourses();
   }

   public LearningAgreement getLearningAgreement() {
       return learningAgreement;
   }

   public void setLearningAgreement( LearningAgreement learningAgreement ) {
       this.learningAgreement = learningAgreement;
   }

   public HostUniversity getHostUniversity() {
       return hostUniversity;
   }

   public void setHostUniversity( HostUniversity hostUniversity ) {
       this.hostUniversity = hostUniversity;
   }

   public String getId() {
       return id;
   }

   public void setId( String id ) {
       this.id = id;
   }

   public int getPosNumber() {
       return posNumber;
   }

   public void setPosNumber( int posNumber ) {
       this.posNumber = posNumber;
   }

   public int getPriority() {
       return priority;
   }

   public void setPriority( int priority ) {
       this.priority = priority;
   }

   public Student getStudent() {
       return application.getStudent();
   }

   public boolean isAdmitted() {
       return admitted;
   }

   public void setAdmitted( boolean admitted ) {
       this.admitted = admitted;
   }

   @Override
   public String toString() { // andere Klassen bekommen auch eine toString() ... wie nennt man dieses Muster? ...			...		...		Iterator/Composite
	return "ApplicationItem [admitted=" + admitted + ", application=" + application + ", hostUniversity="
			+ hostUniversity + ", id=" + id + ", learningAgreement=" + learningAgreement + ", posNumber=" + posNumber
			+ ", priority=" + priority + "]";
   }
   
   

}
