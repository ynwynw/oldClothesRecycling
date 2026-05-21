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


import com.dao.HuishoudizhiDao;
import com.entity.HuishoudizhiEntity;
import com.service.HuishoudizhiService;
import com.entity.vo.HuishoudizhiVO;
import com.entity.view.HuishoudizhiView;

@Service("huishoudizhiService")
public class HuishoudizhiServiceImpl extends ServiceImpl<HuishoudizhiDao, HuishoudizhiEntity> implements HuishoudizhiService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<HuishoudizhiEntity> page = this.selectPage(
                new Query<HuishoudizhiEntity>(params).getPage(),
                new EntityWrapper<HuishoudizhiEntity>()
        );
        return new PageUtils(page);
    }

    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<HuishoudizhiEntity> wrapper) {
		  Page<HuishoudizhiView> page =new Query<HuishoudizhiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}


    @Override
	public List<HuishoudizhiVO> selectListVO(Wrapper<HuishoudizhiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}

	@Override
	public HuishoudizhiVO selectVO(Wrapper<HuishoudizhiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}

	@Override
	public List<HuishoudizhiView> selectListView(Wrapper<HuishoudizhiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public HuishoudizhiView selectView(Wrapper<HuishoudizhiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
