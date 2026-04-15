package com.example.personnel.backend.mapper;

import com.example.personnel.backend.entity.Person;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PersonMapper {

    List<Person> findAll();

    Person findById(@Param("id") Long id);

    List<Person> findByPage();

    int insert(Person person);

    int update(Person person);

    int deleteById(@Param("id") Long id);

    List<Person> search(@Param("keyword") String keyword);

    Long countAll();
}
