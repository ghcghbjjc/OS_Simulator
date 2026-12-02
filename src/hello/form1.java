package hello;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.border.EmptyBorder;

public class form1 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					form1 frame = new form1();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public form1() {
		setTitle("Mini Operating System Simulator");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 754, 591);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);
		tabbedPane.setBounds(0, 0, 738, 552);
		contentPane.add(tabbedPane);

		// Connected Module Tabs
		tabbedPane.addTab("CPU Scheduling", null, new CPUScheduler(), null);
		tabbedPane.addTab("Banker's Algorithm", null, new BankersPanel(), null);
		tabbedPane.addTab("Paging", null, new PagingPanel(), null);
		tabbedPane.addTab("Page Replacement", null, new PageReplacementPanel(), null);
		tabbedPane.addTab("Segmentation", null, new SegmentationPanel(), null);
		tabbedPane.addTab("Fragmentation", null, new FragmentationPanel(), null);
		tabbedPane.addTab("Disk Scheduling", null, new DiskSchedulingPanel(), null);
		tabbedPane.addTab("Multiprogramming", null, new MultiprogrammingPanel(), null);
	}
}
