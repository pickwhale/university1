package com.controller;

import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;

import com.entity.ProfessionalInformationEntity;
import com.entity.view.ProfessionalInformationView;
import com.service.ProfessionalInformationService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.annotation.IgnoreAuth;

import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.service.StoreupService;

/**
 * 专业信息
 * 后端接口
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */
@RestController
@RequestMapping("/professionalInformation")
public class ProfessionalInformationController {
    @Autowired
    private ProfessionalInformationService professionalInformationService;

    @Autowired
    private StoreupService storeupService;

    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, ProfessionalInformationEntity professionalInformation,
                  @RequestParam(required = false) Double enrollmentQuotastart,
                  @RequestParam(required = false) Double enrollmentQuotaend,
                  HttpServletRequest request){
        EntityWrapper<ProfessionalInformationEntity> ew = new EntityWrapper<ProfessionalInformationEntity>();
                if(enrollmentQuotastart!=null) ew.ge("enrollmentQuota", enrollmentQuotastart);
                if(enrollmentQuotaend!=null) ew.le("enrollmentQuota", enrollmentQuotaend);

		PageUtils page = professionalInformationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, professionalInformation), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, ProfessionalInformationEntity professionalInformation,
                  @RequestParam(required = false) Double enrollmentQuotastart,
                  @RequestParam(required = false) Double enrollmentQuotaend,
                  HttpServletRequest request){
        EntityWrapper<ProfessionalInformationEntity> ew = new EntityWrapper<ProfessionalInformationEntity>();
                if(enrollmentQuotastart!=null) ew.ge("enrollmentQuota", enrollmentQuotastart);
                if(enrollmentQuotaend!=null) ew.le("enrollmentQuota", enrollmentQuotaend);

		PageUtils page = professionalInformationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, professionalInformation), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ProfessionalInformationEntity professionalInformation){
       	EntityWrapper<ProfessionalInformationEntity> ew = new EntityWrapper<ProfessionalInformationEntity>();
      	ew.allEq(MPUtil.allEQMapPre( professionalInformation, "professionalInformation")); 
        return R.ok().put("data", professionalInformationService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ProfessionalInformationEntity professionalInformation){
        EntityWrapper<ProfessionalInformationEntity> ew = new EntityWrapper<ProfessionalInformationEntity>();
 		ew.allEq(MPUtil.allEQMapPre( professionalInformation, "professionalInformation")); 
		ProfessionalInformationView professionalInformationView =  professionalInformationService.selectView(ew);
		return R.ok("查询专业信息成功").put("data", professionalInformationView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ProfessionalInformationEntity professionalInformation = professionalInformationService.selectById(id);
		professionalInformation.setClicknum(professionalInformation.getClicknum()+1);
		professionalInformation.setClicktime(new Date());
		professionalInformationService.updateById(professionalInformation);
        return R.ok().put("data", professionalInformation);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ProfessionalInformationEntity professionalInformation = professionalInformationService.selectById(id);
		professionalInformation.setClicknum(professionalInformation.getClicknum()+1);
		professionalInformation.setClicktime(new Date());
		professionalInformationService.updateById(professionalInformation);
        return R.ok().put("data", professionalInformation);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ProfessionalInformationEntity professionalInformation, HttpServletRequest request){
    	professionalInformation.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(professionalInformation);
        professionalInformationService.insert(professionalInformation);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ProfessionalInformationEntity professionalInformation, HttpServletRequest request){
    	professionalInformation.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(professionalInformation);
        professionalInformationService.insert(professionalInformation);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ProfessionalInformationEntity professionalInformation, HttpServletRequest request){
        //ValidatorUtils.validateEntity(professionalInformation);
        professionalInformationService.updateById(professionalInformation);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        professionalInformationService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	
	/**
     * 前端智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params, ProfessionalInformationEntity professionalInformation, HttpServletRequest request, String pre){
        EntityWrapper<ProfessionalInformationEntity> ew = new EntityWrapper<ProfessionalInformationEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicknum");
        params.put("order", "desc");
		PageUtils page = professionalInformationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, professionalInformation), params), params));
        return R.ok().put("data", page);
    }









}
