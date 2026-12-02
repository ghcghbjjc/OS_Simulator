package hello;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.SystemColor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

@SuppressWarnings({ "rawtypes", "unchecked" })
public class CPUScheduler extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField txtQuantum;
	private JTextField txtPid;
	private JTextField txtArrival;
	private JTextField txtBurst;
	private JTextField txtPriority;
	private JTable table;
	private DefaultTableModel tableModel;
	private JTable resultsTable;
	private DefaultTableModel resultsModel;
	private GanttChartPanel ganttChart;
	private JLabel lblAvgTAT;
	private JLabel lblAvgWT;

	public CPUScheduler() {
		setLayout(null);

		// --- INPUT PANEL ---
		JPanel panelInput = new JPanel();
		panelInput.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Input",
				TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		panelInput.setBounds(10, 11, 260, 94);
		panelInput.setLayout(null);
		add(panelInput);

		String[] algorithms = { "FCFS", "SJF", "SRTF", "Priority (Non-Preemptive)", "Priority (Preemptive)", "Round Robin" };
		JComboBox comboBox = new JComboBox(algorithms);
		comboBox.setBounds(105, 28, 140, 22);
		panelInput.add(comboBox);

		txtQuantum = new JTextField();
		txtQuantum.setBounds(105, 61, 140, 20);
		txtQuantum.setColumns(10);
		panelInput.add(txtQuantum);

		JLabel lblAlgo = new JLabel("Algorithm:");
		lblAlgo.setBounds(10, 32, 85, 14);
		panelInput.add(lblAlgo);

		JLabel lblQuantum = new JLabel("Time Quantum:");
		lblQuantum.setBounds(10, 64, 90, 14);
		panelInput.add(lblQuantum);

		// --- PROCESS INPUT PANEL ---
		JPanel panelProcessInput = new JPanel();
		panelProcessInput.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Process Input",
				TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		panelProcessInput.setBounds(10, 116, 260, 178);
		panelProcessInput.setLayout(null);
		add(panelProcessInput);

		JLabel lblPid = new JLabel("Process ID:");
		lblPid.setBounds(10, 28, 85, 14);
		panelProcessInput.add(lblPid);

		JLabel lblArrival = new JLabel("Arrival Time:");
		lblArrival.setBounds(10, 55, 85, 14);
		panelProcessInput.add(lblArrival);

		JLabel lblBurst = new JLabel("Burst Time:");
		lblBurst.setBounds(10, 82, 85, 14);
		panelProcessInput.add(lblBurst);

		JLabel lblPriority = new JLabel("Priority (1=High):");
		lblPriority.setBounds(10, 109, 105, 14);
		panelProcessInput.add(lblPriority);

		txtPid = new JTextField();
		txtPid.setBounds(122, 25, 123, 20);
		txtPid.setColumns(10);
		panelProcessInput.add(txtPid);

		txtArrival = new JTextField();
		txtArrival.setBounds(122, 52, 123, 20);
		txtArrival.setColumns(10);
		panelProcessInput.add(txtArrival);

		txtBurst = new JTextField();
		txtBurst.setBounds(122, 79, 123, 20);
		txtBurst.setColumns(10);
		panelProcessInput.add(txtBurst);

		txtPriority = new JTextField();
		txtPriority.setBounds(122, 106, 123, 20);
		txtPriority.setColumns(10);
		panelProcessInput.add(txtPriority);

		JButton btnAdd = new JButton("Add Process");
		btnAdd.setBounds(10, 140, 235, 23);
		panelProcessInput.add(btnAdd);

		// --- PROCESS QUEUE PANEL ---
		JPanel panelQueue = new JPanel();
		panelQueue.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Process Queue",
				TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		panelQueue.setBounds(10, 302, 260, 211);
		panelQueue.setLayout(null);
		add(panelQueue);

		String[] columnNames = { "Process ID", "Arrival Time", "Burst Time", "Priority" };
		tableModel = new DefaultTableModel(columnNames, 0);
		table = new JTable(tableModel);

		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(10, 20, 240, 112);
		panelQueue.add(scrollPane);

		JButton btnRemove = new JButton("Remove");
		btnRemove.setBounds(10, 142, 113, 23);
		panelQueue.add(btnRemove);

		JButton btnClear = new JButton("Clear");
		btnClear.setBounds(122, 142, 128, 23);
		panelQueue.add(btnClear);

		JButton btnRun = new JButton("Run Simulation");
		btnRun.setBounds(10, 175, 240, 23);
		panelQueue.add(btnRun);

		// --- GANTT CHART PANEL ---
		JPanel panelGantt = new JPanel();
		panelGantt.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow), "Gantt Chart",
				TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panelGantt.setBounds(286, 11, 438, 159);
		panelGantt.setLayout(null);
		add(panelGantt);

		ganttChart = new GanttChartPanel();
		ganttChart.setBackground(Color.WHITE);
		ganttChart.setBounds(10, 20, 418, 128);
		panelGantt.add(ganttChart);

		// --- CALCULATION RESULT PANEL ---
		JPanel panelResults = new JPanel();
		panelResults.setBorder(new TitledBorder(new LineBorder(new Color(160, 160, 160)), "Calculation Result",
				TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panelResults.setBounds(286, 181, 438, 332);
		panelResults.setLayout(null);
		add(panelResults);

		String[] resultColumns = { "Process ID", "Arrival Time", "Burst Time", "Completion Time", "Turnaround Time",
				"Waiting Time" };
		resultsModel = new DefaultTableModel(resultColumns, 0);
		resultsTable = new JTable(resultsModel);

		JScrollPane resultsScrollPane = new JScrollPane(resultsTable);
		resultsScrollPane.setBounds(10, 22, 418, 245);
		panelResults.add(resultsScrollPane);

		lblAvgTAT = new JLabel("Average Turnaround Time: 0.00");
		lblAvgTAT.setBounds(12, 278, 250, 16);
		panelResults.add(lblAvgTAT);

		lblAvgWT = new JLabel("Average Waiting Time: 0.00");
		lblAvgWT.setBounds(12, 300, 250, 16);
		panelResults.add(lblAvgWT);

		// ==========================================
		// BUTTON & DROPDOWN ACTIONS
		// ==========================================
		txtQuantum.setEnabled(false);
		txtPriority.setEnabled(false);

		comboBox.addActionListener(e -> {
			String selected = (String) comboBox.getSelectedItem();
			txtQuantum.setEnabled("Round Robin".equals(selected));
			txtPriority.setEnabled(selected != null && selected.startsWith("Priority"));
		});

		// Add Process Button
		btnAdd.addActionListener(e -> {
			String pid = txtPid.getText().trim();
			String atText = txtArrival.getText().trim();
			String btText = txtBurst.getText().trim();
			String selected = (String) comboBox.getSelectedItem();
			boolean isPriority = selected != null && selected.startsWith("Priority");
			String prioText = txtPriority.getText().trim();

			if (pid.isEmpty() || atText.isEmpty() || btText.isEmpty() || (isPriority && prioText.isEmpty())) {
				JOptionPane.showMessageDialog(this, "Please fill in all required process fields.");
				return;
			}
			try {
				int at = Integer.parseInt(atText);
				int bt = Integer.parseInt(btText);
				int prio = (!prioText.isEmpty()) ? Integer.parseInt(prioText) : 0;

				if (at < 0 || bt <= 0 || prio < 0) {
					throw new NumberFormatException();
				}

				tableModel.addRow(new Object[] { pid, at, bt, prio });
				txtPid.setText("");
				txtArrival.setText("");
				txtBurst.setText("");
				txtPriority.setText("");
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "Arrival Time & Priority must be >= 0, and Burst Time > 0.");
			}
		});

		// Remove Selected Row Button
		btnRemove.addActionListener(e -> {
			int selectedRow = table.getSelectedRow();
			if (selectedRow != -1) {
				tableModel.removeRow(selectedRow);
			}
		});

		// Clear All Button
		btnClear.addActionListener(e -> {
			tableModel.setRowCount(0);
			resultsModel.setRowCount(0);
			ganttChart.setBlocks(new ArrayList());
			lblAvgTAT.setText("Average Turnaround Time: 0.00");
			lblAvgWT.setText("Average Waiting Time: 0.00");
		});

		// Run Simulation Button
		btnRun.addActionListener(e -> {
			if (tableModel.getRowCount() == 0) {
				JOptionPane.showMessageDialog(this, "Add at least one process first.");
				return;
			}

			String selectedAlgo = (String) comboBox.getSelectedItem();
			int quantum = 1;

			if ("Round Robin".equals(selectedAlgo)) {
				try {
					quantum = Integer.parseInt(txtQuantum.getText().trim());
					if (quantum <= 0)
						throw new NumberFormatException();
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(this, "Enter a valid positive Time Quantum.");
					return;
				}
			}

			List inputList = new ArrayList();
			for (int i = 0; i < tableModel.getRowCount(); i++) {
				String pid = tableModel.getValueAt(i, 0).toString();
				int at = Integer.parseInt(tableModel.getValueAt(i, 1).toString());
				int bt = Integer.parseInt(tableModel.getValueAt(i, 2).toString());
				int prio = Integer.parseInt(tableModel.getValueAt(i, 3).toString());
				inputList.add(new ProcessInfo(pid, at, bt, prio));
			}

			SimulationOutput out = run(selectedAlgo, inputList, quantum);

			// Update Gantt Chart
			ganttChart.setBlocks(out.ganttBlocks);

			// Update Calculation Result Table
			resultsModel.setRowCount(0);
			for (int i = 0; i < out.processes.size(); i++) {
				ProcessInfo p = (ProcessInfo) out.processes.get(i);
				resultsModel.addRow(new Object[] { p.pid, p.arrivalTime, p.burstTime, p.completionTime,
						p.turnaroundTime, p.waitingTime });
			}

			// Update Averages
			lblAvgTAT.setText(String.format("Average Turnaround Time: %.2f", out.avgTAT));
			lblAvgWT.setText(String.format("Average Waiting Time: %.2f", out.avgWT));
		});
	}

	// ==========================================
	// GANTT CHART PANEL
	// ==========================================
	class GanttChartPanel extends JPanel {
		private static final long serialVersionUID = 1L;
		private List blocks = new ArrayList();
		private final Color[] colors = {
		new Color(102, 178, 255),
		new Color(153, 255, 153),
		new Color(255, 204, 102),
		new Color(255, 153, 204),
		new Color(204, 153, 255)
		};
		public void setBlocks(List blocks) {
		this.blocks = blocks;
		repaint();
		}
		@Override
		protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		if (blocks == null || blocks.isEmpty()) {
		g.drawString("Run simulation to view Gantt Chart...", 15, 65);
		return;
		}
		GanttBlock lastBlock = (GanttBlock) blocks.get(blocks.size() - 1);
		int totalTime = lastBlock.endTime;
		if (totalTime == 0)
		totalTime = 1;
		int margin = 15;
		int chartWidth = getWidth() - (margin * 2);
		int barHeight = 50;
		int y = 30;
		g.drawString("0", margin - 3, y + barHeight + 18);
		for (int i = 0; i < blocks.size(); i++) {
		GanttBlock b = (GanttBlock) blocks.get(i);
		int x1 = margin + (int) ((double) b.startTime / totalTime * chartWidth);
		int x2 = margin + (int) ((double) b.endTime / totalTime * chartWidth);
		int blockWidth = Math.max(x2 - x1, 22);
		if (b.processId.equalsIgnoreCase("IDLE")) {
		g.setColor(Color.LIGHT_GRAY);
		} else {
		g.setColor(colors[i % colors.length]);
		}
		g.fillRect(x1, y, blockWidth, barHeight);
		g.setColor(Color.BLACK);
		g.drawRect(x1, y, blockWidth, barHeight);
		g.drawString(b.processId, x1 + (blockWidth / 2) - 8, y + 30);
		g.drawString(String.valueOf(b.endTime), x1 + blockWidth - 6, y + barHeight + 18);
		}
		}
		}
		// ==========================================
		// SCHEDULING MODELS & ALGORITHMS
		// ==========================================
		public static class ProcessInfo {
		public String pid;
		public int arrivalTime;
		public int burstTime;
		public int priority;
		public int remainingTime;
		public int completionTime;
		public int turnaroundTime;
		public int waitingTime;
		public ProcessInfo(String pid, int arrivalTime, int burstTime) {
		this(pid, arrivalTime, burstTime, 0);
		}
		public ProcessInfo(String pid, int arrivalTime, int burstTime, int priority) {
		this.pid = pid;
		this.arrivalTime = arrivalTime;
		this.burstTime = burstTime;
		this.priority = priority;
		this.remainingTime = burstTime;
		}
		}
		public static class SimulationOutput {
		public List processes;
		public List ganttBlocks;
		public double avgTAT;
		public double avgWT;
		public SimulationOutput(List processes, List ganttBlocks) {
		this.processes = processes;
		this.ganttBlocks = ganttBlocks;
		double totalTAT = 0;
		double totalWT = 0;
		for (int i = 0; i < processes.size(); i++) {
		ProcessInfo p = (ProcessInfo) processes.get(i);
		p.turnaroundTime = p.completionTime - p.arrivalTime;
		p.waitingTime = p.turnaroundTime - p.burstTime;
		totalTAT += p.turnaroundTime;
		totalWT += p.waitingTime;
		}
		this.avgTAT = processes.isEmpty() ? 0 : totalTAT / processes.size();
		this.avgWT = processes.isEmpty() ? 0 : totalWT / processes.size();
		}
		}
		public static SimulationOutput run(String algorithm, List inputList, int quantum) {
		List list = new ArrayList();
		for (int i = 0; i < inputList.size(); i++) {
		ProcessInfo p = (ProcessInfo) inputList.get(i);
		list.add(new ProcessInfo(p.pid, p.arrivalTime, p.burstTime, p.priority));
		}
		switch (algorithm) {
		case "SJF":
		return runSJF(list);
		case "SRTF":
		return runSRTF(list);
		case "Priority (Non-Preemptive)":
		return runPriorityNonPreemptive(list);
		case "Priority (Preemptive)":
		return runPriorityPreemptive(list);
		case "Round Robin":
		return runRoundRobin(list, quantum);
		default:
		return runFCFS(list);
		}
		}
		private static void sortByArrival(List list) {
		Collections.sort(list, new Comparator() {
		@Override
		public int compare(Object o1, Object o2) {
		return Integer.compare(((ProcessInfo) o1).arrivalTime, ((ProcessInfo) o2).arrivalTime);
		}
		});
		}
		private static SimulationOutput runFCFS(List list) {
		sortByArrival(list);
		List blocks = new ArrayList();
		int currentTime = 0;
		for (int i = 0; i < list.size(); i++) {
		ProcessInfo p = (ProcessInfo) list.get(i);
		if (currentTime < p.arrivalTime) {
		blocks.add(new GanttBlock("IDLE", currentTime, p.arrivalTime));
		currentTime = p.arrivalTime;
		}
		blocks.add(new GanttBlock(p.pid, currentTime, currentTime + p.burstTime));
		currentTime += p.burstTime;
		p.completionTime = currentTime;
		}
		return new SimulationOutput(list, blocks);
		}
		private static SimulationOutput runSJF(List list) {
		List blocks = new ArrayList();
		int n = list.size();
		boolean[] done = new boolean[n];
		int completed = 0, currentTime = 0;
		while (completed < n) {
		int idx = -1;
		int minBurst = Integer.MAX_VALUE;
		for (int i = 0; i < n; i++) {
		ProcessInfo p = (ProcessInfo) list.get(i);
		if (!done[i] && p.arrivalTime <= currentTime) {
		if (p.burstTime < minBurst) {
		minBurst = p.burstTime;
		idx = i;
		}
		}
		}
		if (idx == -1) {
		int nextArrival = Integer.MAX_VALUE;
		for (int i = 0; i < n; i++) {
		ProcessInfo p = (ProcessInfo) list.get(i);
		if (!done[i]) nextArrival = Math.min(nextArrival, p.arrivalTime);
		}
		blocks.add(new GanttBlock("IDLE", currentTime, nextArrival));
		currentTime = nextArrival;
		} else {
		ProcessInfo p = (ProcessInfo) list.get(idx);
		blocks.add(new GanttBlock(p.pid, currentTime, currentTime + p.burstTime));
		currentTime += p.burstTime;
		p.completionTime = currentTime;
		done[idx] = true;
		completed++;
		}
		}
		return new SimulationOutput(list, blocks);
		}
		private static SimulationOutput runSRTF(List list) {
		List blocks = new ArrayList();
		int n = list.size();
		int completed = 0, currentTime = 0;
		while (completed < n) {
		int idx = -1;
		int minRem = Integer.MAX_VALUE;
		for (int i = 0; i < n; i++) {
		ProcessInfo p = (ProcessInfo) list.get(i);
		if (p.arrivalTime <= currentTime && p.remainingTime > 0) {
		if (p.remainingTime < minRem) {
		minRem = p.remainingTime;
		idx = i;
		}
		}
		}
		if (idx == -1) {
		addOrMergeBlock(blocks, "IDLE", currentTime, currentTime + 1);
		currentTime++;
		} else {
		ProcessInfo p = (ProcessInfo) list.get(idx);
		addOrMergeBlock(blocks, p.pid, currentTime, currentTime + 1);
		p.remainingTime--;
		currentTime++;
		if (p.remainingTime == 0) {
		p.completionTime = currentTime;
		completed++;
		}
		}
		}
		return new SimulationOutput(list, blocks);
		}
		private static SimulationOutput runPriorityNonPreemptive(List list) {
		List blocks = new ArrayList();
		int n = list.size();
		boolean[] done = new boolean[n];
		int completed = 0, currentTime = 0;
		while (completed < n) {
		int idx = -1;
		int highestPriority = Integer.MAX_VALUE;
		for (int i = 0; i < n; i++) {
		ProcessInfo p = (ProcessInfo) list.get(i);
		if (!done[i] && p.arrivalTime <= currentTime) {
		if (p.priority < highestPriority) {
		highestPriority = p.priority;
		idx = i;
		}
		}
		}
		if (idx == -1) {
		int nextArrival = Integer.MAX_VALUE;
		for (int i = 0; i < n; i++) {
		ProcessInfo p = (ProcessInfo) list.get(i);
		if (!done[i]) nextArrival = Math.min(nextArrival, p.arrivalTime);
		}
		blocks.add(new GanttBlock("IDLE", currentTime, nextArrival));
		currentTime = nextArrival;
		} else {
		ProcessInfo p = (ProcessInfo) list.get(idx);
		blocks.add(new GanttBlock(p.pid, currentTime, currentTime + p.burstTime));
		currentTime += p.burstTime;
		p.completionTime = currentTime;
		done[idx] = true;
		completed++;
		}
		}
		return new SimulationOutput(list, blocks);
		}
		private static SimulationOutput runPriorityPreemptive(List list) {
		List blocks = new ArrayList();
		int n = list.size();
		int completed = 0, currentTime = 0;
		while (completed < n) {
		int idx = -1;
		int highestPriority = Integer.MAX_VALUE;
		for (int i = 0; i < n; i++) {
		ProcessInfo p = (ProcessInfo) list.get(i);
		if (p.arrivalTime <= currentTime && p.remainingTime > 0) {
		if (p.priority < highestPriority) {
		highestPriority = p.priority;
		idx = i;
		}
		}
		}
		if (idx == -1) {
		addOrMergeBlock(blocks, "IDLE", currentTime, currentTime + 1);
		currentTime++;
		} else {
		ProcessInfo p = (ProcessInfo) list.get(idx);
		addOrMergeBlock(blocks, p.pid, currentTime, currentTime + 1);
		p.remainingTime--;
		currentTime++;
		if (p.remainingTime == 0) {
		p.completionTime = currentTime;
		completed++;
		}
		}
		}
		return new SimulationOutput(list, blocks);
		}
		private static SimulationOutput runRoundRobin(List list, int quantum) {
		sortByArrival(list);
		List blocks = new ArrayList();
		LinkedList queue = new LinkedList();
		int n = list.size();
		boolean[] inQueue = new boolean[n];
		int completed = 0, currentTime = 0;
		while (completed < n) {
		for (int i = 0; i < n; i++) {
		ProcessInfo p = (ProcessInfo) list.get(i);
		if (!inQueue[i] && p.arrivalTime <= currentTime && p.remainingTime > 0) {
		queue.add(p);
		inQueue[i] = true;
		}
		}
		if (queue.isEmpty()) {
		addOrMergeBlock(blocks, "IDLE", currentTime, currentTime + 1);
		currentTime++;
		continue;
		}
		ProcessInfo p = (ProcessInfo) queue.poll();
		int execTime = Math.min(quantum, p.remainingTime);
		blocks.add(new GanttBlock(p.pid, currentTime, currentTime + execTime));
		p.remainingTime -= execTime;
		currentTime += execTime;
		for (int i = 0; i < n; i++) {
		ProcessInfo nextP = (ProcessInfo) list.get(i);
		if (!inQueue[i] && nextP.arrivalTime <= currentTime && nextP.remainingTime > 0) {
		queue.add(nextP);
		inQueue[i] = true;
		}
		}
		if (p.remainingTime > 0) {
		queue.add(p);
		} else {
		p.completionTime = currentTime;
		completed++;
		}
		}
		return new SimulationOutput(list, blocks);
		}
		private static void addOrMergeBlock(List blocks, String pid, int start, int end) {
		if (!blocks.isEmpty()) {
		GanttBlock last = (GanttBlock) blocks.get(blocks.size() - 1);
		if (last.processId.equals(pid)) {
		last.endTime = end;
		return;
		}
		}
		blocks.add(new GanttBlock(pid, start, end));
		}
		}