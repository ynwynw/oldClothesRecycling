package com.dao;

import com.entity.HuishoudizhiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.HuishoudizhiVO;
import com.entity.view.HuishoudizhiView;


/**
 * 回收地址
 * 
 * @author 
 * @email 
 * @date 2024-03-10 14:40:43
 */
public interface HuishoudizhiDao extends BaseMapper<HuishoudizhiEntity> {
	
	List<HuishoudizhiVO> selectListVO(@Param("ew") Wrapper<HuishoudizhiEntity> wrapper);
	
	HuishoudizhiVO selectVO(@Param("ew") Wrapper<HuishoudizhiEntity> wrapper);
	
	List<HuishoudizhiView> selectListView(@Param("ew") Wrapper<HuishoudizhiEntity> wrapper);

	List<HuishoudizhiView> selectListView(Pagination page,@Param("ew") Wrapper<HuishoudizhiEntity> wrapper);

	
	HuishoudizhiView selectView(@Param("ew") Wrapper<HuishoudizhiEntity> wrapper);
	

}
