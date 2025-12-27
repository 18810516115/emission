package org.jeecg.modules.wmhb.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.wmhb.entity.PictureList;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 拍照数据
 * @Author: jeecg-boot
 * @Date:   2025-11-05
 * @Version: V1.0
 */
public interface PictureMapper extends BaseMapper<PictureList> {
    /**
     * 获取拍照数据
     * @param ticketNo
     * @return
     */
    public List<PictureList> findByTicketNo(String ticketNo);

}
