package com.dao;

import com.entity.JiuwuhuishouEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JiuwuhuishouVO;
import com.entity.view.JiuwuhuishouView;


/**
 * 旧物回收
 * 
 * @author 
 * @email 
 * @date 2024-03-10 14:40:42
 */
public interface JiuwuhuishouDao extends BaseMapper<JiuwuhuishouEntity> {
	
	List<JiuwuhuishouVO> selectListVO(@Param("ew") Wrapper<JiuwuhuishouEntity> wrapper);
	
	JiuwuhuishouVO selectVO(@Param("ew") Wrapper<JiuwuhuishouEntity> wrapper);
	
	List<JiuwuhuishouView> selectListView(@Param("ew") Wrapper<JiuwuhuishouEntity> wrapper);

	List<JiuwuhuishouView> selectListView(Pagination page,@Param("ew") Wrapper<JiuwuhuishouEntity> wrapper);

	
	JiuwuhuishouView selectView(@Param("ew") Wrapper<JiuwuhuishouEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JiuwuhuishouEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JiuwuhuishouEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JiuwuhuishouEntity> wrapper);



}
