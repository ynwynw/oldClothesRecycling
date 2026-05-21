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


import com.dao.LipinleixingDao;
import com.entity.LipinleixingEntity;
import com.service.LipinleixingService;
import com.entity.vo.LipinleixingVO;
import com.entity.view.LipinleixingView;

@Service("lipinleixingService")
public class LipinleixingServiceImpl extends ServiceImpl<LipinleixingDao, LipinleixingEntity> implements LipinleixingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<LipinleixingEntity> page = this.selectPage(
                new Query<LipinleixingEntity>(params).getPage(),
                new EntityWrapper<LipinleixingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<LipinleixingEntity> wrapper) {
		  Page<LipinleixingView> page =new Query<LipinleixingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<LipinleixingVO> selectListVO(Wrapper<LipinleixingEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public LipinleixingVO selectVO(Wrapper<LipinleixingEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<LipinleixingView> selectListView(Wrapper<LipinleixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public LipinleixingView selectView(Wrapper<LipinleixingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
