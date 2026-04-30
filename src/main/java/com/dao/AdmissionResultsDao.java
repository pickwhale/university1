package com.dao;

import com.entity.AdmissionResultsEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import com.entity.view.AdmissionResultsView;
import org.apache.ibatis.annotations.Param;
import com.entity.vo.AdmissionResultsVO;


/**
 * 录取结果
 * 
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public interface AdmissionResultsDao extends BaseMapper<AdmissionResultsEntity> {
	
	List<AdmissionResultsVO> selectListVO(@Param("ew") Wrapper<AdmissionResultsEntity> wrapper);
	
	AdmissionResultsVO selectVO(@Param("ew") Wrapper<AdmissionResultsEntity> wrapper);
	
	List<AdmissionResultsView> selectListView(@Param("ew") Wrapper<AdmissionResultsEntity> wrapper);

	List<AdmissionResultsView> selectListView(Pagination page, @Param("ew") Wrapper<AdmissionResultsEntity> wrapper);
	
	AdmissionResultsView selectView(@Param("ew") Wrapper<AdmissionResultsEntity> wrapper);
	

}
