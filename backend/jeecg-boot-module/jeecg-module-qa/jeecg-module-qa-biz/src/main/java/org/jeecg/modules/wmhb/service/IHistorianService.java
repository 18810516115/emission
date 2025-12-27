package org.jeecg.modules.wmhb.service;

import org.jeecg.modules.wmhb.DTO.res.FactoryGroupResDTO;
import org.jeecg.modules.wmhb.entity.Historian;
import org.springframework.data.domain.Page;
import java.util.List;
import java.util.Date;

public interface IHistorianService {
    Page<Historian> getByPage(Historian historian, int pageNo, int pageSize);

    Page<Historian> findPageByTagNameAndDatetimeBetween(Historian historian, int pageNo, int pageSize);

    // 添加
    Historian add(Historian historian);

    // 根据名称查找
    List<Historian> findByTagName(String tagName);

    // 根据名称查找
    Page<Historian> findByTagNameWithPage(String tagName, Integer pageNo, Integer pageSize);

    // 根据多个状态查询订单
    List<Historian> getByTagNameIn(List<String> tagNames);

    Page<Historian> getByTagNameInWithPage(List<String> tagNames, Integer pageNo, Integer pageSize);

    // 查询状态为 PENDING 或 COMPLETED 且金额大于 100
    List<Historian> findByTagNameInAndValueGreaterThan();

    // 分页查询示例
    Page<Historian> findByTagNameInAndValueGreaterThan(Integer pageNo, Integer pageSize);

    // 更新
    Historian updateById(Historian historianNew);

    // 删除
    void deleteById(String id);

    // 获取所有
    List<Historian> getAll();

    List<Historian> findByTagNameAndDatetimeBetween(String tagName, Date startTime, Date endTime);

    /**
     * 按tag_name分组
     * @param factory
     * @return
     */
    List<Historian> findLatestByTagName(String factory);

    List<Historian> findByDatetimeBefore(Date date);
}
