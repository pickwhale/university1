package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;

import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;


/**
 * 成绩信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
@TableName("resultsInformation")
public class ResultsInformationEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ResultsInformationEntity() {
		
	}
	
	public ResultsInformationEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId
	private Long id;
	/**
	 * 报告编号
	 */
					
	private String reportNumber;
	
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
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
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
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：报告编号
	 */
	public void setReportNumber(String reportNumber) {
		this.reportNumber = reportNumber;
	}
	/**
	 * 获取：报告编号
	 */
	public String getReportNumber() {
		return reportNumber;
	}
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
