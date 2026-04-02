package br.com.mcb.mcbserviceapplication.mail;

import java.util.List;

import br.com.mcb.mcbserviceapplication.model.InfoReceived;

public class SendInfoMail {
	private static final String PUBLIC_EMAIL_PLACEHOLDER = "public-example@example.com";
	private static final String PUBLIC_PASSWORD_PLACEHOLDER = "public-placeholder";

	public static boolean Send(List<InfoReceived> infoReceiveds) {
		
		GMailSender mailSender = new GMailSender(PUBLIC_EMAIL_PLACEHOLDER, PUBLIC_PASSWORD_PLACEHOLDER);
	    
	    String infoText = "";
	    
	    for (InfoReceived info : infoReceiveds) {
	    	infoText += info.getContent() + "\n\n";
		}
	    
	    try {
			mailSender.sendMail("Informação MCBService", infoText, PUBLIC_EMAIL_PLACEHOLDER, PUBLIC_EMAIL_PLACEHOLDER);
		} catch (Exception e1) {
			e1.printStackTrace();
			return false;
		}
	    
	    return true;	
	}
}
