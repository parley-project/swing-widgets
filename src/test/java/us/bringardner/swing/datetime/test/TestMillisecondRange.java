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

	@Test
	public void setTimeSetsSecondsAndMilliseconds() throws Exception {
		javax.swing.SwingUtilities.invokeAndWait(() -> {
			TimePanel panel = new TimePanel();
			panel.setEditSeconds(true);
			panel.setEditMilliSeconds(true);
			panel.setTime(new java.util.Date(1772724030456L));
			assertEquals(30, panel.getSecond());
			assertEquals(456, panel.getMillisSecond());
		});
	}

	@Test
	public void millisecondsAreShownWithThreeDigits() throws Exception {
		javax.swing.SwingUtilities.invokeAndWait(() -> {
			TimePanel panel = new TimePanel();
			panel.setMilliSeconds(7);
			List<JSpinner> spinners = new ArrayList<>();
			spinners(panel, spinners);
			JSpinner millis = spinners.get(spinners.size() - 1);
			assertEquals("007", ((JSpinner.DefaultEditor) millis.getEditor()).getTextField().getText());
		});
	}

	private static void spinners(Container parent, List<JSpinner> found) {
		for (Component child : parent.getComponents()) {
			if (child instanceof JSpinner) {
				found.add((JSpinner) child);
			} else if (child instanceof Container) {
				spinners((Container) child, found);
			}
		}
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
