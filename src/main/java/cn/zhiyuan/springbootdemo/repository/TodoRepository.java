package cn.zhiyuan.springbootdemo.repository;

import cn.zhiyuan.springbootdemo.model.Todo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 待办事项的数据访问类 (Repository)
 * 负责数据的存储和检索。在这个入门示例中，我们使用内存中的一个列表 (List) 来模拟数据库。
 * 这个类就是我们数据的“仓库管理员”。
 *
 * @Repository 注解：
 * 告诉 Spring 这是一个“仓库”组件（Bean），让 Spring 框架来创建并管理它的实例。
 * 这样其他组件（比如 Service）就可以通过依赖注入（DI）来使用它。
 */
@Repository
public class TodoRepository {

    /**
     * 内存中的待办事项列表，用来模拟数据库。
     * final 关键字确保这个列表实例不会被意外替换。
     */
    private final List<Todo> todos = new ArrayList<>();

    /**
     * 一个原子长整型计数器，用于生成唯一的待办事项 ID。
     * 使用 AtomicLong 可以确保在多线程环境下 ID 的生成也是安全的。
     * 每次调用 incrementAndGet() 都会原子性地加 1 并返回结果。
     */
    private final AtomicLong counter = new AtomicLong();

    /**
     * 初始化一些默认数据，方便测试。
     */
    public TodoRepository() {
        // 创建一个初始的待办事项并保存
        Todo initialTodo = new Todo();
        initialTodo.setId(counter.incrementAndGet()); // ID: 1
        initialTodo.setTitle("学习 Spring Boot");
        initialTodo.setCompleted(false);
        todos.add(initialTodo);

        Todo completedTodo = new Todo();
        completedTodo.setId(counter.incrementAndGet()); // ID: 2
        completedTodo.setTitle("完成第一个 Spring Boot 项目");
        completedTodo.setCompleted(true);
        todos.add(completedTodo);
    }

    /**
     * 查询所有待办事项
     * @return 包含所有待办事项的列表
     */
    public List<Todo> findAll() {
        return todos;
    }

    /**
     * 根据 ID 查询单个待办事项
     * @param id 要查找的待办事项的 ID
     * @return 一个 Optional 对象，如果找到了就包含 Todo 对象，否则为空。
     *         使用 Optional 是现代 Java 中处理可能为 null 的值的推荐方式，可以避免空指针异常。
     */
    public Optional<Todo> findById(long id) {
        return todos.stream()
                .filter(todo -> todo.getId() == id)
                .findFirst();
    }

    /**
     * 保存一个待办事项（可以是新增或更新）
     * @param todo 要保存的待办事项对象
     * @return 已保存的待办事项对象（包含了生成的 ID）
     */
    public Todo save(Todo todo) {
        if (todo.getId() == 0) {
            // 如果是新对象 (ID 为 0 或 null)，则设置新 ID 并添加到列表
            todo.setId(counter.incrementAndGet());
            todos.add(todo);
        } else {
            // 如果是更新现有对象，先找到它
            findById(todo.getId()).ifPresent(existingTodo -> {
                // 更新标题和完成状态
                existingTodo.setTitle(todo.getTitle());
                existingTodo.setCompleted(todo.isCompleted());
            });
        }
        return todo;
    }

    /**
     * 根据 ID 删除一个待办事项
     * @param id 要删除的待办事项的 ID
     */
    public void deleteById(long id) {
        // 使用 removeIf 方法根据条件从列表中移除元素
        todos.removeIf(todo -> todo.getId() == id);
    }
}
