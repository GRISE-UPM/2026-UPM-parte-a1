package es.upm.grise.cruiseControl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.cruiseControl.exceptions.CannotSetSpeedLimitException;
import es.upm.grise.cruiseControl.exceptions.IncorrectSpeedLimitException;
import es.upm.grise.cruiseControl.exceptions.IncorrectSpeedSetException;
import es.upm.grise.cruiseControl.exceptions.SpeedSetAboveSpeedLimitException;

class CruiseControlTest {

	private CruiseControl cruiseControl;

	@BeforeEach
	public void setUp() {
		cruiseControl = new CruiseControl(mock(Speedometer.class));
	}

	@Test
	public void speedSetIsNullAfterConstruction() {
		assertNull(cruiseControl.getSpeedSet());
	}

	@Test
	public void speedLimitIsNullAfterConstruction() {
		assertNull(cruiseControl.getSpeedLimit());
	}

	@Test
	public void setSpeedSetStoresPositiveValue() throws Exception {
		cruiseControl.setSpeedSet(90);
		assertEquals(90, cruiseControl.getSpeedSet());
	}

	@Test
	public void setSpeedSetThrowsOnZero() {
		assertThrows(IncorrectSpeedSetException.class, () -> cruiseControl.setSpeedSet(0));
	}

	@Test
	public void setSpeedSetThrowsOnNegative() {
		assertThrows(IncorrectSpeedSetException.class, () -> cruiseControl.setSpeedSet(-10));
	}

	@Test
	public void setSpeedSetAcceptsValueEqualToSpeedLimit() throws Exception {
		cruiseControl.setSpeedLimit(120);
		cruiseControl.setSpeedSet(120);
		assertEquals(120, cruiseControl.getSpeedSet());
	}

	@Test
	public void setSpeedSetAcceptsValueBelowSpeedLimit() throws Exception {
		cruiseControl.setSpeedLimit(120);
		cruiseControl.setSpeedSet(100);
		assertEquals(100, cruiseControl.getSpeedSet());
	}

	@Test
	public void setSpeedSetThrowsWhenAboveSpeedLimit() throws Exception {
		cruiseControl.setSpeedLimit(120);
		assertThrows(SpeedSetAboveSpeedLimitException.class, () -> cruiseControl.setSpeedSet(121));
	}

	@Test
	public void setSpeedSetEnablesCruiseControl() throws Exception {
		cruiseControl.setSpeedSet(90);
		assertTrue(cruiseControl.isEnabled());
	}

	@Test
	public void setSpeedLimitStoresPositiveValue() throws Exception {
		cruiseControl.setSpeedLimit(120);
		assertEquals(120, cruiseControl.getSpeedLimit());
	}

	@Test
	public void setSpeedLimitThrowsOnZero() {
		assertThrows(IncorrectSpeedLimitException.class, () -> cruiseControl.setSpeedLimit(0));
	}

	@Test
	public void setSpeedLimitThrowsOnNegative() {
		assertThrows(IncorrectSpeedLimitException.class, () -> cruiseControl.setSpeedLimit(-10));
	}

	@Test
	public void setSpeedLimitThrowsWhenSpeedSetAlreadyEstablished() throws Exception {
		cruiseControl.setSpeedSet(90);
		assertThrows(CannotSetSpeedLimitException.class, () -> cruiseControl.setSpeedLimit(120));
	}

	@Test
	public void disableDeactivatesCruiseControl() throws Exception {
		cruiseControl.setSpeedSet(90);
		cruiseControl.disable();
		assertFalse(cruiseControl.isEnabled());
	}

	@Test
	public void disableResetsSpeedSetToNull() throws Exception {
		cruiseControl.setSpeedSet(90);
		cruiseControl.disable();
		assertNull(cruiseControl.getSpeedSet());
	}

}
