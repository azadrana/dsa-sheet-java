package com.learning.studentapi.controller;

import com.learning.studentapi.dto.StudentRequest;
import com.learning.studentapi.dto.StudentResponse;
import com.learning.studentapi.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * REST endpoints. Controllers stay THIN: they handle HTTP (paths, status codes, validation)
 * and delegate the logic to the service layer.
 *
 *   POST   /api/v1/students                 create             201 + Location header
 *   GET    /api/v1/students/{id}            get one            200 / 404
 *   GET    /api/v1/students?course=&page=   list (paginated)   200
 *   GET    /api/v1/students/age?min=&max=   age range          200
 *   PUT    /api/v1/students/{id}            replace            200 / 404 / 409
 *   DELETE /api/v1/students/{id}            delete             204 / 404
 */
@RestController                                  // @Controller + @ResponseBody (return values become JSON)
@RequestMapping("/api/v1/students")              // versioned base path
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<StudentResponse> create(@Valid @RequestBody StudentRequest request) {
        StudentResponse created = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);       // 201 Created
    }

    @GetMapping("/{id}")
    public StudentResponse getById(@PathVariable Long id) {           // 200 OK by default
        return service.getById(id);
    }

    @GetMapping
    public Page<StudentResponse> getAll(
            @RequestParam(required = false) String course,
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        return service.getAll(course, pageable);                      // ?page=0&size=10&sort=name,desc
    }

    @GetMapping("/age")
    public List<StudentResponse> getByAgeRange(@RequestParam int min, @RequestParam int max) {
        return service.getByAgeRange(min, max);
    }

    @PutMapping("/{id}")
    public StudentResponse update(@PathVariable Long id, @Valid @RequestBody StudentRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)                            // 204 No Content
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
