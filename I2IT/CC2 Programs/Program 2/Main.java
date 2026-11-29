// Analyze the following scenario and determine the type of inheritance that would be most appropriate to represent it. 
// Justify your choice.
// An online learning platform offers Programming, Design, and Management courses. 
// The courses share common course details, but each type has its own specific learning activity.
// Develop a Java application to represent this scenario using appropriate classes, constructors, and method overriding. 
// Implement the conductActivity() method according to the type of course.

abstract class Course {
  String courseId;
  String courseName;
  String coursePrice;

  Course (String courseId, String courseName, String coursePrice) {
    this.courseId = courseId;
    this.courseName = courseName;
    this.coursePrice = coursePrice;
  }

  abstract void conductActivity ();
}

class Programming extends Course {
  Programming () {
    super ("P101", "Programming Course", "199");
  }

  @Override 
  void conductActivity () {
    System.out.println("Programming Course Activity.");
  }
}

class Design extends Course {
  Design () {
    super ("D101", "Design Course", "249");
  }

  @Override 
  void conductActivity () {
    System.out.println("Design Course Activity.");
  }
}

class Management extends Course {
  Management () {
    super ("M101", "Management Course", "499");
  }

  @Override
  void conductActivity () {
    System.out.println("Management Course Activity.");
  }
}

public class Main {
  public static void main(String[] args) {
    Course course1 = new Design();
    Course course2 = new Management();
    Course course3 = new Programming();

    course1.conductActivity();
    course2.conductActivity();
    course3.conductActivity();
  }
}
