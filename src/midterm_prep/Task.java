package midterm_prep;

import java.util.Objects;

public class Task {
	private String title;
	private Priority priority;
	private String deadline;
	
	public Task(String title,Priority priority,String deadline) {
		this.title = title;
		this.priority = priority;
		this.deadline = deadline;
	}
	
	public String getTitle() {
		return title;
	}
	
	public Priority getPriority() {
		return priority;
	}
	
	public String getdeadline() {
		return deadline;
	}
	
	@Override
	public boolean equals(Object obj) {
		if(this == obj) return true;
		if(obj == null || getClass()!=obj.getClass()) return false;
		
		Task other = (Task) obj;
		
		return Objects.equals(title, other.title) &&
				priority == other.priority;
	}
}