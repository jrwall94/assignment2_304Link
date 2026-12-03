package appDomain;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

import exceptions.EmptyQueueException;
import implementations.MyQueue;
import implementations.MyStack;

import java.io.File;
import java.io.FileNotFoundException;

public class Parser {
	String filename;

	public Parser(String filename) {
		this.filename = filename;
	}
	
	public void parseFile() throws NullPointerException, EmptyQueueException {
		
		MyQueue errorQ = new MyQueue(); // Holds opening brackets
		MyQueue errorQLine = new MyQueue(); // Holds line numbers from errorQ
		MyQueue extrasQ = new MyQueue(); // Holds closing brackets
		MyQueue extrasQLine = new MyQueue(); // Holds line numbers from extrasQ
		MyStack stack = new MyStack(); // Holds opening brackets
		MyStack stackLine = new MyStack(); // Holds line numbers from stack
		int errorCount = 0;
		int lineNumber = 0;
		
		// Opening and closing brackets paired in a map with closing as key and opening as value
		Map<String, String> bracketPairs = Map.of(
			")", "(",
			"}", "{",
			"]", "[",
			">", "<"
		);

		try (Scanner sc = new Scanner(new File(filename))){

			
			while (sc.hasNextLine()) {
				String line = sc.nextLine();
				lineNumber++;
				
				// Skip commented lines
				if (line.trim().startsWith("//")) {
					continue;
				}
				
				for (int i = 0; i < line.length(); i++) {
					String c = String.valueOf(line.charAt(i));
					
					//Skip < or > if it seems to be greater or less than based on white space
					if (c.equals("<") || c.equals(">")) {
						if (isGreaterOrLessSymbol(line, i)) {
							continue;
						}
					}
					
					
					// If opening bracket
					if (bracketPairs.containsValue(c)) {
						stack.push(c);
						stackLine.push(String.valueOf(lineNumber));
					}
					
					// If closing bracket
					else if (bracketPairs.containsKey(c)) {
						
						// If matches top of stack
						if (stack.size() > 0 && stack.peek().equals(bracketPairs.get(c))) {
							stack.pop();
							stackLine.pop();
						}
						
						// Else if matches head of ErrorQ
						else if (errorQ.size() > 0 && errorQ.peek().equals(bracketPairs.get(c))) {
							errorQ.dequeue();
							errorQLine.dequeue();
						}
						
						// Else if stack is empty
						else if (stack.size() == 0) {
							extrasQ.enqueue(c);
							extrasQLine.enqueue(String.valueOf(lineNumber));
						}
						
						else {
							// If stack has match
							if (stack.contains(bracketPairs.get(c))) {
								// Pop each E from stack into errorQ until match
								while (!stack.peek().equals(bracketPairs.get(c))) {
									String temp = stack.pop();
									String tempLine = stackLine.pop();
									
									errorQ.enqueue(temp);
									errorQLine.enqueue(tempLine);
								}
								
								// Pop the matching bracket
								stack.pop();
								stackLine.pop();
							}
							else {
								extrasQ.enqueue(c);
								extrasQLine.enqueue(String.valueOf(lineNumber));
							}
						}
					}
					
				}
				
			}
		} catch (FileNotFoundException e) {
				System.out.println("File not found: " + filename);
			}
			// Reached end of file
			
			
			// Deal with remainders in stack and queues
			// If stack is not empty
			while (stack.size() > 0) {
				errorQ.enqueue(stack.pop());
				errorQLine.enqueue(stackLine.pop());
			}
			
			// Tree Map to print the errors in ascending line order
			TreeMap<Integer, String> errorMap = new TreeMap<>();
			
			// Repeat until both queues are empty
			while (errorQ.size() > 0 || extrasQ.size() > 0) {
				
				// If either queue is empty
				if (errorQ.size() == 0) {
					errorCount++;
					errorMap.put(Integer.parseInt(extrasQLine.dequeue()), extrasQ.dequeue());
				}
				else if (extrasQ.size() == 0) {
					errorCount++;
					errorMap.put(Integer.parseInt(errorQLine.dequeue()), errorQ.dequeue());
				}
				
				// If neither queue is empty
				else {
					//If the peeks are a matching pair
					if (errorQ.peek().equals(bracketPairs.get(extrasQ.peek()))) {
						errorQ.dequeue();
						errorQLine.dequeue();
						extrasQ.dequeue();
						extrasQLine.dequeue();
					}
					else {
						errorCount++;
						errorMap.put(Integer.parseInt(errorQLine.dequeue()), errorQ.dequeue());
						
					}
				}
				
			}
			
			
			errorMap.forEach((line, error) -> {
				System.out.println("Line " + line + ": Syntax error on \"" + error + "\".");
			});
			System.out.println(errorCount + " error(s) in file " + filename);
			
	}
	
	// Helper function to determine if < or > is a comparison operator rather than a bracket
	// This implementation is not perfect but is decently reliable within the scope of the assignment
	private boolean isGreaterOrLessSymbol(String line, int index) {
		char c = line.charAt(index);
		
		if (c != '<' && c != '>') {
			return false;
		}
		
		// If not at the start or end of the line
		if (index + 1 < line.length() && index > 0) {
		
			char prev = line.charAt(index - 1);
			char next = line.charAt(index + 1);
			
			// Surrounded by spaces ( < , > )
			if (next == ' ' && prev == ' ') {
				return true;
			}
			// Followed by equal sign (<=, >=)
			else if (next == '=') {
				return true;
			}
		}
		
		return false;
	}

}
