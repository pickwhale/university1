package com.service.impl;

import com.entity.AdmissionResultsEntity;
import com.entity.view.AdmissionResultsView;
import com.entity.vo.AdmissionResultsVO;
import com.service.AdmissionResultsService;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.AdmissionResultsDao;

@Service("admissionResultsService")
public class AdmissionResultsServiceImpl extends ServiceImpl<AdmissionResultsDao, AdmissionResultsEntity> implements AdmissionResultsService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<AdmissionResultsEntity> page = this.selectPage(
                new Query<AdmissionResultsEntity>(params).getPage(),
                new EntityWrapper<AdmissionResultsEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<AdmissionResultsEntity> wrapper) {
		  Page<AdmissionResultsView> page =new Query<AdmissionResultsView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<AdmissionResultsVO> selectListVO(Wrapper<AdmissionResultsEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public AdmissionResultsVO selectVO(Wrapper<AdmissionResultsEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<AdmissionResultsView> selectListView(Wrapper<AdmissionResultsEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public AdmissionResultsView selectView(Wrapper<AdmissionResultsEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
