package com.example.personnel.backend.mapper;

import com.example.personnel.backend.entity.Person;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 人员数据访问接口
 * 定义人员相关的数据库操作方法
 *
 * @author example
 * @since 1.0.0
 */
@Mapper
public interface PersonMapper {

    /**
     * 根据ID查询人员
     *
     * @param id 人员ID
     * @return 人员对象
     */
    Person selectById(@Param("id") Long id);

    /**
     * 查询所有人员
     *
     * @return 人员列表
     */
    List<Person> selectAll();

    /**
     * 分页查询人员列表
     *
     * @return 人员列表
     */
    List<Person> selectList();

    /**
     * 查询总记录数
     *
     * @return 总记录数
     */
    Long selectCount();

    /**
     * 根据条件搜索人员
     *
     * @param keyword 搜索关键字
     * @return 人员列表
     */
    List<Person> searchByKeyword(@Param("keyword") String keyword);

    /**
     * 新增人员
     *
     * @param person 人员对象
     * @return 影响行数
     */
    int insert(Person person);

    /**
     * 更新人员信息
     *
     * @param person 人员对象
     * @return 影响行数
     */
    int update(Person person);

    /**
     * 根据ID删除人员
     *
     * @param id 人员ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Long id);

    /**
     * 批量删除人员
     *
     * @param ids 人员ID列表
     * @return 影响行数
     */
    int batchDelete(@Param("ids") List<Long> ids);
}
