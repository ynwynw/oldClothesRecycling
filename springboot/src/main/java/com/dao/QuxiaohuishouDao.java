package com.dao;

import com.entity.QuxiaohuishouEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.QuxiaohuishouVO;
import com.entity.view.QuxiaohuishouView;


/**
 * 取消回收
 * 
 * @author 
 * @email 
 * @date 2024-03-10 14:40:42
 */
public interface QuxiaohuishouDao extends BaseMapper<QuxiaohuishouEntity> {
	
	List<QuxiaohuishouVO> selectListVO(@Param("ew") Wrapper<QuxiaohuishouEntity> wrapper);
	
	QuxiaohuishouVO selectVO(@Param("ew") Wrapper<QuxiaohuishouEntity> wrapper);
	
	List<QuxiaohuishouView> selectListView(@Param("ew") Wrapper<QuxiaohuishouEntity> wrapper);

	List<QuxiaohuishouView> selectListView(Pagination page,@Param("ew") Wrapper<QuxiaohuishouEntity> wrapper);

	
	QuxiaohuishouView selectView(@Param("ew") Wrapper<QuxiaohuishouEntity> wrapper);
	

}
