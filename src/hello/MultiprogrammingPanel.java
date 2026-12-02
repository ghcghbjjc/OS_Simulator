package hello;

import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

public class MultiprogrammingPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField txtTotalRam;
	private JTextField txtJobId;
	private JTextField txtMemReq;
	private JTextField txtBurst;

	private JTable tblJobs;
	private DefaultTableModel modelJobs;

	private JProgressBar barRam;
	private JLabel lblDegree;
	private JLabel lblCpuUtil;
	private JLabel lblActiveStatus;
	private Timer simTimer;

	public MultiprogrammingPanel() {
		setLayout(null);

		// 1. RAM & Job Input (Cleaner without Clear button)
		JPanel pnlInput = new JPanel();
		pnlInput.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "1. Memory & Job Setup", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlInput.setBounds(10, 11, 280, 182);
		pnlInput.setLayout(null);
		add(pnlInput);

		JLabel lblRam = new JLabel("Total System RAM (MB):");
		lblRam.setBounds(12, 24, 150, 16);
		pnlInput.add(lblRam);

		txtTotalRam = new JTextField("1024");
		txtTotalRam.setBounds(165, 22, 100, 20);
		pnlInput.add(txtTotalRam);

		JLabel lblJid = new JLabel("Job ID:");
		lblJid.setBounds(12, 58, 120, 16);
		pnlInput.add(lblJid);

		txtJobId = new JTextField("J5");
		txtJobId.setBounds(165, 56, 100, 20);
		pnlInput.add(txtJobId);

		JLabel lblMem = new JLabel("Memory Required (MB):");
		lblMem.setBounds(12, 86, 150, 16);
		pnlInput.add(lblMem);

		txtMemReq = new JTextField("256");
		txtMemReq.setBounds(165, 84, 100, 20);
		pnlInput.add(txtMemReq);

		JLabel lblBst = new JLabel("CPU Burst Time (sec):");
		lblBst.setBounds(12, 114, 150, 16);
		pnlInput.add(lblBst);

		txtBurst = new JTextField("5");
		txtBurst.setBounds(165, 112, 100, 20);
		pnlInput.add(txtBurst);

		JButton btnAdd = new JButton("Add Job to Pool");
		btnAdd.setBounds(12, 145, 253, 25);
		pnlInput.add(btnAdd);

		// 2. Job Pool Table (Matches CPU Scheduling Queue Layout)
		JPanel pnlQueue = new JPanel();
		pnlQueue.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "2. Submitted Job Pool", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlQueue.setBounds(10, 201, 280, 312);
		pnlQueue.setLayout(null);
		add(pnlQueue);

		String[] cols = {"Job ID", "RAM (MB)", "Remaining (s)", "State"};
		modelJobs = new DefaultTableModel(cols, 0);
		tblJobs = new JTable(modelJobs);
		JScrollPane sp = new JScrollPane(tblJobs);
		sp.setBounds(12, 22, 256, 208);
		pnlQueue.add(sp);

		JButton btnRemove = new JButton("Remove");
		btnRemove.setBounds(12, 238, 128, 25);
		pnlQueue.add(btnRemove);

		JButton btnClear = new JButton("Clear");
		btnClear.setBounds(140, 238, 128, 25);
		pnlQueue.add(btnClear);


		// Full-width Run button below
		JButton btnStart = new JButton("Start Multiprogramming Simulation");
		btnStart.setBounds(12, 271, 256, 28);
		pnlQueue.add(btnStart);

		// 3. Right Column: Live Multiprogramming Monitor
		JPanel pnlMonitor = new JPanel();
		pnlMonitor.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Live RAM & CPU Multiprogramming Monitor", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlMonitor.setBounds(300, 11, 424, 502);
		pnlMonitor.setLayout(null);
		add(pnlMonitor);

		JLabel lblBarTitle = new JLabel("Main Memory (RAM) Occupancy:");
		lblBarTitle.setBounds(16, 32, 380, 16);
		pnlMonitor.add(lblBarTitle);

		barRam = new JProgressBar(0, 100);
		barRam.setStringPainted(true);
		barRam.setBounds(16, 54, 390, 32);
		pnlMonitor.add(barRam);

		lblDegree = new JLabel("Degree of Multiprogramming (Jobs in RAM): 0");
		lblDegree.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblDegree.setBounds(16, 108, 390, 20);
		pnlMonitor.add(lblDegree);

		lblCpuUtil = new JLabel("Estimated CPU Utilization: 0.0%");
		lblCpuUtil.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblCpuUtil.setForeground(new Color(0, 128, 0));
		lblCpuUtil.setBounds(16, 140, 390, 20);
		pnlMonitor.add(lblCpuUtil);

		lblActiveStatus = new JLabel("Status: Click Start to load jobs into RAM...");
		lblActiveStatus.setBounds(16, 174, 390, 20);
		pnlMonitor.add(lblActiveStatus);

		// Sample Jobs
		modelJobs.addRow(new Object[]{"J1", 300, 4, "Waiting"});
		modelJobs.addRow(new Object[]{"J2", 400, 6, "Waiting"});
		modelJobs.addRow(new Object[]{"J3", 250, 5, "Waiting"});
		modelJobs.addRow(new Object[]{"J4", 350, 4, "Waiting"});

		btnAdd.addActionListener(e -> {
			try {
				String jid = txtJobId.getText().trim();
				int mem = Integer.parseInt(txtMemReq.getText().trim());
				int bst = Integer.parseInt(txtBurst.getText().trim());
				if (jid.isEmpty() || mem <= 0 || bst <= 0) throw new NumberFormatException();

				modelJobs.addRow(new Object[]{jid, mem, bst, "Waiting"});
				txtJobId.setText("");
				txtMemReq.setText("");
				txtBurst.setText("");
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "Enter valid Job ID, Memory (> 0), and Burst (> 0).");
			}
		});

		btnRemove.addActionListener(e -> {
			int selectedRow = tblJobs.getSelectedRow();
			if (selectedRow != -1) {
				if (simTimer != null && simTimer.isRunning()) simTimer.stop();
				modelJobs.removeRow(selectedRow);
			} else {
				JOptionPane.showMessageDialog(this, "Please select a job row from the table first.");
			}
		});

		btnClear.addActionListener(e -> {
			if (simTimer != null) simTimer.stop();
			modelJobs.setRowCount(0);
			barRam.setValue(0);
			barRam.setString("0%");
			lblDegree.setText("Degree of Multiprogramming (Jobs in RAM): 0");
			lblCpuUtil.setText("Estimated CPU Utilization: 0.0%");
			lblActiveStatus.setText("Status: Cleared.");
		});

		btnStart.addActionListener(e -> startSimulation());
	}

	private void startSimulation() {
		if (simTimer != null && simTimer.isRunning()) simTimer.stop();

		int totalRam;
		try {
			totalRam = Integer.parseInt(txtTotalRam.getText().trim());
			if (totalRam <= 0) throw new NumberFormatException();
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Enter valid Total RAM.");
			return;
		}

		final int ramCap = totalRam;
		simTimer = new Timer(700, e -> {
			int usedRam = 0;
			int activeCount = 0;
			List<Integer> activeRows = new ArrayList<>();

			for (int i = 0; i < modelJobs.getRowCount(); i++) {
				int rem = Integer.parseInt(modelJobs.getValueAt(i, 2).toString());
				int mem = Integer.parseInt(modelJobs.getValueAt(i, 1).toString());

				if (rem > 0) {
					if (usedRam + mem <= ramCap) {
						usedRam += mem;
						activeCount++;
						activeRows.add(i);
						modelJobs.setValueAt("In RAM", i, 3);
					} else {
						modelJobs.setValueAt("Waiting (RAM Full)", i, 3);
					}
				} else {
					modelJobs.setValueAt("Completed", i, 3);
				}
			}

			int pct = (int) ((double) usedRam / ramCap * 100);
			barRam.setValue(pct);
			barRam.setString(usedRam + " / " + ramCap + " MB (" + pct + "%)");
			lblDegree.setText("Degree of Multiprogramming (Jobs in RAM): " + activeCount);

			double cpuUtil = activeCount == 0 ? 0.0 : (1.0 - Math.pow(0.5, activeCount)) * 100.0;
			lblCpuUtil.setText(String.format("Estimated CPU Utilization: %.1f%%", cpuUtil));

			if (activeRows.isEmpty()) {
				lblActiveStatus.setText("Status: All jobs completed!");
				((Timer) e.getSource()).stop();
			} else {
				int r = activeRows.get(0);
				int rem = Integer.parseInt(modelJobs.getValueAt(r, 2).toString()) - 1;
				modelJobs.setValueAt(rem, r, 2);
				lblActiveStatus.setText("Status: CPU executing " + modelJobs.getValueAt(r, 0) + " (Switching among " + activeCount + " loaded jobs)");
			}
		});
		simTimer.start();
	}
}
