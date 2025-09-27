package com.ar.course.services;

import com.ar.course.dao.CourseDao;
import com.ar.course.entities.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService{
    @Autowired
    private CourseDao courseDao;

//    List<Course> list;

    public CourseServiceImpl() {
/*        list = new ArrayList<>();
        list.add(new Course(1,"Java","Java OOPs full course"));
        list.add(new Course(2,"React","React JS end-to-end tutorials"));*/
    }

    @Override
    public List<Course> getCourses() {
        //return list;
        return courseDao.findAll();
    }

    @Override
    public Course getCourse(long courseId) {
/*        Course c=null;

        for(Course course: list){
            if(course.getId() == courseId){
                c = course;
                break;
            }
        }
        return c;*/
        return courseDao.findById(courseId).orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));
    }

    @Override
    public Course addCourse(Course course) {
//        list.add(course);
//        return course;
        courseDao.save(course);
        return course;
    }

    @Override
    public Course updateCourse(Course course) {
/*        list.forEach(e-> {
            if (e.getId() == course.getId()){
                e.setTitle(course.getTitle());
                e.setDescription(course.getDescription());
            }
        });
        return course;*/
        courseDao.save(course);
        return course;

    }

    @Override
    public void deleteCourse(long courseId) {
        //list.removeIf(course -> course.getId() == courseId);
//        list=this.list.stream().filter(e->e.getId()!=courseId).collect(Collectors.toList());
        Course entity = courseDao.getOne(courseId);
        courseDao.delete(entity);
    }
}
