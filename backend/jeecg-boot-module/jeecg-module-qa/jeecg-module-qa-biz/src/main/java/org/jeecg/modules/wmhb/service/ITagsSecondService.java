package org.jeecg.modules.wmhb.service;

import org.jeecg.modules.wmhb.entity.TagsSecond;
import org.springframework.data.domain.Page;
import java.util.List;
import java.util.Date;

public interface ITagsSecondService {
    Page<TagsSecond> getByPage(int pageNo, int pageSize);

    public List<TagsSecond> findByValue(String value);
}
