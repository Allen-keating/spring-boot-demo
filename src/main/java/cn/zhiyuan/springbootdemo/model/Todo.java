package cn.zhiyuan.springbootdemo.model;

/**
 * 待办事项 (Todo) 模型类
 * 这是我们应用的核心数据结构，定义了一个待办事项长什么样。
 * 就像一个“待办事项”的蓝图或模板。
 */
public class Todo {

    /**
     * 唯一标识符 (ID)
     * 每个待办事项都有一个独一无二的数字ID，方便我们精确地找到它。
     */
    private long id;

    /**
     * 待办事项的标题或内容
     * 例如："学习 Spring Boot" 或 "晚上去超市买牛奶"。
     */
    private String title;

    /**
     * 完成状态
     * true 表示已完成，false 表示未完成。
     * 新创建的待办事项默认为 false。
     */
    private boolean completed;

    // --- Getter 和 Setter 方法 ---
    // 这些是外部代码访问和修改这个对象属性的“官方通道”。
    // getXxx() 用来读取属性值。
    // setXxx() 用来设置新的属性值。

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
