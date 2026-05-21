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

import com.entity.HuishoujiluEntity;
import com.entity.view.HuishoujiluView;

import com.service.HuishoujiluService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 回收记录
 * 后端接口
 * @author 
 * @email 
 * @date 2024-03-10 14:40:42
 */
@RestController
@RequestMapping("/huishoujilu")
public class HuishoujiluController {
    @Autowired
    private HuishoujiluService huishoujiluService;




    



    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,HuishoujiluEntity huishoujilu,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			huishoujilu.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("huishouyuan")) {
			huishoujilu.setHuishouyuangonghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<HuishoujiluEntity> ew = new EntityWrapper<HuishoujiluEntity>();

		PageUtils page = huishoujiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huishoujilu), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,HuishoujiluEntity huishoujilu, 
		HttpServletRequest request){
        EntityWrapper<HuishoujiluEntity> ew = new EntityWrapper<HuishoujiluEntity>();

		PageUtils page = huishoujiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huishoujilu), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( HuishoujiluEntity huishoujilu){
       	EntityWrapper<HuishoujiluEntity> ew = new EntityWrapper<HuishoujiluEntity>();
      	ew.allEq(MPUtil.allEQMapPre( huishoujilu, "huishoujilu")); 
        return R.ok().put("data", huishoujiluService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(HuishoujiluEntity huishoujilu){
        EntityWrapper< HuishoujiluEntity> ew = new EntityWrapper< HuishoujiluEntity>();
 		ew.allEq(MPUtil.allEQMapPre( huishoujilu, "huishoujilu")); 
		HuishoujiluView huishoujiluView =  huishoujiluService.selectView(ew);
		return R.ok("查询回收记录成功").put("data", huishoujiluView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        HuishoujiluEntity huishoujilu = huishoujiluService.selectById(id);
        return R.ok().put("data", huishoujilu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        HuishoujiluEntity huishoujilu = huishoujiluService.selectById(id);
        return R.ok().put("data", huishoujilu);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody HuishoujiluEntity huishoujilu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(huishoujilu);
        huishoujiluService.insert(huishoujilu);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody HuishoujiluEntity huishoujilu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(huishoujilu);
        huishoujiluService.insert(huishoujilu);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody HuishoujiluEntity huishoujilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(huishoujilu);
        huishoujiluService.updateById(huishoujilu);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        huishoujiluService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
