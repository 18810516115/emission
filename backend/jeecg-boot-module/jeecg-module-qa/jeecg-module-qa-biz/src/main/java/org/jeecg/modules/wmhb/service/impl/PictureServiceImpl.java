package org.jeecg.modules.wmhb.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.commons.lang.StringUtils;
import org.jeecg.modules.wmhb.entity.PictureList;
import org.jeecg.modules.wmhb.mapper.PictureMapper;
import org.jeecg.modules.wmhb.service.IPictureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

/**
 * @Description: 拍照数据
 * @Author: jeecg-boot
 * @Date:   2025-11-05
 * @Version: V1.0
 */
@Service
@DS("mssql-weight")
public class PictureServiceImpl extends ServiceImpl<PictureMapper, PictureList> implements IPictureService {

    @Override
    public List<PictureList> findByTicketNo(String ticketNo){
        return baseMapper.findByTicketNo(ticketNo);
    };
}
