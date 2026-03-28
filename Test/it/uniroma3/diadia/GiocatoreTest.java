package it.uniroma3.diadia;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import it.uniroma3.diadia.giocatore.*;

class GiocatoreTest {

	@Test
	void testCfuIniziali() {
		
		Giocatore giocatore = new Giocatore();
		
		// Mi aspetto che appena creato, il giocatore abbia 20 CFU
		assertEquals(20, giocatore.getCfu(), "Il giocatore dovrebbe partire con 20 CFU");
	}

}
