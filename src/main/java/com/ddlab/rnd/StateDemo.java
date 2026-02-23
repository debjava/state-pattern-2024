package com.ddlab.rnd;

public class StateDemo {

	public static void main(String[] args) {

		JiraTask task = new JiraTask();
		task.printStatus();

		task.nextState();
		task.printStatus();

		task.nextState();
		task.printStatus();
//
//		task.nextState();
//		task.printStatus();
		task.previousState();
		task.printStatus();
	}
}