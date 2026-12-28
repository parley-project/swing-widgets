package us.bringardner.swing.datetime.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Component;
import java.awt.Container;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

import org.junit.jupiter.api.Test;

import us.bringardner.swing.datetime.TimePanel;

public class TestMillisecondRange {

	@Test
	public void millisecondsStopAt999() throws Exception {
		javax.swing.SwingUtilities.invokeAndWait(() -> {
			List<Object> maximums = new ArrayList<>();
			collect(new TimePanel(), maximums);
			// hour, minute, second, millisecond
			assertEquals(Integer.valueOf(999), maximums.get(maximums.size() - 1));
		});
	}

	private static void collect(Container parent, List<Object> maximums) {
		for (Component child : parent.getComponents()) {
			if (child instanceof JSpinner) {
				maximums.add(((SpinnerNumberModel) ((JSpinner) child).getModel()).getMaximum());
			} else if (child instanceof Container) {
				collect((Container) child, maximums);
			}
		}
	}
}
