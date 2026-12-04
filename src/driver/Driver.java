package driver;

import appDomain.Parser;
import exceptions.EmptyQueueException;

public class Driver {

	public static void main(String[] args) throws NullPointerException, EmptyQueueException {
		
		if (args.length != 1) {
			System.err.println("ERROR: Please provide exactly one argument with the file to parse.");
			return;
		}
		
		Parser parser = new Parser(args[0]);
		
		parser.parseFile();

	}

}
