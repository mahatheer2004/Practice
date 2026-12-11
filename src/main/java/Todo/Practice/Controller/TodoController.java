package Todo.Practice.Controller;

import Todo.Practice.Entity.TodoEntity;
import Todo.Practice.Repository.TodoRepo;
import Todo.Practice.Service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
public class TodoController
{
    @Autowired

    private TodoService todoService;

    @PostMapping("/api/create")
    public ResponseEntity<TodoEntity> create(@RequestBody TodoEntity employee)
    {
        return new ResponseEntity<>(todoService.create(employee), HttpStatus.CREATED);
    }
    @GetMapping("/api/get/{id}")
    public ResponseEntity<TodoEntity> findById(@PathVariable Integer id)
    {
        return new ResponseEntity<>(todoService.findById(id),HttpStatus.OK);
    }
    @GetMapping("/api/getAll")
    public ResponseEntity<List<TodoEntity>> getAll()
    {
        return new ResponseEntity<>(todoService.FindAll(), HttpStatus.OK);
    }
    @PutMapping("/api/update/{id}")
    public ResponseEntity<TodoEntity> update(
            @PathVariable Integer id,
            @RequestBody TodoEntity employee) {

        return new ResponseEntity<>(
                todoService.update(id, employee), HttpStatus.OK);
    }
    @DeleteMapping("/api/delete/{id}")
    public void deleteById(@PathVariable Integer id)
    {
        todoService.deleteById(id);
    }
    @DeleteMapping("/api/deleteAll")
    public void deleteAll()
    {
        todoService.deleteAll();
    }

}