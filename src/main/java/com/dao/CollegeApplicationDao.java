package com.dao;

import com.entity.CollegeApplicationEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import com.entity.view.CollegeApplicationView;
import org.apache.ibatis.annotations.Param;
import com.entity.vo.CollegeApplicationVO;


/**
 * 院校报名
 * 
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public interface CollegeApplicationDao extends BaseMapper<CollegeApplicationEntity> {
	
	List<CollegeApplicationVO> selectListVO(@Param("ew") Wrapper<CollegeApplicationEntity> wrapper);
	
	CollegeApplicationVO selectVO(@Param("ew") Wrapper<CollegeApplicationEntity> wrapper);
	
	List<CollegeApplicationView> selectListView(@Param("ew") Wrapper<CollegeApplicationEntity> wrapper);

	List<CollegeApplicationView> selectListView(Pagination page, @Param("ew") Wrapper<CollegeApplicationEntity> wrapper);
	
	CollegeApplicationView selectView(@Param("ew") Wrapper<CollegeApplicationEntity> wrapper);
	

}
