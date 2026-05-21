package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.QuxiaohuishouDao;
import com.entity.QuxiaohuishouEntity;
import com.service.QuxiaohuishouService;
import com.entity.vo.QuxiaohuishouVO;
import com.entity.view.QuxiaohuishouView;

@Service("quxiaohuishouService")
public class QuxiaohuishouServiceImpl extends ServiceImpl<QuxiaohuishouDao, QuxiaohuishouEntity> implements QuxiaohuishouService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<QuxiaohuishouEntity> page = this.selectPage(
                new Query<QuxiaohuishouEntity>(params).getPage(),
                new EntityWrapper<QuxiaohuishouEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<QuxiaohuishouEntity> wrapper) {
		  Page<QuxiaohuishouView> page =new Query<QuxiaohuishouView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<QuxiaohuishouVO> selectListVO(Wrapper<QuxiaohuishouEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public QuxiaohuishouVO selectVO(Wrapper<QuxiaohuishouEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<QuxiaohuishouView> selectListView(Wrapper<QuxiaohuishouEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public QuxiaohuishouView selectView(Wrapper<QuxiaohuishouEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
