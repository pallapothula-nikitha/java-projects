package calender;
import java.util.*;
public class MyCalender {
	public static int start=0;
	public static int MonthsofCalender(int month,int s) {
		for(int i=0;i<s;i++) {
			System.out.print("\t");
		}
		for(int i=0;i<month;i++) {
			System.out.print(i+1+"\t");
			s++;
			if(s==7) {
				s=0;
				System.out.println();
			}
		}
		System.out.println();
		return s;
		
	}
	public static int Calender(String month,int d,int s) {
		String[] days= {"Mon","Tues","Wed","Thu","Fri","Sat","Sun"};
		for(int i=0;i<7;i++) {
			System.out.print(days[i]+"\t");
		}
		System.out.println();
		int start=MonthsofCalender(d,s);
		System.out.println();
		return start;
		
	}
	public static void main(String[] args) {
		String[] months = {"January","February","March","May","June","July","August","September","October","November","December"};
		int[] days= {31,28,31,30,31,30,31,31,30,31,30,31};
		for(int i=0;i<=11;i++) {
			System.out.println(months[i]);
			start=Calender(months[i],days[i],start);
		}
	}

}
