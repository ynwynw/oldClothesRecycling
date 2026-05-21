package com.dao;

import com.entity.HuishoujiluEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.HuishoujiluVO;
import com.entity.view.HuishoujiluView;


/**
 * 回收记录
 * 
 * @author 
 * @email 
 * @date 2024-03-10 14:40:42
 */
public interface HuishoujiluDao extends BaseMapper<HuishoujiluEntity> {
	
	List<HuishoujiluVO> selectListVO(@Param("ew") Wrapper<HuishoujiluEntity> wrapper);
	
	HuishoujiluVO selectVO(@Param("ew") Wrapper<HuishoujiluEntity> wrapper);
	
	List<HuishoujiluView> selectListView(@Param("ew") Wrapper<HuishoujiluEntity> wrapper);

	List<HuishoujiluView> selectListView(Pagination page,@Param("ew") Wrapper<HuishoujiluEntity> wrapper);

	
	HuishoujiluView selectView(@Param("ew") Wrapper<HuishoujiluEntity> wrapper);
	

}
