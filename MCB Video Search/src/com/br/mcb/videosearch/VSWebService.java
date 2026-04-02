package com.br.mcb.videosearch;

import java.util.ArrayList;
import java.util.List;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import com.br.mcb.videosearch.sapo.Configuration;
import com.br.mcb.videosearch.sapo.Video;
import com.br.mcb.videosearch.sapo.VideosSoap;

public class VSWebService {

	private static final String NAMESPACE = "http://service.ecocoma.com/video/msn";
	private static String URL = "http://service.ecocoma.com/video/msn.asmx";
	private static final String METHOD_GET_EXTENDED_VIDEO = "GetVideo";
	private static final String SOAP_ACTION_GET_EXTENDED_VIDEO = "http://service.ecocoma.com/video/msn.asmx?op=GetVideo";
	private static final String KEY_ID = "VDO-T36497095F";

	public List<Video> GetVideos(String patterns) throws Exception {
		
		Configuration.setConfiguration("http://videos.sapo.pt/soap.php");
		
		VideosSoap videosSoap = new VideosSoap();
		
		Video[] videos = videosSoap.query("", "gostosa", 0, 100, "", 1, "", 1);
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_GET_EXTENDED_VIDEO);
		request.addProperty("KeyID", KEY_ID);
		request.addProperty("DomainID", "");
		request.addProperty("Keyword", patterns);
		//request.addProperty("Include", "*");
		//request.addProperty("Exclude", "");

		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		// TODO: Testar sem dotNET
		envelope.dotNet = true;
		envelope.setOutputSoapObject(request);

		// envelope.addMapping(NAMESPACE,
		// ParametrosMateria.class.getSimpleName(), ParametrosMateria.class);
		// ou
		// envelope.addMapping(NAMESPACE, "Category",new Category().getClass());

		HttpTransportSE httpTransportSE = new HttpTransportSE(URL);

		httpTransportSE.call(SOAP_ACTION_GET_EXTENDED_VIDEO, envelope);

		SoapObject response = (SoapObject) envelope.getResponse();
		
		List<Video> videos1 = new ArrayList<Video>();

		if (response != null) {
			for (int i = 0; i < response.getPropertyCount(); i++) {

				SoapObject responseItem = (SoapObject) response.getProperty(i);

				Video video = new Video();
				
//				if (responseItem.hasProperty("title"))
//					video.setTitle(responseItem.getPropertyAsString("title"));
//				
//				if (responseItem.hasProperty("link"))
//					video.setLink(responseItem.getPropertyAsString("link"));
//				
//				if (responseItem.hasProperty("description"))
//					video.setDescription(responseItem.getPropertyAsString("description"));
//
//				if (responseItem.hasProperty("pubDate"))
//					video.setDescription(responseItem.getPropertyAsString("pubDate"));
//
//				if (responseItem.hasProperty("thumbnail"))
//					video.setDescription(responseItem.getPropertyAsString("thumbnail"));
//
//				if (responseItem.hasProperty("swf"))
//					video.setDescription(responseItem.getPropertyAsString("swf"));
				
				videos1.add(video);
			}
		}

		return videos1;
	}
	
}
