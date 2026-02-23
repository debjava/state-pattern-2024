package com.ddlab.rnd;

public class JiraTask {

	private JiraTaskState state = new OpenState();

	public JiraTaskState getState() {
		return state;
	}

	public void setState(JiraTaskState state) {
		this.state = state;
	}

	public void previousState() {
		state.prev(this);
	}

	public void nextState() {
		state.next(this);
	}

	public void printStatus() {
		state.printStatus();
	}
}