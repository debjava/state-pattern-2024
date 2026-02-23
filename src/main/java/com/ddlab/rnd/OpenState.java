package com.ddlab.rnd;

public class OpenState implements JiraTaskState {

	@Override
	public void next(JiraTask task) {
		task.setState(new InProgressState());
	}

	@Override
	public void prev(JiraTask task) {
		System.out.println("The Task is in Open State.");
	}

	@Override
	public void printStatus() {
		System.out.println("Task is in Open State.");
	}

}