public class OnlineCourse extends Course {
    String platform;
    int duration;
    public OnlineCourse(String courseName, String instructor, int credits, String platform, int duration) {
        super(courseName, instructor, credits);
        this.platform = platform;
        this.duration = duration;
    }

    boolean isEligibleForCertificate(){
        return duration > 60;
    }

  @Override
    void displayCourseDetails(){
        super.displayCourseDetails();
      System.out.println("Paltform: " + platform+ ", duration: "+ duration + ", eligiliblity: " + isEligibleForCertificate());
  }
}
