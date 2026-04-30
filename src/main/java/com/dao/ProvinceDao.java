package com.dao;

import com.entity.ProvinceEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import com.entity.vo.ProvinceVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ProvinceView;


/**
 * 所在省份
 * 
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public interface ProvinceDao extends BaseMapper<ProvinceEntity> {
	
	List<ProvinceVO> selectListVO(@Param("ew") Wrapper<ProvinceEntity> wrapper);
	
	ProvinceVO selectVO(@Param("ew") Wrapper<ProvinceEntity> wrapper);
	
	List<ProvinceView> selectListView(@Param("ew") Wrapper<ProvinceEntity> wrapper);

	List<ProvinceView> selectListView(Pagination page, @Param("ew") Wrapper<ProvinceEntity> wrapper);
	
	ProvinceView selectView(@Param("ew") Wrapper<ProvinceEntity> wrapper);
	

}
