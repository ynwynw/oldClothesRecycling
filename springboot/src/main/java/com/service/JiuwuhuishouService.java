package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JiuwuhuishouEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JiuwuhuishouVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JiuwuhuishouView;


/**
 * 旧物回收
 *
 * @author 
 * @email 
 * @date 2024-03-10 14:40:42
 */
public interface JiuwuhuishouService extends IService<JiuwuhuishouEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiuwuhuishouVO> selectListVO(Wrapper<JiuwuhuishouEntity> wrapper);
   	
   	JiuwuhuishouVO selectVO(@Param("ew") Wrapper<JiuwuhuishouEntity> wrapper);
   	
   	List<JiuwuhuishouView> selectListView(Wrapper<JiuwuhuishouEntity> wrapper);
   	
   	JiuwuhuishouView selectView(@Param("ew") Wrapper<JiuwuhuishouEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiuwuhuishouEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<JiuwuhuishouEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<JiuwuhuishouEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<JiuwuhuishouEntity> wrapper);



}

