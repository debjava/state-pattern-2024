package com.ddlab.rnd;

public class ResolvedState implements JiraTaskState {

	@Override
	public void next(JiraTask task) {
		System.out.println("Task has been resolved.");
	}

	@Override
	public void prev(JiraTask task) {
		task.setState(new InProgressState());
	}

	@Override
	public void printStatus() {
		System.out.println("Task has been resolved - Resolve.");
	}

}