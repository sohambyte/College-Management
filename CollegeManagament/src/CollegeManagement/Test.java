package CollegeManagement;
import java.util.*;
public class Test {
public static void main(String[] args) {
	Student s1=new Student();
	s1.setSid(1);
	s1.setSname("DK");
	Principal p1=new Principal();
	p1.setPid(230);
	p1.setPname("Ganesh Pathare");
	p1.setS(s1);
	College c1=new College();
	c1.setCname("MMCC");
	c1.setAddr("Deccan");
	c1.setP(p1);
	University u1=new University();
	u1.setName("SPPU");
	u1.setLoc("Pune");
	u1.setC(c1);

	
	Student s2=new Student();
	s2.setSid(1);
	s2.setSname("DK"); 
	Principal p2=new Principal();
	p2.setPid(230);
	p2.setPname("Ganesh Pathare");
	p2.setS(s2);
	College c2=new College();
	c2.setCname("MMCC");
	c2.setAddr("Deccan");
	c2.setP(p2);
	University u2=new University();
	u2.setName("SPPU");
	u2.setLoc("Pune");
	u2.setC(c2);
	
	
	
	
	
	List <University> l=new ArrayList<>();
l.add(u1);
l.add(u2);

for(University u:l) {
	System.out.println(u.getName());
	System.out.println(u.getLoc());
	System.out.println(u.getC().getCname());
	System.out.println(u.getC().getAddr());
	System.out.println(u.getC().getP().getPid());
	System.out.println(u.getC().getP().getPname());
	System.out.println(u.getC().getP().getS().getSid());
	System.out.println(u.getC().getP().getS().getSname());
}

}
}
