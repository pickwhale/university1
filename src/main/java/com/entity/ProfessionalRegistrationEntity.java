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
 * 专业报名
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
@TableName("professionalRegistration")
public class ProfessionalRegistrationEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ProfessionalRegistrationEntity() {
		
	}
	
	public ProfessionalRegistrationEntity(T t) {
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
	 * 专业代码
	 */
					
	private String majorCode;
	
	/**
	 * 专业名称
	 */
					
	private String majorName;
	
	/**
	 * 修业年限
	 */
					
	private String durationOfStudy;
	
	/**
	 * 封面
	 */
					
	private String cover;
	
	/**
	 * 招生人数
	 */
					
	private String enrollmentQuota;
	
	/**
	 * 分数线
	 */
					
	private String cutOffScore;
	
	/**
	 * 培养方案
	 */
					
	private String curriculum;
	
	/**
	 * 报名时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date applicationTime;
	
	/**
	 * 学校名称
	 */
					
	private String universityName;
	
	/**
	 * 所在省份
	 */
					
	private String province;
	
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
	 * 设置：专业代码
	 */
	public void setMajorCode(String majorCode) {
		this.majorCode = majorCode;
	}
	/**
	 * 获取：专业代码
	 */
	public String getMajorCode() {
		return majorCode;
	}
	/**
	 * 设置：专业名称
	 */
	public void setMajorName(String majorName) {
		this.majorName = majorName;
	}
	/**
	 * 获取：专业名称
	 */
	public String getMajorName() {
		return majorName;
	}
	/**
	 * 设置：修业年限
	 */
	public void setDurationOfStudy(String durationOfStudy) {
		this.durationOfStudy = durationOfStudy;
	}
	/**
	 * 获取：修业年限
	 */
	public String getDurationOfStudy() {
		return durationOfStudy;
	}
	/**
	 * 设置：封面
	 */
	public void setCover(String cover) {
		this.cover = cover;
	}
	/**
	 * 获取：封面
	 */
	public String getCover() {
		return cover;
	}
	/**
	 * 设置：招生人数
	 */
	public void setEnrollmentQuota(String enrollmentQuota) {
		this.enrollmentQuota = enrollmentQuota;
	}
	/**
	 * 获取：招生人数
	 */
	public String getEnrollmentQuota() {
		return enrollmentQuota;
	}
	/**
	 * 设置：分数线
	 */
	public void setCutOffScore(String cutOffScore) {
		this.cutOffScore = cutOffScore;
	}
	/**
	 * 获取：分数线
	 */
	public String getCutOffScore() {
		return cutOffScore;
	}
	/**
	 * 设置：培养方案
	 */
	public void setCurriculum(String curriculum) {
		this.curriculum = curriculum;
	}
	/**
	 * 获取：培养方案
	 */
	public String getCurriculum() {
		return curriculum;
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
