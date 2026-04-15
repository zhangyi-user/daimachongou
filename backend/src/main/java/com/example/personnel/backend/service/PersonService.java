package com.example.personnel.backend.service;

import com.example.personnel.backend.common.PageResult;
import com.example.personnel.backend.entity.Person;
import com.example.personnel.backend.exception.BusinessException;
import com.example.personnel.backend.mapper.PersonMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 人员信息业务逻辑层
 * 处理人员管理的核心业务逻辑
 */
@Service
public class PersonService {

    private static final Logger logger = LoggerFactory.getLogger(PersonService.class);

    @Autowired
    private PersonMapper personMapper;

    /**
     * 查询所有人员信息
     * @return 人员列表
     */
    public List<Person> findAll() {
        logger.debug("查询所有人员信息");
        List<Person> persons = personMapper.findAll();
        logger.debug("查询到 {} 条人员记录", persons.size());
        return persons;
    }

    /**
     * 分页查询人员信息
     * @param page 页码（从0开始）
     * @param size 每页大小
     * @return 分页结果
     */
    public PageResult<Person> findByPage(int page, int size) {
        logger.debug("分页查询人员信息: page={}, size={}", page, size);
        
        int offset = page * size;
        List<Person> content = personMapper.findByPage(offset, size);
        long totalElements = personMapper.count();
        int totalPages = (int) Math.ceil((double) totalElements / size);
        
        logger.debug("分页查询结果: 总记录数={}, 总页数={}", totalElements, totalPages);
        
        return new PageResult<>(content, totalElements, totalPages, page, size);
    }

    /**
     * 根据ID查询人员信息
     * @param id 人员ID
     * @return 人员信息
     */
    public Person findById(Long id) {
        logger.debug("根据ID查询人员: id={}", id);
        if (id == null) {
            throw new BusinessException(400, "人员ID不能为空");
        }
        Person person = personMapper.findById(id);
        if (person == null) {
            logger.warn("未找到ID为 {} 的人员", id);
        }
        return person;
    }

    /**
     * 新增人员信息
     * @param person 人员信息
     * @return 保存后的人员信息
     */
    @Transactional
    public Person save(Person person) {
        logger.info("新增人员信息: name={}", person.getName());
        
        validatePerson(person);
        
        int result = personMapper.insert(person);
        if (result > 0) {
            logger.info("人员新增成功: id={}", person.getId());
            return person;
        } else {
            logger.error("人员新增失败: name={}", person.getName());
            throw new BusinessException("人员新增失败");
        }
    }

    /**
     * 更新人员信息
     * @param id 人员ID
     * @param person 更新的人员信息
     * @return 更新后的人员信息
     */
    @Transactional
    public Person update(Long id, Person person) {
        logger.info("更新人员信息: id={}", id);
        
        if (id == null) {
            throw new BusinessException(400, "人员ID不能为空");
        }
        
        Person existing = personMapper.findById(id);
        if (existing == null) {
            logger.warn("未找到ID为 {} 的人员，无法更新", id);
            throw new BusinessException(404, "人员不存在");
        }
        
        person.setId(id);
        int result = personMapper.update(person);
        
        if (result > 0) {
            logger.info("人员更新成功: id={}", id);
            return personMapper.findById(id);
        } else {
            logger.error("人员更新失败: id={}", id);
            throw new BusinessException("人员更新失败");
        }
    }

    /**
     * 删除人员信息
     * @param id 人员ID
     */
    @Transactional
    public void deleteById(Long id) {
        logger.info("删除人员信息: id={}", id);
        
        if (id == null) {
            throw new BusinessException(400, "人员ID不能为空");
        }
        
        Person existing = personMapper.findById(id);
        if (existing == null) {
            logger.warn("未找到ID为 {} 的人员，无法删除", id);
            throw new BusinessException(404, "人员不存在");
        }
        
        int result = personMapper.deleteById(id);
        if (result > 0) {
            logger.info("人员删除成功: id={}", id);
        } else {
            logger.error("人员删除失败: id={}", id);
            throw new BusinessException("人员删除失败");
        }
    }

    /**
     * 根据关键字搜索人员
     * @param keyword 搜索关键字
     * @return 匹配的人员列表
     */
    public List<Person> search(String keyword) {
        logger.debug("搜索人员: keyword={}", keyword);
        
        if (keyword == null || keyword.trim().isEmpty()) {
            logger.warn("搜索关键字为空，返回所有人员");
            return findAll();
        }
        
        List<Person> persons = personMapper.search(keyword.trim());
        logger.debug("搜索到 {} 条匹配记录", persons.size());
        return persons;
    }

    /**
     * 验证人员信息
     * @param person 人员信息
     */
    private void validatePerson(Person person) {
        if (person.getName() == null || person.getName().trim().isEmpty()) {
            throw new BusinessException(400, "姓名不能为空");
        }
        if (person.getName().length() > 50) {
            throw new BusinessException(400, "姓名长度不能超过50个字符");
        }
    }
}
