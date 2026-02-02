package add;

public class Book {
String title;
String outher;
String isbn ;
int pages;
int available;

//constructor
Book(){
	title="aii";
	outher="Ahmad";
	isbn="123";
	pages=300;
	available=1;
}

Book(String title,String outhre,String isbn){
	this.title=title;
	this.outher=outhre;
	this.isbn=isbn;
}

void displayInfo() {
	System.out.println(" titl "+title );
	System.out.println(" outher " + outher);
	System.out.println(" isbn " + isbn);
	System.out.println(" pages " + pages);
	System.out.println(" available " + available);
}

 void isThick(){
	if(pages>=300) {
		System.out.println("  the book is tkick " );
	}else {System.out.println("  the book is thin" );
		
	}
}
int borrowBook() {
	 if(available==1) {
		
		 System.out.println("  done available " );
	 }else { if(available==0)
		 System.out.println("  not available " );
		
	 
	 }
	 return available ;
 }
void  returnBook() {
	 available=1;
	
	 System.out.println ("The book has been  return successfully") ;
}

 }






