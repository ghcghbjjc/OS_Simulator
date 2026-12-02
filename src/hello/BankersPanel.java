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
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

public class BankersPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField txtProcesses;
	private JTextField txtResources;

	private JTable tblAvailable;
	private DefaultTableModel modelAvailable;

	private JTable tblAllocation;
	private DefaultTableModel modelAllocation;

	private JTable tblMax;
	private DefaultTableModel modelMax;

	private JTable tblNeed;
	private DefaultTableModel modelNeed;

	private JTextArea txtSteps;
	private JLabel lblStatus;
	private JLabel lblSequence;

	public BankersPanel() {
		setLayout(null);

		JPanel pnlSetup = new JPanel();
		pnlSetup.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "1. System Setup", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlSetup.setBounds(10, 11, 330, 105);
		pnlSetup.setLayout(null);
		add(pnlSetup);

		JLabel lblProc = new JLabel("Number of Processes (n):");
		lblProc.setBounds(12, 24, 165, 16);
		pnlSetup.add(lblProc);

		txtProcesses = new JTextField("5");
		txtProcesses.setBounds(185, 22, 130, 20);
		pnlSetup.add(txtProcesses);

		JLabel lblRes = new JLabel("Number of Resources (m):");
		lblRes.setBounds(12, 50, 165, 16);
		pnlSetup.add(lblRes);

		txtResources = new JTextField("3");
		txtResources.setBounds(185, 48, 130, 20);
		pnlSetup.add(txtResources);

		JButton btnGenerate = new JButton("Generate Grids");
		btnGenerate.setBounds(12, 74, 150, 23);
		pnlSetup.add(btnGenerate);

		JButton btnSample = new JButton("Load Sample");
		btnSample.setBounds(168, 74, 147, 23);
		pnlSetup.add(btnSample);

		JPanel pnlAvail = new JPanel();
		pnlAvail.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "2. Available Resources", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlAvail.setBounds(10, 122, 330, 82);
		pnlAvail.setLayout(null);
		add(pnlAvail);

		JLabel lblAvailHint = new JLabel("Available instances for each resource type:");
		lblAvailHint.setBounds(12, 18, 300, 14);
		pnlAvail.add(lblAvailHint);

		modelAvailable = new DefaultTableModel();
		tblAvailable = new JTable(modelAvailable);
		JScrollPane spAvail = new JScrollPane(tblAvailable);
		spAvail.setBounds(12, 36, 306, 38);
		pnlAvail.add(spAvail);

		JPanel pnlMatrices = new JPanel();
		pnlMatrices.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "3. Allocation & Max Matrices", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlMatrices.setBounds(10, 210, 330, 303);
		pnlMatrices.setLayout(null);
		add(pnlMatrices);

		JLabel lblAlloc = new JLabel("Allocation Matrix (Currently Allocated):");
		lblAlloc.setBounds(12, 20, 280, 14);
		pnlMatrices.add(lblAlloc);

		modelAllocation = new DefaultTableModel();
		tblAllocation = new JTable(modelAllocation);
		JScrollPane spAlloc = new JScrollPane(tblAllocation);
		spAlloc.setBounds(12, 38, 306, 100);
		pnlMatrices.add(spAlloc);

		JLabel lblMax = new JLabel("Max Matrix (Maximum Demand):");
		lblMax.setBounds(12, 145, 280, 14);
		pnlMatrices.add(lblMax);

		modelMax = new DefaultTableModel();
		tblMax = new JTable(modelMax);
		JScrollPane spMax = new JScrollPane(tblMax);
		spMax.setBounds(12, 163, 306, 100);
		pnlMatrices.add(spMax);

		JButton btnCheck = new JButton("Check Safe State");
		btnCheck.setBounds(12, 270, 195, 24);
		pnlMatrices.add(btnCheck);

		JButton btnClear = new JButton("Clear");
		btnClear.setBounds(215, 270, 103, 24);
		pnlMatrices.add(btnClear);

		JPanel pnlNeed = new JPanel();
		pnlNeed.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Calculated Need Matrix (Max - Allocation)", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlNeed.setBounds(350, 11, 374, 155);
		pnlNeed.setLayout(null);
		add(pnlNeed);

		modelNeed = new DefaultTableModel() {
			private static final long serialVersionUID = 1L;
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tblNeed = new JTable(modelNeed);
		JScrollPane spNeed = new JScrollPane(tblNeed);
		spNeed.setBounds(12, 22, 350, 122);
		pnlNeed.add(spNeed);

		JPanel pnlSteps = new JPanel();
		pnlSteps.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Step-by-Step Safety Trace", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlSteps.setBounds(350, 174, 374, 245);
		pnlSteps.setLayout(null);
		add(pnlSteps);

		txtSteps = new JTextArea();
		txtSteps.setEditable(false);
		txtSteps.setFont(new Font("Monospaced", Font.PLAIN, 11));
		JScrollPane spSteps = new JScrollPane(txtSteps);
		spSteps.setBounds(12, 22, 350, 212);
		pnlSteps.add(spSteps);

		JPanel pnlResult = new JPanel();
		pnlResult.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "System State Result", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlResult.setBounds(350, 427, 374, 86);
		pnlResult.setLayout(null);
		add(pnlResult);

		lblStatus = new JLabel("Status: Waiting for simulation...");
		lblStatus.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblStatus.setBounds(14, 24, 345, 20);
		pnlResult.add(lblStatus);

		lblSequence = new JLabel("Safe Sequence: -");
		lblSequence.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblSequence.setBounds(14, 50, 345, 20);
		pnlResult.add(lblSequence);

		generateGrids(5, 3);

		btnGenerate.addActionListener(e -> {
			try {
				int n = Integer.parseInt(txtProcesses.getText().trim());
				int m = Integer.parseInt(txtResources.getText().trim());
				if (n <= 0 || m <= 0) throw new NumberFormatException();
				generateGrids(n, m);
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "Enter valid positive integers for Processes and Resources.");
			}
		});

		btnSample.addActionListener(e -> loadSampleData());

		btnClear.addActionListener(e -> {
			try {
				int n = Integer.parseInt(txtProcesses.getText().trim());
				int m = Integer.parseInt(txtResources.getText().trim());
				generateGrids(n, m);
			} catch (NumberFormatException ex) {
				generateGrids(5, 3);
			}
			txtSteps.setText("");
			lblStatus.setForeground(Color.BLACK);
			lblStatus.setText("Status: Waiting for simulation...");
			lblSequence.setText("Safe Sequence: -");
		});

		btnCheck.addActionListener(e -> runBankersAlgorithm());
	}

	private void generateGrids(int n, int m) {
		modelAvailable.setRowCount(0);
		modelAvailable.setColumnCount(0);
		List<Object> emptyAvail = new ArrayList<>();
		for (int j = 0; j < m; j++) {
			modelAvailable.addColumn("R" + j);
			emptyAvail.add("");
		}
		modelAvailable.addRow(emptyAvail.toArray());

		modelAllocation.setRowCount(0);
		modelAllocation.setColumnCount(0);
		modelMax.setRowCount(0);
		modelMax.setColumnCount(0);
		modelNeed.setRowCount(0);
		modelNeed.setColumnCount(0);

		modelAllocation.addColumn("Process");
		modelMax.addColumn("Process");
		modelNeed.addColumn("Process");
		for (int j = 0; j < m; j++) {
			modelAllocation.addColumn("R" + j);
			modelMax.addColumn("R" + j);
			modelNeed.addColumn("R" + j);
		}

		for (int i = 0; i < n; i++) {
			List<Object> row = new ArrayList<>();
			row.add("P" + i);
			for (int j = 0; j < m; j++) row.add("");
			modelAllocation.addRow(row.toArray());
			modelMax.addRow(row.toArray());
			modelNeed.addRow(row.toArray());
		}
	}

	private void loadSampleData() {
		txtProcesses.setText("5");
		txtResources.setText("3");
		generateGrids(5, 3);

		modelAvailable.setValueAt(3, 0, 0);
		modelAvailable.setValueAt(3, 0, 1);
		modelAvailable.setValueAt(2, 0, 2);

		int[][] alloc = {{0, 1, 0}, {2, 0, 0}, {3, 0, 2}, {2, 1, 1}, {0, 0, 2}};
		int[][] max = {{7, 5, 3}, {3, 2, 2}, {9, 0, 2}, {2, 2, 2}, {4, 3, 3}};

		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 3; j++) {
				modelAllocation.setValueAt(alloc[i][j], i, j + 1);
				modelMax.setValueAt(max[i][j], i, j + 1);
			}
		}
	}

	private void runBankersAlgorithm() {
		if (tblAvailable.isEditing()) tblAvailable.getCellEditor().stopCellEditing();
		if (tblAllocation.isEditing()) tblAllocation.getCellEditor().stopCellEditing();
		if (tblMax.isEditing()) tblMax.getCellEditor().stopCellEditing();

		int n = modelAllocation.getRowCount();
		int m = modelAvailable.getColumnCount();

		List<Integer> work = new ArrayList<>();
		List<List<Integer>> alloc = new ArrayList<>();
		List<List<Integer>> need = new ArrayList<>();

		try {
			for (int j = 0; j < m; j++) {
				int w = Integer.parseInt(modelAvailable.getValueAt(0, j).toString().trim());
				if (w < 0) throw new NumberFormatException();
				work.add(w);
			}

			for (int i = 0; i < n; i++) {
				List<Integer> aRow = new ArrayList<>();
				List<Integer> nRow = new ArrayList<>();
				for (int j = 0; j < m; j++) {
					int a = Integer.parseInt(modelAllocation.getValueAt(i, j + 1).toString().trim());
					int mx = Integer.parseInt(modelMax.getValueAt(i, j + 1).toString().trim());
					if (a < 0 || mx < 0) throw new NumberFormatException();
					int nd = mx - a;
					if (nd < 0) {
						JOptionPane.showMessageDialog(this, "Error at P" + i + ": Allocation cannot exceed Max.");
						return;
					}
					aRow.add(a);
					nRow.add(nd);
					modelNeed.setValueAt(nd, i, j + 1);
				}
				alloc.add(aRow);
				need.add(nRow);
			}
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Please fill all matrix cells with valid non-negative integers.");
			return;
		}

		List<Boolean> finish = new ArrayList<>();
		for (int i = 0; i < n; i++) finish.add(false);
		List safeSeq = new ArrayList<>();
		StringBuilder log = new StringBuilder();
		log.append("Initial Work (Available): ").append(work).append("\n\n");
		int count = 0;
		while (count < n) {
		boolean found = false;
		for (int i = 0; i < n; i++) {
		if (!finish.get(i)) {
		boolean canRun = true;
		for (int j = 0; j < m; j++) {
		if (need.get(i).get(j) > work.get(j)) {
		canRun = false;
		break;
		}
		}
		if (canRun) {
		log.append("P").append(i).append(" Need ").append(need.get(i))
		.append(" <= Work ").append(work).append(" -> SAFE\n");
		for (int j = 0; j < m; j++) {
		work.set(j, work.get(j) + alloc.get(i).get(j));
		}
		log.append("   P").append(i).append(" finishes. New Work: ").append(work).append("\n\n");
		finish.set(i, true);
		safeSeq.add("P" + i);
		count++;
		found = true;
		}
		}
		}
		if (!found) break;
		}
		txtSteps.setText(log.toString());
		if (count == n) {
		lblStatus.setForeground(new Color(0, 128, 0));
		lblStatus.setText("Status: SAFE STATE (No Deadlock)");
		lblSequence.setText("Safe Sequence: " + String.join(" -> ", safeSeq));
		} else {
		lblStatus.setForeground(Color.RED);
		lblStatus.setText("Status: UNSAFE STATE (Deadlock Possible)");
		lblSequence.setText("Safe Sequence: None (Incomplete: " + String.join(" -> ", safeSeq) + ")");
		}
		}
		}