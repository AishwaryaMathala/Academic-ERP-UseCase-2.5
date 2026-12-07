package com.academic.erp.repository;
import com.academic.erp.dto.*; import org.springframework.jdbc.core.JdbcTemplate; import org.springframework.stereotype.Repository; import java.util.*;
@Repository public class TimetableRepository {
 private final JdbcTemplate jdbc;
 public TimetableRepository(JdbcTemplate jdbc){this.jdbc=jdbc;}
 public List<DomainDto> domains(){return jdbc.query("select domain_id, program, batch from domains order by program", (r,n)->new DomainDto(r.getLong("domain_id"),r.getString("program"),r.getString("batch")));}
 public List<TimetableItemDto> timetable(long domainId){
  String sql="""
   SELECT c.course_id,c.course_code,c.name AS course_name,cs.day,cs.time,cs.room,cs.building,
   COALESCE(string_agg(DISTINCT concat(e.first_name,' ',e.last_name), ', '), 'Faculty not assigned') AS faculty_name,c.credits
   FROM course_domain cd JOIN courses c ON c.course_id=cd.course_id
   LEFT JOIN course_schedule cs ON cs.course_id=c.course_id
   LEFT JOIN faculty_courses fc ON fc.course_id=c.course_id
   LEFT JOIN employees e ON e.employee_id=fc.faculty
   WHERE cd.domain_id=? GROUP BY c.course_id,c.course_code,c.name,cs.id,c.credits
   ORDER BY CASE cs.day WHEN 'Monday' THEN 1 WHEN 'Tuesday' THEN 2 WHEN 'Wednesday' THEN 3 WHEN 'Thursday' THEN 4 WHEN 'Friday' THEN 5 ELSE 6 END,cs.time,c.course_code
  """;
  return jdbc.query(sql,(r,n)->new TimetableItemDto(r.getLong("course_id"),r.getString("course_code"),r.getString("course_name"),r.getString("day"),r.getString("time"),r.getString("room"),r.getString("building"),r.getString("faculty_name"),(Integer)r.getObject("credits")),domainId);
 }
 public List<StudentDto> students(long courseId){
  String sql="SELECT s.roll_number, concat_ws(' ',s.first_name,s.last_name) AS student_name,s.email FROM student_courses sc JOIN students s ON s.student_id=sc.student_id WHERE sc.course_id=? ORDER BY s.roll_number";
  return jdbc.query(sql,(r,n)->new StudentDto(r.getString("roll_number"),r.getString("student_name"),r.getString("email")),courseId);
 }
 public boolean domainExists(long id){Integer n=jdbc.queryForObject("select count(*) from domains where domain_id=?",Integer.class,id);return n!=null&&n>0;}
 public boolean courseExists(long id){Integer n=jdbc.queryForObject("select count(*) from courses where course_id=?",Integer.class,id);return n!=null&&n>0;}
}
