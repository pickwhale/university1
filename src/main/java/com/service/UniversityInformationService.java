package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.UniversityInformationEntity;
import com.entity.view.UniversityInformationView;
import com.entity.vo.UniversityInformationVO;
import com.utils.PageUtils;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;


/**
 * 院校信息
 *
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public interface UniversityInformationService extends IService<UniversityInformationEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<UniversityInformationVO> selectListVO(Wrapper<UniversityInformationEntity> wrapper);
   	
   	UniversityInformationVO selectVO(@Param("ew") Wrapper<UniversityInformationEntity> wrapper);
   	
   	List<UniversityInformationView> selectListView(Wrapper<UniversityInformationEntity> wrapper);
   	
   	UniversityInformationView selectView(@Param("ew") Wrapper<UniversityInformationEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<UniversityInformationEntity> wrapper);
   	

}

