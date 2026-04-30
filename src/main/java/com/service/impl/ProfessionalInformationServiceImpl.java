package com.service.impl;

import com.dao.ProfessionalInformationDao;
import com.entity.ProfessionalInformationEntity;
import com.entity.view.ProfessionalInformationView;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.service.ProfessionalInformationService;
import com.entity.vo.ProfessionalInformationVO;

@Service("professionalInformationService")
public class ProfessionalInformationServiceImpl extends ServiceImpl<ProfessionalInformationDao, ProfessionalInformationEntity> implements ProfessionalInformationService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ProfessionalInformationEntity> page = this.selectPage(
                new Query<ProfessionalInformationEntity>(params).getPage(),
                new EntityWrapper<ProfessionalInformationEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ProfessionalInformationEntity> wrapper) {
		  Page<ProfessionalInformationView> page =new Query<ProfessionalInformationView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<ProfessionalInformationVO> selectListVO(Wrapper<ProfessionalInformationEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ProfessionalInformationVO selectVO(Wrapper<ProfessionalInformationEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ProfessionalInformationView> selectListView(Wrapper<ProfessionalInformationEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ProfessionalInformationView selectView(Wrapper<ProfessionalInformationEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
