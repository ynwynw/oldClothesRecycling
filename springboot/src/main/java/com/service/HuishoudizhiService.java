package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.HuishoudizhiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.HuishoudizhiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.HuishoudizhiView;


/**
 * 回收地址
 *
 * @author 
 * @email 
 * @date 2024-03-10 14:40:43
 */
public interface HuishoudizhiService extends IService<HuishoudizhiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HuishoudizhiVO> selectListVO(Wrapper<HuishoudizhiEntity> wrapper);
   	
   	HuishoudizhiVO selectVO(@Param("ew") Wrapper<HuishoudizhiEntity> wrapper);
   	
   	List<HuishoudizhiView> selectListView(Wrapper<HuishoudizhiEntity> wrapper);
   	
   	HuishoudizhiView selectView(@Param("ew") Wrapper<HuishoudizhiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<HuishoudizhiEntity> wrapper);

   	

}

