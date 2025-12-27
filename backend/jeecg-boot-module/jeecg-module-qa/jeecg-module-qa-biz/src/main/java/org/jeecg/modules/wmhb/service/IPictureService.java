package org.jeecg.modules.wmhb.service;

import org.jeecg.modules.wmhb.entity.PictureList;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * @Description: 拍照数据（托利多）
 * @Author: jeecg-boot
 * @Date:   2025-11-05
 * @Version: V1.0
 */
public interface IPictureService extends IService<PictureList> {
    /**
     * 获取拍照数据
     * @param ticketNo
     * @return
     */
    public List<PictureList> findByTicketNo(String ticketNo);

}
