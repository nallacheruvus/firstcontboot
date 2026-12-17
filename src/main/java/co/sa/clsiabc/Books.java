package co.sa.clsiabc;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "books")
public class Books {
	@Override
	public String toString() {
		return bid + ";" + bname + ";" + bauth + ";" + bpub ;
	}

	public Books() {
	}

	public Books(int bid, String bname, String bauth, String bpubs) {
		super();
		this.bid = bid;
		this.bname = bname;
		this.bauth = bauth;
		this.bpub = bpubs;
	}

	public int getBid() {
		return bid;
	}

	public void setBid(int bid) {
		this.bid = bid;
	}

	public String getBname() {
		return bname;
	}

	public void setBname(String bname) {
		this.bname = bname;
	}

	public String getBauth() {
		return bauth;
	}

	public void setBauth(String bauth) {
		this.bauth = bauth;
	}

	public String getBpubs() {
		return bpub;
	}

	public void setBpubs(String bpubs) {
		this.bpub = bpub;
	}

	@Id
	private int bid;
	private String bname;
	private String bauth;
	private String bpub;

}
