package it.uniroma3.diadia;
import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.Test;
import it.uniroma3.diadia.ambienti.*;


class PartitaTest {

	@Test
	void testIsVinta() {
		Partita partita = new Partita();
		assertFalse(partita.vinta(), "La partita non dovrebbe essere subito vinta");
	}
	
	void testIsFinita() {
		Partita partita = new Partita();
		partita.setFinita();
		assertTrue(partita.isFinita(), "La partita dovrebbe essere finita");
	}
	
	void testIsVintaDavvero() {
		Labirinto labirinto = new Labirinto();
		Partita partita = new Partita();
		Stanza vincente = labirinto.getStanzaVincente();
		labirinto.setStanzaCorrente(vincente);
		assertTrue(partita.isFinita(), "La partita dovrebbe essere finita perchè vinta");
	}
}
