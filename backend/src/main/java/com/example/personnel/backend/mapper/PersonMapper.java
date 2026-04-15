package com.example.personnel.backend.mapper;

import com.example.personnel.backend.entity.Person;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 人员信息数据访问层接口
 * 基于MyBatis实现数据库操作
 */
@Mapper
public interface PersonMapper {

    /**
     * 查询所有人员信息
     * @return 人员列表
     */
    List<Person> findAll();

    /**
     * 根据ID查询人员信息
     * @param id 人员ID
     * @return 人员信息
     */
    Person findById(@Param("id") Long id);

    /**
     * 插入人员信息
     * @param person 人员实体
     * @return 影响行数
     */
    int insert(Person person);

    /**
     * 更新人员信息
     * @param person 人员实体
     * @return 影响行数
     */
    int update(Person person);

    /**
     * 根据ID删除人员信息
     * @param id 人员ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Long id);

    /**
     * 统计人员总数
     * @return 总数
     */
    long count();

    /**
     * 分页查询人员信息
     * @param offset 偏移量
     * @param size 每页大小
     * @return 人员列表
     */
    List<Person> findByPage(@Param("offset") int offset, @Param("size") int size);

    /**
     * 根据关键字搜索人员
     * @param keyword 搜索关键字
     * @return 人员列表
     */
    List<Person> search(@Param("keyword") String keyword);
}
