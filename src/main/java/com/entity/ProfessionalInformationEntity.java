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
 * 专业信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
@TableName("professionalInformation")
public class ProfessionalInformationEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ProfessionalInformationEntity() {
		
	}
	
	public ProfessionalInformationEntity(T t) {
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
	 * 封面
	 */
					
	private String cover;
	
	/**
	 * 修业年限
	 */
					
	private String durationOfStudy;
	
	/**
	 * 分数线
	 */
					
	private String cutOffScore;
	
	/**
	 * 招生人数
	 */
					
	private Integer enrollmentQuota;
	
	/**
	 * 培养方案
	 */
					
	private String curriculum;
	
	/**
	 * 学校名称
	 */
					
	private String universityName;
	
	/**
	 * 所在省份
	 */
					
	private String province;
	
	/**
	 * 最近点击时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date clicktime;
	
	/**
	 * 点击次数
	 */
					
	private Integer clicknum;
	
	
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
	 * 设置：招生人数
	 */
	public void setEnrollmentQuota(Integer enrollmentQuota) {
		this.enrollmentQuota = enrollmentQuota;
	}
	/**
	 * 获取：招生人数
	 */
	public Integer getEnrollmentQuota() {
		return enrollmentQuota;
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
	 * 设置：最近点击时间
	 */
	public void setClicktime(Date clicktime) {
		this.clicktime = clicktime;
	}
	/**
	 * 获取：最近点击时间
	 */
	public Date getClicktime() {
		return clicktime;
	}
	/**
	 * 设置：点击次数
	 */
	public void setClicknum(Integer clicknum) {
		this.clicknum = clicknum;
	}
	/**
	 * 获取：点击次数
	 */
	public Integer getClicknum() {
		return clicknum;
	}

}
