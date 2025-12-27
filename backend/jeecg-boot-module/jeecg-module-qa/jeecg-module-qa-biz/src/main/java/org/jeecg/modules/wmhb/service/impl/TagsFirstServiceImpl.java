package org.jeecg.modules.wmhb.service.impl;

import org.jeecg.modules.wmhb.entity.TagsFirst;
import org.jeecg.modules.wmhb.repository.TagsFirstRepository;
import org.jeecg.modules.wmhb.service.ITagsFirstService;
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
public class TagsFirstServiceImpl implements ITagsFirstService {
    @Autowired
    private TagsFirstRepository tagsFirstRepository;

    @Override
    public Page<TagsFirst> getByPage(int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo-1, pageSize, Sort.by(Sort.Direction.DESC, "created"));
        return tagsFirstRepository.findAll(pageable);
    }

    @Override
    public List<TagsFirst> findByValue(String value){
        return tagsFirstRepository.findByValue(value);
    };
}
