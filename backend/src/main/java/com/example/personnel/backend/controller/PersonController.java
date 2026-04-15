package com.example.personnel.backend.controller;

import com.example.personnel.backend.common.PageResult;
import com.example.personnel.backend.common.Result;
import com.example.personnel.backend.entity.Person;
import com.example.personnel.backend.service.PersonService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 人员信息控制器
 * 提供人员管理的RESTful API接口
 */
@RestController
@RequestMapping("/api/persons")
@CrossOrigin(origins = "*")
public class PersonController {

    private static final Logger logger = LoggerFactory.getLogger(PersonController.class);

    @Autowired
    private PersonService personService;

    /**
     * 分页查询人员列表
     * @param page 页码（从0开始）
     * @param size 每页大小
     * @return 分页结果
     */
    @GetMapping
    public Result<PageResult<Person>> getAllPersons(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        logger.info("收到分页查询请求: page={}, size={}", page, size);
        PageResult<Person> pageResult = personService.findByPage(page, size);
        return Result.success(pageResult);
    }

    /**
     * 查询所有人员列表（不分页）
     * @return 人员列表
     */
    @GetMapping("/list")
    public Result<List<Person>> getAllPersonsList() {
        logger.info("收到查询所有人员请求");
        List<Person> persons = personService.findAll();
        return Result.success(persons);
    }

    /**
     * 根据ID查询人员信息
     * @param id 人员ID
     * @return 人员信息
     */
    @GetMapping("/{id}")
    public Result<Person> getPersonById(@PathVariable Long id) {
        logger.info("收到根据ID查询请求: id={}", id);
        Person person = personService.findById(id);
        if (person == null) {
            return Result.error(404, "人员不存在");
        }
        return Result.success(person);
    }

    /**
     * 新增人员信息
     * @param person 人员信息
     * @return 保存后的人员信息
     */
    @PostMapping
    public Result<Person> createPerson(@RequestBody Person person) {
        logger.info("收到新增人员请求: name={}", person.getName());
        Person saved = personService.save(person);
        return Result.success("新增成功", saved);
    }

    /**
     * 更新人员信息
     * @param id 人员ID
     * @param person 更新的人员信息
     * @return 更新后的人员信息
     */
    @PutMapping("/{id}")
    public Result<Person> updatePerson(@PathVariable Long id, @RequestBody Person person) {
        logger.info("收到更新人员请求: id={}", id);
        Person updated = personService.update(id, person);
        return Result.success("更新成功", updated);
    }

    /**
     * 删除人员信息
     * @param id 人员ID
     * @return 操作结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> deletePerson(@PathVariable Long id) {
        logger.info("收到删除人员请求: id={}", id);
        personService.deleteById(id);
        return Result.success("删除成功", null);
    }

    /**
     * 根据关键字搜索人员
     * @param keyword 搜索关键字
     * @return 匹配的人员列表
     */
    @GetMapping("/search")
    public Result<List<Person>> searchPersons(@RequestParam String keyword) {
        logger.info("收到搜索请求: keyword={}", keyword);
        List<Person> persons = personService.search(keyword);
        return Result.success(persons);
    }
}
