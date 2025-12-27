package org.jeecg.modules.wmhb.repository;

import org.jeecg.modules.wmhb.DTO.res.FactoryGroupResDTO;
import org.jeecg.modules.wmhb.entity.Historian;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Date;

@Repository
public interface HistorianRepository extends MongoRepository<Historian, String> {

    /**
     * 接口方法命名规范 自动解析查询逻辑
     * 方法名规则：findBy{Field} 表示根据 {Field} 字段查询
     * @param tagName
     * @return
     */
    List<Historian> findByTagName(String tagName);

    // 根据名称查询，结合分页
    Page<Historian> findByTagName(String tagName, Pageable pageable);

    // 查询，结合分页
    Page<Historian> findByTagNameAndDatetimeBetween(String tagName, Date startTime, Date endTime, Pageable pageable);

    // 查询，结合分页
    Page<Historian> findByDatetimeBetween(Date startTime, Date endTime, Pageable pageable);

    // 根据状态集合查询
    List<Historian> findByTagNameIn(List<String> tagNames);

    // 根据状态集合查询，结合分页
    Page<Historian> findByTagNameIn(List<String> tagNames, Pageable pageable);

    // 根据 status 在集合中且 value 大于指定值查询
    List<Historian> findByTagNameInAndValueGreaterThan(List<String> tagNames, Double value);

    /**
     * 支持分页的版本
     * 前缀：find...By（或 read...By, query...By 等）
     * 条件部分：StatusInAndValueGreaterThan，有多个条件通过 And 或 Or连接组成。
     * GreaterThan LessThan Between Like IsNull IsNotNull
     */
    Page<Historian> findByTagNameInAndValueGreaterThan(List<String> tagNames, Double value, Pageable pageable);

    /**
     * 方法名规范：findBy[Field1]And[Field2Between]
     * 参数顺序：String tagName 对应 tagName，Date startTime 和 Date endTime 对应 Between 的范围
     * @param tagName
     * @param startTime
     * @param endTime
     * @return
     */
    List<Historian> findByTagNameAndDatetimeBetween(String tagName, Date startTime, Date endTime);

    // 或者使用 @Query 注解显式定义查询（更灵活）
    @Query(value = "{'tagName' : ?0, 'datetime' : { $gte: ?1, $lte: ?2 }}", sort = "{'datetime': 1}")
    List<Historian> findByTagNameAndDatetimeRange(String tagName, Date startTime, Date endTime);

    @Aggregation(pipeline = {
            "{ $match: { 'devname': ?0 } }", // 添加查询条件
            "{ $sort: { 'datetime': -1 } }", // 按时间戳降序排序
            "{ $group: { _id: { tag_name: '$tag_name', boiler_no: '$boiler_no' }, latestRecord: { $first: '$$ROOT' } } }", // 按 tag_name 分组并取第一个记录
            "{ $replaceRoot: { newRoot: '$latestRecord' } }", // 替换根文档为最新的记录
            "{ $project: { _id: 0, tag_name: 1, cn_name: 1, value: 1, datetime: 1, boiler_no: 1, group_name: 1, devname: 1 } }" // 投影字段
    })
    List<Historian> findLatestByTagNameWithCondition(String devname);

    /**
     * 查询一个月以前的数据
     * @param monthBefore
     * @param pageable
     * @return
     */
    List<Historian> findByDatetimeBefore(Date monthBefore, Pageable pageable);
}
