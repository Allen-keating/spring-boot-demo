package cn.zhiyuan.springbootdemo.service;

import cn.zhiyuan.springbootdemo.model.Todo;
import cn.zhiyuan.springbootdemo.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * 待办事项的业务逻辑类 (Service)
 * 负责处理应用的业务规则和逻辑。它作为 Controller 和 Repository 之间的桥梁。
 * 这个类就是我们应用的“主厨”，负责烹饪菜肴。
 *
 * @Service 注解：
 * 告诉 Spring 这是一个“服务”组件（Bean），让 Spring 框架来创建并管理它的实例。
 */
@Service
public class TodoService {

    /**
     * 依赖 TodoRepository。
     * Service 需要通过 Repository 来操作数据，所以这里声明了一个 TodoRepository 成员。
     * final 关键字表示这个依赖在对象创建后不能被更改。
     */
    private final TodoRepository todoRepository;

    /**
     * 构造函数注入 (Constructor Injection)。
     * 这是 Spring 推荐的依赖注入方式。当 Spring 创建 TodoService 实例时，
     * 它会自动将一个可用的 TodoRepository 实例（由 @Repository 注解创建的那个）作为参数传进来。
     *
     * @param todoRepository 由 Spring 自动注入的 TodoRepository 实例。
     */
    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    /**
     * 获取所有待办事项
     * @return 待办事项列表
     */
    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    /**
     * 根据 ID 获取单个待办事项
     * @param id 待办事项的 ID
     * @return 一个 Optional，可能包含 Todo 对象，也可能为空
     */
    public Optional<Todo> getTodoById(long id) {
        return todoRepository.findById(id);
    }

    /**
     * 创建一个新的待办事项
     * @param todo 从 Controller 传来的待办事项对象（通常只有 title）
     * @return 创建并保存后的待办事项对象（包含新生成的 ID 和默认的 completed 状态）
     */
    public Todo createTodo(Todo todo) {
        // 业务逻辑：新创建的待办事项，其完成状态默认为 false。
        todo.setCompleted(false);
        // 调用 repository 进行保存
        return todoRepository.save(todo);
    }

    /**
     * 更新一个已存在的待办事项
     * @param id 要更新的待办事项的 ID
     * @param todoDetails 包含更新信息（如 title, completed）的待办事项对象
     * @return 更新后的待办事项对象，如果 ID 不存在则返回 Optional.empty()
     */
    public Optional<Todo> updateTodo(long id, Todo todoDetails) {
        // 首先检查这个 ID 的待办事项是否存在
        return todoRepository.findById(id).map(existingTodo -> {
            // 如果存在，则更新其属性
            existingTodo.setTitle(todoDetails.getTitle());
            existingTodo.setCompleted(todoDetails.isCompleted());
            // 调用 repository 的 save 方法来应用更新
            todoRepository.save(existingTodo);
            return existingTodo;
        });
    }

    /**
     * 根据 ID 删除一个待办事项
     * @param id 要删除的待办事项的 ID
     * @return 如果找到了并成功删除，返回 true；否则返回 false。
     */
    public boolean deleteTodoById(long id) {
        // 先检查待办事项是否存在
        if (todoRepository.findById(id).isPresent()) {
            todoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
