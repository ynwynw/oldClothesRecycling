package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.LipinleixingEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.LipinleixingVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.LipinleixingView;


/**
 * 礼品类型
 *
 * @author 
 * @email 
 * @date 2024-03-10 14:40:42
 */
public interface LipinleixingService extends IService<LipinleixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<LipinleixingVO> selectListVO(Wrapper<LipinleixingEntity> wrapper);
   	
   	LipinleixingVO selectVO(@Param("ew") Wrapper<LipinleixingEntity> wrapper);
   	
   	List<LipinleixingView> selectListView(Wrapper<LipinleixingEntity> wrapper);
   	
   	LipinleixingView selectView(@Param("ew") Wrapper<LipinleixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<LipinleixingEntity> wrapper);

   	

}

