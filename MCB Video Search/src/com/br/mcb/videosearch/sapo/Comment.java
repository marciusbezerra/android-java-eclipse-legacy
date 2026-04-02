package com.br.mcb.videosearch.sapo;

import java.util.Hashtable;
import org.ksoap2.serialization.PropertyInfo;
import org.ksoap2.serialization.SoapObject;

public final class Comment extends SoapObject {
    private java.lang.String date;

    private java.lang.String nickname;

    private java.lang.String website;

    private java.lang.String body;

    public Comment() {
        super("", "");
    }
    public void setDate(java.lang.String date) {
        this.date = date;
    }

    public java.lang.String getDate(java.lang.String date) {
        return this.date;
    }

    public void setNickname(java.lang.String nickname) {
        this.nickname = nickname;
    }

    public java.lang.String getNickname(java.lang.String nickname) {
        return this.nickname;
    }

    public void setWebsite(java.lang.String website) {
        this.website = website;
    }

    public java.lang.String getWebsite(java.lang.String website) {
        return this.website;
    }

    public void setBody(java.lang.String body) {
        this.body = body;
    }

    public java.lang.String getBody(java.lang.String body) {
        return this.body;
    }

    public int getPropertyCount() {
        return 4;
    }

    public Object getProperty(int __index) {
        switch(__index)  {
        case 0: return date;
        case 1: return nickname;
        case 2: return website;
        case 3: return body;
        }
        return null;
    }

    public void setProperty(int __index, Object __obj) {
        switch(__index)  {
        case 0: date = (java.lang.String) __obj; break;
        case 1: nickname = (java.lang.String) __obj; break;
        case 2: website = (java.lang.String) __obj; break;
        case 3: body = (java.lang.String) __obj; break;
        }
    }

    public void getPropertyInfo(int __index, Hashtable __table, PropertyInfo __info) {
        switch(__index)  {
        case 0:
            __info.name = "date";
            __info.type = java.lang.String.class; break;
        case 1:
            __info.name = "nickname";
            __info.type = java.lang.String.class; break;
        case 2:
            __info.name = "website";
            __info.type = java.lang.String.class; break;
        case 3:
            __info.name = "body";
            __info.type = java.lang.String.class; break;
        }
    }

}
