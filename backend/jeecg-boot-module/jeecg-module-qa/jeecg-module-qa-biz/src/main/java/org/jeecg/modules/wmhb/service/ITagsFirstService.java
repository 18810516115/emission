package org.jeecg.modules.wmhb.service;

import org.jeecg.modules.wmhb.entity.Historian;
import org.jeecg.modules.wmhb.entity.TagsFirst;
import org.springframework.data.domain.Page;
import java.util.List;
import java.util.Date;

public interface ITagsFirstService {
    Page<TagsFirst> getByPage(int pageNo, int pageSize);

    public List<TagsFirst> findByValue(String value);
}
