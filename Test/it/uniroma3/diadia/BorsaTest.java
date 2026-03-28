package it.uniroma3.diadia;

import it.uniroma3.diadia.attrezzi.*;
import it.uniroma3.diadia.giocatore.*;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class BorsaTest {

	@Test
	void testAddAttrezzoPesoEsatto() {
		
		Borsa borsa = new Borsa();
		
		Attrezzo incudine = new Attrezzo("incudine", 10);
		assertTrue(borsa.addAttrezzo(incudine), "Dovrebbe far inserire un attrezzo di peso pari al limite");
		assertEquals(10, borsa.getPeso(), "Il peso totale deve essere 10");
	}

}