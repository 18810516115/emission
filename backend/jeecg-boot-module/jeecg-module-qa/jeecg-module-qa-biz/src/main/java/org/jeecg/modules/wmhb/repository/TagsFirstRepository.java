package org.jeecg.modules.wmhb.repository;

import org.jeecg.modules.wmhb.entity.TagsFirst;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Date;

@Repository
public interface TagsFirstRepository extends MongoRepository<TagsFirst, String> {
    /**
     * 接口方法命名规范 自动解析查询逻辑
     * 方法名规则：findBy{Field} 表示根据 {Field} 字段查询
     * @param value
     * @return
     */
    List<TagsFirst> findByValue(String value);
}
