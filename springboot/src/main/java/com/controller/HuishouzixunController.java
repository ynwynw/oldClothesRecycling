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

import com.entity.HuishouzixunEntity;
import com.entity.view.HuishouzixunView;

import com.service.HuishouzixunService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 回收咨询
 * 后端接口
 * @author 
 * @email 
 * @date 2024-03-10 14:40:42
 */
@RestController
@RequestMapping("/huishouzixun")
public class HuishouzixunController {
    @Autowired
    private HuishouzixunService huishouzixunService;




    



    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,HuishouzixunEntity huishouzixun,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("huishouyuan")) {
			huishouzixun.setHuishouyuangonghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yonghu")) {
			huishouzixun.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<HuishouzixunEntity> ew = new EntityWrapper<HuishouzixunEntity>();

		PageUtils page = huishouzixunService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huishouzixun), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,HuishouzixunEntity huishouzixun, 
		HttpServletRequest request){
        EntityWrapper<HuishouzixunEntity> ew = new EntityWrapper<HuishouzixunEntity>();

		PageUtils page = huishouzixunService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huishouzixun), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( HuishouzixunEntity huishouzixun){
       	EntityWrapper<HuishouzixunEntity> ew = new EntityWrapper<HuishouzixunEntity>();
      	ew.allEq(MPUtil.allEQMapPre( huishouzixun, "huishouzixun")); 
        return R.ok().put("data", huishouzixunService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(HuishouzixunEntity huishouzixun){
        EntityWrapper< HuishouzixunEntity> ew = new EntityWrapper< HuishouzixunEntity>();
 		ew.allEq(MPUtil.allEQMapPre( huishouzixun, "huishouzixun")); 
		HuishouzixunView huishouzixunView =  huishouzixunService.selectView(ew);
		return R.ok("查询回收咨询成功").put("data", huishouzixunView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        HuishouzixunEntity huishouzixun = huishouzixunService.selectById(id);
        return R.ok().put("data", huishouzixun);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        HuishouzixunEntity huishouzixun = huishouzixunService.selectById(id);
        return R.ok().put("data", huishouzixun);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody HuishouzixunEntity huishouzixun, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(huishouzixun);
        huishouzixunService.insert(huishouzixun);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody HuishouzixunEntity huishouzixun, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(huishouzixun);
        huishouzixunService.insert(huishouzixun);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody HuishouzixunEntity huishouzixun, HttpServletRequest request){
        //ValidatorUtils.validateEntity(huishouzixun);
        huishouzixunService.updateById(huishouzixun);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        huishouzixunService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
