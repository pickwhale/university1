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
 * 院校报名
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
@TableName("collegeApplication")
public class CollegeApplicationEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public CollegeApplicationEntity() {
		
	}
	
	public CollegeApplicationEntity(T t) {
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
	 * 报名编号
	 */
					
	private String registrationNumber;
	
	/**
	 * 学校名称
	 */
					
	private String universityName;
	
	/**
	 * 院校性质
	 */
					
	private String institutionType;
	
	/**
	 * 开设专业
	 */
					
	private String majorOffered;
	
	/**
	 * 所在省份
	 */
					
	private String province;
	
	/**
	 * 报名时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date applicationTime;
	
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
	 * 学院
	 */
					
	private String college;
	
	/**
	 * 跨表用户id
	 */
					
	private Long crossuserid;
	
	/**
	 * 跨表主键id
	 */
					
	private Long crossrefid;
	
	/**
	 * 是否审核
	 */
					
	private String sfsh;
	
	/**
	 * 审核回复
	 */
					
	private String shhf;
	
	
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
	 * 设置：报名编号
	 */
	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}
	/**
	 * 获取：报名编号
	 */
	public String getRegistrationNumber() {
		return registrationNumber;
	}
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
	 * 设置：院校性质
	 */
	public void setInstitutionType(String institutionType) {
		this.institutionType = institutionType;
	}
	/**
	 * 获取：院校性质
	 */
	public String getInstitutionType() {
		return institutionType;
	}
	/**
	 * 设置：开设专业
	 */
	public void setMajorOffered(String majorOffered) {
		this.majorOffered = majorOffered;
	}
	/**
	 * 获取：开设专业
	 */
	public String getMajorOffered() {
		return majorOffered;
	}
	/**
	 * 设置：所在省份
	 */
	public void setProvince(String province) {
		this.province = province;
	}
	/**
	 * 获取：所在省份
	 */
	public String getProvince() {
		return province;
	}
	/**
	 * 设置：报名时间
	 */
	public void setApplicationTime(Date applicationTime) {
		this.applicationTime = applicationTime;
	}
	/**
	 * 获取：报名时间
	 */
	public Date getApplicationTime() {
		return applicationTime;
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
	/**
	 * 设置：学院
	 */
	public void setCollege(String college) {
		this.college = college;
	}
	/**
	 * 获取：学院
	 */
	public String getCollege() {
		return college;
	}
	/**
	 * 设置：跨表用户id
	 */
	public void setCrossuserid(Long crossuserid) {
		this.crossuserid = crossuserid;
	}
	/**
	 * 获取：跨表用户id
	 */
	public Long getCrossuserid() {
		return crossuserid;
	}
	/**
	 * 设置：跨表主键id
	 */
	public void setCrossrefid(Long crossrefid) {
		this.crossrefid = crossrefid;
	}
	/**
	 * 获取：跨表主键id
	 */
	public Long getCrossrefid() {
		return crossrefid;
	}
	/**
	 * 设置：是否审核
	 */
	public void setSfsh(String sfsh) {
		this.sfsh = sfsh;
	}
	/**
	 * 获取：是否审核
	 */
	public String getSfsh() {
		return sfsh;
	}
	/**
	 * 设置：审核回复
	 */
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	/**
	 * 获取：审核回复
	 */
	public String getShhf() {
		return shhf;
	}

}
