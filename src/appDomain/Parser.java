package appDomain;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

import exceptions.EmptyQueueException;
import implementations.MyArrayList;
import implementations.MyQueue;
import implementations.MyStack;

import java.io.File;
import java.io.FileNotFoundException;

/**
 * Parses a source code file to identify mismatched, missing, and extra brackets.
 * <p>
 * The parser supports parentheses (), curly braces {}, square brackets [],
 * and angle brackets <>. It uses a stack to track opening brackets and
 * queues to keep track of unmatched brackets and their corresponding line
 * numbers. Detected syntax errors are printed in ascending line-number order.
 * <p>
 * Single-line comments beginning with {@code //} are ignored. The parser
 * also attempts to distinguish angle brackets used as comparison operators
 * from actual brackets.
 */
public class Parser {
	
	// The name or path of the file to parse.
	String filename;

	/**
     * Constructs a Parser for the specified file.
     *
     * @param filename the name or path of the file to parse
     */
	public Parser(String filename) {
		this.filename = filename;
	}
	
	/**
     * Reads the specified file and checks for bracket syntax errors.
     * Accomplishes this using the supplied "Kitty's Parser Algorithm".
     * <p>
     * Opening brackets are pushed onto a stack along with their line numbers.
     * When a closing bracket is encountered, it is compared against the most
     * recently encountered opening bracket. Unmatched brackets are stored
     * in queues for later processing.
     * <p>
     * At the end of the file, any remaining opening brackets are transferred
     * from the stack into the error queue. The unmatched brackets are then
     * processed, and errors are printed in ascending line-number order.
     * <p>
     * Lines beginning with {@code //} are skipped. Angle brackets that appear
     * to be comparison operators are also ignored.
     *
     * @throws NullPointerException if an operation encounters an unexpected
     *         null reference
     * @throws EmptyQueueException if an empty queue operation is attempted
     */
	public void parseFile() throws NullPointerException, EmptyQueueException {
		
		MyQueue errorQ = new MyQueue(); // Holds opening brackets
		MyQueue errorQLine = new MyQueue(); // Holds line numbers from errorQ
		MyQueue extrasQ = new MyQueue(); // Holds closing brackets
		MyQueue extrasQLine = new MyQueue(); // Holds line numbers from extrasQ
		MyStack stack = new MyStack(); // Holds opening brackets
		MyStack stackLine = new MyStack(); // Holds line numbers from stack
		int errorCount = 0;
		int lineNumber = 0;
		
		// Tree Map to print the errors in ascending line order
		TreeMap<Integer, MyArrayList> errorMap = new TreeMap<>();
		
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
								
								// Pop the matching bracket, report the error
								addError(errorMap, stackLine.pop(), stack.pop());
								errorCount++;
								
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
				return;
			}
			// Reached end of file
			
			
			// Deal with remainders in stack and queues
			// If stack is not empty
			while (stack.size() > 0) {
				errorQ.enqueue(stack.pop());
				errorQLine.enqueue(stackLine.pop());
			}

			
			// Repeat until both queues are empty
			while (errorQ.size() > 0 || extrasQ.size() > 0) {
				
				// If either queue is empty
				if (errorQ.size() == 0) {
					errorCount++;
					addError(errorMap, extrasQLine.dequeue(), extrasQ.dequeue());
				}
				else if (extrasQ.size() == 0) {
					errorCount++;
					addError(errorMap, errorQLine.dequeue(), errorQ.dequeue());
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
						addError(errorMap, errorQLine.dequeue(), errorQ.dequeue());
						
					}
				}
				
			}
			
			if (errorCount == 0) {
				System.out.println("File: " + filename + " has no errors.");
			}
			
			else {
				System.out.println("Errors in file " + filename + ":");
				
				errorMap.forEach((line, errors) -> {
					for (int i = 0; i < errors.size(); i++) {
						System.out.println("Line " + line + ": Syntax error on \"" + errors.get(i) + "\".");
					}
				});
				
				System.out.println(errorCount + " error(s) found.");
			}
			
	}
	
	/**
     * Attempts to determine whether an angle bracket character (< or >) is being used
     * as a comparison operator rather than as a bracket.
     * <p>
     * The method checks the surrounding characters for patterns commonly
     * associated with comparison operators:
     * <ul>
     *     <li>A space immediately before and after the character.</li>
     *     <li>An equals sign immediately following the character (<= or >=).</li>
     * </ul>
     * This may not correctly identify every possible use of angle brackets.
     *
     * @param line the current line of source code being examined
     * @param index the position of the angle bracket character in the line
     * @return true if the character appears to be a comparison operator;
     *         false otherwise
     */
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
	
	/**
	 * Helper function to fix the problem of only being able to see one error per line.
	 * Adds a syntax error to the error map under its corresponding line number.
	 * If the line number already exists, the error is added to its existing list.
	 *
	 * @param errorMap the map containing syntax errors organized by line number
	 * @param line the line number where the error occurred
	 * @param error the unmatched bracket causing the syntax error
	 */
	private void addError(TreeMap<Integer, MyArrayList> errorMap, String line, String error) {
	    errorMap.computeIfAbsent(Integer.parseInt(line), k -> new MyArrayList())
	            .add(error);
	}

}
