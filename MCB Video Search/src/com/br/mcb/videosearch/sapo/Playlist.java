package com.br.mcb.videosearch.sapo;

import java.util.Hashtable;
import org.ksoap2.serialization.PropertyInfo;
import org.ksoap2.serialization.SoapObject;

public final class Playlist extends SoapObject {
    private int id;

    private java.lang.String title;

    private int active;

    private java.lang.String creationDate;

    private java.lang.String description;

    private java.lang.String tags;

    private java.lang.String URL;

    private java.lang.String thumbnail;

    private int totalVideos;

    private java.lang.Integer resultTotalPlaylists;

    public Playlist() {
        super("", "");
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getId(int id) {
        return this.id;
    }

    public void setTitle(java.lang.String title) {
        this.title = title;
    }

    public java.lang.String getTitle(java.lang.String title) {
        return this.title;
    }

    public void setActive(int active) {
        this.active = active;
    }

    public int getActive(int active) {
        return this.active;
    }

    public void setCreationDate(java.lang.String creationDate) {
        this.creationDate = creationDate;
    }

    public java.lang.String getCreationDate(java.lang.String creationDate) {
        return this.creationDate;
    }

    public void setDescription(java.lang.String description) {
        this.description = description;
    }

    public java.lang.String getDescription(java.lang.String description) {
        return this.description;
    }

    public void setTags(java.lang.String tags) {
        this.tags = tags;
    }

    public java.lang.String getTags(java.lang.String tags) {
        return this.tags;
    }

    public void setURL(java.lang.String URL) {
        this.URL = URL;
    }

    public java.lang.String getURL(java.lang.String URL) {
        return this.URL;
    }

    public void setThumbnail(java.lang.String thumbnail) {
        this.thumbnail = thumbnail;
    }

    public java.lang.String getThumbnail(java.lang.String thumbnail) {
        return this.thumbnail;
    }

    public void setTotalVideos(int totalVideos) {
        this.totalVideos = totalVideos;
    }

    public int getTotalVideos(int totalVideos) {
        return this.totalVideos;
    }

    public void setResultTotalPlaylists(java.lang.Integer resultTotalPlaylists) {
        this.resultTotalPlaylists = resultTotalPlaylists;
    }

    public java.lang.Integer getResultTotalPlaylists(java.lang.Integer resultTotalPlaylists) {
        return this.resultTotalPlaylists;
    }

    public int getPropertyCount() {
        return 10;
    }

    public Object getProperty(int __index) {
        switch(__index)  {
        case 0: return new Integer(id);
        case 1: return title;
        case 2: return new Integer(active);
        case 3: return creationDate;
        case 4: return description;
        case 5: return tags;
        case 6: return URL;
        case 7: return thumbnail;
        case 8: return new Integer(totalVideos);
        case 9: return resultTotalPlaylists;
        }
        return null;
    }

    public void setProperty(int __index, Object __obj) {
        switch(__index)  {
        case 0: id = Integer.parseInt(__obj.toString()); break;
        case 1: title = (java.lang.String) __obj; break;
        case 2: active = Integer.parseInt(__obj.toString()); break;
        case 3: creationDate = (java.lang.String) __obj; break;
        case 4: description = (java.lang.String) __obj; break;
        case 5: tags = (java.lang.String) __obj; break;
        case 6: URL = (java.lang.String) __obj; break;
        case 7: thumbnail = (java.lang.String) __obj; break;
        case 8: totalVideos = Integer.parseInt(__obj.toString()); break;
        case 9: resultTotalPlaylists = (java.lang.Integer) __obj; break;
        }
    }

    public void getPropertyInfo(int __index, Hashtable __table, PropertyInfo __info) {
        switch(__index)  {
        case 0:
            __info.name = "id";
            __info.type = Integer.class; break;
        case 1:
            __info.name = "title";
            __info.type = java.lang.String.class; break;
        case 2:
            __info.name = "active";
            __info.type = Integer.class; break;
        case 3:
            __info.name = "creationDate";
            __info.type = java.lang.String.class; break;
        case 4:
            __info.name = "description";
            __info.type = java.lang.String.class; break;
        case 5:
            __info.name = "tags";
            __info.type = java.lang.String.class; break;
        case 6:
            __info.name = "URL";
            __info.type = java.lang.String.class; break;
        case 7:
            __info.name = "thumbnail";
            __info.type = java.lang.String.class; break;
        case 8:
            __info.name = "totalVideos";
            __info.type = Integer.class; break;
        case 9:
            __info.name = "resultTotalPlaylists";
            __info.type = java.lang.Integer.class; break;
        }
    }

}
