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
		IO.println("Enter worker data:");
		IO.print("Name: ");
		String workerName = sc.nextLine();
		IO.print("Level: ");
		String workerLevel = sc.nextLine();
		IO.print("Base salary: ");
		Double baseSalary = sc.nextDouble();
		
		Worker worker = new Worker(workerName, WorkerLevel.valueOf(workerLevel), baseSalary, departmentName);
		
		IO.print("How many contracts to this worker? ");
		int numberOfContracts = sc.nextInt();
		
		for(int i = 1; i <= numberOfContracts; i++) {
			
			IO.println("Entre com os dados do contrato #" + i + " data:");
			IO.print("Data (DD/MM/YYYY): ");
			LocalDate contractDate = LocalDate.parse(sc.next(), fmt);
			IO.print("Valor por hora: ");
			double valuePerHour = sc.nextDouble();
			IO.print("Duracao (horas): ");
			int hours = sc.nextInt();
			HourContract contract = new HourContract(contractDate, valuePerHour, hours);
			
			worker.addContract(contract);
		}
		
		IO.print("Enter month and year to calculate income (MM/YYYY): ");
		YearMonth incomeCalculator = YearMonth.parse(sc.next(), DateTimeFormatter.ofPattern("MM/yyyy"));
		IO.println(worker);
		IO.println("Income for " + incomeCalculator.format(DateTimeFormatter.ofPattern("MM/yyyy")) + ": " + String.format("%.2f%n", worker.income(incomeCalculator.getYear(), incomeCalculator.getMonthValue())));
				
		sc.close();
		
		
	}
}
