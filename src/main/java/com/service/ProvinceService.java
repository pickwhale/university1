package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.ProvinceEntity;
import com.entity.view.ProvinceView;
import com.utils.PageUtils;

import java.util.List;
import java.util.Map;
import com.entity.vo.ProvinceVO;
import org.apache.ibatis.annotations.Param;


/**
 * 所在省份
 *
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public interface ProvinceService extends IService<ProvinceEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ProvinceVO> selectListVO(Wrapper<ProvinceEntity> wrapper);
   	
   	ProvinceVO selectVO(@Param("ew") Wrapper<ProvinceEntity> wrapper);
   	
   	List<ProvinceView> selectListView(Wrapper<ProvinceEntity> wrapper);
   	
   	ProvinceView selectView(@Param("ew") Wrapper<ProvinceEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ProvinceEntity> wrapper);
   	

}

