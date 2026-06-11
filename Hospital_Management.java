package project3;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

public class Hospital_Management {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital?user=root&password=YOUR_PASSWORD");
		boolean flag=true;
		Scanner sc= new Scanner(System.in);
		
		while(flag) {
		  System.out.println("");
		  System.out.println(" 1.add patient or to add doctor\n 2.remove patient or remove doctor\n 3.update patient or update doctor\n 4.display patient or display doctor or display appoinment details\n 5.assign a patient to doctor\n 6.Exit");
		  int num=sc.nextInt();
		  
		  switch(num) {
		  case 1:{
			  boolean flag1=true;
			  while(flag1) {
			  System.out.println("choose from below\n1.add patient\n2.add doctor details and speclizations\n3.Exit");
			  int num1=sc.nextInt();
			  switch(num1) {
			  case 1:{
				  System.out.println("Enter patient Id");
				  int p_id=sc.nextInt();
				  
				  sc.nextLine();
				  
				  System.out.print("Enter patient Name");
				  String p_name=sc.nextLine();
				  
				  
				  System.out.print("Enter patient Email");
				  String p_email=sc.nextLine();
				  
				  System.out.print("Enter patient password");
				  String p_password=sc.nextLine();
				  
				  String sqlQuery="insert into patient values(?,?,?,?)";
				  PreparedStatement ps = con.prepareStatement(sqlQuery);
				  ps.setInt(1, p_id);
				  ps.setString(2, p_name);
				  ps.setString(3, p_email);
				  ps.setString(4, p_password);
				  
				  ps.executeUpdate();
				  
				 break;
				 
				  
			  }case 2:{
				  
				  System.out.println("Enter doctor Id");
				  int d_id=sc.nextInt();
				  
				  sc.nextLine();
				  
				  System.out.println("Enter doctor Name");
				  String d_name=sc.nextLine();
				  System.out.println("Enter doctor Email");
				  String d_email=sc.nextLine();
				  System.out.println("Enter doctor password");
				  String d_password=sc.nextLine();
				  System.out.println("Enter no of specilization");
				  
		
				  int spnum=sc.nextInt();
				  sc.nextLine();
				  String [] arr=new String[spnum];
				  for(int i=0;i<spnum;i++) {
					  arr[i]="";
				  }
				  
				  System.out.println("enter speclizations");
				  
				  for(int i=0;i<spnum;i++) {
					  arr[i]=sc.nextLine();
				  }
				  
				 
				  String sqlQuery="insert into doctor values(?,?,?,?)";
				  PreparedStatement ps = con.prepareStatement(sqlQuery);
				  ps.setInt(1, d_id);
				  ps.setString(2, d_name);
				  ps.setString(3, d_email);
				  ps.setString(4, d_password);
				  
				  ps.executeUpdate();
				  
				  String sqlquery2="insert into specifications(doctor_id,specialization) values(?,?)";
				   ps=con.prepareStatement(sqlquery2);
				  
				  for(int i=0;i<arr.length;i++) { 
					 
					  ps.setInt(1, d_id);
					  ps.setString(2, arr[i]);
					  ps.addBatch(); 
				  }
				  
				 
				  ps.executeBatch();
		          System.out.println("doctor added sucessfully");  
		          break;
				  
			  }
			  
			  case 3:{
				  System.out.println("choose valid option");
				  flag1=false;
				  break;
			  }
			  
			  }
			  
		  }
			  break;
		  }
		  case 2:{
			  
			  boolean flag2=true;
			  while(flag2) {
				  System.out.println("choose from below\n1.remove patient\n2.remove doctor\n3.Exit");
			  int num1=sc.nextInt();
			  switch(num1) {
			  case 1:{
				  System.out.println("Enter patient Id");
				  int p_id=sc.nextInt();
				  String sqlquery2="delete from problem where patient_id="+p_id+"";
				  String sqlQuery="delete from patient where id="+p_id+"";
				  
				  Statement st = con.createStatement();
				  st.addBatch(sqlquery2);
				  st.addBatch(sqlQuery);
			
				 int[] updated= st.executeBatch();
				 System.out.println(Arrays.toString(updated)); 
				 break;
				  
			  }case 2:{
				  System.out.println("Enter doctor Id");
				  int d_id=sc.nextInt();
				 
				  
				  String sqlquery2="delete from specifications where doctor_id="+d_id+"";
				  String sqlQuery="delete from doctor where id="+d_id+"";
				  
				  Statement st = con.createStatement();
				  st.addBatch(sqlquery2);
				  st.addBatch(sqlQuery);
			
				 int[] updated= st.executeBatch();
				 System.out.println(Arrays.toString(updated));
				break;  
			  }
			  case 3:{
				 
				  flag2=false;
				  break;
			  }
			  }
			  
			  }
			  
			  break;
			  
		  }case 3:{
			  boolean flag2=true;
			  while(flag2) {
			  
			  System.out.println("1.update patient details\n2.update doctor details \n3.Exit");
			  int update=sc.nextInt();
			  switch(update) {
			  
			  
			  case 1:{
				  boolean flag3=true;
				  while(flag3) {
				  
				  System.out.println("1.update patient name\n2.update patient email\n3.update patient password\n4.Exit");
				  int update_1=sc.nextInt();
				  switch(update_1) {
				  case 1:{
					  System.out.println("Enter Id");
					  int p_id=sc.nextInt();
					  
					  sc.nextLine();
					  
					  System.out.println("Enter New Name");
					  String new_p_name=sc.nextLine();
					  
					  String sqlname="update patient  set name=? where id=?";
					  PreparedStatement ps=con.prepareStatement(sqlname);
					  ps.setString(1, new_p_name);
					  ps.setInt(2, p_id);
					  
					  int updated= ps.executeUpdate();
					  System.out.println(updated+" rows updated");
					  break;
				  }case 2:{
					  System.out.println("Enter Id");
					  int p_id=sc.nextInt();
					  System.out.println("Enter New Email");
					  String new_p_email=sc.nextLine();
					  String sqlname="update patient set email=? where id=?";
					  PreparedStatement ps=con.prepareStatement(sqlname);
					  ps.setString(1, new_p_email);
					  ps.setInt(2, p_id);
					  
					  int updated= ps.executeUpdate();
					  System.out.println(updated+" rows updated");
					  break;
				  }case 3:{
					  System.out.println("Enter Id");
					  int p_id=sc.nextInt();
					  System.out.println("Enter New password");
					  String new_p_password=sc.nextLine();
					  String sqlname="update patient set password=? where id=?";
					  PreparedStatement ps=con.prepareStatement(sqlname);
					  ps.setString(1, new_p_password);
					  ps.setInt(2, p_id);
					  
					  int updated= ps.executeUpdate();
					  System.out.println(updated+" rows updated");
					  break;
				  }
				  case 4:{
					  flag2
					  =false;
					 break;
				  }
				  
				  
				    
				  }  
				  
                        break;
				  
				  }  
                    
			  }
			  case 2:{
				  boolean flag3=true;
				  while(flag3) {
				  System.out.println("1.update doctor name\n2.update doctor email\n3.update doctor password\n4.Exit");
				  int update_1=sc.nextInt();
				  
				  switch(update_1) {
				  case 1:{
					  System.out.println("Enter Id");
					  int d_id=sc.nextInt();
					  System.out.println("Enter New Name");
					  String new_d_name=sc.nextLine();
					  String sqlname="update doctor set name=? where id=?";
					  PreparedStatement ps=con.prepareStatement(sqlname);
					  ps.setString(1, new_d_name);
					  ps.setInt(2, d_id);
					  
					  int updated= ps.executeUpdate();
					  System.out.println(updated+" rows updated");
					  break;
				  }case 2:{
					  System.out.println("Enter Id");
					  int d_id=sc.nextInt();
					  System.out.println("Enter New Email");
					  String new_d_email=sc.nextLine();
					  String sqlname="update doctor set email=? where id=?";
					  PreparedStatement ps=con.prepareStatement(sqlname);
					  ps.setString(1, new_d_email);
					  ps.setInt(2, d_id);
					  
					  int updated= ps.executeUpdate();
					  System.out.println(updated+" rows updated");
					  break;
				  }case 3:{
					  System.out.println("Enter Id");
					  int d_id=sc.nextInt();
					  System.out.println("Enter New password");
					  String new_d_password=sc.nextLine();
					  String sqlname="update doctor set password=? where id=?";
					  PreparedStatement ps=con.prepareStatement(sqlname);
					  ps.setString(1, new_d_password);
					  ps.setInt(2, d_id);
					  
					  int updated= ps.executeUpdate();
					  System.out.println(updated+" rows updated");
				  }
				  case 4:
					  {
						 	flag3=false;
						  break;
					  }
				  }
				  
				  }
				  break;
			  
			  }
			 
			  case 3:{
				  System.out.println("choose valid option");
				  flag2=false;
				  break;
			  }
			  }
			  }
			  break;

			  
		  }case 4:{
			  
			  System.out.println("1.dispaly patient\n2.display doctor\n3.display appointement details");
			  int dis=sc.nextInt();
			  switch(dis) {
			  case 1:{
				  String sqlDisQuery="select * from patient where id=?";
				  System.out.println("enter patient id");
				  int p_id=sc.nextInt();
				  PreparedStatement ps = con.prepareStatement(sqlDisQuery);
				  ps.setInt(1, p_id);
				  ResultSet rs=ps.executeQuery();
				  while(rs.next()) {
					  int pa_id=rs.getInt(1);
					  String pa_name=rs.getString(2);
					  String pa_email=rs.getString(3);
					  System.out.println(" \npatient id : " +pa_id+ "\n patient name : " +pa_name+ " \npatient email : " +pa_email);  
					  
				  }
				  break;
				  
			  }case 2:{
				  String sqlDisQuery="select * from doctor where id=?";
				  System.out.println("enter doctor id");
				  int d_id=sc.nextInt();
				  PreparedStatement ps = con.prepareStatement(sqlDisQuery);
				  ResultSet rs=ps.executeQuery();
				  while(rs.next()) {
					  int da_id=rs.getInt(1);
					  String d_name=rs.getString(2);
					  String d_email=rs.getString(3);
					  System.out.println("patient id : "+da_id+"patient name : "+d_name+"patient email : "+d_email);  
					  
				  }
				  break;
				  
			  }case 3:{
				  
				  String sqlDisQuery="select * from problem where patient_id=?";
				  System.out.println("enter patient id");
				  int patient_id=sc.nextInt();
				  PreparedStatement ps = con.prepareStatement(sqlDisQuery);
				  ps.setInt(1, patient_id);
				  ResultSet rs=ps.executeQuery();
				  if(rs.next()) {
					  int p_id=rs.getInt(2);
					  String p_problem=rs.getString(3);
					  int d_id=rs.getInt(4);
					  Date date=rs.getDate(5);
					  System.out.println("patient id : "+p_id+"patient problem : "+p_problem+"Doctor Id : "+d_id+"Appoinment_Date :"+date);  
					  
				  }else {
					  System.out.println("ENTER PATIENT ID PROPRRLY OR CHECH IF YOU REGISTERED OR NOT");
				  }
				  
				  break;
				  
				  
			  }
			  default:System.out.println("choose valid option");
			  
			  }
			  break;
			  
		  }case 5:{
			  System.out.println("enter patient id");
			  int p_id=sc.nextInt();
			  
			  System.out.println("enter patient problem");
			  sc.nextLine();
			  
			  String problems = sc.nextLine().toLowerCase();
			  
			  String GeneralPhysician="fever cold cough headache body pains";
			  String Cardiology="chest pain bp heart problems";
			  String Pediatrics="child fever cold vaccination";
			  String Dermatology="pimples skin allergy itching";
			  String Orthopedics="bone pain fracture back pain";
			  String Neurology="headache migraine fits";
			  String Gynecology="pregnancy periods problems";
			  String ENT="ear pain throat pain sinus";
			  String Ophthalmology="eye pain vision problems";
			  String Dentistry="tooth pain cavity";
			  String Pulmonology="asthma breathing problem";
			  String Gastroenterology="stomach pain acidity";
			  String Urology="urine infection kidney stones";
			  String Psychiatry="stress depression anxiety";
			  
			  if(GeneralPhysician.contains(problems)) {
				  problems="GeneralPhysician";
			  }else if(Cardiology.contains(problems)) {
				  problems="Cardiology";
			  }else if(Psychiatry.contains(problems)) {
				  problems="Psychiatry";
			  }else if(Urology.contains(problems)) {
				  problems="Urology";
			  }else if(Pulmonology.contains(problems)) {
				  problems="Pulmonology";
			  }else if(Dentistry.contains(problems)) {
				  problems="Dentistry";
			  }else if(ENT.contains(problems)) {
				  problems="ENT";
			  }else if(Gynecology.contains(problems)) {
				  problems="Gynecology";
			  }else if(Neurology.contains(problems)) {
				  problems="Neurology";
			  }else if(Orthopedics.contains(problems)) {
				  problems="Orthopedics";
			  }else if(Dermatology.contains(problems)) {
				  problems="Dermatology";
			  }else if(Pediatrics.contains(problems)) {
				  problems="GPediatrics";
			  }else {
				  System.out.println("bye");
			  }
			  
			  
			  String SqlAssignQuery="select id,name from doctor where id IN(select doctor_id from specifications where specialization = ?)";
			  PreparedStatement ps=con.prepareStatement(SqlAssignQuery);
			  ps.setString(1, problems);
			  ResultSet rs=ps.executeQuery();
			  String name="";
			  int d_id =0;
			  while(rs.next()) {
				  d_id=rs.getInt("id");
				  name=rs.getString("name");
				  System.out.println("you are assigend to Dr."+name+"-"+d_id);
				  break;
			  }
			 
			  
			    LocalDate appointmentDate;

			    switch (problems) {

			        case "Cardiology":
			            appointmentDate = LocalDate.now().plusDays(2);
			            break;

			        case "Neurology":
			            appointmentDate = LocalDate.now().plusDays(3);
			            break;

			        case "Orthopedics":
			            appointmentDate = LocalDate.now().plusDays(2);
			            break;

			        case "Dermatology":
			            appointmentDate = LocalDate.now().plusDays(1);
			            break;

			        case "Pediatrics":
			            appointmentDate = LocalDate.now().plusDays(1);
			            break;

			        default:
			            appointmentDate = LocalDate.now().plusDays(1);
			    }

			    String query =
			            "insert into problem(patient_id,problems,doctor_id,date) values(?,?,?,?)";

			    ps = con.prepareStatement(query);

			    ps.setInt(1, p_id);
			    ps.setString(2, problems);
			    ps.setInt(3, d_id);
			    ps.setDate(4, java.sql.Date.valueOf(appointmentDate));
                 
			    int rows = ps.executeUpdate();

			   
			    System.out.println("\nAppointment Booked Successfully  "+rows);
			       
			  break;
			  
		  }
			  
		  case 6:
			  flag=false;
		  
		  }
		  
		  
		
			
			
			
		}
		

	}

}
