package com.busanit501.oth900110.service;

import com.busanit501.oth900110.dto.TodoDTO;

import java.util.List;

public interface TodoService {

    void register(TodoDTO todoDTO_0224);

    List<TodoDTO> getAll();

    TodoDTO getOne(Long tno);

    void remove(Long tno);

    void modify(TodoDTO todoDTO_0224);
}
