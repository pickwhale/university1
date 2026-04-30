package com.controller;

import java.util.Arrays;
import java.util.Map;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;

import com.entity.ProvinceEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.annotation.IgnoreAuth;

import com.entity.view.ProvinceView;

import com.service.ProvinceService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;

/**
 * 所在省份
 * 后端接口
 * @author
 * @email
 * @date 2023-05-31 14:26:51
 */
@RestController
@RequestMapping("/province")
public class ProvinceController {
    @Autowired
    private ProvinceService provinceService;





    /**a
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, ProvinceEntity province,
                  HttpServletRequest request){
        EntityWrapper<ProvinceEntity> ew = new EntityWrapper<ProvinceEntity>();

        PageUtils page = provinceService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, province), params), params));

        return R.ok().put("data", page);
    }

    /**
     * 前端列表
     */
    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, ProvinceEntity province,
                  HttpServletRequest request){
        EntityWrapper<ProvinceEntity> ew = new EntityWrapper<ProvinceEntity>();

        PageUtils page = provinceService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, province), params), params));
        return R.ok().put("data", page);
    }

    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ProvinceEntity province){
        EntityWrapper<ProvinceEntity> ew = new EntityWrapper<ProvinceEntity>();
        ew.allEq(MPUtil.allEQMapPre( province, "province"));
        return R.ok().put("data", provinceService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ProvinceEntity province){
        EntityWrapper<ProvinceEntity> ew = new EntityWrapper<ProvinceEntity>();
        ew.allEq(MPUtil.allEQMapPre( province, "province"));
        ProvinceView provinceView =  provinceService.selectView(ew);
        return R.ok("查询所在省份成功").put("data", provinceView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ProvinceEntity province = provinceService.selectById(id);
        return R.ok().put("data", province);
    }

    /**
     * 前端详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ProvinceEntity province = provinceService.selectById(id);
        return R.ok().put("data", province);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ProvinceEntity province, HttpServletRequest request){
        province.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
        //ValidatorUtils.validateEntity(province);
        provinceService.insert(province);
        return R.ok();
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ProvinceEntity province, HttpServletRequest request){
        province.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
        //ValidatorUtils.validateEntity(province);
        provinceService.insert(province);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ProvinceEntity province, HttpServletRequest request){
        //ValidatorUtils.validateEntity(province);
        provinceService.updateById(province);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        provinceService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }











}
