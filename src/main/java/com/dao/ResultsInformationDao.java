package com.dao;

import com.entity.ResultsInformationEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import com.entity.view.ResultsInformationView;
import org.apache.ibatis.annotations.Param;
import com.entity.vo.ResultsInformationVO;


/**
 * 成绩信息
 * 
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public interface ResultsInformationDao extends BaseMapper<ResultsInformationEntity> {
	
	List<ResultsInformationVO> selectListVO(@Param("ew") Wrapper<ResultsInformationEntity> wrapper);
	
	ResultsInformationVO selectVO(@Param("ew") Wrapper<ResultsInformationEntity> wrapper);
	
	List<ResultsInformationView> selectListView(@Param("ew") Wrapper<ResultsInformationEntity> wrapper);

	List<ResultsInformationView> selectListView(Pagination page, @Param("ew") Wrapper<ResultsInformationEntity> wrapper);
	
	ResultsInformationView selectView(@Param("ew") Wrapper<ResultsInformationEntity> wrapper);
	

}
