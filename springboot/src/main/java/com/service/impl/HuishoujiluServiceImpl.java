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


import com.dao.HuishoujiluDao;
import com.entity.HuishoujiluEntity;
import com.service.HuishoujiluService;
import com.entity.vo.HuishoujiluVO;
import com.entity.view.HuishoujiluView;

@Service("huishoujiluService")
public class HuishoujiluServiceImpl extends ServiceImpl<HuishoujiluDao, HuishoujiluEntity> implements HuishoujiluService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<HuishoujiluEntity> page = this.selectPage(
                new Query<HuishoujiluEntity>(params).getPage(),
                new EntityWrapper<HuishoujiluEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<HuishoujiluEntity> wrapper) {
		  Page<HuishoujiluView> page =new Query<HuishoujiluView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<HuishoujiluVO> selectListVO(Wrapper<HuishoujiluEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public HuishoujiluVO selectVO(Wrapper<HuishoujiluEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<HuishoujiluView> selectListView(Wrapper<HuishoujiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public HuishoujiluView selectView(Wrapper<HuishoujiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
