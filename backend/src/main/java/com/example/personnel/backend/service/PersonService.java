package com.example.personnel.backend.service;

import com.example.personnel.backend.common.PageResult;
import com.example.personnel.backend.entity.Person;
import com.example.personnel.backend.exception.BusinessException;
import com.example.personnel.backend.mapper.PersonMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 人员业务服务类
 * 处理人员相关的业务逻辑
 *
 * @author example
 * @since 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PersonService {

    private final PersonMapper personMapper;

    /**
     * 查询所有人员
     *
     * @return 人员列表
     */
    public List<Person> findAll() {
        log.info("查询所有人员信息");
        return personMapper.selectAll();
    }

    /**
     * 分页查询人员列表
     *
     * @param pageNum  页码
     * @param pageSize 每页大小
     * @return 分页结果
     */
    public PageResult<Person> findByPage(Integer pageNum, Integer pageSize) {
        log.info("分页查询人员列表, 页码: {}, 每页大小: {}", pageNum, pageSize);
        PageHelper.startPage(pageNum, pageSize);
        List<Person> list = personMapper.selectList();
        PageInfo<Person> pageInfo = new PageInfo<>(list);
        log.debug("分页查询结果: 总记录数: {}, 总页数: {}", pageInfo.getTotal(), pageInfo.getPages());
        return PageResult.of(pageInfo.getList(), pageInfo.getTotal(), pageNum, pageSize);
    }

    /**
     * 根据ID查询人员
     *
     * @param id 人员ID
     * @return 人员对象
     * @throws BusinessException 当人员不存在时抛出
     */
    public Person findById(Long id) {
        log.info("根据ID查询人员, ID: {}", id);
        if (id == null) {
            log.warn("查询人员时ID为空");
            throw new BusinessException("人员ID不能为空");
        }
        Person person = personMapper.selectById(id);
        if (person == null) {
            log.warn("人员不存在, ID: {}", id);
            throw new BusinessException("人员不存在");
        }
        log.debug("查询到人员信息: {}", person.getName());
        return person;
    }

    /**
     * 新增人员
     *
     * @param person 人员对象
     * @return 新增后的人员对象（包含ID）
     * @throws BusinessException 当参数校验失败时抛出
     */
    @Transactional(rollbackFor = Exception.class)
    public Person save(Person person) {
        log.info("新增人员, 姓名: {}", person.getName());
        // 参数校验
        validatePerson(person);
        // 检查姓名是否重复
        checkNameDuplicate(person.getName(), null);
        int result = personMapper.insert(person);
        if (result <= 0) {
            log.error("新增人员失败, 姓名: {}", person.getName());
            throw new BusinessException("新增人员失败");
        }
        log.info("新增人员成功, ID: {}", person.getId());
        return person;
    }

    /**
     * 更新人员信息
     *
     * @param id     人员ID
     * @param person 人员对象
     * @return 更新后的人员对象
     * @throws BusinessException 当人员不存在或参数校验失败时抛出
     */
    @Transactional(rollbackFor = Exception.class)
    public Person update(Long id, Person person) {
        log.info("更新人员信息, ID: {}", id);
        if (id == null) {
            log.warn("更新人员时ID为空");
            throw new BusinessException("人员ID不能为空");
        }
        // 检查人员是否存在
        Person existing = personMapper.selectById(id);
        if (existing == null) {
            log.warn("更新失败，人员不存在, ID: {}", id);
            throw new BusinessException("人员不存在");
        }
        // 参数校验
        validatePerson(person);
        // 检查姓名是否重复（排除自己）
        checkNameDuplicate(person.getName(), id);
        // 设置ID
        person.setId(id);
        int result = personMapper.update(person);
        if (result <= 0) {
            log.error("更新人员失败, ID: {}", id);
            throw new BusinessException("更新人员失败");
        }
        log.info("更新人员成功, ID: {}", id);
        return personMapper.selectById(id);
    }

    /**
     * 根据ID删除人员
     *
     * @param id 人员ID
     * @throws BusinessException 当人员不存在时抛出
     */
    @Transactional(rollbackFor = Exception.class)
    public void deleteById(Long id) {
        log.info("删除人员, ID: {}", id);
        if (id == null) {
            log.warn("删除人员时ID为空");
            throw new BusinessException("人员ID不能为空");
        }
        // 检查人员是否存在
        Person existing = personMapper.selectById(id);
        if (existing == null) {
            log.warn("删除失败，人员不存在, ID: {}", id);
            throw new BusinessException("人员不存在");
        }
        int result = personMapper.deleteById(id);
        if (result <= 0) {
            log.error("删除人员失败, ID: {}", id);
            throw new BusinessException("删除人员失败");
        }
        log.info("删除人员成功, ID: {}", id);
    }

    /**
     * 根据关键字搜索人员
     *
     * @param keyword 搜索关键字
     * @return 人员列表
     */
    public List<Person> search(String keyword) {
        log.info("搜索人员, 关键字: {}", keyword);
        if (!StringUtils.hasText(keyword)) {
            log.debug("搜索关键字为空，返回所有人员");
            return personMapper.selectAll();
        }
        List<Person> result = personMapper.searchByKeyword(keyword.trim());
        log.debug("搜索结果: 找到 {} 条记录", result.size());
        return result;
    }

    /**
     * 参数校验
     *
     * @param person 人员对象
     * @throws BusinessException 当参数校验失败时抛出
     */
    private void validatePerson(Person person) {
        if (person == null) {
            throw new BusinessException("人员信息不能为空");
        }
        if (!StringUtils.hasText(person.getName())) {
            throw new BusinessException("姓名不能为空");
        }
        if (person.getName().length() > 50) {
            throw new BusinessException("姓名长度不能超过50个字符");
        }
        if (StringUtils.hasText(person.getEmail()) && person.getEmail().length() > 100) {
            throw new BusinessException("邮箱长度不能超过100个字符");
        }
        if (StringUtils.hasText(person.getPhone()) && person.getPhone().length() > 20) {
            throw new BusinessException("电话长度不能超过20个字符");
        }
    }

    /**
     * 检查姓名是否重复
     *
     * @param name 姓名
     * @param id   当前人员ID（更新时使用，新增时传null）
     * @throws BusinessException 当姓名重复时抛出
     */
    private void checkNameDuplicate(String name, Long id) {
        // 这里可以根据实际需求实现重复检查逻辑
        // 暂时简化处理
    }
}
