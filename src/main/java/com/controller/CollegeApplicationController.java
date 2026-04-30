package com.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.entity.CollegeApplicationEntity;
import com.entity.view.CollegeApplicationView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.annotation.IgnoreAuth;

import com.service.CollegeApplicationService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;

/**
 * 院校报名
 * 后端接口
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
@RestController
@RequestMapping("/collegeApplication")
public class CollegeApplicationController {
    @Autowired
    private CollegeApplicationService collegeApplicationService;


    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, CollegeApplicationEntity collegeApplication,
                  HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("student")) {
			collegeApplication.setStudentID((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<CollegeApplicationEntity> ew = new EntityWrapper<CollegeApplicationEntity>();

		PageUtils page = collegeApplicationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, collegeApplication), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, CollegeApplicationEntity collegeApplication,
                  HttpServletRequest request){
        EntityWrapper<CollegeApplicationEntity> ew = new EntityWrapper<CollegeApplicationEntity>();

		PageUtils page = collegeApplicationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, collegeApplication), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CollegeApplicationEntity collegeApplication){
       	EntityWrapper<CollegeApplicationEntity> ew = new EntityWrapper<CollegeApplicationEntity>();
      	ew.allEq(MPUtil.allEQMapPre( collegeApplication, "collegeApplication")); 
        return R.ok().put("data", collegeApplicationService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CollegeApplicationEntity collegeApplication){
        EntityWrapper<CollegeApplicationEntity> ew = new EntityWrapper<CollegeApplicationEntity>();
 		ew.allEq(MPUtil.allEQMapPre( collegeApplication, "collegeApplication")); 
		CollegeApplicationView collegeApplicationView =  collegeApplicationService.selectView(ew);
		return R.ok("查询院校报名成功").put("data", collegeApplicationView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CollegeApplicationEntity collegeApplication = collegeApplicationService.selectById(id);
        return R.ok().put("data", collegeApplication);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CollegeApplicationEntity collegeApplication = collegeApplicationService.selectById(id);
        return R.ok().put("data", collegeApplication);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CollegeApplicationEntity collegeApplication, HttpServletRequest request){
    	collegeApplication.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(collegeApplication);
        collegeApplicationService.insert(collegeApplication);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody CollegeApplicationEntity collegeApplication, HttpServletRequest request){
    	collegeApplication.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(collegeApplication);
        collegeApplicationService.insert(collegeApplication);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody CollegeApplicationEntity collegeApplication, HttpServletRequest request){
        //ValidatorUtils.validateEntity(collegeApplication);
        collegeApplicationService.updateById(collegeApplication);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<CollegeApplicationEntity> list = new ArrayList<CollegeApplicationEntity>();
        for(Long id : ids) {
            CollegeApplicationEntity collegeApplication = collegeApplicationService.selectById(id);
            collegeApplication.setSfsh(sfsh);
            collegeApplication.setShhf(shhf);
            list.add(collegeApplication);
        }
        collegeApplicationService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        collegeApplicationService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
