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

import com.entity.QuxiaohuishouEntity;
import com.entity.view.QuxiaohuishouView;

import com.service.QuxiaohuishouService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 取消回收
 * 后端接口
 * @author
 * @email
 * @date 2024-03-10 14:40:42
 */
@RestController
@RequestMapping("/quxiaohuishou")
public class QuxiaohuishouController {
    @Autowired
    private QuxiaohuishouService quxiaohuishouService;








    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,QuxiaohuishouEntity quxiaohuishou,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("huishouyuan")) {
			quxiaohuishou.setHuishouyuangonghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yonghu")) {
			quxiaohuishou.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<QuxiaohuishouEntity> ew = new EntityWrapper<QuxiaohuishouEntity>();

		PageUtils page = quxiaohuishouService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, quxiaohuishou), params), params));

        return R.ok().put("data", page);
    }

    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,QuxiaohuishouEntity quxiaohuishou,
		HttpServletRequest request){
        EntityWrapper<QuxiaohuishouEntity> ew = new EntityWrapper<QuxiaohuishouEntity>();

		PageUtils page = quxiaohuishouService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, quxiaohuishou), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( QuxiaohuishouEntity quxiaohuishou){
       	EntityWrapper<QuxiaohuishouEntity> ew = new EntityWrapper<QuxiaohuishouEntity>();
      	ew.allEq(MPUtil.allEQMapPre( quxiaohuishou, "quxiaohuishou"));
        return R.ok().put("data", quxiaohuishouService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(QuxiaohuishouEntity quxiaohuishou){
        EntityWrapper< QuxiaohuishouEntity> ew = new EntityWrapper< QuxiaohuishouEntity>();
 		ew.allEq(MPUtil.allEQMapPre( quxiaohuishou, "quxiaohuishou"));
		QuxiaohuishouView quxiaohuishouView =  quxiaohuishouService.selectView(ew);
		return R.ok("查询取消回收成功").put("data", quxiaohuishouView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        QuxiaohuishouEntity quxiaohuishou = quxiaohuishouService.selectById(id);
        return R.ok().put("data", quxiaohuishou);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        QuxiaohuishouEntity quxiaohuishou = quxiaohuishouService.selectById(id);
        return R.ok().put("data", quxiaohuishou);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody QuxiaohuishouEntity quxiaohuishou, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(quxiaohuishou);
        quxiaohuishouService.insert(quxiaohuishou);
        return R.ok();
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody QuxiaohuishouEntity quxiaohuishou, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(quxiaohuishou);
        quxiaohuishouService.insert(quxiaohuishou);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody QuxiaohuishouEntity quxiaohuishou, HttpServletRequest request){
        //ValidatorUtils.validateEntity(quxiaohuishou);
        quxiaohuishouService.updateById(quxiaohuishou);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<QuxiaohuishouEntity> list = new ArrayList<QuxiaohuishouEntity>();
        for(Long id : ids) {
            QuxiaohuishouEntity quxiaohuishou = quxiaohuishouService.selectById(id);
            quxiaohuishou.setSfsh(sfsh);
            quxiaohuishou.setShhf(shhf);
            list.add(quxiaohuishou);
        }
        quxiaohuishouService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        quxiaohuishouService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }












}
