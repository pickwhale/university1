package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.view.AdmissionResultsView;
import com.entity.vo.AdmissionResultsVO;
import com.utils.PageUtils;
import com.entity.AdmissionResultsEntity;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;


/**
 * 录取结果
 *
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public interface AdmissionResultsService extends IService<AdmissionResultsEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<AdmissionResultsVO> selectListVO(Wrapper<AdmissionResultsEntity> wrapper);
   	
   	AdmissionResultsVO selectVO(@Param("ew") Wrapper<AdmissionResultsEntity> wrapper);
   	
   	List<AdmissionResultsView> selectListView(Wrapper<AdmissionResultsEntity> wrapper);
   	
   	AdmissionResultsView selectView(@Param("ew") Wrapper<AdmissionResultsEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<AdmissionResultsEntity> wrapper);
   	

}

