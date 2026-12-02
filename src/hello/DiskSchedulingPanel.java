package hello;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.SystemColor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

public class DiskSchedulingPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JComboBox<String> cmbAlgo;
	private JComboBox<String> cmbDir;
	private JTextField txtCylinders;
	private JTextField txtHead;
	private JTextField txtQueue;

	private JLabel lblTotalSeek;
	private JLabel lblSequence;
	private SeekChartCanvas chartCanvas;

	public DiskSchedulingPanel() {
		setLayout(null);

		JPanel pnlInput = new JPanel();
		pnlInput.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Disk Scheduling Input", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlInput.setBounds(10, 11, 265, 502);
		pnlInput.setLayout(null);
		add(pnlInput);

		JLabel lblAlgo = new JLabel("Disk Algorithm:");
		lblAlgo.setBounds(12, 26, 230, 16);
		pnlInput.add(lblAlgo);

		cmbAlgo = new JComboBox<>(new String[]{"FCFS", "SSTF", "SCAN", "C-SCAN", "LOOK", "C-LOOK"});
		cmbAlgo.setBounds(12, 46, 240, 24);
		pnlInput.add(cmbAlgo);

		JLabel lblCyl = new JLabel("Total Cylinders (0 to Max-1):");
		lblCyl.setBounds(12, 82, 230, 16);
		pnlInput.add(lblCyl);

		txtCylinders = new JTextField("200");
		txtCylinders.setBounds(12, 102, 240, 22);
		pnlInput.add(txtCylinders);

		JLabel lblHead = new JLabel("Initial Head Position:");
		lblHead.setBounds(12, 136, 230, 16);
		pnlInput.add(lblHead);

		txtHead = new JTextField("53");
		txtHead.setBounds(12, 156, 240, 22);
		pnlInput.add(txtHead);

		JLabel lblDir = new JLabel("Initial Direction (for SCAN/LOOK):");
		lblDir.setBounds(12, 190, 230, 16);
		pnlInput.add(lblDir);

		cmbDir = new JComboBox<>(new String[]{"Right (Towards Max)", "Left (Towards 0)"});
		cmbDir.setBounds(12, 210, 240, 24);
		pnlInput.add(cmbDir);

		JLabel lblQ = new JLabel("Track Request Queue:");
		lblQ.setBounds(12, 246, 230, 16);
		pnlInput.add(lblQ);

		txtQueue = new JTextField("98, 183, 37, 122, 14, 124, 65, 67");
		txtQueue.setBounds(12, 266, 240, 22);
		pnlInput.add(txtQueue);

		JButton btnRun = new JButton("Run Disk Simulation");
		btnRun.setBounds(12, 306, 240, 28);
		pnlInput.add(btnRun);

		JButton btnReset = new JButton("Reset Sample");
		btnReset.setBounds(12, 342, 240, 24);
		pnlInput.add(btnReset);

		JPanel pnlChart = new JPanel();
		pnlChart.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Read/Write Head Movement Chart", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlChart.setBounds(285, 11, 439, 395);
		pnlChart.setLayout(null);
		add(pnlChart);

		chartCanvas = new SeekChartCanvas();
		chartCanvas.setBackground(Color.WHITE);
		chartCanvas.setBounds(12, 22, 415, 360);
		pnlChart.add(chartCanvas);

		JPanel pnlRes = new JPanel();
		pnlRes.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Seek Time Metrics", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlRes.setBounds(285, 414, 439, 99);
		pnlRes.setLayout(null);
		add(pnlRes);

		lblTotalSeek = new JLabel("Total Head Movement: 0 cylinders");
		lblTotalSeek.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblTotalSeek.setBounds(14, 24, 410, 20);
		pnlRes.add(lblTotalSeek);

		lblSequence = new JLabel("Seek Sequence: -");
		lblSequence.setBounds(14, 54, 410, 20);
		pnlRes.add(lblSequence);

		btnReset.addActionListener(e -> {
			txtCylinders.setText("200");
			txtHead.setText("53");
			txtQueue.setText("98, 183, 37, 122, 14, 124, 65, 67");
			runDiskSim();
		});

		btnRun.addActionListener(e -> runDiskSim());
		runDiskSim();
	}

	private void runDiskSim() {
		try {
			int maxCyl = Integer.parseInt(txtCylinders.getText().trim());
			int head = Integer.parseInt(txtHead.getText().trim());
			String[] parts = txtQueue.getText().trim().split("[,\\s]+");

			List<Integer> reqs = new ArrayList<>();
			for (String p : parts) {
				int val = Integer.parseInt(p);
				if (val < 0 || val >= maxCyl) throw new NumberFormatException();
				reqs.add(val);
			}
			if (head < 0 || head >= maxCyl) throw new NumberFormatException();

			String algo = (String) cmbAlgo.getSelectedItem();
			boolean goRight = cmbDir.getSelectedIndex() == 0;

			List<Integer> seq = new ArrayList<>();
			seq.add(head);

			if ("FCFS".equals(algo)) {
				seq.addAll(reqs);
			} else if ("SSTF".equals(algo)) {
				List<Integer> rem = new ArrayList<>(reqs);
				int cur = head;
				while (!rem.isEmpty()) {
					int bestIdx = 0;
					for (int i = 1; i < rem.size(); i++) {
						if (Math.abs(rem.get(i) - cur) < Math.abs(rem.get(bestIdx) - cur)) bestIdx = i;
					}
					cur = rem.remove(bestIdx);
					seq.add(cur);
				}
			} else {
				List<Integer> left = new ArrayList<>();
				List<Integer> right = new ArrayList<>();
				for (int r : reqs) {
					if (r < head) left.add(r);
					else right.add(r);
				}
				Collections.sort(left);
				Collections.sort(right);

				if ("SCAN".equals(algo)) {
					if (goRight) {
						seq.addAll(right);
						if (!left.isEmpty()) {
							seq.add(maxCyl - 1);
							Collections.reverse(left);
							seq.addAll(left);
						}
					} else {
						Collections.reverse(left);
						seq.addAll(left);
						if (!right.isEmpty()) {
							seq.add(0);
							seq.addAll(right);
						}
					}
				} else if ("C-SCAN".equals(algo)) {
					if (goRight) {
						seq.addAll(right);
						if (!left.isEmpty()) {
							seq.add(maxCyl - 1);
							seq.add(0);
							seq.addAll(left);
						}
					} else {
						Collections.reverse(left);
						seq.addAll(left);
						if (!right.isEmpty()) {
							seq.add(0);
							seq.add(maxCyl - 1);
							Collections.reverse(right);
							seq.addAll(right);
						}
					}
				} else if ("LOOK".equals(algo)) {
					if (goRight) {
						seq.addAll(right);
						Collections.reverse(left);
						seq.addAll(left);
					} else {
						Collections.reverse(left);
						seq.addAll(left);
						seq.addAll(right);
					}
				} else if ("C-LOOK".equals(algo)) {
					if (goRight) {
						seq.addAll(right);
						seq.addAll(left);
					} else {
						Collections.reverse(left);
						seq.addAll(left);
						Collections.reverse(right);
						seq.addAll(right);
					}
				}
			}

			int totalMove = 0;
			for (int i = 1; i < seq.size(); i++) {
				totalMove += Math.abs(seq.get(i) - seq.get(i - 1));
			}

			lblTotalSeek.setText("Total Head Movement: " + totalMove + " cylinders");
			lblSequence.setText("Seek Sequence: " + seq.toString());
			chartCanvas.setData(seq, maxCyl - 1);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Ensure Head and Tracks are within 0 to Total Cylinders - 1.");
		}
	}

	class SeekChartCanvas extends JPanel {
		private static final long serialVersionUID = 1L;
		private List<Integer> seq = new ArrayList<>();
		private int maxTrack = 199;

		public void setData(List<Integer> seq, int maxTrack) {
			this.seq = seq;
			this.maxTrack = Math.max(maxTrack, 1);
			repaint();
		}

		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			if (seq.size() < 2) return;

			int marginX = 25, topY = 30, bottomY = getHeight() - 20;
			int width = getWidth() - (marginX * 2);
			int stepY = (bottomY - topY) / (seq.size() - 1);

			g.setColor(Color.GRAY);
			g.drawLine(marginX, topY - 10, marginX + width, topY - 10);
			g.drawString("0", marginX - 5, topY - 14);
			g.drawString(String.valueOf(maxTrack), marginX + width - 18, topY - 14);

			for (int i = 0; i < seq.size(); i++) {
				int x = marginX + (int) ((double) seq.get(i) / maxTrack * width);
				int y = topY + (i * stepY);

				if (i > 0) {
					int prevX = marginX + (int) ((double) seq.get(i - 1) / maxTrack * width);
					int prevY = topY + ((i - 1) * stepY);
					g.setColor(new Color(0, 120, 215));
					g.drawLine(prevX, prevY, x, y);
				}

				g.setColor(Color.RED);
				g.fillOval(x - 4, y - 4, 8, 8);
				g.setColor(Color.BLACK);
				g.drawString(String.valueOf(seq.get(i)), x + 6, y + 4);
			}
		}
	}
}
