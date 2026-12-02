package hello;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.SystemColor;
import java.util.ArrayList;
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

public class FragmentationPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JComboBox<String> cmbStrategy;
	private JTextField txtBlocks;
	private JTextField txtProcesses;

	private JTable tblResult;
	private DefaultTableModel modelResult;

	private JLabel lblInternalFrag;
	private JLabel lblExternalFrag;
	private FragCanvas canvas;

	public FragmentationPanel() {
		setLayout(null);

		JPanel pnlInput = new JPanel();
		pnlInput.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Memory Allocation Setup", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlInput.setBounds(10, 11, 275, 502);
		pnlInput.setLayout(null);
		add(pnlInput);

		JLabel lblStrat = new JLabel("Allocation Strategy:");
		lblStrat.setBounds(12, 26, 240, 16);
		pnlInput.add(lblStrat);

		cmbStrategy = new JComboBox<>(new String[]{"First Fit", "Best Fit", "Worst Fit"});
		cmbStrategy.setBounds(12, 46, 250, 24);
		pnlInput.add(cmbStrategy);

		JLabel lblBlk = new JLabel("Memory Block Sizes (comma-separated):");
		lblBlk.setBounds(12, 86, 250, 16);
		pnlInput.add(lblBlk);

		txtBlocks = new JTextField("100, 500, 200, 300, 600");
		txtBlocks.setBounds(12, 106, 250, 22);
		pnlInput.add(txtBlocks);

		JLabel lblProc = new JLabel("Process Sizes (comma-separated):");
		lblProc.setBounds(12, 144, 250, 16);
		pnlInput.add(lblProc);

		txtProcesses = new JTextField("212, 417, 112, 426");
		txtProcesses.setBounds(12, 164, 250, 22);
		pnlInput.add(txtProcesses);

		JButton btnRun = new JButton("Allocate Memory");
		btnRun.setBounds(12, 204, 250, 28);
		pnlInput.add(btnRun);

		JButton btnReset = new JButton("Reset Sample");
		btnReset.setBounds(12, 240, 250, 24);
		pnlInput.add(btnReset);

		JPanel pnlVis = new JPanel();
		pnlVis.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Partition Visual (Blue = Used, Yellow = Internal Frag)", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlVis.setBounds(295, 11, 429, 175);
		pnlVis.setLayout(null);
		add(pnlVis);

		canvas = new FragCanvas();
		canvas.setBackground(Color.WHITE);
		canvas.setBounds(12, 22, 405, 140);
		pnlVis.add(canvas);

		JPanel pnlOut = new JPanel();
		pnlOut.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Allocation & Fragmentation Results", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlOut.setBounds(295, 194, 429, 319);
		pnlOut.setLayout(null);
		add(pnlOut);

		modelResult = new DefaultTableModel(new Object[]{"Process", "Process Size", "Assigned Block", "Block Size", "Internal Frag"}, 0);
		tblResult = new JTable(modelResult);
		JScrollPane sp = new JScrollPane(tblResult);
		sp.setBounds(12, 22, 405, 225);
		pnlOut.add(sp);

		lblInternalFrag = new JLabel("Total Internal Fragmentation: 0 KB");
		lblInternalFrag.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblInternalFrag.setBounds(14, 258, 390, 18);
		pnlOut.add(lblInternalFrag);

		lblExternalFrag = new JLabel("Total External Fragmentation (Free Blocks): 0 KB");
		lblExternalFrag.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblExternalFrag.setBounds(14, 284, 390, 18);
		pnlOut.add(lblExternalFrag);

		btnReset.addActionListener(e -> {
			txtBlocks.setText("100, 500, 200, 300, 600");
			txtProcesses.setText("212, 417, 112, 426");
			allocateMemory();
		});

		btnRun.addActionListener(e -> allocateMemory());
		allocateMemory();
	}

	private void allocateMemory() {
		try {
			List<Integer> blocks = parseList(txtBlocks.getText());
			List<Integer> procs = parseList(txtProcesses.getText());
			String strat = (String) cmbStrategy.getSelectedItem();

			List<Boolean> blockUsed = new ArrayList<>();
			List<Integer> assignedProc = new ArrayList<>();
			List<Integer> usedSize = new ArrayList<>();
			for (int j = 0; j < blocks.size(); j++) {
				blockUsed.add(false);
				assignedProc.add(-1);
				usedSize.add(0);
			}

			modelResult.setRowCount(0);
			int totalInternal = 0;

			for (int i = 0; i < procs.size(); i++) {
				int chosenIdx = -1;

				for (int j = 0; j < blocks.size(); j++) {
					if (!blockUsed.get(j) && blocks.get(j) >= procs.get(i)) {
						if ("First Fit".equals(strat)) {
							chosenIdx = j;
							break;
						} else if ("Best Fit".equals(strat)) {
							if (chosenIdx == -1 || blocks.get(j) < blocks.get(chosenIdx)) chosenIdx = j;
						} else if ("Worst Fit".equals(strat)) {
							if (chosenIdx == -1 || blocks.get(j) > blocks.get(chosenIdx)) chosenIdx = j;
						}
					}
				}

				if (chosenIdx != -1) {
					blockUsed.set(chosenIdx, true);
					assignedProc.set(chosenIdx, i);
					usedSize.set(chosenIdx, procs.get(i));
					int internal = blocks.get(chosenIdx) - procs.get(i);
					totalInternal += internal;

					modelResult.addRow(new Object[]{
						"P" + i, procs.get(i) + " KB", "Block " + chosenIdx, blocks.get(chosenIdx) + " KB", internal + " KB"
					});
				} else {
					modelResult.addRow(new Object[]{
						"P" + i, procs.get(i) + " KB", "Not Allocated", "-", "-"
					});
				}
			}

			int totalExternal = 0;
			for (int j = 0; j < blocks.size(); j++) {
				if (!blockUsed.get(j)) totalExternal += blocks.get(j);
			}

			lblInternalFrag.setText("Total Internal Fragmentation: " + totalInternal + " KB");
			lblExternalFrag.setText("Total External Fragmentation (Unused Blocks): " + totalExternal + " KB");
			canvas.updateBars(blocks, usedSize, assignedProc);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Enter positive numbers separated by commas.");
		}
	}

	private List<Integer> parseList(String text) {
		String[] parts = text.trim().split("[,\\s]+");
		List<Integer> list = new ArrayList<>();
		for (String p : parts) {
			int val = Integer.parseInt(p);
			if (val <= 0) throw new NumberFormatException();
			list.add(val);
		}
		return list;
	}

	class FragCanvas extends JPanel {
		private static final long serialVersionUID = 1L;
		private List<Integer> blocks = new ArrayList<>();
		private List<Integer> used = new ArrayList<>();
		private List<Integer> procIds = new ArrayList<>();

		public void updateBars(List<Integer> blocks, List<Integer> used, List<Integer> procIds) {
			this.blocks = blocks;
			this.used = used;
			this.procIds = procIds;
			repaint();
		}

		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			if (blocks.isEmpty()) return;

			int totalMem = 0;
			for (int b : blocks) totalMem += b;

			int x = 15, y = 35, totalW = getWidth() - 30, h = 55;

			for (int i = 0; i < blocks.size(); i++) {
				int bw = Math.max((int) ((double) blocks.get(i) / totalMem * totalW), 28);
				if (procIds.get(i) != -1) {
					int uw = (int) ((double) used.get(i) / blocks.get(i) * bw);
					g.setColor(new Color(102, 178, 255));
					g.fillRect(x, y, uw, h);
					g.setColor(new Color(255, 235, 130));
					g.fillRect(x + uw, y, bw - uw, h);
					g.setColor(Color.BLACK);
					g.drawString("P" + procIds.get(i), x + 5, y + 32);
				} else {
					g.setColor(new Color(235, 235, 235));
					g.fillRect(x, y, bw, h);
					g.setColor(Color.BLACK);
					g.drawString("Free", x + 5, y + 32);
				}
				g.drawRect(x, y, bw, h);
				g.drawString("B" + i + ":" + blocks.get(i), x + 2, y + h + 16);
				x += bw;
			}
		}
	}
}
