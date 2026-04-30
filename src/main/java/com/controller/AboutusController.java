package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.AboutusEntity;
import com.entity.view.AboutusView;

import com.service.AboutusService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MD5Util;
import com.utils.MPUtil;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 关于我们
 * 后端接口
 * @author 
 * @email 
 * @date 2023-05-31 14:26:51
 */

/*    这是一个Spring Boot中的控制器代码片段，用于处理浏览器发起的关于我们页面的请求。
    其中，“@RestController"注解表示该控制器是一个RESTful风格的控制器，”
          @RequestMapping"注解用于映射请求路径，“

          "”@Autowired"注解表示该控制器会自动装配一个AboutusService类的实例，实现依赖注入。
    如果需要使用该控制器，需要在Spring Boot应用程序中配置AboutusService类，并将控制器的映射路径注册到应用程序的路由表中。*/

@RestController
@RequestMapping("/aboutus")        /*  /aboutus"表示该控制器处理所有来自/aboutus路径的请求。" +*/
public class AboutusController {
    @Autowired
    private AboutusService aboutusService; /*声明一个私有aboutusService变量成员，可以使用，AboutusController类*/


    /**
     * 后端列表
     */
  /*  用于进行分页查询关于我们页面的数据。*/

    @RequestMapping("/page")
/*    @RequestParam"注解用于从请求路径中获取参数，并将这些参数映射到该方法的参数中。
*     Map<String, Object>类型的参数"params"用于获取客户端传递的分页参数，如当前页码、每页显示的数据数量等等。
*     AboutusEntity"类型的参数"aboutus"则是通过在HTTP请求体中发送JSON格式的数据来传递，该参数用于过滤和搜索相关数据。
*      HttpServletRequest类型的参数"request"用于获取HTTP请求的相关信息，如请求方法、请求头等等。*/
    public R page(@RequestParam Map<String, Object> params,AboutusEntity aboutus,
		HttpServletRequest request){
/*        首先创建一个EntityWrapper<AboutusEntity>类型的查询条件对象"ew"。*/
        EntityWrapper<AboutusEntity> ew = new EntityWrapper<AboutusEntity>();
/*        调用封装在MPUtil工具类中的likeOrEq()方法，生成一个基于实体对象的模糊或等值查询条件。
*         将该查询条件通过between()方法进一步封装成一个区间查询条件
*         再通过sort()方法将区间查询条件与分页参数params一起封装成一个排序查询条件，从而实现关于我们页面数据的分页查询。
*         将查询到的数据封装成PageUtils类型的对象，并作为键值对放入JSON对象中，其中键"data"，值为查询结果的详细信息。*/
		PageUtils page = aboutusService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, aboutus), params), params));
/*        将JSON对象作为响应，返回给客户端。*/
        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,AboutusEntity aboutus, 
		HttpServletRequest request){
        EntityWrapper<AboutusEntity> ew = new EntityWrapper<AboutusEntity>();

		PageUtils page = aboutusService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, aboutus), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( AboutusEntity aboutus){
/*        创建一个"EntityWrapper<AboutusEntity>"的实例对数据进行过滤和搜索操作。*/
       	EntityWrapper<AboutusEntity> ew = new EntityWrapper<AboutusEntity>();
/*        "allEq()“方法用于将查询参数封装成EntityWrapper<AboutusEntity>类型的匹配条件，以匹配数据库中的记录。
           最终返回的结果是一个EntityWrapper<AboutusEntity>类型的实例对象*/
      	ew.allEq(MPUtil.allEQMapPre( aboutus, "aboutus"));
/*        将查询到的关于我们页面的数据通过R.ok()封装成一个JSON对象，并将相关数据作为键值对放入JSON对象中，
        其中，键为"data”，值为搜索结果的具体内容。最后，将该JSON对象作为响应返回给客户端。*/
        return R.ok().put("data", aboutusService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
/*    该方法的参数"AboutusEntity aboutus"用于接收客户端传递过来的关于我们页面的查询参数。*/
    public R query(AboutusEntity aboutus){
        EntityWrapper< AboutusEntity> ew = new EntityWrapper< AboutusEntity>();
 		ew.allEq(MPUtil.allEQMapPre( aboutus, "aboutus"));
/*        通过调用aboutusService的selectView()方法查询符合条件的关于我们页面的详细信息，并将查询结果封装成AboutusView类型的对象。*/
		AboutusView aboutusView =  aboutusService.selectView(ew);
/*        首先，使用响应类R的静态方法ok()创建一个状态码为200的响应对象，并传递一个代表查询成功的信息字符串"查询关于我们成功"作为参数。
        然后，使用响应对象的put()方法将查询到的关于我们页面的详细信息对象aboutusView作为值存放在"data"键下。
        最后，将封装好数据的响应对象返回给前端，供前端根据需要解析响应数据并展示。*/
		return R.ok("查询关于我们成功").put("data", aboutusView);
    }
	
    /**
     * 后端详情
     */

/*    其中{id}是一个占位符，表示传入的id参数。*/
    @RequestMapping("/info/{id}")
/*    @PathVariable(“id”)注解表示将请求路径中的{id}映射到方法参数id上。*/
    public R info(@PathVariable("id") Long id){
/*        方法中使用了aboutusService的selectById()方法，
        根据传入的id参数查询指定id的关于我们页面的详细信息，
        将查询结果封装成AboutusEntity类型的对象"aboutus"。*/
        AboutusEntity aboutus = aboutusService.selectById(id);
        return R.ok().put("data", aboutus);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        AboutusEntity aboutus = aboutusService.selectById(id);
        return R.ok().put("data", aboutus);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody AboutusEntity aboutus, HttpServletRequest request){
    	aboutus.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(aboutus);
        aboutusService.insert(aboutus);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody AboutusEntity aboutus, HttpServletRequest request){
    	aboutus.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(aboutus);
        aboutusService.insert(aboutus);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody AboutusEntity aboutus, HttpServletRequest request){
        //ValidatorUtils.validateEntity(aboutus);
        aboutusService.updateById(aboutus);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        aboutusService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
