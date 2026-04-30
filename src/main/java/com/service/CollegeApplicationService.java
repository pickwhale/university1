package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.CollegeApplicationEntity;
import com.entity.view.CollegeApplicationView;
import com.utils.PageUtils;

import java.util.List;
import java.util.Map;
import com.entity.vo.CollegeApplicationVO;
import org.apache.ibatis.annotations.Param;


/**
 * 院校报名
 *
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public interface CollegeApplicationService extends IService<CollegeApplicationEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CollegeApplicationVO> selectListVO(Wrapper<CollegeApplicationEntity> wrapper);
   	
   	CollegeApplicationVO selectVO(@Param("ew") Wrapper<CollegeApplicationEntity> wrapper);
   	
   	List<CollegeApplicationView> selectListView(Wrapper<CollegeApplicationEntity> wrapper);
   	
   	CollegeApplicationView selectView(@Param("ew") Wrapper<CollegeApplicationEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<CollegeApplicationEntity> wrapper);
   	

}

