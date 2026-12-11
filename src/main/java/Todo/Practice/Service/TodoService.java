package Todo.Practice.Service;

import Todo.Practice.Entity.TodoEntity;
import Todo.Practice.Repository.TodoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class TodoService
{
    @Autowired
    private TodoRepo todoRepo;

    public TodoEntity create(TodoEntity employee)
    {
        return todoRepo.save(employee);
    }
    public TodoEntity findById(int id)
    {
        return todoRepo.findById(id).orElseThrow(()->(new RuntimeException("Id is not found")));
    }
    public List<TodoEntity> FindAll()
    {
        return todoRepo.findAll();
    }
    public TodoEntity update(int id, TodoEntity employee)
    {
        TodoEntity existing = todoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Id is not found"));

        existing.setName(employee.getName());
        existing.setSalary(employee.getSalary());

        return todoRepo.save(existing);
    }
    public void deleteById(int id)
    {
        todoRepo.deleteById(id);
    }
    public void deleteAll()
    {
        todoRepo.deleteAll();
    }
}