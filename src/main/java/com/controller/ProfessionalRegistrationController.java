package com.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.entity.ProfessionalRegistrationEntity;
import com.service.ProfessionalRegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.annotation.IgnoreAuth;

import com.entity.view.ProfessionalRegistrationView;

import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;

/**
 * 专业报名
 * 后端接口
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
@RestController
@RequestMapping("/professionalRegistration")
public class ProfessionalRegistrationController {
    @Autowired
    private ProfessionalRegistrationService professionalRegistrationService;


    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, ProfessionalRegistrationEntity professionalRegistration,
                  HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("student")) {
			professionalRegistration.setStudentID((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<ProfessionalRegistrationEntity> ew = new EntityWrapper<ProfessionalRegistrationEntity>();

		PageUtils page = professionalRegistrationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, professionalRegistration), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, ProfessionalRegistrationEntity professionalRegistration,
                  HttpServletRequest request){
        EntityWrapper<ProfessionalRegistrationEntity> ew = new EntityWrapper<ProfessionalRegistrationEntity>();

		PageUtils page = professionalRegistrationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, professionalRegistration), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ProfessionalRegistrationEntity professionalRegistration){
       	EntityWrapper<ProfessionalRegistrationEntity> ew = new EntityWrapper<ProfessionalRegistrationEntity>();
      	ew.allEq(MPUtil.allEQMapPre( professionalRegistration, "professionalRegistration"));
        return R.ok().put("data", professionalRegistrationService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ProfessionalRegistrationEntity professionalRegistration){
        EntityWrapper<ProfessionalRegistrationEntity> ew = new EntityWrapper<ProfessionalRegistrationEntity>();
 		ew.allEq(MPUtil.allEQMapPre( professionalRegistration, "professionalRegistration"));
		ProfessionalRegistrationView professionalRegistrationView =  professionalRegistrationService.selectView(ew);
		return R.ok("查询专业报名成功").put("data", professionalRegistrationView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ProfessionalRegistrationEntity professionalRegistration = professionalRegistrationService.selectById(id);
        return R.ok().put("data", professionalRegistration);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ProfessionalRegistrationEntity professionalRegistration = professionalRegistrationService.selectById(id);
        return R.ok().put("data", professionalRegistration);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ProfessionalRegistrationEntity professionalRegistration, HttpServletRequest request){
    	professionalRegistration.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(professionalRegistration);
        professionalRegistrationService.insert(professionalRegistration);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ProfessionalRegistrationEntity professionalRegistration, HttpServletRequest request){
    	professionalRegistration.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(professionalRegistration);
        professionalRegistrationService.insert(professionalRegistration);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ProfessionalRegistrationEntity professionalRegistration, HttpServletRequest request){
        //ValidatorUtils.validateEntity(professionalRegistration);
        professionalRegistrationService.updateById(professionalRegistration);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ProfessionalRegistrationEntity> list = new ArrayList<ProfessionalRegistrationEntity>();
        for(Long id : ids) {
            ProfessionalRegistrationEntity professionalRegistration = professionalRegistrationService.selectById(id);
            professionalRegistration.setSfsh(sfsh);
            professionalRegistration.setShhf(shhf);
            list.add(professionalRegistration);
        }
        professionalRegistrationService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        professionalRegistrationService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
