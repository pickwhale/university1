package com.service.impl;

import com.dao.CollegeApplicationDao;
import com.entity.CollegeApplicationEntity;
import com.entity.view.CollegeApplicationView;
import com.service.CollegeApplicationService;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.entity.vo.CollegeApplicationVO;

@Service("collegeApplicationService")
public class CollegeApplicationServiceImpl extends ServiceImpl<CollegeApplicationDao, CollegeApplicationEntity> implements CollegeApplicationService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CollegeApplicationEntity> page = this.selectPage(
                new Query<CollegeApplicationEntity>(params).getPage(),
                new EntityWrapper<CollegeApplicationEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<CollegeApplicationEntity> wrapper) {
		  Page<CollegeApplicationView> page =new Query<CollegeApplicationView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<CollegeApplicationVO> selectListVO(Wrapper<CollegeApplicationEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public CollegeApplicationVO selectVO(Wrapper<CollegeApplicationEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<CollegeApplicationView> selectListView(Wrapper<CollegeApplicationEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CollegeApplicationView selectView(Wrapper<CollegeApplicationEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
