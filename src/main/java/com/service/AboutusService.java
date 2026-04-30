package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.AboutusEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.AboutusVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.AboutusView;


/**
 * 关于我们
 *
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
public interface AboutusService extends IService<AboutusEntity> {
/*	方法的参数是一个名为"wrapper"、类型为Wrapper<AboutusEntity>的查询条件对象。*/
    PageUtils queryPage(Map<String, Object> params);
    
   	List<AboutusVO> selectListVO(Wrapper<AboutusEntity> wrapper);
   	
   	AboutusVO selectVO(@Param("ew") Wrapper<AboutusEntity> wrapper);
   	
   	List<AboutusView> selectListView(Wrapper<AboutusEntity> wrapper);

/*	selectView()是AboutusService类中的一个查询方法，该方法用于查询符合条件的关于我们页面的详细信息，
	并将查询结果封装成AboutusView类型的对象进行返回。*/
   	AboutusView selectView(@Param("ew") Wrapper<AboutusEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<AboutusEntity> wrapper);
   	

}

