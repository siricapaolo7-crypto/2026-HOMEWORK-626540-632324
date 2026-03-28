package it.uniroma3.diadia;
import static org.junit.jupiter.api.Assertions.*;

import it.uniroma3.diadia.ambienti.*;
import it.uniroma3.diadia.attrezzi.*;


import org.junit.jupiter.api.Test;



class StanzaTest {

	@Test
	void testStanzaIniziale() {
		Labirinto labirinto = new Labirinto();
		assertEquals("Atrio", labirinto.getStanzaCorrente().getNome(), "La partita inizia nell'atrio");
	}
	
	@Test
	void testStanzaVincente() {
		Partita partita = new Partita();
		assertEquals("Biblioteca", partita.getStanzaVincente().getNome(), "La partita finisce nella biblioteca");
	}
	
	@Test
	void testStanzaAdiacente() {
		Labirinto labirinto = new Labirinto();
		Stanza atrio = labirinto.getStanzaCorrente();
		Stanza estAtrio = atrio.getStanzaAdiacente("est");
		assertNotNull(estAtrio, "Dovrebbe esserci una stanza");
		assertEquals("Aula N11", estAtrio.getNome(), "A est dell'atrio c'è la N11");
	}

	@Test
	void testImpostaStanzaAdiacenteStanzaNull() {
		Stanza A = new Stanza("A");
		A.impostaStanzaAdiacente("nord", null);
		assertNull(A.getStanzaAdiacente("nord"), "La stanza NUll non funziona");
	}
	
	@Test
	void testImpostaStanzaAdiacenteDirezioneNull() {
		Stanza A = new Stanza("A");
		Stanza B = new Stanza("B");
		A.impostaStanzaAdiacente(null, B);
		assertNull(A.getStanzaAdiacente(null), "La direzione null non funziona");
	}
	
	@Test
	void testImpostaStanzaAdiacenteDirezioneSbagliata() {
		Stanza A = new Stanza("A");
		Stanza B = new Stanza("B");
		A.impostaStanzaAdiacente("nord", B);
		assertNull(A.getStanzaAdiacente("sud"), "Direzione sbagliata non funziona");
	}
	
	@Test
	void testAddAttrezzoStanzaPiena() {
		Stanza A = new Stanza("A");
			for(int i = 0; i<10; i++) {
				A.addAttrezzo(new Attrezzo("Attrezzo"+i, 1));
			}
			Attrezzo undicesimo = new Attrezzo("Tappo", 1);
		assertFalse(A.addAttrezzo(undicesimo), "ci sono troppi attrezzi");
		}
	
	@Test
	void testAddAttrezzoStanzaNonPiena() {
		Stanza A = new Stanza("A");
		Attrezzo attrezzo = new Attrezzo("Morsa", 3);
		assertTrue(A.addAttrezzo(attrezzo), "L'oggetto si può aggiungere");
	}
	
	@Test
	void testAddAttrezzoStanzaNull() {
		Stanza A = new Stanza("A");
		Attrezzo attrezzo = null;
		assertFalse(A.addAttrezzo(attrezzo));
	}
	
}

	