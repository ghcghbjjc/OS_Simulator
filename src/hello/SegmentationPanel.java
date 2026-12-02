package hello;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.SystemColor;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

public class SegmentationPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField txtSegName;
	private JTextField txtBase;
	private JTextField txtLimit;
	private JTextField txtSegNum;
	private JTextField txtOffset;

	private JTable tblSegments;
	private DefaultTableModel modelSegments;

	private JLabel lblFormula;
	private JLabel lblResult;
	private SegmentCanvas canvas;

	public SegmentationPanel() {
		setLayout(null);

		JPanel pnlAdd = new JPanel();
		pnlAdd.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "1. Add Segment Entry", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlAdd.setBounds(10, 11, 290, 145);
		pnlAdd.setLayout(null);
		add(pnlAdd);

		JLabel lblName = new JLabel("Segment Name:");
		lblName.setBounds(12, 24, 115, 16);
		pnlAdd.add(lblName);

		txtSegName = new JTextField("Code");
		txtSegName.setBounds(135, 22, 140, 20);
		pnlAdd.add(txtSegName);

		JLabel lblBase = new JLabel("Base Address:");
		lblBase.setBounds(12, 52, 115, 16);
		pnlAdd.add(lblBase);

		txtBase = new JTextField("100");
		txtBase.setBounds(135, 50, 140, 20);
		pnlAdd.add(txtBase);

		JLabel lblLimit = new JLabel("Limit (Size):");
		lblLimit.setBounds(12, 80, 115, 16);
		pnlAdd.add(lblLimit);

		txtLimit = new JTextField("250");
		txtLimit.setBounds(135, 78, 140, 20);
		pnlAdd.add(txtLimit);

		JButton btnAdd = new JButton("Add Segment");
		btnAdd.setBounds(12, 110, 130, 24);
		pnlAdd.add(btnAdd);

		JButton btnRemove = new JButton("Remove Selected");
		btnRemove.setBounds(148, 110, 127, 24);
		pnlAdd.add(btnRemove);

		JPanel pnlTable = new JPanel();
		pnlTable.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "2. Segment Table", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlTable.setBounds(10, 164, 290, 195);
		pnlTable.setLayout(null);
		add(pnlTable);

		modelSegments = new DefaultTableModel(new Object[]{"Seg #", "Name", "Base", "Limit"}, 0) {
			private static final long serialVersionUID = 1L;
			@Override
			public boolean isCellEditable(int r, int c) { return false; }
		};
		tblSegments = new JTable(modelSegments);
		JScrollPane spTable = new JScrollPane(tblSegments);
		spTable.setBounds(12, 22, 266, 162);
		pnlTable.add(spTable);

		JPanel pnlTrans = new JPanel();
		pnlTrans.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "3. Logical to Physical Address", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlTrans.setBounds(10, 367, 290, 146);
		pnlTrans.setLayout(null);
		add(pnlTrans);

		JLabel lblSegNum = new JLabel("Segment Number (s):");
		lblSegNum.setBounds(12, 26, 145, 16);
		pnlTrans.add(lblSegNum);

		txtSegNum = new JTextField("0");
		txtSegNum.setBounds(165, 24, 110, 20);
		pnlTrans.add(txtSegNum);

		JLabel lblOffset = new JLabel("Offset (d):");
		lblOffset.setBounds(12, 54, 145, 16);
		pnlTrans.add(lblOffset);

		txtOffset = new JTextField("50");
		txtOffset.setBounds(165, 52, 110, 20);
		pnlTrans.add(txtOffset);

		JButton btnTranslate = new JButton("Translate Address");
		btnTranslate.setBounds(12, 82, 263, 25);
		pnlTrans.add(btnTranslate);

		JButton btnClear = new JButton("Clear All");
		btnClear.setBounds(12, 112, 263, 24);
		pnlTrans.add(btnClear);

		JPanel pnlRes = new JPanel();
		pnlRes.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Translation Result", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlRes.setBounds(310, 11, 414, 95);
		pnlRes.setLayout(null);
		add(pnlRes);

		lblFormula = new JLabel("Check: Offset < Limit -> Physical = Base + Offset");
		lblFormula.setBounds(15, 26, 385, 16);
		pnlRes.add(lblFormula);

		lblResult = new JLabel("Status: Add segments and click Translate...");
		lblResult.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblResult.setBounds(15, 54, 385, 20);
		pnlRes.add(lblResult);

		JPanel pnlVis = new JPanel();
		pnlVis.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Physical Memory Segment Layout", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlVis.setBounds(310, 114, 414, 399);
		pnlVis.setLayout(null);
		add(pnlVis);

		canvas = new SegmentCanvas();
		canvas.setBackground(Color.WHITE);
		canvas.setBounds(12, 22, 390, 365);
		pnlVis.add(canvas);

		modelSegments.addRow(new Object[]{0, "Code", 100, 250});
		modelSegments.addRow(new Object[]{1, "Stack", 400, 150});
		modelSegments.addRow(new Object[]{2, "Heap", 600, 300});
		refreshCanvas(-1);

		btnAdd.addActionListener(e -> {
			try {
				String name = txtSegName.getText().trim();
				int base = Integer.parseInt(txtBase.getText().trim());
				int limit = Integer.parseInt(txtLimit.getText().trim());
				if (name.isEmpty() || base < 0 || limit <= 0) throw new NumberFormatException();

				int segId = modelSegments.getRowCount();
				modelSegments.addRow(new Object[]{segId, name, base, limit});
				txtSegName.setText("");
				txtBase.setText("");
				txtLimit.setText("");
				refreshCanvas(-1);
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "Enter valid Segment Name, Base (>= 0), and Limit (> 0).");
			}
		});

		btnRemove.addActionListener(e -> {
			int row = tblSegments.getSelectedRow();
			if (row != -1) {
				modelSegments.removeRow(row);
				for (int i = 0; i < modelSegments.getRowCount(); i++) {
					modelSegments.setValueAt(i, i, 0);
				}
				refreshCanvas(-1);
			}
		});

		btnClear.addActionListener(e -> {
			modelSegments.setRowCount(0);
			lblResult.setForeground(Color.BLACK);
			lblResult.setText("Status: Cleared.");
			refreshCanvas(-1);
		});

		btnTranslate.addActionListener(e -> {
			try {
				int segNum = Integer.parseInt(txtSegNum.getText().trim());
				int offset = Integer.parseInt(txtOffset.getText().trim());

				if (segNum < 0 || segNum >= modelSegments.getRowCount()) {
					lblResult.setForeground(Color.RED);
					lblResult.setText("TRAP: Invalid Segment Number " + segNum);
					refreshCanvas(-1);
					return;
				}

				String name = modelSegments.getValueAt(segNum, 1).toString();
				int base = Integer.parseInt(modelSegments.getValueAt(segNum, 2).toString());
				int limit = Integer.parseInt(modelSegments.getValueAt(segNum, 3).toString());

				if (offset < 0 || offset >= limit) {
					lblFormula.setText("Check Failed: Offset (" + offset + ") >= Limit (" + limit + ")");
					lblResult.setForeground(Color.RED);
					lblResult.setText("SEGMENTATION FAULT (Addressing Error)");
				} else {
					int phys = base + offset;
					lblFormula.setText("Check Passed: " + offset + " < " + limit + " -> " + base + " + " + offset);
					lblResult.setForeground(new Color(0, 128, 0));
					lblResult.setText("Physical Address (" + name + ") = " + phys);
				}
				refreshCanvas(segNum);
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "Enter valid integer Segment # and Offset.");
			}
		});
	}

	private void refreshCanvas(int activeSeg) {
		List<SegmentEntry> list = new ArrayList<>();
		for (int i = 0; i < modelSegments.getRowCount(); i++) {
			int id = Integer.parseInt(modelSegments.getValueAt(i, 0).toString());
			String name = modelSegments.getValueAt(i, 1).toString();
			int base = Integer.parseInt(modelSegments.getValueAt(i, 2).toString());
			int limit = Integer.parseInt(modelSegments.getValueAt(i, 3).toString());
			list.add(new SegmentEntry(id, name, base, limit));
		}
		canvas.setData(list, activeSeg);
	}

	static class SegmentEntry {
		int id;
		String name;
		int base;
		int limit;

		SegmentEntry(int id, String name, int base, int limit) {
			this.id = id;
			this.name = name;
			this.base = base;
			this.limit = limit;
		}
	}

	class SegmentCanvas extends JPanel {
		private static final long serialVersionUID = 1L;
		private List<SegmentEntry> segments = new ArrayList<>();
		private int activeSeg = -1;

		public void setData(List<SegmentEntry> segments, int activeSeg) {
			this.segments = segments;
			this.activeSeg = activeSeg;
			repaint();
		}

		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			if (segments.isEmpty()) {
				g.drawString("No segments defined...", 20, 40);
				return;
			}

			int maxAddr = 100;
			for (SegmentEntry s : segments) {
				int end = s.base + s.limit;
				if (end > maxAddr) maxAddr = end;
			}

			int x = 95, w = 210, topY = 25, availH = getHeight() - 50;
			g.setColor(new Color(245, 245, 245));
			g.fillRect(x, topY, w, availH);
			g.setColor(Color.BLACK);
			g.drawRect(x, topY, w, availH);

			Color[] palette = {
				new Color(102, 178, 255),
				new Color(153, 255, 153),
				new Color(255, 204, 102),
				new Color(255, 153, 204)
			};

			for (int i = 0; i < segments.size(); i++) {
				SegmentEntry s = segments.get(i);
				int y1 = topY + (int) ((double) s.base / maxAddr * availH);
				int h = Math.max((int) ((double) s.limit / maxAddr * availH), 22);

				g.setColor(s.id == activeSeg ? new Color(255, 255, 120) : palette[i % palette.length]);
				g.fillRect(x, y1, w, h);
				g.setColor(Color.BLACK);
				g.drawRect(x, y1, w, h);

				g.drawString("Seg " + s.id + ": " + s.name + " (Size " + s.limit + ")", x + 12, y1 + (h / 2) + 5);
				g.drawString(String.valueOf(s.base), x - 35, y1 + 10);
				g.drawString(String.valueOf(s.base + s.limit), x - 35, y1 + h);
			}
		}
	}
}
