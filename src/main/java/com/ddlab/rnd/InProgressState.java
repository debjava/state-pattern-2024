package com.ddlab.rnd;

public class InProgressState implements JiraTaskState {

	@Override
	public void next(JiraTask task) {
		task.setState(new ResolvedState());
	}

	@Override
	public void prev(JiraTask task) {
		task.setState(new OpenState());
	}

	@Override
	public void printStatus() {
		System.out.println("Task is in In Progress State - In Progress");
	}

}