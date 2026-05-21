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

import com.entity.HuishouyuanEntity;
import com.entity.view.HuishouyuanView;

import com.service.HuishouyuanService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 回收员
 * 后端接口
 * @author 
 * @email 
 * @date 2024-03-10 14:40:42
 */
@RestController
@RequestMapping("/huishouyuan")
public class HuishouyuanController {
    @Autowired
    private HuishouyuanService huishouyuanService;




    
	@Autowired
	private TokenService tokenService;
	
	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		HuishouyuanEntity u = huishouyuanService.selectOne(new EntityWrapper<HuishouyuanEntity>().eq("huishouyuangonghao", username));
		if(u==null || !u.getMima().equals(password)) {
			return R.error("账号或密码不正确");
		}
		
		String token = tokenService.generateToken(u.getId(), username,"huishouyuan",  "回收员" );
		return R.ok().put("token", token);
	}


	
	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody HuishouyuanEntity huishouyuan){
    	//ValidatorUtils.validateEntity(huishouyuan);
    	HuishouyuanEntity u = huishouyuanService.selectOne(new EntityWrapper<HuishouyuanEntity>().eq("huishouyuangonghao", huishouyuan.getHuishouyuangonghao()));
		if(u!=null) {
			return R.error("注册用户已存在");
		}
		Long uId = new Date().getTime();
		huishouyuan.setId(uId);
        huishouyuanService.insert(huishouyuan);
        return R.ok();
    }

	
	/**
	 * 退出
	 */
	@RequestMapping("/logout")
	public R logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return R.ok("退出成功");
	}
	
	/**
     * 获取用户的session用户信息
     */
    @RequestMapping("/session")
    public R getCurrUser(HttpServletRequest request){
    	Long id = (Long)request.getSession().getAttribute("userId");
        HuishouyuanEntity u = huishouyuanService.selectById(id);
        return R.ok().put("data", u);
    }
    
    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	HuishouyuanEntity u = huishouyuanService.selectOne(new EntityWrapper<HuishouyuanEntity>().eq("huishouyuangonghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        u.setMima("123456");
        huishouyuanService.updateById(u);
        return R.ok("密码已重置为：123456");
    }



    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,HuishouyuanEntity huishouyuan,
		HttpServletRequest request){
        EntityWrapper<HuishouyuanEntity> ew = new EntityWrapper<HuishouyuanEntity>();

		PageUtils page = huishouyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huishouyuan), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,HuishouyuanEntity huishouyuan, 
		HttpServletRequest request){
        EntityWrapper<HuishouyuanEntity> ew = new EntityWrapper<HuishouyuanEntity>();

		PageUtils page = huishouyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huishouyuan), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( HuishouyuanEntity huishouyuan){
       	EntityWrapper<HuishouyuanEntity> ew = new EntityWrapper<HuishouyuanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( huishouyuan, "huishouyuan")); 
        return R.ok().put("data", huishouyuanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(HuishouyuanEntity huishouyuan){
        EntityWrapper< HuishouyuanEntity> ew = new EntityWrapper< HuishouyuanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( huishouyuan, "huishouyuan")); 
		HuishouyuanView huishouyuanView =  huishouyuanService.selectView(ew);
		return R.ok("查询回收员成功").put("data", huishouyuanView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        HuishouyuanEntity huishouyuan = huishouyuanService.selectById(id);
        return R.ok().put("data", huishouyuan);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        HuishouyuanEntity huishouyuan = huishouyuanService.selectById(id);
        return R.ok().put("data", huishouyuan);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody HuishouyuanEntity huishouyuan, HttpServletRequest request){
        if(huishouyuanService.selectCount(new EntityWrapper<HuishouyuanEntity>().eq("huishouyuangonghao", huishouyuan.getHuishouyuangonghao()))>0) {
            return R.error("回收员工号已存在");
        }
    	huishouyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(huishouyuan);
    	HuishouyuanEntity u = huishouyuanService.selectOne(new EntityWrapper<HuishouyuanEntity>().eq("huishouyuangonghao", huishouyuan.getHuishouyuangonghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		huishouyuan.setId(new Date().getTime());
        huishouyuanService.insert(huishouyuan);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody HuishouyuanEntity huishouyuan, HttpServletRequest request){
        if(huishouyuanService.selectCount(new EntityWrapper<HuishouyuanEntity>().eq("huishouyuangonghao", huishouyuan.getHuishouyuangonghao()))>0) {
            return R.error("回收员工号已存在");
        }
    	huishouyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(huishouyuan);
    	HuishouyuanEntity u = huishouyuanService.selectOne(new EntityWrapper<HuishouyuanEntity>().eq("huishouyuangonghao", huishouyuan.getHuishouyuangonghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		huishouyuan.setId(new Date().getTime());
        huishouyuanService.insert(huishouyuan);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody HuishouyuanEntity huishouyuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(huishouyuan);
        if(huishouyuanService.selectCount(new EntityWrapper<HuishouyuanEntity>().ne("id", huishouyuan.getId()).eq("huishouyuangonghao", huishouyuan.getHuishouyuangonghao()))>0) {
            return R.error("回收员工号已存在");
        }
        huishouyuanService.updateById(huishouyuan);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        huishouyuanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
