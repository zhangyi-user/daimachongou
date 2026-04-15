package com.example.personnel.backend.controller;

import com.example.personnel.backend.common.PageResult;
import com.example.personnel.backend.common.Result;
import com.example.personnel.backend.entity.Person;
import com.example.personnel.backend.service.PersonService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 人员管理控制器
 * 处理人员相关的HTTP请求
 *
 * @author example
 * @since 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/api/persons")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PersonController {

    private final PersonService personService;

    /**
     * 分页查询人员列表
     *
     * @param page    页码，默认0
     * @param size    每页大小，默认10
     * @param sortBy  排序字段，默认id
     * @param sortDir 排序方向，默认desc
     * @return 分页结果
     */
    @GetMapping
    public Result<Map<String, Object>> getAllPersons(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        log.info("收到分页查询人员列表请求, page: {}, size: {}", page, size);
        // 转换页码（前端从0开始，数据库从1开始）
        int pageNum = page + 1;
        PageResult<Person> pageResult = personService.findByPage(pageNum, size);
        Map<String, Object> response = new HashMap<>();
        response.put("content", pageResult.getList());
        response.put("totalElements", pageResult.getTotal());
        response.put("totalPages", pageResult.getTotalPages());
        response.put("currentPage", page);
        response.put("size", size);
        log.info("分页查询人员列表成功, 总记录数: {}", pageResult.getTotal());
        return Result.success(response);
    }

    /**
     * 查询所有人员列表（不分页）
     *
     * @return 人员列表
     */
    @GetMapping("/list")
    public Result<List<Person>> getAllPersonsList() {
        log.info("收到查询所有人员列表请求");
        List<Person> list = personService.findAll();
        log.info("查询所有人员列表成功, 记录数: {}", list.size());
        return Result.success(list);
    }

    /**
     * 根据ID查询人员
     *
     * @param id 人员ID
     * @return 人员对象
     */
    @GetMapping("/{id}")
    public Result<Person> getPersonById(@PathVariable Long id) {
        log.info("收到根据ID查询人员请求, ID: {}", id);
        Person person = personService.findById(id);
        log.info("根据ID查询人员成功, ID: {}", id);
        return Result.success(person);
    }

    /**
     * 新增人员
     *
     * @param person 人员对象
     * @return 新增后的人员对象
     */
    @PostMapping
    public Result<Person> createPerson(@RequestBody Person person) {
        log.info("收到新增人员请求, 姓名: {}", person.getName());
        Person saved = personService.save(person);
        log.info("新增人员成功, ID: {}", saved.getId());
        return Result.success(saved, "新增成功");
    }

    /**
     * 更新人员信息
     *
     * @param id     人员ID
     * @param person 人员对象
     * @return 更新后的人员对象
     */
    @PutMapping("/{id}")
    public Result<Person> updatePerson(@PathVariable Long id, @RequestBody Person person) {
        log.info("收到更新人员请求, ID: {}", id);
        Person updated = personService.update(id, person);
        log.info("更新人员成功, ID: {}", id);
        return Result.success(updated, "更新成功");
    }

    /**
     * 删除人员
     *
     * @param id 人员ID
     * @return 操作结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> deletePerson(@PathVariable Long id) {
        log.info("收到删除人员请求, ID: {}", id);
        personService.deleteById(id);
        log.info("删除人员成功, ID: {}", id);
        return Result.success(null, "删除成功");
    }

    /**
     * 搜索人员
     *
     * @param keyword 搜索关键字
     * @return 人员列表
     */
    @GetMapping("/search")
    public Result<List<Person>> searchPersons(@RequestParam String keyword) {
        log.info("收到搜索人员请求, 关键字: {}", keyword);
        List<Person> list = personService.search(keyword);
        log.info("搜索人员成功, 找到 {} 条记录", list.size());
        return Result.success(list);
    }
}
