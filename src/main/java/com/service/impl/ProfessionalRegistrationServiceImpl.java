package com.service.impl;

import com.entity.ProfessionalRegistrationEntity;
import com.entity.view.ProfessionalRegistrationView;
import com.entity.vo.ProfessionalRegistrationVO;
import com.service.ProfessionalRegistrationService;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.ProfessionalRegistrationDao;

@Service("professionalRegistrationService")
public class ProfessionalRegistrationServiceImpl extends ServiceImpl<ProfessionalRegistrationDao, ProfessionalRegistrationEntity> implements ProfessionalRegistrationService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ProfessionalRegistrationEntity> page = this.selectPage(
                new Query<ProfessionalRegistrationEntity>(params).getPage(),
                new EntityWrapper<ProfessionalRegistrationEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ProfessionalRegistrationEntity> wrapper) {
		  Page<ProfessionalRegistrationView> page =new Query<ProfessionalRegistrationView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<ProfessionalRegistrationVO> selectListVO(Wrapper<ProfessionalRegistrationEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ProfessionalRegistrationVO selectVO(Wrapper<ProfessionalRegistrationEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ProfessionalRegistrationView> selectListView(Wrapper<ProfessionalRegistrationEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ProfessionalRegistrationView selectView(Wrapper<ProfessionalRegistrationEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
