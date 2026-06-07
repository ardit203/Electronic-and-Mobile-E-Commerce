package mk.ukim.finki.onlinecoursesbackend.service.domain.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;


import mk.ukim.finki.onlinecoursesbackend.model.domain.Course;
import mk.ukim.finki.onlinecoursesbackend.repository.CourseRepository;
import mk.ukim.finki.onlinecoursesbackend.service.domain.CourseService;
import mk.ukim.finki.onlinecoursesbackend.service.domain.EnrollmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final EnrollmentService enrollmentService;

    public CourseServiceImpl(CourseRepository courseRepository, EnrollmentService enrollmentService) {
        this.courseRepository = courseRepository;
        this.enrollmentService = enrollmentService;
    }

    @Override
    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    @Override
    public List<Course> findAllByAvailability(Boolean available) {
        List<Course> allCourses = findAll();
        Predicate<Course> predicate = available ?
                (course) -> enrollmentService.getAvailableSpotsByCourse(course) > 0 :
                (course) -> enrollmentService.getAvailableSpotsByCourse(course) <= 0;
        return allCourses
                .stream()
                .filter(predicate)
                .toList();
//        List<Course> filteredCourses = new ArrayList<>();
//        for (Course course : allCourses) {
//            int availableSpots = enrollmentService.getAvailableSpotsByCourse(course);
//            if (available && availableSpots > 0) {
//                filteredCourses.add(course);
//            } else if (!available && availableSpots <= 0) {
//                filteredCourses.add(course);
//            }
//        }
//
//        return filteredCourses;
    }

    @Override
    public Optional<Course> findById(Long id) {
        return courseRepository.findById(id);
    }

    @Override
    public Optional<Course> findWithLockById(Long id) {
        return courseRepository.findCourseById(id);
    }

    @Override
    public Course create(Course course) {
        return courseRepository.save(course);
    }

    @Override
    public Optional<Course> update(Long id, Course course) {
        return findById(id)
                .map(existing -> {
                    existing.setTitle(course.getTitle());
                    existing.setDescription(course.getDescription());
                    existing.setTopic(course.getTopic());
                    existing.setPrice(course.getPrice());
                    existing.setCapacity(course.getCapacity());
                    existing.setSchedule(course.getSchedule());

                    return courseRepository.save(existing);
                });
    }

    @Override
    public Optional<Course> deleteById(Long id) {
        Optional<Course> course = courseRepository.findById(id);
        course.ifPresent(courseRepository::delete);
        return course;

    }
}
