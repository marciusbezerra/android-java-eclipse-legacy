package com.br.mcb.videosearch.sapo;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

public final class VideosSoap {
    public  Video[] query(java.lang.String emails, java.lang.String tags, java.lang.Integer cos, java.lang.Integer limit, java.lang.String order, java.lang.Integer viewAll, java.lang.String _interface, java.lang.Integer showTags) throws Exception {
        SoapObject _client = new SoapObject("", "Query");
        _client.addProperty("emails", emails);
        _client.addProperty("tags", tags);
        _client.addProperty("cos", cos);
        _client.addProperty("limit", limit);
        _client.addProperty("order", order);
        _client.addProperty("viewAll", viewAll);
        _client.addProperty("_interface", _interface);
        _client.addProperty("showTags", showTags);
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
        
        SoapObject _ret = (SoapObject) _envelope.getResponse();
        int _len = _ret.getPropertyCount();
        Video[] _returned = null;
//        for (int _i = 0; _i < _len; _i++) {
//            _returned.setProperty(_i, _ret.getProperty(_i));        }
        return _returned;        
    }


    public  User getUserInfo(java.lang.String email, java.lang.String username) throws Exception {
        SoapObject _client = new SoapObject("", "getUserInfo");
        _client.addProperty("email", email);
        _client.addProperty("username", username);
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
        SoapObject _ret = (SoapObject) _envelope.getResponse();
        int _len = _ret.getPropertyCount();
        User _returned = new User();
        for (int _i = 0; _i < _len; _i++) {
            _returned.setProperty(_i, _ret.getProperty(_i));        }
        return _returned;
    }


    public  Video addVideo(VideoSubmition video, java.lang.String email) throws Exception {
        SoapObject _client = new SoapObject("", "addVideo");
        _client.addProperty("video", video);
        _client.addProperty("email", email);
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
        SoapObject _ret = (SoapObject) _envelope.getResponse();
        int _len = _ret.getPropertyCount();
        Video _returned = new Video();
        for (int _i = 0; _i < _len; _i++) {
            _returned.setProperty(_i, _ret.getProperty(_i));        }
        return _returned;
    }


    public  Video addVideoPost(VideoSubmition video, java.lang.String email) throws Exception {
        SoapObject _client = new SoapObject("", "addVideoPost");
        _client.addProperty("video", video);
        _client.addProperty("email", email);
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
        SoapObject _ret = (SoapObject) _envelope.getResponse();
        int _len = _ret.getPropertyCount();
        Video _returned = new Video();
        for (int _i = 0; _i < _len; _i++) {
            _returned.setProperty(_i, _ret.getProperty(_i));        }
        return _returned;
    }


    public  void addVideoToPlaylist(java.lang.String randname, java.lang.String playlist, java.lang.String email, java.lang.String _interface) throws Exception {
        SoapObject _client = new SoapObject("", "addVideoToPlaylist");
        _client.addProperty("randname", randname);
        _client.addProperty("playlist", playlist);
        _client.addProperty("email", email);
        _client.addProperty("_interface", _interface);
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
    }


    public  Playlist checkPlaylist(int playlistId, java.lang.String email, java.lang.String _interface) throws Exception {
        SoapObject _client = new SoapObject("", "checkPlaylist");
        _client.addProperty("playlistId", playlistId + "");
        _client.addProperty("email", email);
        _client.addProperty("_interface", _interface);
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
        SoapObject _ret = (SoapObject) _envelope.getResponse();
        int _len = _ret.getPropertyCount();
        Playlist _returned = new Playlist();
        for (int _i = 0; _i < _len; _i++) {
            _returned.setProperty(_i, _ret.getProperty(_i));        }
        return _returned;
    }


    public  Video checkVideo(java.lang.String videoId, java.lang.String email, java.lang.String videoRandname, java.lang.String _interface, java.lang.Integer showComments) throws Exception {
        SoapObject _client = new SoapObject("", "checkVideo");
        _client.addProperty("videoId", videoId);
        _client.addProperty("email", email);
        _client.addProperty("videoRandname", videoRandname);
        _client.addProperty("_interface", _interface);
        _client.addProperty("showComments", showComments);
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
        SoapObject _ret = (SoapObject) _envelope.getResponse();
        int _len = _ret.getPropertyCount();
        Video _returned = new Video();
        for (int _i = 0; _i < _len; _i++) {
            _returned.setProperty(_i, _ret.getProperty(_i));        }
        return _returned;
    }


    public  Playlist createPlaylist(java.lang.String email, PlaylistSubmition playlist) throws Exception {
        SoapObject _client = new SoapObject("", "createPlaylist");
        _client.addProperty("email", email);
        _client.addProperty("playlist", playlist);
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
        SoapObject _ret = (SoapObject) _envelope.getResponse();
        int _len = _ret.getPropertyCount();
        Playlist _returned = new Playlist();
        for (int _i = 0; _i < _len; _i++) {
            _returned.setProperty(_i, _ret.getProperty(_i));        }
        return _returned;
    }


