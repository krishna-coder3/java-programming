import java.util.Scanner;

class Arr{
	public static void main(String[]hari){
// 	String[] arr = {("Rollno:- 1, Name:- Mohan"),
// ("Rollno:- 2, Name:- Sohan"),
// ("Rollno:- 3, Name:- Ramesh"),
// ("Rollno:- 4, Name:- Suresh"),
// ("Rollno:- 5, Name:- Kamal"),
// ("Rollno:- 6, Name:- Amit"),
// ("Rollno:- 7, Name:- Rohit"),
// ("Rollno:- 8, Name:- Ankit"),
// ("Rollno:- 9, Name:- Rahul"),
// ("Rollno:- 10, Name:- Vikas"),

// ("Rollno:- 11, Name:- Deepak"),
// ("Rollno:- 12, Name:- Sunil"),
// ("Rollno:- 13, Name:- Pankaj"),
// ("Rollno:- 14, Name:- Nitin"),
// ("Rollno:- 15, Name:- Raj"),
// ("Rollno:- 16, Name:- Karan"),
// ("Rollno:- 17, Name:- Arjun"),
// ("Rollno:- 18, Name:- Sachin"),
// ("Rollno:- 19, Name:- Pradeep"),
// ("Rollno:- 20, Name:- Vinod"),

// ("Rollno:- 21, Name:- Manoj"),
// ("Rollno:- 22, Name:- Ajay"),
// ("Rollno:- 23, Name:- Sanjay"),
// ("Rollno:- 24, Name:- Dinesh"),
// ("Rollno:- 25, Name:- Mahesh"),
// ("Rollno:- 26, Name:- Naresh"),
// ("Rollno:- 27, Name:- Raju"),
// ("Rollno:- 28, Name:- Gopal"),
// ("Rollno:- 29, Name:- Shyam"),
// ("Rollno:- 30, Name:- Hari"),

// ("Rollno:- 31, Name:- Akash"),
// ("Rollno:- 32, Name:- Varun"),
// ("Rollno:- 33, Name:- Sumit"),
// ("Rollno:- 34, Name:- Saurabh"),
// ("Rollno:- 35, Name:- Abhishek"),
// ("Rollno:- 36, Name:- Yash"),
// ("Rollno:- 37, Name:- Mohan"),
// ("Rollno:- 38, Name:- Rohan"),
// ("Rollno:- 39, Name:- Tarun"),
// ("Rollno:- 40, Name:- Kunal"),

// ("Rollno:- 41, Name:- Aman"),
// ("Rollno:- 42, Name:- Naman"),
// ("Rollno:- 43, Name:- Harsh"),
// ("Rollno:- 44, Name:- Dev"),
// ("Rollno:- 45, Name:- Ravi"),
// ("Rollno:- 46, Name:- Lalit"),
// ("Rollno:- 47, Name:- Hemant"),
// ("Rollno:- 48, Name:- Kailash"),
// ("Rollno:- 49, Name:- Mukesh"),
// ("Rollno:- 50, Name:- Raghav"),

// ("Rollno:- 51, Name:- Piyush"),
// ("Rollno:- 52, Name:- Aditya"),
// ("Rollno:- 53, Name:- Siddharth"),
// ("Rollno:- 54, Name:- Gaurav"),
// ("Rollno:- 55, Name:- Tushar"),
// ("Rollno:- 56, Name:- Mayank"),
// ("Rollno:- 57, Name:- Lokesh"),
// ("Rollno:- 58, Name:- Bhavesh"),
// ("Rollno:- 59, Name:- Umesh"),
// ("Rollno:- 60, Name:- Paresh"),

// ("Rollno:- 61, Name:- Chirag"),
// ("Rollno:- 62, Name:- Jatin"),
// ("Rollno:- 63, Name:- Kapil"),
// ("Rollno:- 64, Name:- Prakash"),
// ("Rollno:- 65, Name:- Rituraj"),
// ("Rollno:- 66, Name:- Mohit"),
// ("Rollno:- 67, Name:- Nilesh"),
// ("Rollno:- 68, Name:- Suraj"),
// ("Rollno:- 69, Name:- Dharmesh"),
// ("Rollno:- 70, Name:- Kalpesh"),

// ("Rollno:- 71, Name:- Yogesh"),
// ("Rollno:- 72, Name:- Anuj"),
// ("Rollno:- 73, Name:- Lalit"),
// ("Rollno:- 74, Name:- Keshav"),
// ("Rollno:- 75, Name:- Hardik"),
// ("Rollno:- 76, Name:- Jay"),
// ("Rollno:- 77, Name:- Krunal"),
// ("Rollno:- 78, Name:- Parth"),
// ("Rollno:- 79, Name:- Darshan"),
// ("Rollno:- 80, Name:- Bharat"),

// ("Rollno:- 81, Name:- Shailesh"),
// ("Rollno:- 82, Name:- Harendra"),
// ("Rollno:- 83, Name:- Rajesh"),
// ("Rollno:- 84, Name:- Tejas"),
// ("Rollno:- 85, Name:- Smit"),
// ("Rollno:- 86, Name:- Viral"),
// ("Rollno:- 87, Name:- Mehul"),
// ("Rollno:- 88, Name:- Hitesh"),
// ("Rollno:- 89, Name:- Jignesh"),
// ("Rollno:- 90, Name:- Kirtan"),

// ("Rollno:- 91, Name:- Bhupendra"),
// ("Rollno:- 92, Name:- Ashok"),
// ("Rollno:- 93, Name:- Pravin"),
// ("Rollno:- 94, Name:- Mahavir"),
// ("Rollno:- 95, Name:- Nikhil"),
// ("Rollno:- 96, Name:- Sandeep"),
// ("Rollno:- 97, Name:- Prakash"),
// ("Rollno:- 98, Name:- Devendra"),
// ("Rollno:- 99, Name:- Harish"),
// ("Rollno:- 100, Name:- Girish")
// };
// Scanner input = new Scanner(System.in);
// System.out.print("Please Enter The Student Marks:-");
// int rollno = input.nextInt();
// System.out.print("Welcome In This Check Student Marks:-"+ arr[rollno]);
// 	}
// }
Scanner sc = new Scanner(System.in);
int size = sc.nextInt();
int[] num = new int[size];00
//System.out.println(marks[0]);
for(int i=0; i<size; i++)
{
num[i] = sc.nextInt();
}
for(int i = 0; i<size; i++)
{
	System.out.println(num[i]);
}
	}
}