package application;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import entities.Department;
import entities.HourContract;
import entities.Worker;
import entities.enums.WorkerLevel;

public class Program {

	void main() {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
												
		IO.print("Enter department's name: ");
		Department departmentName = new Department(sc.nextLine());
		
		IO.println();
		IO.println("Enter worker data:");
		IO.print("Name: ");
		String workerName = sc.nextLine();
		IO.print("Level: ");
		String workerLevel = sc.nextLine();
		IO.print("Base salary: ");
		Double baseSalary = sc.nextDouble();
		
		Worker worker = new Worker(workerName, WorkerLevel.valueOf(workerLevel), baseSalary, departmentName);
		
		IO.println();
		IO.print("How many contracts to this worker? ");
		int numberOfContracts = sc.nextInt();
		
		for(int i = 1; i <= numberOfContracts; i++) {
			
			IO.println();
			IO.println("Enter contract #" + i + " data:");
			IO.print("Data (DD/MM/YYYY): ");
			LocalDate contractDate = LocalDate.parse(sc.next(), fmt);
			IO.print("Valor por hora: ");
			double valuePerHour = sc.nextDouble();
			IO.print("Duracao (horas): ");
			int hours = sc.nextInt();
			HourContract contract = new HourContract(contractDate, valuePerHour, hours);
			
			worker.addContract(contract);
		}
		
		IO.println();
		IO.print("Enter month and year to calculate income (MM/YYYY): ");
		String monthAndYear = sc.next();
		int month = Integer.parseInt(monthAndYear.substring(0, 2));
		int year = Integer.parseInt(monthAndYear.substring(3));
		IO.println(worker);
		IO.println("Income for " + monthAndYear + ": " + String.format("%.2f%n", worker.income(year, month)));
				
		sc.close();
		
		
	}
}
