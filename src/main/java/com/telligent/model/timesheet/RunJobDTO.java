package com.telligent.model.timesheet;

public class RunJobDTO extends CommonDTO{
	private String run_job_id;
	private String jobName;
	private String type;
	private String inputParameter;
	private String punchDateFrom;
	private String punchDateTo;
	private String runDate;
	private String runBy;
	
	private String field1;
	private String field2;
	private String field3;
	private String field4;
	private String field5;
	
	private String operator1;
	private String operator2;
	private String operator3;
	private String operator4;
	private String operator5;
	
	private String value1;
	private String value2;
	private String value3;
	private String value4;
	private String value5;
	
	private String conjuction1;
	private String conjuction2;
	private String conjuction3;
	private String conjuction4;
	private String conjuction5;
	
	private boolean active;
	
	private String status;
	
	
	
	/**
	 * @return the status
	 */
	public String getStatus() {
		return status;
	}
	/**
	 * @param status the status to set
	 */
	public void setStatus(String status) {
		this.status = status;
	}
	/**
	 * @return the run_job_id
	 */
	public String getRun_job_id() {
		return run_job_id;
	}
	/**
	 * @param run_job_id the run_job_id to set
	 */
	public void setRun_job_id(String run_job_id) {
		this.run_job_id = run_job_id;
	}
	/**
	 * @return the punchDateFrom
	 */
	public String getPunchDateFrom() {
		return punchDateFrom;
	}
	/**
	 * @param punchDateFrom the punchDateFrom to set
	 */
	public void setPunchDateFrom(String punchDateFrom) {
		this.punchDateFrom = punchDateFrom;
	}
	
	
	/**
	 * @return the punchDateTo
	 */
	public String getPunchDateTo() {
		return punchDateTo;
	}
	/**
	 * @param punchDateTo the punchDateTo to set
	 */
	public void setPunchDateTo(String punchDateTo) {
		this.punchDateTo = punchDateTo;
	}
	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}
	/**
	 * @param active the active to set
	 */
	public void setActive(boolean active) {
		this.active = active;
	}
	/**
	 * @return the runDate
	 */
	public String getRunDate() {
		return runDate;
	}
	/**
	 * @param runDate the runDate to set
	 */
	public void setRunDate(String runDate) {
		this.runDate = runDate;
	}
	
	
	
	
	/**
	 * @return the runBy
	 */
	public String getRunBy() {
		return runBy;
	}
	/**
	 * @param runBy the runBy to set
	 */
	public void setRunBy(String runBy) {
		this.runBy = runBy;
	}
	/**
	 * @return the jobName
	 */
	public String getJobName() {
		return jobName;
	}
	/**
	 * @param jobName the jobName to set
	 */
	public void setJobName(String jobName) {
		this.jobName = jobName;
	}
	/**
	 * @return the inputParameter
	 */
	public String getInputParameter() {
		return inputParameter;
	}
	/**
	 * @param inputParameter the inputParameter to set
	 */
	public void setInputParameter(String inputParameter) {
		this.inputParameter = inputParameter;
	}
	
	/**
	 * @return the field1
	 */
	public String getField1() {
		return field1;
	}
	/**
	 * @param field1 the field1 to set
	 */
	public void setField1(String field1) {
		this.field1 = field1;
	}
	/**
	 * @return the field2
	 */
	public String getField2() {
		return field2;
	}
	/**
	 * @param field2 the field2 to set
	 */
	public void setField2(String field2) {
		this.field2 = field2;
	}
	/**
	 * @return the field3
	 */
	public String getField3() {
		return field3;
	}
	/**
	 * @param field3 the field3 to set
	 */
	public void setField3(String field3) {
		this.field3 = field3;
	}
	/**
	 * @return the field4
	 */
	public String getField4() {
		return field4;
	}
	/**
	 * @param field4 the field4 to set
	 */
	public void setField4(String field4) {
		this.field4 = field4;
	}
	/**
	 * @return the field5
	 */
	public String getField5() {
		return field5;
	}
	/**
	 * @param field5 the field5 to set
	 */
	public void setField5(String field5) {
		this.field5 = field5;
	}
	/**
	 * @return the operator1
	 */
	public String getOperator1() {
		return operator1;
	}
	/**
	 * @param operator1 the operator1 to set
	 */
	public void setOperator1(String operator1) {
		this.operator1 = operator1;
	}
	/**
	 * @return the operator2
	 */
	public String getOperator2() {
		return operator2;
	}
	/**
	 * @param operator2 the operator2 to set
	 */
	public void setOperator2(String operator2) {
		this.operator2 = operator2;
	}
	/**
	 * @return the operator3
	 */
	public String getOperator3() {
		return operator3;
	}
	/**
	 * @param operator3 the operator3 to set
	 */
	public void setOperator3(String operator3) {
		this.operator3 = operator3;
	}
	/**
	 * @return the operator4
	 */
	public String getOperator4() {
		return operator4;
	}
	/**
	 * @param operator4 the operator4 to set
	 */
	public void setOperator4(String operator4) {
		this.operator4 = operator4;
	}
	/**
	 * @return the operator5
	 */
	public String getOperator5() {
		return operator5;
	}
	/**
	 * @param operator5 the operator5 to set
	 */
	public void setOperator5(String operator5) {
		this.operator5 = operator5;
	}
	/**
	 * @return the value1
	 */
	public String getValue1() {
		return value1;
	}
	/**
	 * @param value1 the value1 to set
	 */
	public void setValue1(String value1) {
		this.value1 = value1;
	}
	/**
	 * @return the value2
	 */
	public String getValue2() {
		return value2;
	}
	/**
	 * @param value2 the value2 to set
	 */
	public void setValue2(String value2) {
		this.value2 = value2;
	}
	/**
	 * @return the value3
	 */
	public String getValue3() {
		return value3;
	}
	/**
	 * @param value3 the value3 to set
	 */
	public void setValue3(String value3) {
		this.value3 = value3;
	}
	/**
	 * @return the value4
	 */
	public String getValue4() {
		return value4;
	}
	/**
	 * @param value4 the value4 to set
	 */
	public void setValue4(String value4) {
		this.value4 = value4;
	}
	/**
	 * @return the value5
	 */
	public String getValue5() {
		return value5;
	}
	/**
	 * @param value5 the value5 to set
	 */
	public void setValue5(String value5) {
		this.value5 = value5;
	}
	/**
	 * @return the conjuction1
	 */
	public String getConjuction1() {
		return conjuction1;
	}
	/**
	 * @param conjuction1 the conjuction1 to set
	 */
	public void setConjuction1(String conjuction1) {
		this.conjuction1 = conjuction1;
	}
	/**
	 * @return the conjuction2
	 */
	public String getConjuction2() {
		return conjuction2;
	}
	/**
	 * @param conjuction2 the conjuction2 to set
	 */
	public void setConjuction2(String conjuction2) {
		this.conjuction2 = conjuction2;
	}
	/**
	 * @return the conjuction3
	 */
	public String getConjuction3() {
		return conjuction3;
	}
	/**
	 * @param conjuction3 the conjuction3 to set
	 */
	public void setConjuction3(String conjuction3) {
		this.conjuction3 = conjuction3;
	}
	/**
	 * @return the conjuction4
	 */
	public String getConjuction4() {
		return conjuction4;
	}
	/**
	 * @param conjuction4 the conjuction4 to set
	 */
	public void setConjuction4(String conjuction4) {
		this.conjuction4 = conjuction4;
	}
	/**
	 * @return the conjuction5
	 */
	public String getConjuction5() {
		return conjuction5;
	}
	/**
	 * @param conjuction5 the conjuction5 to set
	 */
	public void setConjuction5(String conjuction5) {
		this.conjuction5 = conjuction5;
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

	
	
	
}
