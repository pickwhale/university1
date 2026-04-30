package com.entity.model;

import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 录取结果
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public class AdmissionResultsModel implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 学校名称
	 */
	
	private String universityName;
		
	/**
	 * 录取结果
	 */
	
	private String admissionResults;
		
	/**
	 * 反馈意见
	 */
	
	private String feedback;
		
	/**
	 * 反馈时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date feedbackTime;
		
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
	 * 设置：学校名称
	 */
	 
	public void setUniversityName(String universityName) {
		this.universityName = universityName;
	}
	
	/**
	 * 获取：学校名称
	 */
	public String getUniversityName() {
		return universityName;
	}
				
	
	/**
	 * 设置：录取结果
	 */
	 
	public void setAdmissionResults(String admissionResults) {
		this.admissionResults = admissionResults;
	}
	
	/**
	 * 获取：录取结果
	 */
	public String getAdmissionResults() {
		return admissionResults;
	}
				
	
	/**
	 * 设置：反馈意见
	 */
	 
	public void setFeedback(String feedback) {
		this.feedback = feedback;
	}
	
	/**
	 * 获取：反馈意见
	 */
	public String getFeedback() {
		return feedback;
	}
				
	
	/**
	 * 设置：反馈时间
	 */
	 
	public void setFeedbackTime(Date feedbackTime) {
		this.feedbackTime = feedbackTime;
	}
	
	/**
	 * 获取：反馈时间
	 */
	public Date getFeedbackTime() {
		return feedbackTime;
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
