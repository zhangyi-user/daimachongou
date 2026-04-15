package com.example.personnel.backend.service;

import com.example.personnel.backend.entity.Person;
import com.example.personnel.backend.mapper.PersonMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PersonService {

    private static final Logger log = LoggerFactory.getLogger(PersonService.class);

    @Autowired
    private PersonMapper personMapper;

    public List<Person> findAll() {
        log.info("查询所有人员信息");
        return personMapper.findAll();
    }

    public PageInfo<Person> findAll(int page, int size) {
        log.info("分页查询人员信息，页码：{}，每页数量：{}", page, size);
        PageHelper.startPage(page + 1, size);
        List<Person> list = personMapper.findByPage();
        return new PageInfo<>(list);
    }

    public Person findById(Long id) {
        log.info("根据ID查询人员信息，ID：{}", id);
        return personMapper.findById(id);
    }

    @Transactional
    public Person save(Person person) {
        log.info("新增人员信息：{}", person.getName());
        personMapper.insert(person);
        return personMapper.findById(person.getId());
    }

    @Transactional
    public Person update(Long id, Person person) {
        log.info("更新人员信息，ID：{}", id);
        Person existing = personMapper.findById(id);
        if (existing != null) {
            person.setId(id);
            personMapper.update(person);
            return personMapper.findById(id);
        }
        log.warn("更新失败，未找到ID为{}的人员信息", id);
        return null;
    }

    @Transactional
    public boolean deleteById(Long id) {
        log.info("删除人员信息，ID：{}", id);
        Person existing = personMapper.findById(id);
        if (existing != null) {
            personMapper.deleteById(id);
            return true;
        }
        log.warn("删除失败，未找到ID为{}的人员信息", id);
        return false;
    }

    public List<Person> search(String keyword) {
        log.info("搜索人员信息，关键词：{}", keyword);
        return personMapper.search(keyword);
    }
}
