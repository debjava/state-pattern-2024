package com.ddlab.rnd;

public interface JiraTaskState {

	void next(JiraTask task);

	void prev(JiraTask task);

	void printStatus();
}