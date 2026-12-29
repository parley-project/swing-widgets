package us.bringardner.swing.gradient;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import javax.swing.JTable;
import javax.swing.LookAndFeel;
import javax.swing.SwingUtilities;
import javax.swing.UIDefaults;
import javax.swing.UIManager;
import javax.swing.border.AbstractBorder;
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

		/** like Aqua's header border, this paints a light header over the whole cell */
		@Override
		protected void initComponentDefaults(UIDefaults table) {
			super.initComponentDefaults(table);
			table.put("TableHeader.cellBorder", new AbstractBorder() {
				private static final long serialVersionUID = 1L;

				@Override
				public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
					g.setColor(Color.WHITE);
					g.fillRect(x, y, width, height);
				}
			});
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
				// and nothing is painted over that background
				cell.setSize(100, 20);
				BufferedImage picture = new BufferedImage(100, 20, BufferedImage.TYPE_INT_RGB);
				Graphics2D g = picture.createGraphics();
				try {
					cell.paint(g);
				} finally {
					g.dispose();
				}
				assertEquals(Theme.current().getHeader().getRGB(), picture.getRGB(4, 4));
			} catch (Exception e) {
				throw new AssertionError(e);
			} finally {
				for(String key : new String[] {"TableHeaderUI", "TableHeader.cellBorder", "TableHeader.focusCellBorder"}) {
					UIManager.getDefaults().remove(key);
				}
				try {
					UIManager.setLookAndFeel(before);
				} catch (Exception e) {
					throw new AssertionError(e);
				}
			}
		});
	}
}
