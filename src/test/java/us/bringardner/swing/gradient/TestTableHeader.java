package us.bringardner.swing.gradient;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Component;

import javax.swing.JTable;
import javax.swing.LookAndFeel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.plaf.basic.BasicTableHeaderUI;
import javax.swing.plaf.metal.MetalLookAndFeel;
import javax.swing.table.JTableHeader;

import org.junit.jupiter.api.Test;

public class TestTableHeader {

	/** Stands in for macOS's look, which only exists there: GradientLook knows it by its name. */
	public static class MacNamed extends MetalLookAndFeel {
		private static final long serialVersionUID = 1L;

		@Override
		public String getName() {
			return "Mac OS X";
		}
	}

	@Test
	public void onMacTheHeaderHasTheThemesColors() throws Exception {
		SwingUtilities.invokeAndWait(() -> {
			LookAndFeel before = UIManager.getLookAndFeel();
			try {
				UIManager.setLookAndFeel(new MacNamed());
				GradientLook.install();
				JTableHeader header = new JTable(1, 1).getTableHeader();
				assertEquals(BasicTableHeaderUI.class, header.getUI().getClass());
				Component cell = header.getDefaultRenderer().getTableCellRendererComponent(header.getTable(),
						"Name", false, false, -1, 0);
				assertEquals(Theme.current().getHeader(), header.getBackground());
				assertEquals(Theme.current().getHeaderText(), cell.getForeground());
			} catch (Exception e) {
				throw new AssertionError(e);
			} finally {
				UIManager.getDefaults().remove("TableHeaderUI");
				try {
					UIManager.setLookAndFeel(before);
				} catch (Exception e) {
					throw new AssertionError(e);
				}
			}
		});
	}
}
