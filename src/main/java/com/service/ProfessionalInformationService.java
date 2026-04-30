package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.ProfessionalInformationEntity;
import com.utils.PageUtils;

import java.util.List;
import java.util.Map;
import com.entity.vo.ProfessionalInformationVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ProfessionalInformationView;


/**
 * 专业信息
 *
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public interface ProfessionalInformationService extends IService<ProfessionalInformationEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ProfessionalInformationVO> selectListVO(Wrapper<ProfessionalInformationEntity> wrapper);
   	
   	ProfessionalInformationVO selectVO(@Param("ew") Wrapper<ProfessionalInformationEntity> wrapper);
   	
   	List<ProfessionalInformationView> selectListView(Wrapper<ProfessionalInformationEntity> wrapper);
   	
   	ProfessionalInformationView selectView(@Param("ew") Wrapper<ProfessionalInformationEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ProfessionalInformationEntity> wrapper);
   	

}

