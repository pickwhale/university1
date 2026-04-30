package com.entity.model;

import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 院校信息
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public class UniversityInformationModel implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 学校网址
	 */
	
	private String universityWebsite;
		
	/**
	 * 学校图片
	 */
	
	private String universityImage;
		
	/**
	 * 所在省份
	 */
	
	private String province;
		
	/**
	 * 院校性质
	 */
	
	private String institutionType;
		
	/**
	 * 重点程度
	 */
	
	private String keyness;
		
	/**
	 * 学校简介
	 */
	
	private String universityIntroduction;
		
	/**
	 * 开设专业
	 */
	
	private String majorOffered;
		
	/**
	 * 联系方式
	 */
	
	private String phone;
		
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
				
	
	/**
	 * 设置：学校网址
	 */
	 
	public void setUniversityWebsite(String universityWebsite) {
		this.universityWebsite = universityWebsite;
	}
	
	/**
	 * 获取：学校网址
	 */
	public String getUniversityWebsite() {
		return universityWebsite;
	}
				
	
	/**
	 * 设置：学校图片
	 */
	 
	public void setUniversityImage(String universityImage) {
		this.universityImage = universityImage;
	}
	
	/**
	 * 获取：学校图片
	 */
	public String getUniversityImage() {
		return universityImage;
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
	 * 设置：重点程度
	 */
	 
	public void setKeyness(String keyness) {
		this.keyness = keyness;
	}
	
	/**
	 * 获取：重点程度
	 */
	public String getKeyness() {
		return keyness;
	}
				
	
	/**
	 * 设置：学校简介
	 */
	 
	public void setUniversityIntroduction(String universityIntroduction) {
		this.universityIntroduction = universityIntroduction;
	}
	
	/**
	 * 获取：学校简介
	 */
	public String getUniversityIntroduction() {
		return universityIntroduction;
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
	 * 设置：联系方式
	 */
	 
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	/**
	 * 获取：联系方式
	 */
	public String getPhone() {
		return phone;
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
