package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.HuishoujiluEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.HuishoujiluVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.HuishoujiluView;


/**
 * 回收记录
 *
 * @author 
 * @email 
 * @date 2024-03-10 14:40:42
 */
public interface HuishoujiluService extends IService<HuishoujiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HuishoujiluVO> selectListVO(Wrapper<HuishoujiluEntity> wrapper);
   	
   	HuishoujiluVO selectVO(@Param("ew") Wrapper<HuishoujiluEntity> wrapper);
   	
   	List<HuishoujiluView> selectListView(Wrapper<HuishoujiluEntity> wrapper);
   	
   	HuishoujiluView selectView(@Param("ew") Wrapper<HuishoujiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<HuishoujiluEntity> wrapper);

   	

}

