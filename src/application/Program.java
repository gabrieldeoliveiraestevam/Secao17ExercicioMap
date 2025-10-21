package application;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Map<String, Integer> candidates = new LinkedHashMap<String, Integer>();
				
		// /home/gabriel/Documents/candidates.csv
		System.out.print("Arquivo: ");
		String path = sc.nextLine();
		
		try(BufferedReader br = new BufferedReader(new FileReader(path))) {
			String line = br.readLine();
			
			while(line != null) {
				
				String[] column = line.split(",");
				String candidate = column[0];
				Integer numberOfVotes = Integer.parseInt(column[1]);
				
				if (candidates.containsKey(candidate)) {
					candidates.put(candidate, candidates.get(candidate) + numberOfVotes);
				} else {
					candidates.put(candidate, numberOfVotes);
				}
				
				line = br.readLine();
			}
					
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} 
		
		for (String candidate : candidates.keySet()) {
			System.out.println(candidate + ": " + candidates.get(candidate));
		}
		sc.close();

	}

}
