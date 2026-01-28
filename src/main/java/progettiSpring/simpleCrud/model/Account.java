package progettiSpring.simpleCrud.model;

import java.util.Objects;

import jakarta.persistence.*;

@Entity
@Table(name="accounts")
public class Account {


	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	@Column(length=30,nullable=false,unique=true)
	private String username;

	@Column(length=16,nullable=false)
	private String password;

	@Column(length=50,nullable=false,unique=true)
	private String email;
	
	@ManyToOne
	@JoinColumn(name="id_ruolo",referencedColumnName="id")
	private Ruolo ruolo;
	
	
	@OneToOne(mappedBy="account",cascade=CascadeType.ALL) //cascadetype.all= qualsiasi operazione subisce il "compagno" la subisce anche lui
	private Utente utente;
	
	




	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}







}
