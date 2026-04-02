package com.br.mcb.pratice.fragment.webservice.xml;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class FlickrWebService {

	private static final int TIMEOUT_CONEXAO = 20000;
	private static final int TIMEOUT_SOCKET = 30000;
	private static final int TAM_MAX_BUFFER = 65728; // 600kb
	private static final String URI_WEB_SERVICE = "http://api.flickr.com/services/rest/";

	private String apiKey;

	public FlickrWebService(String apiKey) {
		this.apiKey = apiKey;
	}

	public String FlickrPhotoSearch(String pattern) throws IOException {
		HttpParams httpParams = new BasicHttpParams();
		HttpConnectionParams.setConnectionTimeout(httpParams, TIMEOUT_CONEXAO);
		HttpConnectionParams.setSoTimeout(httpParams, TIMEOUT_SOCKET);
		HttpClient httpClient = new DefaultHttpClient(httpParams);

		HttpPost httpPost = new HttpPost(URI_WEB_SERVICE);

		ArrayList<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();
		nameValuePairs.add(new BasicNameValuePair("method",
				"flickr.photos.search"));
		nameValuePairs.add(new BasicNameValuePair("api_key", apiKey));
		nameValuePairs.add(new BasicNameValuePair("text", pattern));

		httpPost.setEntity(new UrlEncodedFormEntity(nameValuePairs, "UTF-8"));

		HttpResponse response = httpClient.execute(httpPost);
		InputStreamReader is = new InputStreamReader(response.getEntity()
				.getContent(), "UTF-8");
		BufferedReader reader = new BufferedReader(is, TAM_MAX_BUFFER);

		StringBuilder builder = new StringBuilder();

		for (String line = null; ((line = reader.readLine()) != null);) {
			builder.append(line).append("\n");
		}

		//parseBuilder = Html.fromHtml(builder.toString()).toString();

		// Retira a string <?xml version="1.0" encoding="utf-8" ?>
		// <string xmlns="http://tempuri.org/"> e a tag </string>
		// para obter o resultado em Json, já que o webservice está
		// retornando uma string
		/*
		 * Integer firstTagString = parserbuilder.indexOf("<string"); Integer
		 * posXml = parserbuilder.indexOf(">", firstTagString); Integer
		 * posTagString = parserbuilder.indexOf("</string>"); parserbuilder =
		 * parserbuilder.substring(posXml + 1, posTagString + 1);
		 */

		return builder.toString();
	}

	public List<FlickrImagem> ReadFlickrImagensXml(InputStream is)
			throws Exception {

		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document xmlDoc = builder.parse(is);
		
		FlickrError error = GetError(xmlDoc);

		if (error != null) {
			if (error.getCode().equals("100"))
				throw new EFlickrInvalidAPIKey();
			else
				throw new Exception(error.getCode() + " - " + error.getMsg());
		}
		
		NodeList posts = xmlDoc.getElementsByTagName("photo");
		
		if ((posts != null) && (posts.getLength() > 0)) {
			
			List<FlickrImagem> imagens = new ArrayList<FlickrImagem>();

			for (int i = 0; ((i < posts.getLength()) && (i < 50)); i++) {
				Node node = posts.item(i);
				FlickrImagem imagem = new FlickrImagem();
				imagem.setId(node.getAttributes().getNamedItem("id").getTextContent());
				imagem.setTitle(node.getAttributes().getNamedItem("title").getTextContent());
				imagem.setSecret(node.getAttributes().getNamedItem("secret").getTextContent());
				imagem.setServer(node.getAttributes().getNamedItem("server").getTextContent());
				imagem.setFarm(node.getAttributes().getNamedItem("farm").getTextContent());
				imagens.add(imagem);
			}
			
			return imagens;
		}

		return null;
	}
	
	private class FlickrError {
		private String Code;
		private String Msg;
		public String getCode() {
			return Code;
		}
		public void setCode(String code) {
			Code = code;
		}
		public String getMsg() {
			return Msg;
		}
		public void setMsg(String msg) {
			Msg = msg;
		}
	}

	private FlickrError GetError(Document xmlDocument) {
		NodeList posts = xmlDocument.getElementsByTagName("err");
		if ((posts != null) && (posts.getLength() > 0)) {
			
			FlickrError error = new FlickrError();
			error.setCode(posts.item(0).getAttributes().getNamedItem("code")
					.getTextContent());
			error.setMsg(posts.item(0).getAttributes().getNamedItem("msg")
					.getTextContent());
			return error;
		}
		return null;
	}

	public class EFlickrInvalidAPIKey extends Exception {
		private static final long serialVersionUID = 1L;

		public EFlickrInvalidAPIKey() {
			super("Invalid API Key (Key has invalid format)\b"
					+ "Você precisa criar um Api Key no site Flickr!");
		}
	}
	
	

}
