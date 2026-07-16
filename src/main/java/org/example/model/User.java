package org.example.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class User {
	private String meta;
	private int id;
	private String token;

	public void setMeta(String meta){
		this.meta = meta;
	}
	public void setId(int id){	this.id = id;}
	public void setToken(String token){this.token = token;	}

	public String getMeta(){return meta;	}
	public int getId(){return id;	}
	public String getToken(){return token;}
}
