import java.util.*;
class Instructor{
    private String name;
    public Instructor(String name){
        this.name = name;
    }

    public String name(){
        return this.name;
    }
}

class Course{
    private String title;
    private Instructor instructor;

    public Course(String title){
        this.title = title;
    }

    public Course(String title,Instructor instructor){
        this.title = title;
        this.instructor = instructor;
    }

    public String title(){
        if(this.title!=null)
        return this.title;

        return "";
    }

    public Instructor instructor(){
        return this.instructor;
    }

    public void setInstructor(Instructor instructor){
        this.instructor = instructor;
    }
}
class CourseRegistry {
    private final List<Instructor> instructors = new ArrayList<>();
    private final List<Course> courses = new ArrayList<>();

    public CourseRegistry() {
    }

    private Instructor findInstructor(String name) {
        for (Instructor instructor : instructors) {
            if (instructor.name().equals(name)) {
                return instructor;
            }
        }
        return null;
    }

    private Course findCourse(String title) {
        for (Course course : courses) {
            if (course.title().equals(title)) {
                return course;
            }
        }
        return null;
    }

    public boolean addInstructor(String name) {
        if (findInstructor(name) != null) {
            return false;
        }
        instructors.add(new Instructor(name));
        return true;
    }

    public boolean addCourse(String title) {
        if (findCourse(title) != null) {
            return false;
        }
        courses.add(new Course(title));
        return true;
    }

    public boolean assign(String title, String instructorName) {
        Course course = findCourse(title);
        Instructor instructor = findInstructor(instructorName);
        if (course == null || instructor == null) {
            return false;
        }
        course.setInstructor(instructor);
        return true;
    }

    public String instructorOf(String title) {
        Course course = findCourse(title);
        if (course == null) {
            return "NONE";
        }
        Instructor instructor = course.instructor();
        return instructor == null ? "NONE" : instructor.name();
    }

    public String[] coursesOf(String instructorName) {
        Instructor instructor = findInstructor(instructorName);
        if (instructor == null) {
            return new String[0];
        }

        List<String> titles = new ArrayList<>();
        for (Course course : courses) {
            if (course.instructor() == instructor) {
                titles.add(course.title());
            }
        }
        return titles.toArray(new String[0]);
    }

    public int courseCount() {
        return courses.size();
    }
     public static void main(String [] args){
        CourseRegistry obj = new CourseRegistry();
        System.out.println("1. "+
        obj.addInstructor("Ada")+"\n 2. "+
obj.addCourse("LLD")+"\n 3. "+
obj.assign("LLD", "Ada")+"\n 4."+
obj.instructorOf("LLD")+"\n 5."+
obj.coursesOf("Ada"));
    }
}
