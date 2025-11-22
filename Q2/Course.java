public class Course extends Student {
	private String courseName;
	private String courseCode;
	private int creditHours;

	public Course(int id, String createdDate, String updatedDate,
				  String schoolName, String address, String phoneNumber, String email,
				  String departmentName, String departmentCode,
				  String teacherName, String subject, String teacherEmail, String phone,
				  String studentName, int rollNumber, String grade, String contactNumber,
				  String courseName, String courseCode, int creditHours) throws SchoolDataException {
		super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email, departmentName, departmentCode, teacherName, subject, teacherEmail, phone, studentName, rollNumber, grade, contactNumber);
		if (courseName == null || courseName.trim().isEmpty()) throw new SchoolDataException("courseName cannot be empty");
		if (courseCode == null || courseCode.trim().isEmpty() || courseCode.length() < 1) throw new SchoolDataException("courseCode cannot be empty");
		if (creditHours <= 0) throw new SchoolDataException("creditHours must be > 0");
		this.courseName = courseName;
		this.courseCode = courseCode;
		this.creditHours = creditHours;
	}

	public String getCourseName() { return courseName; }
	public void setCourseName(String courseName) throws SchoolDataException { if (courseName == null || courseName.trim().isEmpty()) throw new SchoolDataException("courseName cannot be empty"); this.courseName = courseName; }

	public String getCourseCode() { return courseCode; }
	public void setCourseCode(String courseCode) throws SchoolDataException { if (courseCode == null || courseCode.trim().isEmpty()) throw new SchoolDataException("courseCode cannot be empty"); this.courseCode = courseCode; }

	public int getCreditHours() { return creditHours; }
	public void setCreditHours(int creditHours) throws SchoolDataException { if (creditHours <= 0) throw new SchoolDataException("creditHours must be > 0"); this.creditHours = creditHours; }
}

