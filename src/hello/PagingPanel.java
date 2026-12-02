package hello;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.SystemColor;
import java.util.HashMap;
import java.util.Map;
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

public class PagingPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField txtLogicalSize;
	private JTextField txtPhysicalSize;
	private JTextField txtPageSize;
	private JTextField txtLogicalAddr;

	private JTable tblPageTable;
	private DefaultTableModel modelPageTable;

	private JLabel lblTotalPages;
	private JLabel lblTotalFrames;
	private JLabel lblPageNumber;
	private JLabel lblOffset;
	private JLabel lblPhysicalAddr;

	private PagingVisualCanvas visualCanvas;

	public PagingPanel() {
		setLayout(null);

		JPanel pnlConfig = new JPanel();
		pnlConfig.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "1. Memory Configuration (Bytes)", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlConfig.setBounds(10, 11, 290, 145);
		pnlConfig.setLayout(null);
		add(pnlConfig);

		JLabel lblLogSize = new JLabel("Logical Memory Size:");
		lblLogSize.setBounds(12, 24, 150, 16);
		pnlConfig.add(lblLogSize);

		txtLogicalSize = new JTextField("16");
		txtLogicalSize.setBounds(170, 22, 105, 20);
		pnlConfig.add(txtLogicalSize);

		JLabel lblPhysSize = new JLabel("Physical Memory Size:");
		lblPhysSize.setBounds(12, 52, 150, 16);
		pnlConfig.add(lblPhysSize);

		txtPhysicalSize = new JTextField("32");
		txtPhysicalSize.setBounds(170, 50, 105, 20);
		pnlConfig.add(txtPhysicalSize);

		JLabel lblPgSize = new JLabel("Page / Frame Size:");
		lblPgSize.setBounds(12, 80, 150, 16);
		pnlConfig.add(lblPgSize);

		txtPageSize = new JTextField("4");
		txtPageSize.setBounds(170, 78, 105, 20);
		pnlConfig.add(txtPageSize);

		JButton btnSetup = new JButton("Generate Page Table");
		btnSetup.setBounds(12, 110, 263, 24);
		pnlConfig.add(btnSetup);

		JPanel pnlTable = new JPanel();
		pnlTable.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "2. Page Table (User-Defined Frames)", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlTable.setBounds(10, 164, 290, 215);
		pnlTable.setLayout(null);
		add(pnlTable);

		JLabel lblHint = new JLabel("Edit Frame # (-1 means not in RAM):");
		lblHint.setBounds(12, 18, 260, 14);
		pnlTable.add(lblHint);

		modelPageTable = new DefaultTableModel(new Object[]{"Page Number", "Frame Number"}, 0) {
			private static final long serialVersionUID = 1L;
			@Override
			public boolean isCellEditable(int row, int column) {
				return column == 1;
			}
		};
		tblPageTable = new JTable(modelPageTable);
		JScrollPane spTable = new JScrollPane(tblPageTable);
		spTable.setBounds(12, 36, 266, 168);
		pnlTable.add(spTable);

		JPanel pnlTranslate = new JPanel();
		pnlTranslate.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "3. Address Translator", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlTranslate.setBounds(10, 387, 290, 126);
		pnlTranslate.setLayout(null);
		add(pnlTranslate);

		JLabel lblLogAddr = new JLabel("Logical Address (0 to N-1):");
		lblLogAddr.setBounds(12, 26, 165, 16);
		pnlTranslate.add(lblLogAddr);

		txtLogicalAddr = new JTextField("6");
		txtLogicalAddr.setBounds(180, 24, 95, 20);
		pnlTranslate.add(txtLogicalAddr);

		JButton btnTranslate = new JButton("Translate to Physical Address");
		btnTranslate.setBounds(12, 56, 263, 25);
		pnlTranslate.add(btnTranslate);

		JButton btnClear = new JButton("Reset Default");
		btnClear.setBounds(12, 88, 263, 24);
		pnlTranslate.add(btnClear);

		JPanel pnlResults = new JPanel();
		pnlResults.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Address Translation Breakdown", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlResults.setBounds(310, 11, 414, 155);
		pnlResults.setLayout(null);
		add(pnlResults);

		lblTotalPages = new JLabel("Total Logical Pages: 4");
		lblTotalPages.setBounds(15, 24, 185, 16);
		pnlResults.add(lblTotalPages);

		lblTotalFrames = new JLabel("Total Physical Frames: 8");
		lblTotalFrames.setBounds(210, 24, 190, 16);
		pnlResults.add(lblTotalFrames);

		lblPageNumber = new JLabel("Page Number (p = Addr / PageSize): -");
		lblPageNumber.setBounds(15, 52, 380, 16);
		pnlResults.add(lblPageNumber);

		lblOffset = new JLabel("Page Offset (d = Addr % PageSize): -");
		lblOffset.setBounds(15, 78, 380, 16);
		pnlResults.add(lblOffset);

		lblPhysicalAddr = new JLabel("Physical Address: Waiting for translation...");
		lblPhysicalAddr.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblPhysicalAddr.setBounds(15, 112, 380, 20);
		pnlResults.add(lblPhysicalAddr);

		JPanel pnlVisual = new JPanel();
		pnlVisual.setBorder(new TitledBorder(new LineBorder(SystemColor.controlShadow, 1, true), "Logical to Physical Memory Mapping", TitledBorder.LEADING, TitledBorder.TOP, null, Color.BLACK));
		pnlVisual.setBounds(310, 174, 414, 339);
		pnlVisual.setLayout(null);
		add(pnlVisual);

		visualCanvas = new PagingVisualCanvas();
		visualCanvas.setBackground(Color.WHITE);
		visualCanvas.setBounds(12, 22, 390, 305);
		pnlVisual.add(visualCanvas);

		setupMemory();

		btnSetup.addActionListener(e -> setupMemory());
		btnTranslate.addActionListener(e -> translateAddress());
		btnClear.addActionListener(e -> {
			txtLogicalSize.setText("16");
			txtPhysicalSize.setText("32");
			txtPageSize.setText("4");
			txtLogicalAddr.setText("6");
			setupMemory();
		});
	}

	private void setupMemory() {
		try {
			int logSize = Integer.parseInt(txtLogicalSize.getText().trim());
			int physSize = Integer.parseInt(txtPhysicalSize.getText().trim());
			int pageSize = Integer.parseInt(txtPageSize.getText().trim());

			if (logSize <= 0 || physSize <= 0 || pageSize <= 0 || logSize % pageSize != 0 || physSize % pageSize != 0) {
				JOptionPane.showMessageDialog(this, "Memory sizes must be positive and evenly divisible by Page Size.");
				return;
			}

			int numPages = logSize / pageSize;
			int numFrames = physSize / pageSize;

			lblTotalPages.setText("Total Logical Pages: " + numPages);
			lblTotalFrames.setText("Total Physical Frames: " + numFrames);

			modelPageTable.setRowCount(0);
			Map<Integer, Integer> initialMap = new HashMap<>();
			for (int p = 0; p < numPages; p++) {
				int defaultFrame = (p < numFrames) ? (p * 2) % numFrames : -1;
				modelPageTable.addRow(new Object[]{p, defaultFrame});
				initialMap.put(p, defaultFrame);
			}

			lblPageNumber.setText("Page Number (p = Addr / PageSize): -");
			lblOffset.setText("Page Offset (d = Addr % PageSize): -");
			lblPhysicalAddr.setForeground(Color.BLACK);
			lblPhysicalAddr.setText("Physical Address: Click Translate...");

			visualCanvas.updateState(numPages, numFrames, initialMap, -1, -1);
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Please enter valid integer sizes.");
		}
	}

	private void translateAddress() {
		if (tblPageTable.isEditing()) tblPageTable.getCellEditor().stopCellEditing();

		try {
			int logSize = Integer.parseInt(txtLogicalSize.getText().trim());
			int physSize = Integer.parseInt(txtPhysicalSize.getText().trim());
			int pageSize = Integer.parseInt(txtPageSize.getText().trim());
			int logAddr = Integer.parseInt(txtLogicalAddr.getText().trim());

			if (logAddr < 0 || logAddr >= logSize) {
				JOptionPane.showMessageDialog(this, "Logical Address must be between 0 and " + (logSize - 1));
				return;
			}

			int numPages = logSize / pageSize;
			int numFrames = physSize / pageSize;

			Map<Integer, Integer> pageMap = new HashMap<>();
			for (int i = 0; i < modelPageTable.getRowCount(); i++) {
				int p = Integer.parseInt(modelPageTable.getValueAt(i, 0).toString());
				int f = Integer.parseInt(modelPageTable.getValueAt(i, 1).toString().trim());
				if (f >= numFrames || f < -1) {
					JOptionPane.showMessageDialog(this, "Invalid Frame # for Page " + p + ". Valid frames: 0 to " + (numFrames - 1) + " (or -1).");
					return;
				}
				pageMap.put(p, f);
			}

			int pageNum = logAddr / pageSize;
			int offset = logAddr % pageSize;
			int frameNum = pageMap.getOrDefault(pageNum, -1);

			lblPageNumber.setText("Page Number (p = " + logAddr + " / " + pageSize + "): Page " + pageNum);
			lblOffset.setText("Page Offset (d = " + logAddr + " % " + pageSize + "): " + offset);

			if (frameNum == -1) {
				lblPhysicalAddr.setForeground(Color.RED);
				lblPhysicalAddr.setText("Result: PAGE FAULT (Page " + pageNum + " is not loaded in RAM)");
			} else {
				int physAddr = (frameNum * pageSize) + offset;
				lblPhysicalAddr.setForeground(new Color(0, 128, 0));
				lblPhysicalAddr.setText("Physical Address = (" + frameNum + " * " + pageSize + ") + " + offset + " = " + physAddr);
			}

			visualCanvas.updateState(numPages, numFrames, pageMap, pageNum, frameNum);
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Please enter valid integer numbers.");
		}
	}

	class PagingVisualCanvas extends JPanel {
		private static final long serialVersionUID = 1L;
		private int numPages = 4;
		private int numFrames = 8;
		private Map<Integer, Integer> pageMap = new HashMap<>();
		private int activePage = -1;
		private int activeFrame = -1;

		public void updateState(int numPages, int numFrames, Map<Integer, Integer> pageMap, int activePage, int activeFrame) {
			this.numPages = numPages;
			this.numFrames = numFrames;
			this.pageMap = pageMap;
			this.activePage = activePage;
			this.activeFrame = activeFrame;
			repaint();
		}

		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
int leftX = 35, rightX = 245, boxW = 105;
int startY = 35, availH = getHeight() - 55;
g.drawString("Logical Memory", leftX + 8, 22);
g.drawString("Physical Memory", rightX + 5, 22);
int pageH = Math.min(35, availH / Math.max(numPages, 1));
int frameH = Math.min(32, availH / Math.max(numFrames, 1));
for (int p = 0; p < numPages; p++) {
int y = startY + (p * pageH);
g.setColor(p == activePage ? new Color(102, 178, 255) : new Color(235, 245, 255));
g.fillRect(leftX, y, boxW, pageH);
g.setColor(Color.BLACK);
g.drawRect(leftX, y, boxW, pageH);
g.drawString("Page " + p, leftX + 30, y + (pageH / 2) + 5);
}
for (int f = 0; f < numFrames; f++) {
int y = startY + (f * frameH);
g.setColor(f == activeFrame ? new Color(153, 255, 153) : new Color(245, 245, 245));
g.fillRect(rightX, y, boxW, frameH);
g.setColor(Color.BLACK);
g.drawRect(rightX, y, boxW, frameH);
g.drawString("Frame " + f, rightX + 26, y + (frameH / 2) + 5);
}
for (Map.Entry<Integer, Integer> entry : pageMap.entrySet()) {
int p = entry.getKey();
int f = entry.getValue();
if (f >= 0 && f < numFrames && p < numPages) {
int y1 = startY + (p * pageH) + (pageH / 2);
int y2 = startY + (f * frameH) + (frameH / 2);
if (p == activePage) {
g.setColor(new Color(0, 150, 0));
} else {
g.setColor(Color.LIGHT_GRAY);
}
g.drawLine(leftX + boxW, y1, rightX, y2);
}
}
}
}
}