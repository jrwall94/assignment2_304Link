package driver;

import appDomain.Parser;
import exceptions.EmptyQueueException;

public class Driver {

	public static void main(String[] args) throws NullPointerException, EmptyQueueException {
		Parser parser = new Parser("res/testC3.txt");
		
		parser.parseFile();

	}

}
