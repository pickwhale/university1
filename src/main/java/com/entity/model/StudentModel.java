package com.entity.model;

import java.io.Serializable;
 

/**
 * 学生
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public class StudentModel implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 密码
	 */
	
	private String studentPassword;
		
	/**
	 * 学生姓名
	 */
	
	private String studentName;
		
	/**
	 * 头像
	 */
	
	private String avatar;
		
	/**
	 * 性别
	 */
	
	private String gender;
		
	/**
	 * 学院
	 */
	
	private String college;
		
	/**
	 * 联系电话
	 */
	
	private String contactNumber;
				
	
	/**
	 * 设置：密码
	 */
	 
	public void setStudentPassword(String studentPassword) {
		this.studentPassword = studentPassword;
	}
	
	/**
	 * 获取：密码
	 */
	public String getStudentPassword() {
		return studentPassword;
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
	 * 设置：头像
	 */
	 
	public void setAvatar(String avatar) {
		this.avatar = avatar;
	}
	
	/**
	 * 获取：头像
	 */
	public String getAvatar() {
		return avatar;
	}
				
	
	/**
	 * 设置：性别
	 */
	 
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	/**
	 * 获取：性别
	 */
	public String getGender() {
		return gender;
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
