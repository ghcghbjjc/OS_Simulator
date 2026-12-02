package hello;

public class GanttBlock {
	public String processId;
	public int startTime;
	public int endTime;

	public GanttBlock(String processId, int startTime, int endTime) {
		this.processId = processId;
		this.startTime = startTime;
		this.endTime = endTime;
	}
}
