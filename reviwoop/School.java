package reviwoop;

public class School {
//Attribute
	String schoolName;
	String schoolld;
	String schoolAdrres;
	int classCount;
	int teacherCount;
	int studentCount;
	//constructor
	School(){
	System.out.println("cont1")	;
	schoolName="ass";
	classCount=5;
	}
	
	School(int teacherCount,String schoolAdrres){
		this.teacherCount=teacherCount;
		this.schoolAdrres=schoolAdrres;
	}
	
	
	//methods
	void print(){
		System.out.println(" schoolName "+schoolName);
		System.out.println(" schoold "+schoolld);
		System.out.println(" schooAdrres "+ schoolAdrres);
		System.out.println(" classCount "+ classCount);
		System.out.println("teacherCount "+teacherCount);
		System.out.println("studentCount "+studentCount);
		
		
		
		
		
	}
}
