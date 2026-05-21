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


import com.dao.JiuwuhuishouDao;
import com.entity.JiuwuhuishouEntity;
import com.service.JiuwuhuishouService;
import com.entity.vo.JiuwuhuishouVO;
import com.entity.view.JiuwuhuishouView;

@Service("jiuwuhuishouService")
public class JiuwuhuishouServiceImpl extends ServiceImpl<JiuwuhuishouDao, JiuwuhuishouEntity> implements JiuwuhuishouService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiuwuhuishouEntity> page = this.selectPage(
                new Query<JiuwuhuishouEntity>(params).getPage(),
                new EntityWrapper<JiuwuhuishouEntity>()
        );
        return new PageUtils(page);
    }

    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JiuwuhuishouEntity> wrapper) {
		  Page<JiuwuhuishouView> page =new Query<JiuwuhuishouView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}


    @Override
	public List<JiuwuhuishouVO> selectListVO(Wrapper<JiuwuhuishouEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}

	@Override
	public JiuwuhuishouVO selectVO(Wrapper<JiuwuhuishouEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}

	@Override
	public List<JiuwuhuishouView> selectListView(Wrapper<JiuwuhuishouEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiuwuhuishouView selectView(Wrapper<JiuwuhuishouEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<JiuwuhuishouEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<JiuwuhuishouEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<JiuwuhuishouEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
