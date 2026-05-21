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

import com.entity.LipinduihuanEntity;
import com.entity.view.LipinduihuanView;

import com.service.LipinduihuanService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 礼品兑换
 * 后端接口
 * @author 
 * @email 
 * @date 2024-03-10 14:40:42
 */
@RestController
@RequestMapping("/lipinduihuan")
public class LipinduihuanController {
    @Autowired
    private LipinduihuanService lipinduihuanService;




    



    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,LipinduihuanEntity lipinduihuan,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			lipinduihuan.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<LipinduihuanEntity> ew = new EntityWrapper<LipinduihuanEntity>();

		PageUtils page = lipinduihuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lipinduihuan), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,LipinduihuanEntity lipinduihuan, 
		HttpServletRequest request){
        EntityWrapper<LipinduihuanEntity> ew = new EntityWrapper<LipinduihuanEntity>();

		PageUtils page = lipinduihuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lipinduihuan), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( LipinduihuanEntity lipinduihuan){
       	EntityWrapper<LipinduihuanEntity> ew = new EntityWrapper<LipinduihuanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( lipinduihuan, "lipinduihuan")); 
        return R.ok().put("data", lipinduihuanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(LipinduihuanEntity lipinduihuan){
        EntityWrapper< LipinduihuanEntity> ew = new EntityWrapper< LipinduihuanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( lipinduihuan, "lipinduihuan")); 
		LipinduihuanView lipinduihuanView =  lipinduihuanService.selectView(ew);
		return R.ok("查询礼品兑换成功").put("data", lipinduihuanView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        LipinduihuanEntity lipinduihuan = lipinduihuanService.selectById(id);
        return R.ok().put("data", lipinduihuan);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        LipinduihuanEntity lipinduihuan = lipinduihuanService.selectById(id);
        return R.ok().put("data", lipinduihuan);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody LipinduihuanEntity lipinduihuan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(lipinduihuan);
        lipinduihuanService.insert(lipinduihuan);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody LipinduihuanEntity lipinduihuan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(lipinduihuan);
        lipinduihuanService.insert(lipinduihuan);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody LipinduihuanEntity lipinduihuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(lipinduihuan);
        lipinduihuanService.updateById(lipinduihuan);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        lipinduihuanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
