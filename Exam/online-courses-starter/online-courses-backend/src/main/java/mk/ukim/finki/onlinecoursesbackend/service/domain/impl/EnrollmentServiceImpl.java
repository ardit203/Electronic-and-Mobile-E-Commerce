package mk.ukim.finki.onlinecoursesbackend.service.domain.impl;

import java.util.List;

import mk.ukim.finki.onlinecoursesbackend.model.domain.Course;
import mk.ukim.finki.onlinecoursesbackend.model.domain.Enrollment;
import mk.ukim.finki.onlinecoursesbackend.model.domain.User;
import mk.ukim.finki.onlinecoursesbackend.model.exception.CourseCapacityIsFullException;
import mk.ukim.finki.onlinecoursesbackend.model.exception.UserIsAlreadyEnrolledInCourseException;
import mk.ukim.finki.onlinecoursesbackend.model.exception.UserIsNotEnrolledInCourseException;
import mk.ukim.finki.onlinecoursesbackend.repository.EnrollmentRepository;
import mk.ukim.finki.onlinecoursesbackend.service.domain.EnrollmentService;
import org.springframework.stereotype.Service;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentServiceImpl(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    @Override
    public List<Enrollment> findAll() {
        return enrollmentRepository.findAll();
    }

    @Override
    public List<Enrollment> findAllByUser(User user) {
        return enrollmentRepository.findAllByUser(user);
    }

    @Override
    public Boolean existsByCourseAndUser(Course course, User user) {
        return enrollmentRepository.existsByCourseAndUser(course, user);
    }

    @Override
    public Integer getAvailableSpotsByCourse(Course course) {
        Integer enrolledSpots = enrollmentRepository.countAllByCourse(course);
        int availableSpots = course.getCapacity() - enrolledSpots;
        return Math.max(availableSpots, 0);
    }

    @Override
    public Enrollment enrollByCourseAndUser(Course course, User user) {
        if (existsByCourseAndUser(course, user)) {
            throw new UserIsAlreadyEnrolledInCourseException(course.getId(), user.getUsername());
        }

        if (getAvailableSpotsByCourse(course) <= 0) {
            throw new CourseCapacityIsFullException(course.getId());
        }
        return enrollmentRepository.save(new Enrollment(course, user));
    }

    @Override
    public Enrollment unenrollByCourseAndUser(Course course, User user) {
        Enrollment enrollment = enrollmentRepository.findByCourseAndUser(course, user)
                .orElseThrow(() -> new UserIsNotEnrolledInCourseException(course.getId(), user.getUsername()));

        enrollmentRepository.deleteById(enrollment.getId());
        return enrollment;
    }
}
