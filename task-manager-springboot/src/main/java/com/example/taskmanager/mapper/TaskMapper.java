package com.example.taskmanager.mapper;

import com.example.taskmanager.model.Task;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface TaskMapper {
    List<Task> findAll();
    Optional<Task> findById(@Param("id") Long id);
    int insert(Task task);
    int update(Task task);
    int delete(@Param("id") Long id);
}
