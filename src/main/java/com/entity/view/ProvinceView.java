package com.entity.view;

import com.entity.ProvinceEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
 

/**
 * 所在省份
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
@TableName("province")
public class ProvinceView extends ProvinceEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ProvinceView(){
	}
 
 	public ProvinceView(ProvinceEntity provinceEntity){
 	try {
			BeanUtils.copyProperties(this, provinceEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}
}