    public  void createUser(java.lang.String email, java.lang.String username, int newsLetter, java.lang.String _interface) throws Exception {
        SoapObject _client = new SoapObject("", "createUser");
        _client.addProperty("email", email);
        _client.addProperty("username", username);
        _client.addProperty("newsLetter", newsLetter + "");
        _client.addProperty("_interface", _interface);
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
    }


    public  void deletePlaylist(int playlistId, java.lang.String email, java.lang.String _interface) throws Exception {
        SoapObject _client = new SoapObject("", "deletePlaylist");
        _client.addProperty("playlistId", playlistId + "");
        _client.addProperty("email", email);
        _client.addProperty("_interface", _interface);
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
    }


    public  void deleteVideo(java.lang.String randname, java.lang.String email, java.lang.String _interface) throws Exception {
        SoapObject _client = new SoapObject("", "deleteVideo");
        _client.addProperty("randname", randname);
        _client.addProperty("email", email);
        _client.addProperty("_interface", _interface);
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
    }


    public  void editPlaylist(PlaylistSubmition playlist, java.lang.String email, java.lang.String _interface) throws Exception {
        SoapObject _client = new SoapObject("", "editPlaylist");
        _client.addProperty("playlist", playlist);
        _client.addProperty("email", email);
        _client.addProperty("_interface", _interface);
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
    }


    public  void editVideo(VideoSubmition video, java.lang.String email, java.lang.String _interface) throws Exception {
        SoapObject _client = new SoapObject("", "editVideo");
        _client.addProperty("video", video);
        _client.addProperty("email", email);
        _client.addProperty("_interface", _interface);
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
    }


    public  Params getEncodeParameters(int encId, int idVideoWidth, int idVideoHeight, int idAudioBitrate, int idAudioNch, float idVideoFps) throws Exception {
        SoapObject _client = new SoapObject("", "getEncodeParameters");
        _client.addProperty("encId", encId + "");
        _client.addProperty("idVideoWidth", idVideoWidth + "");
        _client.addProperty("idVideoHeight", idVideoHeight + "");
        _client.addProperty("idAudioBitrate", idAudioBitrate + "");
        _client.addProperty("idAudioNch", idAudioNch + "");
        _client.addProperty("idVideoFps", idVideoFps + "");
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
        SoapObject _ret = (SoapObject) _envelope.getResponse();
        int _len = _ret.getPropertyCount();
        Params _returned = new Params();
        for (int _i = 0; _i < _len; _i++) {
            _returned.setProperty(_i, _ret.getProperty(_i));        }
        return _returned;
    }


    public  UserForDashboad getUserInfoForDashboard(java.lang.String email, java.lang.String username, java.lang.String _interface) throws Exception {
        SoapObject _client = new SoapObject("", "getUserInfoForDashboard");
        _client.addProperty("email", email);
        _client.addProperty("username", username);
        _client.addProperty("_interface", _interface);
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
        SoapObject _ret = (SoapObject) _envelope.getResponse();
        int _len = _ret.getPropertyCount();
        UserForDashboad _returned = new UserForDashboad();
        for (int _i = 0; _i < _len; _i++) {
            _returned.setProperty(_i, _ret.getProperty(_i));        }
        return _returned;
    }


    public  Category[] listCategories() throws Exception {
        SoapObject _client = new SoapObject("", "listCategories");
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
        //ajeitar
        return null;
    }

    public  java.lang.String logoutNotification(java.lang.String sessionID) throws Exception {
        SoapObject _client = new SoapObject("", "logoutNotification");
        _client.addProperty("sessionID", sessionID);
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
        return (java.lang.String) _envelope.getResponse();
    }


    public  void notifyComment(java.lang.String randname, java.lang.String _interface) throws Exception {
        SoapObject _client = new SoapObject("", "notifyComment");
        _client.addProperty("randname", randname);
        _client.addProperty("_interface", _interface);
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
    }


    public  void removeVideoFromPlaylist(java.lang.String randname, java.lang.String playlist, java.lang.String email, java.lang.String _interface) throws Exception {
        SoapObject _client = new SoapObject("", "removeVideoFromPlaylist");
        _client.addProperty("randname", randname);
        _client.addProperty("playlist", playlist);
        _client.addProperty("email", email);
        _client.addProperty("_interface", _interface);
        SoapSerializationEnvelope _envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        _envelope.bodyOut = _client;
        HttpTransportSE _ht = new HttpTransportSE(Configuration.getWsUrl());
        _ht.call("", _envelope);
    }


}
