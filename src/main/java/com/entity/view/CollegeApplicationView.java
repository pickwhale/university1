package com.entity.view;

import com.entity.CollegeApplicationEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
 

/**
 * 院校报名
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
@TableName("collegeApplication")
public class CollegeApplicationView extends CollegeApplicationEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public CollegeApplicationView(){
	}
 
 	public CollegeApplicationView(CollegeApplicationEntity collegeApplicationEntity){
 	try {
			BeanUtils.copyProperties(this, collegeApplicationEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}
}
