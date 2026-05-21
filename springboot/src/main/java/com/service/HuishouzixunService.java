package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.HuishouzixunEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.HuishouzixunVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.HuishouzixunView;


/**
 * 回收咨询
 *
 * @author 
 * @email 
 * @date 2024-03-10 14:40:42
 */
public interface HuishouzixunService extends IService<HuishouzixunEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HuishouzixunVO> selectListVO(Wrapper<HuishouzixunEntity> wrapper);
   	
   	HuishouzixunVO selectVO(@Param("ew") Wrapper<HuishouzixunEntity> wrapper);
   	
   	List<HuishouzixunView> selectListView(Wrapper<HuishouzixunEntity> wrapper);
   	
   	HuishouzixunView selectView(@Param("ew") Wrapper<HuishouzixunEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<HuishouzixunEntity> wrapper);

   	

}

