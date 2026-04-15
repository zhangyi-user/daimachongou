package com.example.personnel.backend.controller;

import com.example.personnel.backend.common.Result;
import com.example.personnel.backend.entity.Person;
import com.example.personnel.backend.service.PersonService;
import com.github.pagehelper.PageInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/persons")
@CrossOrigin(origins = "*")
public class PersonController {

    private static final Logger log = LoggerFactory.getLogger(PersonController.class);

    @Autowired
    private PersonService personService;

    @GetMapping
    public Result<Map<String, Object>> getAllPersons(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        log.info("分页查询人员列表，页码：{}，每页数量：{}", page, size);
        PageInfo<Person> pageInfo = personService.findAll(page, size);
        
        Map<String, Object> response = new HashMap<>();
        response.put("content", pageInfo.getList());
        response.put("totalElements", pageInfo.getTotal());
        response.put("totalPages", pageInfo.getPages());
        response.put("currentPage", page);
        response.put("size", pageInfo.getPageSize());
        
        return Result.success("查询成功", response);
    }

    @GetMapping("/list")
    public Result<List<Person>> getAllPersonsList() {
        log.info("查询所有人员列表");
        List<Person> list = personService.findAll();
        return Result.success("查询成功", list);
    }

    @GetMapping("/{id}")
    public Result<Person> getPersonById(@PathVariable Long id) {
        log.info("查询人员详情，ID：{}", id);
        Person person = personService.findById(id);
        if (person != null) {
            return Result.success("查询成功", person);
        }
        return Result.error(404, "未找到该人员信息");
    }

    @PostMapping
    public Result<Person> createPerson(@RequestBody Person person) {
        log.info("新增人员信息：{}", person.getName());
        Person saved = personService.save(person);
        return Result.success("新增成功", saved);
    }

    @PutMapping("/{id}")
    public Result<Person> updatePerson(@PathVariable Long id, @RequestBody Person person) {
        log.info("更新人员信息，ID：{}", id);
        Person updated = personService.update(id, person);
        if (updated != null) {
            return Result.success("更新成功", updated);
        }
        return Result.error(404, "未找到该人员信息");
    }

    @DeleteMapping("/{id}")
    public Result<Map<String, String>> deletePerson(@PathVariable Long id) {
        log.info("删除人员信息，ID：{}", id);
        boolean deleted = personService.deleteById(id);
        if (deleted) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "删除成功");
            return Result.success(response);
        }
        return Result.error(404, "未找到该人员信息");
    }

    @GetMapping("/search")
    public Result<List<Person>> searchPersons(@RequestParam String keyword) {
        log.info("搜索人员信息，关键词：{}", keyword);
        List<Person> list = personService.search(keyword);
        return Result.success("搜索成功", list);
    }
}
