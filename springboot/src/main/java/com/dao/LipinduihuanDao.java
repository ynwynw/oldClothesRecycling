package com.dao;

import com.entity.LipinduihuanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.LipinduihuanVO;
import com.entity.view.LipinduihuanView;


/**
 * 礼品兑换
 * 
 * @author 
 * @email 
 * @date 2024-03-10 14:40:42
 */
public interface LipinduihuanDao extends BaseMapper<LipinduihuanEntity> {
	
	List<LipinduihuanVO> selectListVO(@Param("ew") Wrapper<LipinduihuanEntity> wrapper);
	
	LipinduihuanVO selectVO(@Param("ew") Wrapper<LipinduihuanEntity> wrapper);
	
	List<LipinduihuanView> selectListView(@Param("ew") Wrapper<LipinduihuanEntity> wrapper);

	List<LipinduihuanView> selectListView(Pagination page,@Param("ew") Wrapper<LipinduihuanEntity> wrapper);

	
	LipinduihuanView selectView(@Param("ew") Wrapper<LipinduihuanEntity> wrapper);
	

}
