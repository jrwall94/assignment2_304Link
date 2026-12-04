package driver;

import appDomain.Parser;
import exceptions.EmptyQueueException;


/**
 * Runs the bracket parser on the file given on the command line.
 */
public class Driver {

	
	/**
	 * Parses the given file and prints any bracket errors.
	 *
	 * @param args the file to parse
	 * @throws NullPointerException if {@code null} value is found while parsing
	 * @throws EmptyQueueException if an empty queue is used while parsing
	 */
	public static void main(String[] args) throws NullPointerException, EmptyQueueException {
		
		if (args.length != 1) {
			System.err.println("ERROR: Please provide exactly one argument with the file to parse.");
			return;
		}
		
		Parser parser = new Parser(args[0]);
		
		parser.parseFile();

	}

}
