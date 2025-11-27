package cn.zhiyuan.springbootdemo.controller;

import cn.zhiyuan.springbootdemo.model.Todo;
import cn.zhiyuan.springbootdemo.service.TodoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 待办事项的控制器类 (Controller)
 * 负责接收客户端的 HTTP 请求，调用 Service 处理业务逻辑，并返回 HTTP 响应。
 * 这个类就是我们应用的“服务员”，直接与外界打交道。
 *
 * @RestController 注解：
 * 这是一个方便的组合注解，相当于 @Controller 和 @ResponseBody。
 * @Controller 表明这是一个 Spring MVC 控制器。
 * @ResponseBody 表示这个类中所有方法的返回值都会被自动转换成 JSON 格式并写入响应体。
 *
 * @RequestMapping("/api/todos") 注解：
 * 定义了这个控制器处理的所有请求的基础 URL 路径。
 * 也就是说，所有发往这个控制器的请求 URL 都必须以 "/api/todos" 开头。
 */
@RestController
@RequestMapping("/api/todos")
public class TodoController {

    /**
     * 依赖 TodoService。
     * Controller 通过调用 Service 的方法来执行业务逻辑。
     */
    private final TodoService todoService;

    /**
     * 构造函数注入 TodoService。
     * Spring 会自动将 TodoService 的实例注入进来。
     * @param todoService 由 Spring 注入的服务实例
     */
    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    /**
     * 处理 GET /api/todos 请求，获取所有待办事项。
     * @GetMapping 是 @RequestMapping(method = RequestMethod.GET) 的简写。
     * @return 包含所有待办事项的列表。Spring 会自动将其序列化为 JSON 数组。
     */
    @GetMapping
    public List<Todo> getAllTodos() {
        return todoService.getAllTodos();
    }

    /**
     * 处理 GET /api/todos/{id} 请求，根据 ID 获取单个待办事项。
     * @param id 从 URL 路径中提取的待办事项 ID。
     * @PathVariable("id") 注解：告诉 Spring 从 URL 模板（{id}）中提取值并赋给方法参数。
     * @return ResponseEntity 包装了响应结果。如果找到，返回 200 OK 和 Todo 对象；
     *         如果未找到，返回 404 Not Found。
     */
    @GetMapping("/{id}")
    public ResponseEntity<Todo> getTodoById(@PathVariable("id") long id) {
        return todoService.getTodoById(id)
                .map(todo -> ResponseEntity.ok(todo)) // 如果找到，返回 200 OK 和 todo 对象
                .orElse(ResponseEntity.notFound().build()); // 如果没找到，返回 404 Not Found
    }

    /**
     * 处理 POST /api/todos 请求，创建一个新的待办事项。
     * @PostMapping 是 @RequestMapping(method = RequestMethod.POST) 的简写。
     * @param todo 从请求体 (Request Body) 中反序列化得到的 Todo 对象。
     * @RequestBody 注解：告诉 Spring 将请求体中的 JSON 数据转换成 Todo 对象。
     * @return ResponseEntity 包装了创建成功后的响应。返回 201 Created 和新创建的 Todo 对象。
     */
    @PostMapping
    public ResponseEntity<Todo> createTodo(@RequestBody Todo todo) {
        Todo createdTodo = todoService.createTodo(todo);
        return new ResponseEntity<>(createdTodo, HttpStatus.CREATED); // 返回 201 Created
    }

    /**
     * 处理 PUT /api/todos/{id} 请求，更新一个已存在的待办事项。
     * @PutMapping 是 @RequestMapping(method = RequestMethod.PUT) 的简写。
     * @param id 要更新的待办事项的 ID。
     * @param todoDetails 包含更新信息的 Todo 对象，来自请求体。
     * @return ResponseEntity 包装了更新结果。如果成功，返回 200 OK 和更新后的对象；
     *         如果 ID 不存在，返回 404 Not Found。
     */
    @PutMapping("/{id}")
    public ResponseEntity<Todo> updateTodo(@PathVariable("id") long id, @RequestBody Todo todoDetails) {
        return todoService.updateTodo(id, todoDetails)
                .map(updatedTodo -> ResponseEntity.ok(updatedTodo)) // 更新成功，返回 200 OK
                .orElse(ResponseEntity.notFound().build()); // 未找到，返回 404
    }

    /**
     * 处理 DELETE /api/todos/{id} 请求，删除一个待办事项。
     * @DeleteMapping 是 @RequestMapping(method = RequestMethod.DELETE) 的简写。
     * @param id 要删除的待办事项的 ID。
     * @return ResponseEntity 表示操作结果。如果删除成功，返回 204 No Content；
     *         如果 ID 不存在，返回 404 Not Found。
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable("id") long id) {
        if (todoService.deleteTodoById(id)) {
            return ResponseEntity.noContent().build(); // 删除成功，返回 204 No Content
        } else {
            return ResponseEntity.notFound().build(); // 未找到，返回 404
        }
    }
}
