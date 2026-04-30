package com.entity.model;

import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 成绩信息
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public class ResultsInformationModel implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 报告内容
	 */
	
	private String reportContent;
		
	/**
	 * 成绩
	 */
	
	private Integer grade;
		
	/**
	 * 成绩评定
	 */
	
	private String gradepingding;
		
	/**
	 * 录入时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date entryTime;
		
	/**
	 * 学号
	 */
	
	private String studentID;
		
	/**
	 * 学生姓名
	 */
	
	private String studentName;
		
	/**
	 * 联系电话
	 */
	
	private String contactNumber;
				
	
	/**
	 * 设置：报告内容
	 */
	 
	public void setReportContent(String reportContent) {
		this.reportContent = reportContent;
	}
	
	/**
	 * 获取：报告内容
	 */
	public String getReportContent() {
		return reportContent;
	}
				
	
	/**
	 * 设置：成绩
	 */
	 
	public void setGrade(Integer grade) {
		this.grade = grade;
	}
	
	/**
	 * 获取：成绩
	 */
	public Integer getGrade() {
		return grade;
	}
				
	
	/**
	 * 设置：成绩评定
	 */
	 
	public void setGradepingding(String gradepingding) {
		this.gradepingding = gradepingding;
	}
	
	/**
	 * 获取：成绩评定
	 */
	public String getGradepingding() {
		return gradepingding;
	}
				
	
	/**
	 * 设置：录入时间
	 */
	 
	public void setEntryTime(Date entryTime) {
		this.entryTime = entryTime;
	}
	
	/**
	 * 获取：录入时间
	 */
	public Date getEntryTime() {
		return entryTime;
	}
				
	
	/**
	 * 设置：学号
	 */
	 
	public void setStudentID(String studentID) {
		this.studentID = studentID;
	}
	
	/**
	 * 获取：学号
	 */
	public String getStudentID() {
		return studentID;
	}
				
	
	/**
	 * 设置：学生姓名
	 */
	 
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	
	/**
	 * 获取：学生姓名
	 */
	public String getStudentName() {
		return studentName;
	}
				
	
	/**
	 * 设置：联系电话
	 */
	 
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
	
	/**
	 * 获取：联系电话
	 */
	public String getContactNumber() {
		return contactNumber;
	}
			
}
