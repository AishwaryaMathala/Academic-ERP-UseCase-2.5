-- Additional indexes for common lookup paths
CREATE INDEX idx_course_domain_domain ON course_domain(domain_id);
CREATE INDEX idx_schedule_course ON course_schedule(course_id);
CREATE INDEX idx_faculty_courses_course ON faculty_courses(course_id);
CREATE INDEX idx_student_courses_course ON student_courses(course_id);
CREATE INDEX idx_student_courses_student ON student_courses(student_id);
