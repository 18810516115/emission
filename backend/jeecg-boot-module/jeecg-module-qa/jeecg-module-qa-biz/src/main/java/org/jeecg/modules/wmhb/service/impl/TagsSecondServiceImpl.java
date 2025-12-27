package org.jeecg.modules.wmhb.service.impl;

import org.jeecg.modules.wmhb.entity.TagsSecond;
import org.jeecg.modules.wmhb.repository.TagsSecondRepository;
import org.jeecg.modules.wmhb.service.ITagsSecondService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Service
public class TagsSecondServiceImpl implements ITagsSecondService {
    @Autowired
    private TagsSecondRepository tagsSecondRepository;

    @Override
    public Page<TagsSecond> getByPage(int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo-1, pageSize, Sort.by(Sort.Direction.DESC, "created"));
        return tagsSecondRepository.findAll(pageable);
    }

    @Override
    public List<TagsSecond> findByValue(String value){
        return tagsSecondRepository.findByValue(value);
    };
}
