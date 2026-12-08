package com.sema_backend.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.io.Serializable;
import java.time.LocalDate;

/**
*
* @author karl-heinz.rau
*/
@Entity
public class Application implements Serializable {

   private static final long serialVersionUID = -33588374416081141L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	
	@OneToMany(mappedBy = "application", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
	private List<ApplicationItem> applicationItems;
	
	private LocalDate dateOfCreation;
	
	@ManyToOne
	private Student student;
	
	private String startSemester;
	private String lastSemester; 
	private String englishLanguageSkillLevel;
	private String motivation;
	
    public Application() {
        applicationItems = new ArrayList<>();
    }

    public Application(String startingSemester, String lastSemester, String englishLanguageSkillLevel, String motivation, Student student) {
        this();
        this.startSemester = startingSemester;
        this.lastSemester = lastSemester;
        this.englishLanguageSkillLevel = englishLanguageSkillLevel;
        this.motivation = motivation;
        this.student = student;
        this.dateOfCreation = LocalDate.now();
    }

    public ApplicationItem createApplicationItem(HostUniversity hostUniverstiy, int priority) {
        ApplicationItem newApplicationItem = new ApplicationItem(applicationItems.size() + 1, priority, hostUniverstiy, this);
        applicationItems.add(newApplicationItem);
        return newApplicationItem;
    }

    public List<ApplicationItem> getApplicationItems() {
        return applicationItems;
    }

    public void setApplicationItems(List<ApplicationItem> applicationItems) {
        this.applicationItems = applicationItems;
    }

    public List<ApplicationItem> getApprovedApplicationItems() {
        return extractApplicationItems2List(true);
    }
    
    public List<ApplicationItem> getNotApprovedApplicationItems() {
        return extractApplicationItems2List(false);
    }

    /***
     * This method will check the status of ApplicationItems
     *
     * @param isAdmitted defines if only approved ApplicationItems should be returned
     * @return all ApplicationItems with a defined status
     */
    private List<ApplicationItem> extractApplicationItems2List(boolean isAdmitted) {
        List<ApplicationItem> filteredApplicationItems = new ArrayList<>();
        for (ApplicationItem applicationItem : applicationItems) {
            if (applicationItem.isAdmitted() == isAdmitted) {
                filteredApplicationItems.add(applicationItem);
            }
        }
        return filteredApplicationItems;
    }

    public LocalDate getDateOfCreation() {
        return dateOfCreation;
    }

    public void setDateOfCreation(LocalDate dateOfCreation) {
        this.dateOfCreation = dateOfCreation;
    }

    public String getEnglishLanguageSkillLevel() {
        return englishLanguageSkillLevel;
    }

    public void setEnglishLanguageSkillLevel(String englishLanguageSkillLevel) {
        this.englishLanguageSkillLevel = englishLanguageSkillLevel;
    }

    public int getId() {
        return id;
    }

    void setId(Long id) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLastSemester() {
        return lastSemester;
    }

    public void setLastSemester(String lastSemester) {
        this.lastSemester = lastSemester;
    }

    public String getMotivation() {
        return motivation;
    }

    public void setMotivation(String motivation) {
        this.motivation = motivation;
    }

    public String getStartSemester() {
        return startSemester;
    }

    public void setStartSemester(String startSemester) {
        this.startSemester = startSemester;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

	@Override
	public String toString() {
		return "Application [id=" + id + ", applicationItems=" + applicationItems + ", dateOfCreation=" + dateOfCreation
				+ ", student=" + student + ", startSemester=" + startSemester + ", lastSemester=" + lastSemester
				+ ", englishLanguageSkillLevel=" + englishLanguageSkillLevel + ", motivation=" + motivation + "]";
	}
	
	public String info() {
		return "Application [id=" + id + ", dateOfCreation=" + dateOfCreation
				+ ", student=" + student + ", startSemester=" + startSemester + ", lastSemester=" + lastSemester
				+ ", englishLanguageSkillLevel=" + englishLanguageSkillLevel + ", motivation=" + motivation + "]";
	}

}