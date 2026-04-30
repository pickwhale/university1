package com.controller;

import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;

import com.entity.UniversityInformationEntity;
import com.entity.view.UniversityInformationView;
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

import com.service.UniversityInformationService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.service.StoreupService;

/**
 * 院校信息
 * 后端接口
 * @author
 * @email
 * @date 2023-05-31 14:26:51
 */
@RestController
@RequestMapping("/universityInformation")
public class UniversityInformationController {
    @Autowired
    private UniversityInformationService universityInformationService;

    @Autowired
    private StoreupService storeupService;




    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, UniversityInformationEntity universityInformation,
                  HttpServletRequest request){
        EntityWrapper<UniversityInformationEntity> ew = new EntityWrapper<UniversityInformationEntity>();

        PageUtils page = universityInformationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, universityInformation), params), params));

        return R.ok().put("data", page);
    }

    /**
     * 前端列表
     */
    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, UniversityInformationEntity universityInformation,
                  HttpServletRequest request){
        EntityWrapper<UniversityInformationEntity> ew = new EntityWrapper<UniversityInformationEntity>();

        PageUtils page = universityInformationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, universityInformation), params), params));
        return R.ok().put("data", page);
    }

    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( UniversityInformationEntity universityInformation){
        EntityWrapper<UniversityInformationEntity> ew = new EntityWrapper<UniversityInformationEntity>();
        ew.allEq(MPUtil.allEQMapPre( universityInformation, "universityInformation"));
        return R.ok().put("data", universityInformationService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(UniversityInformationEntity universityInformation){
        EntityWrapper<UniversityInformationEntity> ew = new EntityWrapper<UniversityInformationEntity>();
        ew.allEq(MPUtil.allEQMapPre( universityInformation, "universityInformation"));
        UniversityInformationView universityInformationView =  universityInformationService.selectView(ew);
        return R.ok("查询院校信息成功").put("data", universityInformationView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        UniversityInformationEntity universityInformation = universityInformationService.selectById(id);
        universityInformation.setClicknum(universityInformation.getClicknum()+1);
        universityInformation.setClicktime(new Date());
        universityInformationService.updateById(universityInformation);
        return R.ok().put("data", universityInformation);
    }

    /**
     * 前端详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        UniversityInformationEntity universityInformation = universityInformationService.selectById(id);
        universityInformation.setClicknum(universityInformation.getClicknum()+1);
        universityInformation.setClicktime(new Date());
        universityInformationService.updateById(universityInformation);
        return R.ok().put("data", universityInformation);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody UniversityInformationEntity universityInformation, HttpServletRequest request){
        universityInformation.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
        //ValidatorUtils.validateEntity(universityInformation);
        universityInformationService.insert(universityInformation);
        return R.ok();
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody UniversityInformationEntity universityInformation, HttpServletRequest request){
        universityInformation.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
        //ValidatorUtils.validateEntity(universityInformation);
        universityInformationService.insert(universityInformation);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody UniversityInformationEntity universityInformation, HttpServletRequest request){
        //ValidatorUtils.validateEntity(universityInformation);
        universityInformationService.updateById(universityInformation);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        universityInformationService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }


    /**
     * 前端智能排序
     */
    @IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params, UniversityInformationEntity universityInformation, HttpServletRequest request, String pre){
        EntityWrapper<UniversityInformationEntity> ew = new EntityWrapper<UniversityInformationEntity>();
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
        PageUtils page = universityInformationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, universityInformation), params), params));
        return R.ok().put("data", page);
    }









}
