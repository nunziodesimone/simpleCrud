package progettiSpring.simpleCrud.model;

import java.util.List;
import java.util.Objects;

import jakarta.persistence.*;

@Entity
@Table(name="ruoli")
public class Ruolo {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	@Column(length=30,nullable=false,unique=true)
	private String nomeRuolo;
	
	@OneToMany(mappedBy="ruolo", fetch=FetchType.LAZY) // su questa classe c'è un mappedby, nell'altra clsse c'èè un joincolumn con un attributo
	private List<Account> accounts;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNomeRuolo() {
		return nomeRuolo;
	}
	public void setNomeRuolo(String nomeRuolo) {
		this.nomeRuolo = nomeRuolo;
	}
	public List<Account> getAccounts() {
		return accounts;
	}
	public void setAccounts(List<Account> accounts) {
		this.accounts = accounts;
	}
	

}
