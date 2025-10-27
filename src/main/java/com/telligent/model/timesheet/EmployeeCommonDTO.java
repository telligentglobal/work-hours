package com.telligent.model.timesheet;


public class EmployeeCommonDTO extends CommonDTO{
	
	private String employeeId;
	private String employeeNo;
	private String employeeName; // First Name
	private String lastName;
	private String middleName;
	private String firstName;
	private String effectiveDate;
	private boolean includeInactive;
	private boolean excludeActivate;
	private String empPictureBase64;
	private String bvn;
	
	private String endEffectiveDate;
	
	
	
	
	/**
	 * @return the endEffectiveDate
	 */
	public String getEndEffectiveDate() {
		return endEffectiveDate;
	}
	/**
	 * @param endEffectiveDate the endEffectiveDate to set
	 */
	public void setEndEffectiveDate(String endEffectiveDate) {
		this.endEffectiveDate = endEffectiveDate;
	}
	/**
	 * @return the bvn
	 */
	public String getBvn() {
		return bvn;
	}
	/**
	 * @param bvn the bvn to set
	 */
	public void setBvn(String bvn) {
		this.bvn = bvn;
	}
	/**
	 * @return the employeeId
	 */
	public String getEmployeeId() {
		return employeeId;
	}
	/**
	 * @param employeeId the employeeId to set
	 */
	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}
	/**
	 * @return the employeeNo
	 */
	public String getEmployeeNo() {
		return employeeNo;
	}
	/**
	 * @param employeeNo the employeeNo to set
	 */
	public void setEmployeeNo(String employeeNo) {
		this.employeeNo = employeeNo;
	}
	/**
	 * @return the employeeName
	 */
	public String getEmployeeName() {
		return employeeName;
	}
	/**
	 * @param employeeName the employeeName to set
	 */
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	/**
	 * @return the lastName
	 */
	public String getLastName() {
		return lastName;
	}
	/**
	 * @param lastName the lastName to set
	 */
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	/**
	 * @return the middleName
	 */
	public String getMiddleName() {
		return middleName;
	}
	/**
	 * @param middleName the middleName to set
	 */
	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}
	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}
	/**
	 * @param firstName the firstName to set
	 */
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	/**
	 * @return the effectiveDate
	 */
	public String getEffectiveDate() {
		return effectiveDate;
	}
	/**
	 * @param effectiveDate the effectiveDate to set
	 */
	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}
	public boolean isIncludeInactive() {
		return includeInactive;
	}
	public void setIncludeInactive(boolean includeInactive) {
		this.includeInactive = includeInactive;
	}
	public boolean isExcludeActivate() {
		return excludeActivate;
	}
	public void setExcludeActivate(boolean excludeActivate) {
		this.excludeActivate = excludeActivate;
	}
	public String getEmpPictureBase64() {
		return empPictureBase64;
	}
	public void setEmpPictureBase64(String empPictureBase64) {
		this.empPictureBase64 = empPictureBase64;
	}
	
}
