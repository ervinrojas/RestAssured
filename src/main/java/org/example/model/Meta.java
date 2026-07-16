package org.example.model;

public class Meta {
	private String docsUrl;
	private Cta cta;
	private String poweredBy;
	private String variant;
	private String context;
	private String message;
	private String exampleUrl;
	private String upgradeUrl;

	public void setDocsUrl(String docsUrl){
		this.docsUrl = docsUrl;
	}

	public String getDocsUrl(){
		return docsUrl;
	}

	public void setCta(Cta cta){
		this.cta = cta;
	}

	public Cta getCta(){
		return cta;
	}

	public void setPoweredBy(String poweredBy){
		this.poweredBy = poweredBy;
	}

	public String getPoweredBy(){
		return poweredBy;
	}

	public void setVariant(String variant){
		this.variant = variant;
	}

	public String getVariant(){
		return variant;
	}

	public void setContext(String context){
		this.context = context;
	}

	public String getContext(){
		return context;
	}

	public void setMessage(String message){
		this.message = message;
	}

	public String getMessage(){
		return message;
	}

	public void setExampleUrl(String exampleUrl){
		this.exampleUrl = exampleUrl;
	}

	public String getExampleUrl(){
		return exampleUrl;
	}

	public void setUpgradeUrl(String upgradeUrl){
		this.upgradeUrl = upgradeUrl;
	}

	public String getUpgradeUrl(){
		return upgradeUrl;
	}
}
