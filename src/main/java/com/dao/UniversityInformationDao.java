package com.dao;

import com.entity.UniversityInformationEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import com.entity.view.UniversityInformationView;
import com.entity.vo.UniversityInformationVO;
import org.apache.ibatis.annotations.Param;


/**
 * 院校信息
 * 
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public interface UniversityInformationDao extends BaseMapper<UniversityInformationEntity> {
	
	List<UniversityInformationVO> selectListVO(@Param("ew") Wrapper<UniversityInformationEntity> wrapper);
	
	UniversityInformationVO selectVO(@Param("ew") Wrapper<UniversityInformationEntity> wrapper);
	
	List<UniversityInformationView> selectListView(@Param("ew") Wrapper<UniversityInformationEntity> wrapper);

	List<UniversityInformationView> selectListView(Pagination page, @Param("ew") Wrapper<UniversityInformationEntity> wrapper);
	
	UniversityInformationView selectView(@Param("ew") Wrapper<UniversityInformationEntity> wrapper);
	

}
