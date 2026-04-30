package com.service.impl;

import com.entity.ResultsInformationEntity;
import com.entity.vo.ResultsInformationVO;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.ResultsInformationDao;
import com.service.ResultsInformationService;
import com.entity.view.ResultsInformationView;

@Service("resultsInformationService")
public class ResultsInformationServiceImpl extends ServiceImpl<ResultsInformationDao, ResultsInformationEntity> implements ResultsInformationService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ResultsInformationEntity> page = this.selectPage(
                new Query<ResultsInformationEntity>(params).getPage(),
                new EntityWrapper<ResultsInformationEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ResultsInformationEntity> wrapper) {
		  Page<ResultsInformationView> page =new Query<ResultsInformationView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<ResultsInformationVO> selectListVO(Wrapper<ResultsInformationEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ResultsInformationVO selectVO(Wrapper<ResultsInformationEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ResultsInformationView> selectListView(Wrapper<ResultsInformationEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ResultsInformationView selectView(Wrapper<ResultsInformationEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
