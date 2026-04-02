package com.br.mcb.videosearch.sapo;

import java.util.Hashtable;
import org.ksoap2.serialization.PropertyInfo;
import org.ksoap2.serialization.SoapObject;

public final class User extends SoapObject {
    private int id;

    private int active;

    private int banned;

    private int commentCaptcha;

    private int commentModerate;

    private int commentNotify;

    private java.lang.String creationDate;

    private java.lang.String email;

    private java.lang.String lastLogin;

    private int partner;

    private java.lang.String uploadMail;

    private java.lang.String username;

    private int viewAll;

    private java.lang.String website;

    public User() {
        super("", "");
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getId(int id) {
        return this.id;
    }

    public void setActive(int active) {
        this.active = active;
    }

    public int getActive(int active) {
        return this.active;
    }

    public void setBanned(int banned) {
        this.banned = banned;
    }

    public int getBanned(int banned) {
        return this.banned;
    }

    public void setCommentCaptcha(int commentCaptcha) {
        this.commentCaptcha = commentCaptcha;
    }

    public int getCommentCaptcha(int commentCaptcha) {
        return this.commentCaptcha;
    }

    public void setCommentModerate(int commentModerate) {
        this.commentModerate = commentModerate;
    }

    public int getCommentModerate(int commentModerate) {
        return this.commentModerate;
    }

    public void setCommentNotify(int commentNotify) {
        this.commentNotify = commentNotify;
    }

    public int getCommentNotify(int commentNotify) {
        return this.commentNotify;
    }

    public void setCreationDate(java.lang.String creationDate) {
        this.creationDate = creationDate;
    }

    public java.lang.String getCreationDate(java.lang.String creationDate) {
        return this.creationDate;
    }

    public void setEmail(java.lang.String email) {
        this.email = email;
    }

    public java.lang.String getEmail(java.lang.String email) {
        return this.email;
    }

    public void setLastLogin(java.lang.String lastLogin) {
        this.lastLogin = lastLogin;
    }

    public java.lang.String getLastLogin(java.lang.String lastLogin) {
        return this.lastLogin;
    }

    public void setPartner(int partner) {
        this.partner = partner;
    }

    public int getPartner(int partner) {
        return this.partner;
    }

    public void setUploadMail(java.lang.String uploadMail) {
        this.uploadMail = uploadMail;
    }

    public java.lang.String getUploadMail(java.lang.String uploadMail) {
        return this.uploadMail;
    }

    public void setUsername(java.lang.String username) {
        this.username = username;
    }

    public java.lang.String getUsername(java.lang.String username) {
        return this.username;
    }

    public void setViewAll(int viewAll) {
        this.viewAll = viewAll;
    }

    public int getViewAll(int viewAll) {
        return this.viewAll;
    }

    public void setWebsite(java.lang.String website) {
        this.website = website;
    }

    public java.lang.String getWebsite(java.lang.String website) {
        return this.website;
    }

    public int getPropertyCount() {
        return 14;
    }

    public Object getProperty(int __index) {
        switch(__index)  {
        case 0: return new Integer(id);
        case 1: return new Integer(active);
        case 2: return new Integer(banned);
        case 3: return new Integer(commentCaptcha);
        case 4: return new Integer(commentModerate);
        case 5: return new Integer(commentNotify);
        case 6: return creationDate;
        case 7: return email;
        case 8: return lastLogin;
        case 9: return new Integer(partner);
        case 10: return uploadMail;
        case 11: return username;
        case 12: return new Integer(viewAll);
        case 13: return website;
        }
        return null;
    }

    public void setProperty(int __index, Object __obj) {
        switch(__index)  {
        case 0: id = Integer.parseInt(__obj.toString()); break;
        case 1: active = Integer.parseInt(__obj.toString()); break;
        case 2: banned = Integer.parseInt(__obj.toString()); break;
        case 3: commentCaptcha = Integer.parseInt(__obj.toString()); break;
        case 4: commentModerate = Integer.parseInt(__obj.toString()); break;
        case 5: commentNotify = Integer.parseInt(__obj.toString()); break;
        case 6: creationDate = (java.lang.String) __obj; break;
        case 7: email = (java.lang.String) __obj; break;
        case 8: lastLogin = (java.lang.String) __obj; break;
        case 9: partner = Integer.parseInt(__obj.toString()); break;
        case 10: uploadMail = (java.lang.String) __obj; break;
        case 11: username = (java.lang.String) __obj; break;
        case 12: viewAll = Integer.parseInt(__obj.toString()); break;
        case 13: website = (java.lang.String) __obj; break;
        }
    }

    public void getPropertyInfo(int __index, Hashtable __table, PropertyInfo __info) {
        switch(__index)  {
        case 0:
            __info.name = "id";
            __info.type = Integer.class; break;
        case 1:
            __info.name = "active";
            __info.type = Integer.class; break;
        case 2:
            __info.name = "banned";
            __info.type = Integer.class; break;
        case 3:
            __info.name = "commentCaptcha";
            __info.type = Integer.class; break;
        case 4:
            __info.name = "commentModerate";
            __info.type = Integer.class; break;
        case 5:
            __info.name = "commentNotify";
            __info.type = Integer.class; break;
        case 6:
            __info.name = "creationDate";
            __info.type = java.lang.String.class; break;
        case 7:
            __info.name = "email";
            __info.type = java.lang.String.class; break;
        case 8:
            __info.name = "lastLogin";
            __info.type = java.lang.String.class; break;
        case 9:
            __info.name = "partner";
            __info.type = Integer.class; break;
        case 10:
            __info.name = "uploadMail";
            __info.type = java.lang.String.class; break;
        case 11:
            __info.name = "username";
            __info.type = java.lang.String.class; break;
        case 12:
            __info.name = "viewAll";
            __info.type = Integer.class; break;
        case 13:
            __info.name = "website";
            __info.type = java.lang.String.class; break;
        }
    }

}
