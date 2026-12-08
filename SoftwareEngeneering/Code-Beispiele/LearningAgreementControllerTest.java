package com.sema_backend.controller;

import com.sema_backend.entities.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

// der Controller reicht nur an Student weiter, daher prueft man die Logik schneller in einem reinen
// Unit-Test ohne Spring und ohne Datenbank:
class LearningAgreementControllerTest {
	@Test
	void oneItemApproved_returnsExactlyThisItem() {
		Student hugo = new Student("hugo@bosch.de", "secret", 1, "Bosch", "Hugo", null, null);
		Application app = hugo.createApplication("WS 2019/2020", "WS 2019/2020", "C1", "...");
		app.createApplicationItem(new HostUniversity("U Wyoming", "Laramie", new Country("USA")), 1);
		ApplicationItem item = app.getApplicationItems().get(0);
		item.setAdmitted(true);

		List<ApplicationItem> approvedApplicationItems = new LearningAgreementController().getApprovedApplicationItems(hugo);
		assertThat(approvedApplicationItems).containsExactly(item);
	}
}