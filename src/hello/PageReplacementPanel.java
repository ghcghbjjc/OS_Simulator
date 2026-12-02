package hello;

import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Random;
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

public class PageReplacementPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JComboBox<String> cmbAlgorithm;
	private JTextField txtFrames;
	private JTextField txtRefString;

	private JTable tblGrid;
	private DefaultTableModel modelGrid;

	private JLabel lblFaults;
	private JLabel lblHits;
	private JLabel lblFaultRate;
	private JLabel lblHitRate;

	public PageReplacementPanel() {
		setLayout(null);

		JPanel pnlInput = new JPanel();
		pnlInput.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Page Replacement Input", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlInput.setBounds(10, 11, 250, 502);
		pnlInput.setLayout(null);
		add(pnlInput);

		JLabel lblAlgo = new JLabel("Replacement Algorithm:");
		lblAlgo.setBounds(12, 28, 220, 16);
		pnlInput.add(lblAlgo);

		cmbAlgorithm = new JComboBox<>(new String[]{"FIFO", "LRU", "Optimal"});
		cmbAlgorithm.setBounds(12, 48, 225, 24);
		pnlInput.add(cmbAlgorithm);

		JLabel lblFrames = new JLabel("Number of Memory Frames:");
		lblFrames.setBounds(12, 88, 220, 16);
		pnlInput.add(lblFrames);

		txtFrames = new JTextField("3");
		txtFrames.setBounds(12, 108, 225, 22);
		pnlInput.add(txtFrames);

		JLabel lblRef = new JLabel("Page Reference String (comma/space):");
		lblRef.setBounds(12, 146, 230, 16);
		pnlInput.add(lblRef);

		txtRefString = new JTextField("7, 0, 1, 2, 0, 3, 0, 4, 2, 3, 0, 3, 2");
		txtRefString.setBounds(12, 166, 225, 24);
		pnlInput.add(txtRefString);

		JButton btnRandom = new JButton("Generate Random String");
		btnRandom.setBounds(12, 202, 225, 24);
		pnlInput.add(btnRandom);

		JButton btnRun = new JButton("Run Page Replacement");
		btnRun.setBounds(12, 242, 225, 28);
		pnlInput.add(btnRun);

		JButton btnClear = new JButton("Clear Results");
		btnClear.setBounds(12, 278, 225, 24);
		pnlInput.add(btnClear);

		JPanel pnlGrid = new JPanel();
		pnlGrid.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Frame Allocation Step-by-Step Table", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlGrid.setBounds(270, 11, 454, 365);
		pnlGrid.setLayout(null);
		add(pnlGrid);

		modelGrid = new DefaultTableModel();
		tblGrid = new JTable(modelGrid);
		tblGrid.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		JScrollPane spGrid = new JScrollPane(tblGrid);
		spGrid.setBounds(12, 24, 430, 328);
		pnlGrid.add(spGrid);

		JPanel pnlStats = new JPanel();
		pnlStats.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Simulation Summary", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlStats.setBounds(270, 384, 454, 129);
		pnlStats.setLayout(null);
		add(pnlStats);

		lblFaults = new JLabel("Total Page Faults: 0");
		lblFaults.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblFaults.setForeground(Color.RED);
		lblFaults.setBounds(18, 30, 200, 18);
		pnlStats.add(lblFaults);

		lblHits = new JLabel("Total Page Hits: 0");
		lblHits.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblHits.setForeground(new Color(0, 128, 0));
		lblHits.setBounds(235, 30, 200, 18);
		pnlStats.add(lblHits);

		lblFaultRate = new JLabel("Page Fault Ratio: 0.00%");
		lblFaultRate.setBounds(18, 68, 200, 16);
		pnlStats.add(lblFaultRate);

		lblHitRate = new JLabel("Page Hit Ratio: 0.00%");
		lblHitRate.setBounds(235, 68, 200, 16);
		pnlStats.add(lblHitRate);

		btnRandom.addActionListener(e -> {
			Random rand = new Random();
			StringBuilder sb = new StringBuilder();
			for (int i = 0; i < 14; i++) {
				sb.append(rand.nextInt(8));
				if (i < 13) sb.append(", ");
			}
			txtRefString.setText(sb.toString());
		});

		btnClear.addActionListener(e -> {
			modelGrid.setRowCount(0);
			modelGrid.setColumnCount(0);
			lblFaults.setText("Total Page Faults: 0");
			lblHits.setText("Total Page Hits: 0");
			lblFaultRate.setText("Page Fault Ratio: 0.00%");
			lblHitRate.setText("Page Hit Ratio: 0.00%");
		});

		btnRun.addActionListener(e -> runSimulation());
	}

	private void runSimulation() {
		int numFrames;
		try {
			numFrames = Integer.parseInt(txtFrames.getText().trim());
			if (numFrames <= 0) throw new NumberFormatException();
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Enter a valid positive number of frames.");
			return;
		}

		String raw = txtRefString.getText().trim();
		if (raw.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Enter a page reference string.");
			return;
		}

		String[] tokens = raw.split("[,\\s]+");
		List<Integer> pages = new ArrayList<>();
		try {
			for (String t : tokens) {
				pages.add(Integer.parseInt(t));
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Reference string must contain only numbers separated by commas or spaces.");
			return;
		}

		String algo = (String) cmbAlgorithm.getSelectedItem();
		int n = pages.size();

		List<List<String>> rows = new ArrayList<>();
		for (int f = 0; f < numFrames; f++) {
			List<String> r = new ArrayList<>();
			r.add("Frame " + f);
			rows.add(r);
		}
		List<String> statusRow = new ArrayList<>();
		statusRow.add("Status");
		rows.add(statusRow);

		List<Integer> frames = new ArrayList<>();
		for (int f = 0; f < numFrames; f++) frames.add(-1);

		Queue<Integer> fifoQueue = new LinkedList<>();
		List<Integer> lruList = new ArrayList<>();

		int faults = 0;
		int hits = 0;

		for (int step = 0; step < n; step++) {
			int currentPage = pages.get(step);
			boolean isHit = frames.contains(currentPage);

			if (isHit) {
				hits++;
				rows.get(numFrames).add("HIT");
				if ("LRU".equals(algo)) {
					lruList.remove(Integer.valueOf(currentPage));
					lruList.add(currentPage);
				}
			} else {
				faults++;
				rows.get(numFrames).add("FAULT");

				int emptyIdx = frames.indexOf(-1);
				if (emptyIdx != -1) {
					frames.set(emptyIdx, currentPage);
					fifoQueue.add(currentPage);
					lruList.add(currentPage);
				} else {
					int victimPage = -1;
					if ("FIFO".equals(algo)) {
						victimPage = fifoQueue.poll();
						fifoQueue.add(currentPage);
					} else if ("LRU".equals(algo)) {
						victimPage = lruList.remove(0);
						lruList.add(currentPage);
					} else if ("Optimal".equals(algo)) {
						int farthestUse = -1;
						for (int f = 0; f < numFrames; f++) {
							int nextUse = Integer.MAX_VALUE;
							for (int k = step + 1; k < n; k++) {
								if (pages.get(k).equals(frames.get(f))) {
									nextUse = k;
									break;
								}
							}
							if (nextUse > farthestUse) {
								farthestUse = nextUse;
								victimPage = frames.get(f);
							}
						}
					}

					int replaceIdx = frames.indexOf(victimPage);
					if (replaceIdx != -1) {
						frames.set(replaceIdx, currentPage);
					}
				}
			}

			for (int f = 0; f < numFrames; f++) {
				rows.get(f).add(frames.get(f) == -1 ? "-" : String.valueOf(frames.get(f)));
			}
		}

		modelGrid.setRowCount(0);
		modelGrid.setColumnCount(0);
		modelGrid.addColumn("Ref Page");
		for (int p : pages) {
			modelGrid.addColumn(String.valueOf(p));
		}
		for (List<String> r : rows) {
			modelGrid.addRow(r.toArray());
		}

		tblGrid.getColumnModel().getColumn(0).setPreferredWidth(70);
		for (int i = 1; i <= n; i++) {
			tblGrid.getColumnModel().getColumn(i).setPreferredWidth(48);
		}

		double faultPct = (double) faults / n * 100.0;
		double hitPct = (double) hits / n * 100.0;

		lblFaults.setText("Total Page Faults: " + faults);
		lblHits.setText("Total Page Hits: " + hits);
		lblFaultRate.setText(String.format("Page Fault Ratio: %.2f%%", faultPct));
		lblHitRate.setText(String.format("Page Hit Ratio: %.2f%%", hitPct));
	}
}
