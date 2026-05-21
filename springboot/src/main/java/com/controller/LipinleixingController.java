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

import com.entity.LipinleixingEntity;
import com.entity.view.LipinleixingView;

import com.service.LipinleixingService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 礼品类型
 * 后端接口
 * @author
 * @email
 * @date 2024-03-10 14:40:42
 */
@RestController
@RequestMapping("/lipinleixing")
public class LipinleixingController {
    @Autowired
    private LipinleixingService lipinleixingService;








    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,LipinleixingEntity lipinleixing,
		HttpServletRequest request){
        EntityWrapper<LipinleixingEntity> ew = new EntityWrapper<LipinleixingEntity>();

		PageUtils page = lipinleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lipinleixing), params), params));

        return R.ok().put("data", page);
    }

    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,LipinleixingEntity lipinleixing,
		HttpServletRequest request){
        EntityWrapper<LipinleixingEntity> ew = new EntityWrapper<LipinleixingEntity>();

		PageUtils page = lipinleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lipinleixing), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( LipinleixingEntity lipinleixing){
       	EntityWrapper<LipinleixingEntity> ew = new EntityWrapper<LipinleixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( lipinleixing, "lipinleixing"));
        return R.ok().put("data", lipinleixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(LipinleixingEntity lipinleixing){
        EntityWrapper< LipinleixingEntity> ew = new EntityWrapper< LipinleixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( lipinleixing, "lipinleixing"));
		LipinleixingView lipinleixingView =  lipinleixingService.selectView(ew);
		return R.ok("查询礼品类型成功").put("data", lipinleixingView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        LipinleixingEntity lipinleixing = lipinleixingService.selectById(id);
        return R.ok().put("data", lipinleixing);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        LipinleixingEntity lipinleixing = lipinleixingService.selectById(id);
        return R.ok().put("data", lipinleixing);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody LipinleixingEntity lipinleixing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(lipinleixing);
        lipinleixingService.insert(lipinleixing);
        return R.ok();
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody LipinleixingEntity lipinleixing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(lipinleixing);
        lipinleixingService.insert(lipinleixing);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody LipinleixingEntity lipinleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(lipinleixing);
        lipinleixingService.updateById(lipinleixing);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        lipinleixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }












}
