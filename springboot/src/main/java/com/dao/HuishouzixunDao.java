package com.dao;

import com.entity.HuishouzixunEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.HuishouzixunVO;
import com.entity.view.HuishouzixunView;


/**
 * 回收咨询
 * 
 * @author 
 * @email 
 * @date 2024-03-10 14:40:42
 */
public interface HuishouzixunDao extends BaseMapper<HuishouzixunEntity> {
	
	List<HuishouzixunVO> selectListVO(@Param("ew") Wrapper<HuishouzixunEntity> wrapper);
	
	HuishouzixunVO selectVO(@Param("ew") Wrapper<HuishouzixunEntity> wrapper);
	
	List<HuishouzixunView> selectListView(@Param("ew") Wrapper<HuishouzixunEntity> wrapper);

	List<HuishouzixunView> selectListView(Pagination page,@Param("ew") Wrapper<HuishouzixunEntity> wrapper);

	
	HuishouzixunView selectView(@Param("ew") Wrapper<HuishouzixunEntity> wrapper);
	

}
