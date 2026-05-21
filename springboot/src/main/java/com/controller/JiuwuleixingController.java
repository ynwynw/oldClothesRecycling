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

import com.entity.JiuwuleixingEntity;
import com.entity.view.JiuwuleixingView;

import com.service.JiuwuleixingService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 旧物类型
 * 后端接口
 * @author
 * @email
 * @date 2024-03-10 14:40:42
 */
@RestController
@RequestMapping("/jiuwuleixing")
public class JiuwuleixingController {
    @Autowired
    private JiuwuleixingService jiuwuleixingService;








    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JiuwuleixingEntity jiuwuleixing,
		HttpServletRequest request){
        EntityWrapper<JiuwuleixingEntity> ew = new EntityWrapper<JiuwuleixingEntity>();

		PageUtils page = jiuwuleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiuwuleixing), params), params));

        return R.ok().put("data", page);
    }

    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,JiuwuleixingEntity jiuwuleixing,
		HttpServletRequest request){
        EntityWrapper<JiuwuleixingEntity> ew = new EntityWrapper<JiuwuleixingEntity>();

		PageUtils page = jiuwuleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiuwuleixing), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JiuwuleixingEntity jiuwuleixing){
       	EntityWrapper<JiuwuleixingEntity> ew = new EntityWrapper<JiuwuleixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jiuwuleixing, "jiuwuleixing"));
        return R.ok().put("data", jiuwuleixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JiuwuleixingEntity jiuwuleixing){
        EntityWrapper< JiuwuleixingEntity> ew = new EntityWrapper< JiuwuleixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jiuwuleixing, "jiuwuleixing"));
		JiuwuleixingView jiuwuleixingView =  jiuwuleixingService.selectView(ew);
		return R.ok("查询旧物类型成功").put("data", jiuwuleixingView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JiuwuleixingEntity jiuwuleixing = jiuwuleixingService.selectById(id);
        return R.ok().put("data", jiuwuleixing);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JiuwuleixingEntity jiuwuleixing = jiuwuleixingService.selectById(id);
        return R.ok().put("data", jiuwuleixing);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody JiuwuleixingEntity jiuwuleixing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(jiuwuleixing);
        jiuwuleixingService.insert(jiuwuleixing);
        return R.ok();
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody JiuwuleixingEntity jiuwuleixing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(jiuwuleixing);
        jiuwuleixingService.insert(jiuwuleixing);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody JiuwuleixingEntity jiuwuleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiuwuleixing);
        jiuwuleixingService.updateById(jiuwuleixing);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        jiuwuleixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }












}
