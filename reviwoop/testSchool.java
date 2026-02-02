package reviwoop;

public class testSchool {

	public static void main(String[] args) {
		School ob=new School();
		ob.print();
		System.out.println("    "+"  ");
		////////////
		ob.schoolAdrres=" Irbid " ;
		ob.schoolName=" saed " ;
		ob.classCount= 30 ;
		ob.schoolld=" si123 " ;
		ob.studentCount= 1000 ;
		ob.teacherCount= 35 ;
		ob.print();
		
		System.out.println("    "+"  ");
		School ob2=new School(4," irbid ");
		ob2.print();
	}

}
