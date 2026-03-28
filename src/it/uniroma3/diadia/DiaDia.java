package it.uniroma3.diadia;

import it.uniroma3.diadia.ambienti.*;
import it.uniroma3.diadia.attrezzi.*;
import it.uniroma3.diadia.giocatore.*;



/**
 * Classe principale di diadia, un semplice gioco di ruolo ambientato al dia.
 * Per giocare crea un'istanza di questa classe e invoca il letodo gioca
 *
 * Questa e' la classe principale crea e istanzia tutte le altre
 *
 * @author  docente di POO 
 *         (da un'idea di Michael Kolling and David J. Barnes) 
 *          
 * @version base
 */

public class DiaDia {

	static final private String MESSAGGIO_BENVENUTO = ""+
			"Ti trovi nell'Universita', ma oggi e' diversa dal solito...\n" +
			"Meglio andare al piu' presto in biblioteca a studiare. Ma dov'e'?\n"+
			"I locali sono popolati da strani personaggi, " +
			"alcuni amici, altri... chissa!\n"+
			"Ci sono attrezzi che potrebbero servirti nell'impresa:\n"+
			"puoi raccoglierli, usarli, posarli quando ti sembrano inutili\n" +
			"o regalarli se pensi che possano ingraziarti qualcuno.\n\n"+
			"Per conoscere le istruzioni usa il comando 'aiuto'.";
	
	static final private String[] elencoComandi = {"vai", "aiuto", "fine", "prendi", "posa"};

	private Partita partita;
	private IOConsole io;
	private Labirinto labirinto;

	public DiaDia(IOConsole io) {
		this.partita = new Partita();
		this.labirinto = partita.getLabririnto();
		this.io = io;
	}

	public void gioca() {
		String istruzione; 

		this.io.mostraMessaggio(MESSAGGIO_BENVENUTO);	
		do		
			istruzione = this.io.leggiRiga();
		while (!processaIstruzione(istruzione) && !this.partita.isFinita());
		
		if (this.partita.isFinita()) {
			this.io.mostraMessaggio("Partita terminata.");
			this.io.mostraMessaggio(this.partita.getGiocatore().getCfu() + " Cfu rimasti");
		}
		
	}   


	/**
	 * Processa una istruzione 
	 *
	 * @return true se l'istruzione e' eseguita e il gioco continua, false altrimenti
	 */
	private boolean processaIstruzione(String istruzione) {
		Comando comandoDaEseguire = new Comando(istruzione);

		if(comandoDaEseguire.getNome() == null) {
			this.io.mostraMessaggio("Inserisci un comando");
			return false;
		}
		if (comandoDaEseguire.getNome().equals("fine")) {
			this.fine(); 
			return true;
		} else if (comandoDaEseguire.getNome().equals("vai"))
			this.vai(comandoDaEseguire.getParametro());
		else if (comandoDaEseguire.getNome().equals("aiuto"))
			this.aiuto();
		else if (comandoDaEseguire.getNome().equals("prendi"))
			this.prendi(comandoDaEseguire.getParametro());
		else if (comandoDaEseguire.getNome().equals("posa"))
			this.posa(comandoDaEseguire.getParametro());
		else
			this.io.mostraMessaggio("Comando sconosciuto");
		if (this.partita.vinta()) {
			this.io.mostraMessaggio("Hai vinto!");
			return true;
		} else
			return false;
	}   

	// implementazioni dei comandi dell'utente:

	/**
	 * Stampa informazioni di aiuto.
	 */
	private void aiuto() {
		for(int i=0; i< elencoComandi.length; i++) 
			this.io.mostraMessaggio(elencoComandi[i]+" ");
		this.io.mostraMessaggio("");
	}

	/**
	 * Cerca di andare in una direzione. Se c'e' una stanza ci entra 
	 * e ne stampa il nome, altrimenti stampa un messaggio di errore
	 */
	private void vai(String direzione) {
		if(direzione==null)
			this.io.mostraMessaggio("Dove vuoi andare ?");
		Stanza prossimaStanza = null;
		prossimaStanza = this.labirinto.getStanzaCorrente().getStanzaAdiacente(direzione);
		if (prossimaStanza == null)
			this.io.mostraMessaggio("Direzione inesistente");
		else {
			this.labirinto.setStanzaCorrente(prossimaStanza);
			int cfu = this.partita.getGiocatore().getCfu();
			this.partita.getGiocatore().setCfu(cfu-1);
		}
		this.io.mostraMessaggio(labirinto.getStanzaCorrente().getDescrizione());
	}
	
	/*Comando per raccogliere oggetti*/
	
	private void prendi(String nomeAttrezzo) {
		Stanza stanzaCorrente = this.labirinto.getStanzaCorrente();
		Attrezzo a = stanzaCorrente.getAttrezzo(nomeAttrezzo);
		
		if(a!=null) {
			boolean aggiunto = this.partita.getGiocatore().getBorsa().addAttrezzo(a);
			if(aggiunto) {
				stanzaCorrente.removeAttrezzo(a);
				this.io.mostraMessaggio("Hai preso " + nomeAttrezzo);
			} else {
				this.io.mostraMessaggio("Borsa piena");
			}		
		} else {
			this.io.mostraMessaggio("In questa stanza non ci sono attrezzi");
		}
	}
	
	/*Comando per posare oggetti*/
	
	private void posa(String nomeAttrezzo) {
		Borsa borsa = this.partita.getGiocatore().getBorsa();
		Attrezzo a = borsa.getAttrezzo(nomeAttrezzo);
		
		if(a!=null) {
			this.labirinto.getStanzaCorrente().addAttrezzo(a);
			borsa.removeAttrezzo(nomeAttrezzo);
			this.io.mostraMessaggio("Hai posato l'attrezzo " + nomeAttrezzo);
		} else {
			this.io.mostraMessaggio("Non possiedi questo attrezzo");
			}
	}

	/**
	 * Comando "Fine".
	 */
	private void fine() {
		this.io.mostraMessaggio("Grazie di aver giocato!");  // si desidera smettere
	}

	public static void main(String[] argc) {
		IOConsole io = new IOConsole(); 
		DiaDia gioco = new DiaDia(io);
		gioco.gioca();
	}
}