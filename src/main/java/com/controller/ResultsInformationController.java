package com.controller;

import java.util.Arrays;
import java.util.Map;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;

import com.entity.ResultsInformationEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.annotation.IgnoreAuth;

import com.entity.view.ResultsInformationView;

import com.service.ResultsInformationService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;

/**
 * 成绩信息
 * 后端接口
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
@RestController
@RequestMapping("/resultsInformation")
public class ResultsInformationController {
    @Autowired
    private ResultsInformationService resultsInformationService;


    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, ResultsInformationEntity resultsInformation,
                  @RequestParam(required = false) Double gradestart,
                  @RequestParam(required = false) Double gradeend,
                  HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("student")) {
			resultsInformation.setStudentID((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<ResultsInformationEntity> ew = new EntityWrapper<ResultsInformationEntity>();
                if(gradestart!=null) ew.ge("grade", gradestart);
                if(gradeend!=null) ew.le("grade", gradeend);

		PageUtils page = resultsInformationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, resultsInformation), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, ResultsInformationEntity resultsInformation,
                  @RequestParam(required = false) Double gradestart,
                  @RequestParam(required = false) Double gradeend,
                  HttpServletRequest request){
        EntityWrapper<ResultsInformationEntity> ew = new EntityWrapper<ResultsInformationEntity>();
                if(gradestart!=null) ew.ge("grade", gradestart);
                if(gradeend!=null) ew.le("grade", gradeend);

		PageUtils page = resultsInformationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, resultsInformation), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ResultsInformationEntity resultsInformation){
       	EntityWrapper<ResultsInformationEntity> ew = new EntityWrapper<ResultsInformationEntity>();
      	ew.allEq(MPUtil.allEQMapPre( resultsInformation, "resultsInformation")); 
        return R.ok().put("data", resultsInformationService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ResultsInformationEntity resultsInformation){
        EntityWrapper<ResultsInformationEntity> ew = new EntityWrapper<ResultsInformationEntity>();
 		ew.allEq(MPUtil.allEQMapPre( resultsInformation, "resultsInformation")); 
		ResultsInformationView resultsInformationView =  resultsInformationService.selectView(ew);
		return R.ok("查询成绩信息成功").put("data", resultsInformationView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ResultsInformationEntity resultsInformation = resultsInformationService.selectById(id);
        return R.ok().put("data", resultsInformation);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ResultsInformationEntity resultsInformation = resultsInformationService.selectById(id);
        return R.ok().put("data", resultsInformation);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ResultsInformationEntity resultsInformation, HttpServletRequest request){
    	resultsInformation.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(resultsInformation);
        resultsInformationService.insert(resultsInformation);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ResultsInformationEntity resultsInformation, HttpServletRequest request){
    	resultsInformation.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(resultsInformation);
        resultsInformationService.insert(resultsInformation);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ResultsInformationEntity resultsInformation, HttpServletRequest request){
        //ValidatorUtils.validateEntity(resultsInformation);
        resultsInformationService.updateById(resultsInformation);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        resultsInformationService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
