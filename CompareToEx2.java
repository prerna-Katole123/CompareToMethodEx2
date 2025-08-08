import java.util.Set;
import java.util.TreeSet;

public class CompareToEx2 {
	public static void main(String[] args) {
		Student s1=new Student(99,"prerna");
		Student s2=new Student(98,"ram");
		Student s3=new Student(45,"swaraa");
		
		Set s=new TreeSet();
		s.add(s1);
		s.add(s2);
		s.add(s3);
		System.out.println(s);
		
	}

}
class Student implements Comparable<Student>
{
	private int id;
	private String name;
	
	
	@Override
	public int compareTo(Student o) {
//	if(this.id<o.getId())
//		return -78;
//	
//	if(this.id>o.getId())
//		return 89;
	
		return id-o.getId();
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Student(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}
	
	
	
}
