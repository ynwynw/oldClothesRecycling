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

import com.entity.HuishoudizhiEntity;
import com.entity.view.HuishoudizhiView;

import com.service.HuishoudizhiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 回收地址
 * 后端接口
 * @author 
 * @email 
 * @date 2024-03-10 14:40:43
 */
@RestController
@RequestMapping("/huishoudizhi")
public class HuishoudizhiController {
    @Autowired
    private HuishoudizhiService huishoudizhiService;




    



    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,HuishoudizhiEntity huishoudizhi,
		HttpServletRequest request){
        EntityWrapper<HuishoudizhiEntity> ew = new EntityWrapper<HuishoudizhiEntity>();

		PageUtils page = huishoudizhiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huishoudizhi), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,HuishoudizhiEntity huishoudizhi, 
		HttpServletRequest request){
        EntityWrapper<HuishoudizhiEntity> ew = new EntityWrapper<HuishoudizhiEntity>();

		PageUtils page = huishoudizhiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huishoudizhi), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( HuishoudizhiEntity huishoudizhi){
       	EntityWrapper<HuishoudizhiEntity> ew = new EntityWrapper<HuishoudizhiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( huishoudizhi, "huishoudizhi")); 
        return R.ok().put("data", huishoudizhiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(HuishoudizhiEntity huishoudizhi){
        EntityWrapper< HuishoudizhiEntity> ew = new EntityWrapper< HuishoudizhiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( huishoudizhi, "huishoudizhi")); 
		HuishoudizhiView huishoudizhiView =  huishoudizhiService.selectView(ew);
		return R.ok("查询回收地址成功").put("data", huishoudizhiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        HuishoudizhiEntity huishoudizhi = huishoudizhiService.selectById(id);
        return R.ok().put("data", huishoudizhi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        HuishoudizhiEntity huishoudizhi = huishoudizhiService.selectById(id);
        return R.ok().put("data", huishoudizhi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody HuishoudizhiEntity huishoudizhi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(huishoudizhi);
        huishoudizhiService.insert(huishoudizhi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody HuishoudizhiEntity huishoudizhi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(huishoudizhi);
        huishoudizhiService.insert(huishoudizhi);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody HuishoudizhiEntity huishoudizhi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(huishoudizhi);
        huishoudizhiService.updateById(huishoudizhi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        huishoudizhiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
