package com.controller;

import java.util.Arrays;
import java.util.Map;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;

import com.entity.AdmissionResultsEntity;
import com.entity.view.AdmissionResultsView;
import com.service.AdmissionResultsService;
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

/**
 * 录取结果
 * 后端接口
 * @author
 * @email
 * @date 2023-05-31 14:26:51
 */
@RestController
@RequestMapping("/admissionResults")
public class AdmissionResultsController {
    @Autowired
    private AdmissionResultsService admissionResultsService;





    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, AdmissionResultsEntity admissionResults,
                  HttpServletRequest request){
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("student")) {
            admissionResults.setStudentID((String)request.getSession().getAttribute("username"));
        }
        EntityWrapper<AdmissionResultsEntity> ew = new EntityWrapper<AdmissionResultsEntity>();

        PageUtils page = admissionResultsService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, admissionResults), params), params));

        return R.ok().put("data", page);
    }

    /**
     * 前端列表
     */
    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, AdmissionResultsEntity admissionResults,
                  HttpServletRequest request){
        EntityWrapper<AdmissionResultsEntity> ew = new EntityWrapper<AdmissionResultsEntity>();

        PageUtils page = admissionResultsService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, admissionResults), params), params));
        return R.ok().put("data", page);
    }

    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( AdmissionResultsEntity admissionResults){
        EntityWrapper<AdmissionResultsEntity> ew = new EntityWrapper<AdmissionResultsEntity>();
        ew.allEq(MPUtil.allEQMapPre( admissionResults, "admissionResults"));
        return R.ok().put("data", admissionResultsService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(AdmissionResultsEntity admissionResults){
        EntityWrapper<AdmissionResultsEntity> ew = new EntityWrapper<AdmissionResultsEntity>();
        ew.allEq(MPUtil.allEQMapPre( admissionResults, "admissionResults"));
        AdmissionResultsView admissionResultsView =  admissionResultsService.selectView(ew);
        return R.ok("查询录取结果成功").put("data", admissionResultsView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        AdmissionResultsEntity admissionResults = admissionResultsService.selectById(id);
        return R.ok().put("data", admissionResults);
    }

    /**
     * 前端详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        AdmissionResultsEntity admissionResults = admissionResultsService.selectById(id);
        return R.ok().put("data", admissionResults);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody AdmissionResultsEntity admissionResults, HttpServletRequest request){
        admissionResults.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
        //ValidatorUtils.validateEntity(admissionResults);
        admissionResultsService.insert(admissionResults);
        return R.ok();
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody AdmissionResultsEntity admissionResults, HttpServletRequest request){
        admissionResults.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
        //ValidatorUtils.validateEntity(admissionResults);
        admissionResultsService.insert(admissionResults);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody AdmissionResultsEntity admissionResults, HttpServletRequest request){
        //ValidatorUtils.validateEntity(admissionResults);
        admissionResultsService.updateById(admissionResults);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        admissionResultsService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }











}
