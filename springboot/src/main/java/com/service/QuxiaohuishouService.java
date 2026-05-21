package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.QuxiaohuishouEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.QuxiaohuishouVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.QuxiaohuishouView;


/**
 * 取消回收
 *
 * @author 
 * @email 
 * @date 2024-03-10 14:40:42
 */
public interface QuxiaohuishouService extends IService<QuxiaohuishouEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<QuxiaohuishouVO> selectListVO(Wrapper<QuxiaohuishouEntity> wrapper);
   	
   	QuxiaohuishouVO selectVO(@Param("ew") Wrapper<QuxiaohuishouEntity> wrapper);
   	
   	List<QuxiaohuishouView> selectListView(Wrapper<QuxiaohuishouEntity> wrapper);
   	
   	QuxiaohuishouView selectView(@Param("ew") Wrapper<QuxiaohuishouEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<QuxiaohuishouEntity> wrapper);

   	

}

