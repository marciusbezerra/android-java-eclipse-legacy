package com.br.mcb.videosearch.sapo;

import java.util.Hashtable;
import org.ksoap2.serialization.PropertyInfo;
import org.ksoap2.serialization.SoapObject;

public final class PlaylistSubmition extends SoapObject {
    private java.lang.Integer id;

    private java.lang.String title;

    private int active;

    private java.lang.String description;

    private java.lang.String tags;

    public PlaylistSubmition() {
        super("", "");
    }
    public void setId(java.lang.Integer id) {
        this.id = id;
    }

    public java.lang.Integer getId(java.lang.Integer id) {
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

    public int getPropertyCount() {
        return 5;
    }

    public Object getProperty(int __index) {
        switch(__index)  {
        case 0: return id;
        case 1: return title;
        case 2: return new Integer(active);
        case 3: return description;
        case 4: return tags;
        }
        return null;
    }

    public void setProperty(int __index, Object __obj) {
        switch(__index)  {
        case 0: id = (java.lang.Integer) __obj; break;
        case 1: title = (java.lang.String) __obj; break;
        case 2: active = Integer.parseInt(__obj.toString()); break;
        case 3: description = (java.lang.String) __obj; break;
        case 4: tags = (java.lang.String) __obj; break;
        }
    }

    public void getPropertyInfo(int __index, Hashtable __table, PropertyInfo __info) {
        switch(__index)  {
        case 0:
            __info.name = "id";
            __info.type = java.lang.Integer.class; break;
        case 1:
            __info.name = "title";
            __info.type = java.lang.String.class; break;
        case 2:
            __info.name = "active";
            __info.type = Integer.class; break;
        case 3:
            __info.name = "description";
            __info.type = java.lang.String.class; break;
        case 4:
            __info.name = "tags";
            __info.type = java.lang.String.class; break;
        }
    }

}
