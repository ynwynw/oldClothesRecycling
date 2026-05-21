package com.dao;

import com.entity.LipinleixingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.LipinleixingVO;
import com.entity.view.LipinleixingView;


/**
 * 礼品类型
 * 
 * @author 
 * @email 
 * @date 2024-03-10 14:40:42
 */
public interface LipinleixingDao extends BaseMapper<LipinleixingEntity> {
	
	List<LipinleixingVO> selectListVO(@Param("ew") Wrapper<LipinleixingEntity> wrapper);
	
	LipinleixingVO selectVO(@Param("ew") Wrapper<LipinleixingEntity> wrapper);
	
	List<LipinleixingView> selectListView(@Param("ew") Wrapper<LipinleixingEntity> wrapper);

	List<LipinleixingView> selectListView(Pagination page,@Param("ew") Wrapper<LipinleixingEntity> wrapper);

	
	LipinleixingView selectView(@Param("ew") Wrapper<LipinleixingEntity> wrapper);
	

}
