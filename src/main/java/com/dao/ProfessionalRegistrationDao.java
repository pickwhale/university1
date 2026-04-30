package com.dao;

import com.entity.ProfessionalRegistrationEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import com.entity.view.ProfessionalRegistrationView;
import org.apache.ibatis.annotations.Param;
import com.entity.vo.ProfessionalRegistrationVO;


/**
 * 专业报名
 * 
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public interface ProfessionalRegistrationDao extends BaseMapper<ProfessionalRegistrationEntity> {
	
	List<ProfessionalRegistrationVO> selectListVO(@Param("ew") Wrapper<ProfessionalRegistrationEntity> wrapper);
	
	ProfessionalRegistrationVO selectVO(@Param("ew") Wrapper<ProfessionalRegistrationEntity> wrapper);
	
	List<ProfessionalRegistrationView> selectListView(@Param("ew") Wrapper<ProfessionalRegistrationEntity> wrapper);

	List<ProfessionalRegistrationView> selectListView(Pagination page, @Param("ew") Wrapper<ProfessionalRegistrationEntity> wrapper);
	
	ProfessionalRegistrationView selectView(@Param("ew") Wrapper<ProfessionalRegistrationEntity> wrapper);
	

}
