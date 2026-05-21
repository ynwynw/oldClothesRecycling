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


import com.dao.HuishouzixunDao;
import com.entity.HuishouzixunEntity;
import com.service.HuishouzixunService;
import com.entity.vo.HuishouzixunVO;
import com.entity.view.HuishouzixunView;

@Service("huishouzixunService")
public class HuishouzixunServiceImpl extends ServiceImpl<HuishouzixunDao, HuishouzixunEntity> implements HuishouzixunService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<HuishouzixunEntity> page = this.selectPage(
                new Query<HuishouzixunEntity>(params).getPage(),
                new EntityWrapper<HuishouzixunEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<HuishouzixunEntity> wrapper) {
		  Page<HuishouzixunView> page =new Query<HuishouzixunView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<HuishouzixunVO> selectListVO(Wrapper<HuishouzixunEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public HuishouzixunVO selectVO(Wrapper<HuishouzixunEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<HuishouzixunView> selectListView(Wrapper<HuishouzixunEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public HuishouzixunView selectView(Wrapper<HuishouzixunEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
