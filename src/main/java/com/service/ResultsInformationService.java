package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.ResultsInformationEntity;
import com.entity.vo.ResultsInformationVO;
import com.utils.PageUtils;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import com.entity.view.ResultsInformationView;


/**
 * 成绩信息
 *
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public interface ResultsInformationService extends IService<ResultsInformationEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ResultsInformationVO> selectListVO(Wrapper<ResultsInformationEntity> wrapper);
   	
   	ResultsInformationVO selectVO(@Param("ew") Wrapper<ResultsInformationEntity> wrapper);
   	
   	List<ResultsInformationView> selectListView(Wrapper<ResultsInformationEntity> wrapper);
   	
   	ResultsInformationView selectView(@Param("ew") Wrapper<ResultsInformationEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ResultsInformationEntity> wrapper);
   	

}

