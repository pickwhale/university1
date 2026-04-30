package com.service.impl;

import com.entity.UniversityInformationEntity;
import com.entity.view.UniversityInformationView;
import com.service.UniversityInformationService;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.UniversityInformationDao;
import com.entity.vo.UniversityInformationVO;

@Service("universityInformationService")
public class UniversityInformationServiceImpl extends ServiceImpl<UniversityInformationDao, UniversityInformationEntity> implements UniversityInformationService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<UniversityInformationEntity> page = this.selectPage(
                new Query<UniversityInformationEntity>(params).getPage(),
                new EntityWrapper<UniversityInformationEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<UniversityInformationEntity> wrapper) {
		  Page<UniversityInformationView> page =new Query<UniversityInformationView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<UniversityInformationVO> selectListVO(Wrapper<UniversityInformationEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public UniversityInformationVO selectVO(Wrapper<UniversityInformationEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<UniversityInformationView> selectListView(Wrapper<UniversityInformationEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public UniversityInformationView selectView(Wrapper<UniversityInformationEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
