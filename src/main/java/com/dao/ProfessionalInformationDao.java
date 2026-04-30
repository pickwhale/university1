package com.dao;

import com.entity.ProfessionalInformationEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import com.entity.view.ProfessionalInformationView;
import org.apache.ibatis.annotations.Param;
import com.entity.vo.ProfessionalInformationVO;


/**
 * 专业信息
 * 
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public interface ProfessionalInformationDao extends BaseMapper<ProfessionalInformationEntity> {
	
	List<ProfessionalInformationVO> selectListVO(@Param("ew") Wrapper<ProfessionalInformationEntity> wrapper);
	
	ProfessionalInformationVO selectVO(@Param("ew") Wrapper<ProfessionalInformationEntity> wrapper);
	
	List<ProfessionalInformationView> selectListView(@Param("ew") Wrapper<ProfessionalInformationEntity> wrapper);

	List<ProfessionalInformationView> selectListView(Pagination page, @Param("ew") Wrapper<ProfessionalInformationEntity> wrapper);
	
	ProfessionalInformationView selectView(@Param("ew") Wrapper<ProfessionalInformationEntity> wrapper);
	

}
