package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.vo.ProfessionalRegistrationVO;
import com.utils.PageUtils;
import com.entity.ProfessionalRegistrationEntity;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import com.entity.view.ProfessionalRegistrationView;


/**
 * 专业报名
 *
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public interface ProfessionalRegistrationService extends IService<ProfessionalRegistrationEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ProfessionalRegistrationVO> selectListVO(Wrapper<ProfessionalRegistrationEntity> wrapper);
   	
   	ProfessionalRegistrationVO selectVO(@Param("ew") Wrapper<ProfessionalRegistrationEntity> wrapper);
   	
   	List<ProfessionalRegistrationView> selectListView(Wrapper<ProfessionalRegistrationEntity> wrapper);
   	
   	ProfessionalRegistrationView selectView(@Param("ew") Wrapper<ProfessionalRegistrationEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ProfessionalRegistrationEntity> wrapper);
   	

}

