package com.br.mcb.videosearch.sapo;

import java.util.Hashtable;
import org.ksoap2.serialization.PropertyInfo;
import org.ksoap2.serialization.SoapObject;

public final class VideoSubmition extends SoapObject {
    private java.lang.String subtitle;

    private java.lang.String synopse;

    private java.lang.String title;

    private int active;

    private java.lang.String fileName;

    private java.lang.String randname;

    private java.lang.String tags;

    private java.lang.String referedExternal;

    private java.lang.Integer categoryId;

    private java.lang.Integer HD;

    private java.lang.Integer canPublish;

    private java.lang.Integer canShare;

    private java.lang.String publishDate;

    private java.lang.String removalDate;

    public VideoSubmition() {
        super("", "");
    }
    public void setSubtitle(java.lang.String subtitle) {
        this.subtitle = subtitle;
    }

    public java.lang.String getSubtitle(java.lang.String subtitle) {
        return this.subtitle;
    }

    public void setSynopse(java.lang.String synopse) {
        this.synopse = synopse;
    }

    public java.lang.String getSynopse(java.lang.String synopse) {
        return this.synopse;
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

    public void setFileName(java.lang.String fileName) {
        this.fileName = fileName;
    }

    public java.lang.String getFileName(java.lang.String fileName) {
        return this.fileName;
    }

    public void setRandname(java.lang.String randname) {
        this.randname = randname;
    }

    public java.lang.String getRandname(java.lang.String randname) {
        return this.randname;
    }

    public void setTags(java.lang.String tags) {
        this.tags = tags;
    }

    public java.lang.String getTags(java.lang.String tags) {
        return this.tags;
    }

    public void setReferedExternal(java.lang.String referedExternal) {
        this.referedExternal = referedExternal;
    }

    public java.lang.String getReferedExternal(java.lang.String referedExternal) {
        return this.referedExternal;
    }

    public void setCategoryId(java.lang.Integer categoryId) {
        this.categoryId = categoryId;
    }

    public java.lang.Integer getCategoryId(java.lang.Integer categoryId) {
        return this.categoryId;
    }

    public void setHD(java.lang.Integer HD) {
        this.HD = HD;
    }

    public java.lang.Integer getHD(java.lang.Integer HD) {
        return this.HD;
    }

    public void setCanPublish(java.lang.Integer canPublish) {
        this.canPublish = canPublish;
    }

    public java.lang.Integer getCanPublish(java.lang.Integer canPublish) {
        return this.canPublish;
    }

    public void setCanShare(java.lang.Integer canShare) {
        this.canShare = canShare;
    }

    public java.lang.Integer getCanShare(java.lang.Integer canShare) {
        return this.canShare;
    }

    public void setPublishDate(java.lang.String publishDate) {
        this.publishDate = publishDate;
    }

    public java.lang.String getPublishDate(java.lang.String publishDate) {
        return this.publishDate;
    }

    public void setRemovalDate(java.lang.String removalDate) {
        this.removalDate = removalDate;
    }

    public java.lang.String getRemovalDate(java.lang.String removalDate) {
        return this.removalDate;
    }

    public int getPropertyCount() {
        return 14;
    }

    public Object getProperty(int __index) {
        switch(__index)  {
        case 0: return subtitle;
        case 1: return synopse;
        case 2: return title;
        case 3: return new Integer(active);
        case 4: return fileName;
        case 5: return randname;
        case 6: return tags;
        case 7: return referedExternal;
        case 8: return categoryId;
        case 9: return HD;
        case 10: return canPublish;
        case 11: return canShare;
        case 12: return publishDate;
        case 13: return removalDate;
        }
        return null;
    }

    public void setProperty(int __index, Object __obj) {
        switch(__index)  {
        case 0: subtitle = (java.lang.String) __obj; break;
        case 1: synopse = (java.lang.String) __obj; break;
        case 2: title = (java.lang.String) __obj; break;
        case 3: active = Integer.parseInt(__obj.toString()); break;
        case 4: fileName = (java.lang.String) __obj; break;
        case 5: randname = (java.lang.String) __obj; break;
        case 6: tags = (java.lang.String) __obj; break;
        case 7: referedExternal = (java.lang.String) __obj; break;
        case 8: categoryId = (java.lang.Integer) __obj; break;
        case 9: HD = (java.lang.Integer) __obj; break;
        case 10: canPublish = (java.lang.Integer) __obj; break;
        case 11: canShare = (java.lang.Integer) __obj; break;
        case 12: publishDate = (java.lang.String) __obj; break;
        case 13: removalDate = (java.lang.String) __obj; break;
        }
    }

    public void getPropertyInfo(int __index, Hashtable __table, PropertyInfo __info) {
        switch(__index)  {
        case 0:
            __info.name = "subtitle";
            __info.type = java.lang.String.class; break;
        case 1:
            __info.name = "synopse";
            __info.type = java.lang.String.class; break;
        case 2:
            __info.name = "title";
            __info.type = java.lang.String.class; break;
        case 3:
            __info.name = "active";
            __info.type = Integer.class; break;
        case 4:
            __info.name = "fileName";
            __info.type = java.lang.String.class; break;
        case 5:
            __info.name = "randname";
            __info.type = java.lang.String.class; break;
        case 6:
            __info.name = "tags";
            __info.type = java.lang.String.class; break;
        case 7:
            __info.name = "referedExternal";
            __info.type = java.lang.String.class; break;
        case 8:
            __info.name = "categoryId";
            __info.type = java.lang.Integer.class; break;
        case 9:
            __info.name = "HD";
            __info.type = java.lang.Integer.class; break;
        case 10:
            __info.name = "canPublish";
            __info.type = java.lang.Integer.class; break;
        case 11:
            __info.name = "canShare";
            __info.type = java.lang.Integer.class; break;
        case 12:
            __info.name = "publishDate";
            __info.type = java.lang.String.class; break;
        case 13:
            __info.name = "removalDate";
            __info.type = java.lang.String.class; break;
        }
    }

}
