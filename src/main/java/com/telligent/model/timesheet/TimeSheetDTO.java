package com.telligent.model.timesheet;

public class TimeSheetDTO extends EmployeeCommonDTO{

	private String date;
	private String in;
	private String out;

	private String payCode;
	private String punchType;
	private String hours;
	private String workhours;
	private String breakhours;
	private String totalWorkhours;
	private String totalBreakhours;
	private String filter;
	private String dateFrom;
	private String dateTo;
	private String isManual;
	private String error;
	private String checkType;
	private String dateWise;
	private String workingDays;
	private String presentDays;
	private String obsentDays;
	private String presentPercent;
	private String obsentPercent;
	private String yearselect;
	private String attendanceGroup;
	private String empID;
	private String name;
	private String clockGroup;
	
	private String checkin;
	private String checkout;
	
	private String type;
	
	private String breakIn;
	private String breakOut;
	private Float breakHours;
	private Integer validPunches;
	private Integer rejectedPunches;
	private Integer shiftNo;
	private String comments;
	private String timeType;
	
	
	
	
	/**
	 * @return the timeType
	 */
	public String getTimeType() {
		return timeType;
	}
	/**
	 * @param timeType the timeType to set
	 */
	public void setTimeType(String timeType) {
		this.timeType = timeType;
	}
	/**
	 * @return the breakIn
	 */
	public String getBreakIn() {
		return breakIn;
	}
	/**
	 * @param breakIn the breakIn to set
	 */
	public void setBreakIn(String breakIn) {
		this.breakIn = breakIn;
	}
	/**
	 * @return the breakOut
	 */
	public String getBreakOut() {
		return breakOut;
	}
	/**
	 * @param breakOut the breakOut to set
	 */
	public void setBreakOut(String breakOut) {
		this.breakOut = breakOut;
	}
	/**
	 * @return the breakHours
	 */
	public Float getBreakHours() {
		return breakHours;
	}
	/**
	 * @param breakHours the breakHours to set
	 */
	public void setBreakHours(Float breakHours) {
		this.breakHours = breakHours;
	}
	/**
	 * @return the validPunches
	 */
	public Integer getValidPunches() {
		return validPunches;
	}
	/**
	 * @param validPunches the validPunches to set
	 */
	public void setValidPunches(Integer validPunches) {
		this.validPunches = validPunches;
	}
	/**
	 * @return the rejectedPunches
	 */
	public Integer getRejectedPunches() {
		return rejectedPunches;
	}
	/**
	 * @param rejectedPunches the rejectedPunches to set
	 */
	public void setRejectedPunches(Integer rejectedPunches) {
		this.rejectedPunches = rejectedPunches;
	}
	/**
	 * @return the shiftNo
	 */
	public Integer getShiftNo() {
		return shiftNo;
	}
	/**
	 * @param shiftNo the shiftNo to set
	 */
	public void setShiftNo(Integer shiftNo) {
		this.shiftNo = shiftNo;
	}
	/**
	 * @return the comments
	 */
	public String getComments() {
		return comments;
	}
	/**
	 * @param comments the comments to set
	 */
	public void setComments(String comments) {
		this.comments = comments;
	}
	/**
	 * @return the type
	 */
	public String getType() {
		return type;
	}
	/**
	 * @param type the type to set
	 */
	public void setType(String type) {
		this.type = type;
	}
	public String getClockGroup() {
		return clockGroup;
	}
	public void setClockGroup(String clockGroup) {
		this.clockGroup = clockGroup;
	}
	public String getAttendanceGroup() {
		return attendanceGroup;
	}
	public void setAttendanceGroup(String attendanceGroup) {
		this.attendanceGroup = attendanceGroup;
	}
	public String getEmpID() {
		return empID;
	}
	public void setEmpID(String empID) {
		this.empID = empID;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getYearselect() {
		return yearselect;
	}
	public void setYearselect(String yearselect) {
		this.yearselect = yearselect;
	}
	public String getWorkingDays() {
		return workingDays;
	}
	public void setWorkingDays(String workingDays) {
		this.workingDays = workingDays;
	}
	public String getPresentDays() {
		return presentDays;
	}
	public void setPresentDays(String presentDays) {
		this.presentDays = presentDays;
	}
	public String getObsentDays() {
		return obsentDays;
	}
	public void setObsentDays(String obsentDays) {
		this.obsentDays = obsentDays;
	}
	public String getPresentPercent() {
		return presentPercent;
	}
	public void setPresentPercent(String presentPercent) {
		this.presentPercent = presentPercent;
	}
	public String getObsentPercent() {
		return obsentPercent;
	}
	public void setObsentPercent(String obsentPercent) {
		this.obsentPercent = obsentPercent;
	}
	public String getPunchType() {
		return punchType;
	}
	public void setPunchType(String punchType) {
		this.punchType = punchType;
	}
	public String getHours() {
		return hours;
	}
	public void setHours(String hours) {
		this.hours = hours;
	}
	/**
	 * @return the dateWise
	 */
	public String getDateWise() {
		return dateWise;
	}
	/**
	 * @param dateWise the dateWise to set
	 */
	public void setDateWise(String dateWise) {
		this.dateWise = dateWise;
	}
	/**
	 * @return the checkType
	 */
	public String getCheckType() {
		return checkType;
	}
	/**
	 * @param checkType the checkType to set
	 */
	public void setCheckType(String checkType) {
		this.checkType = checkType;
	}
	/**
	 * @return the error
	 */
	public String getError() {
		return error;
	}
	/**
	 * @param error the error to set
	 */
	public void setError(String error) {
		this.error = error;
	}
	/**
	 * @return the date
	 */
	public String getDate() {
		return date;
	}
	/**
	 * @param date the date to set
	 */
	public void setDate(String date) {
		this.date = date;
	}
	public String getIn() {
		return in;
	}
	public void setIn(String in) {
		this.in = in;
	}
	public String getOut() {
		return out;
	}
	public void setOut(String out) {
		this.out = out;
	}
	/**
	 * @return the payCode
	 */
	public String getPayCode() {
		return payCode;
	}
	/**
	 * @param payCode the payCode to set
	 */
	public void setPayCode(String payCode) {
		this.payCode = payCode;
	}
	
	/**
	 * @return the workhours
	 */
	public String getWorkhours() {
		return workhours;
	}
	/**
	 * @param workhours the workhours to set
	 */
	public void setWorkhours(String workhours) {
		this.workhours = workhours;
	}
	/**
	 * @return the breakhours
	 */
	public String getBreakhours() {
		return breakhours;
	}
	/**
	 * @param breakhours the breakhours to set
	 */
	public void setBreakhours(String breakhours) {
		this.breakhours = breakhours;
	}
	
	
	
	public String getTotalWorkhours() {
		return totalWorkhours;
	}
	public void setTotalWorkhours(String totalWorkhours) {
		this.totalWorkhours = totalWorkhours;
	}
	public String getTotalBreakhours() {
		return totalBreakhours;
	}
	public void setTotalBreakhours(String totalBreakhours) {
		this.totalBreakhours = totalBreakhours;
	}
	/**
	 * @return the filter
	 */
	public String getFilter() {
		return filter;
	}
	/**
	 * @param filter the filter to set
	 */
	public void setFilter(String filter) {
		this.filter = filter;
	}
	/**
	 * @return the dateFrom
	 */
	public String getDateFrom() {
		return dateFrom;
	}
	/**
	 * @param dateFrom the dateFrom to set
	 */
	public void setDateFrom(String dateFrom) {
		this.dateFrom = dateFrom;
	}
	/**
	 * @return the dateTo
	 */
	public String getDateTo() {
		return dateTo;
	}
	/**
	 * @param dateTo the dateTo to set
	 */
	public void setDateTo(String dateTo) {
		this.dateTo = dateTo;
	}
	public String getIsManual() {
		if (isManual!=null && isManual.equals("1")){
			this.isManual="Yes";
		}else if (isManual!=null ){
			this.isManual="No";
		}
		return isManual;
	}
	public void setIsManual(String isManual) {
		this.isManual = isManual;
	}
	/**
	 * @return the year
	 *//*
	public String getYear() {
		return year;
	}
	*//**
	 * @param year the year to set
	 *//*
	public void setYear(String year) {
		this.year = year;
	}*/
	/**
	 * @return the checkin
	 */
	public String getCheckin() {
		return checkin;
	}
	/**
	 * @param checkin the checkin to set
	 */
	public void setCheckin(String checkin) {
		this.checkin = checkin;
	}
	/**
	 * @return the checkout
	 */
	public String getCheckout() {
		return checkout;
	}
	/**
	 * @param checkout the checkout to set
	 */
	public void setCheckout(String checkout) {
		this.checkout = checkout;
	}
	
	
	
	
}
