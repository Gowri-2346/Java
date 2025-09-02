package day2;
class student
{
	String StdName;
	int RegNum;
	String Branch;
	double Percentage;
	public static void main(String args[])
	{
		student s1= new student();
		s1.StdName="Scott";
		s1.RegNum=101;
		s1.Branch="CSE";
		s1.Percentage=89.9;
		System.out.println("Student Name: "+s1.StdName);
		System.out.println("Register Number: "+s1.RegNum);
		System.out.println("Branch: "+s1.Branch);
		System.out.println("Percentage: "+s1.Percentage);
		student s2=new student();
		s2.StdName="Smith";
		s2.RegNum=102;
		s2.Branch="ECE";
		s2.Percentage=80.0;
		System.out.println("Student Name: "+s2.StdName);
		System.out.println("Register Number: "+s2.RegNum);
		System.out.println("Branch: "+s2.Branch);
		System.out.println("Percentage: "+s2.Percentage);
		student s3 = new student();
		s3.StdName="Gowri";
		s3.RegNum=103;
		s3.Branch="CSD";
		s3.Percentage=90.0;
		System.out.println("Student Name: "+s3.StdName);
		System.out.println("Register Number: "+s3.RegNum);
		System.out.println("Branch: "+s3.Branch);
		System.out.println("Percentage: "+s3.Percentage);
	}
}