package com.br.mcb.videosearch.sapo;

import java.util.Hashtable;
import org.ksoap2.serialization.PropertyInfo;
import org.ksoap2.serialization.SoapObject;

public final class Video extends SoapObject {
    private int id;

    private int active;

    private java.lang.String creationDate;

    private int length;

    private java.lang.Integer pending;

    private java.lang.String randname;

    private java.lang.String subtitle;

    private java.lang.String synopse;

    private java.lang.String title;

    private java.lang.String username;

    private java.lang.String URL;

    private java.lang.String thumbnail;

    private java.lang.String embed;

    private java.lang.String rating;

    private java.lang.String views;

    private java.lang.String comments;

    private java.lang.String referedExternal;

    private java.lang.String tags;

    private Comment[] commentsContent;

    private java.lang.Integer categoryId;

    private java.lang.Integer HD;

    private java.lang.String videoSourceSD;

    private java.lang.String videoSourceHD;

    private java.lang.Integer canPublish;

    private java.lang.Integer canShare;

    private java.lang.Integer resultTotalVideos;

    public Video() {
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

    public void setCreationDate(java.lang.String creationDate) {
        this.creationDate = creationDate;
    }

    public java.lang.String getCreationDate(java.lang.String creationDate) {
        return this.creationDate;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getLength(int length) {
        return this.length;
    }

    public void setPending(java.lang.Integer pending) {
        this.pending = pending;
    }

    public java.lang.Integer getPending(java.lang.Integer pending) {
        return this.pending;
    }

    public void setRandname(java.lang.String randname) {
        this.randname = randname;
    }

    public java.lang.String getRandname(java.lang.String randname) {
        return this.randname;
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

    public void setUsername(java.lang.String username) {
        this.username = username;
    }

    public java.lang.String getUsername(java.lang.String username) {
        return this.username;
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

    public void setEmbed(java.lang.String embed) {
        this.embed = embed;
    }

    public java.lang.String getEmbed(java.lang.String embed) {
        return this.embed;
    }

    public void setRating(java.lang.String rating) {
        this.rating = rating;
    }

    public java.lang.String getRating(java.lang.String rating) {
        return this.rating;
    }

    public void setViews(java.lang.String views) {
        this.views = views;
    }

    public java.lang.String getViews(java.lang.String views) {
        return this.views;
    }

    public void setComments(java.lang.String comments) {
        this.comments = comments;
    }

    public java.lang.String getComments(java.lang.String comments) {
        return this.comments;
    }

    public void setReferedExternal(java.lang.String referedExternal) {
        this.referedExternal = referedExternal;
    }

    public java.lang.String getReferedExternal(java.lang.String referedExternal) {
        return this.referedExternal;
    }

    public void setTags(java.lang.String tags) {
        this.tags = tags;
    }

    public java.lang.String getTags(java.lang.String tags) {
        return this.tags;
    }

    public void setCommentsContent(Comment[] commentsContent) {
        this.commentsContent = commentsContent;
    }

    public Comment[] getCommentsContent(Comment[] commentsContent) {
        return this.commentsContent;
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

    public void setVideoSourceSD(java.lang.String videoSourceSD) {
        this.videoSourceSD = videoSourceSD;
    }

    public java.lang.String getVideoSourceSD(java.lang.String videoSourceSD) {
        return this.videoSourceSD;
    }

    public void setVideoSourceHD(java.lang.String videoSourceHD) {
        this.videoSourceHD = videoSourceHD;
    }

    public java.lang.String getVideoSourceHD(java.lang.String videoSourceHD) {
        return this.videoSourceHD;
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

    public void setResultTotalVideos(java.lang.Integer resultTotalVideos) {
        this.resultTotalVideos = resultTotalVideos;
    }

    public java.lang.Integer getResultTotalVideos(java.lang.Integer resultTotalVideos) {
        return this.resultTotalVideos;
    }

    public int getPropertyCount() {
        return 26;
    }

    public Object getProperty(int __index) {
        switch(__index)  {
        case 0: return new Integer(id);
        case 1: return new Integer(active);
        case 2: return creationDate;
        case 3: return new Integer(length);
        case 4: return pending;
        case 5: return randname;
        case 6: return subtitle;
        case 7: return synopse;
        case 8: return title;
        case 9: return username;
        case 10: return URL;
        case 11: return thumbnail;
        case 12: return embed;
        case 13: return rating;
        case 14: return views;
        case 15: return comments;
        case 16: return referedExternal;
        case 17: return tags;
        case 19: return categoryId;
        case 20: return HD;
        case 21: return videoSourceSD;
        case 22: return videoSourceHD;
        case 23: return canPublish;
        case 24: return canShare;
        case 25: return resultTotalVideos;
        }
        return null;
    }

    public void setProperty(int __index, Object __obj) {
        switch(__index)  {
        case 0: id = Integer.parseInt(__obj.toString()); break;
        case 1: active = Integer.parseInt(__obj.toString()); break;
        case 2: creationDate = (java.lang.String) __obj; break;
        case 3: length = Integer.parseInt(__obj.toString()); break;
        case 4: pending = (java.lang.Integer) __obj; break;
        case 5: randname = (java.lang.String) __obj; break;
        case 6: subtitle = (java.lang.String) __obj; break;
        case 7: synopse = (java.lang.String) __obj; break;
        case 8: title = (java.lang.String) __obj; break;
        case 9: username = (java.lang.String) __obj; break;
        case 10: URL = (java.lang.String) __obj; break;
        case 11: thumbnail = (java.lang.String) __obj; break;
        case 12: embed = (java.lang.String) __obj; break;
        case 13: rating = (java.lang.String) __obj; break;
        case 14: views = (java.lang.String) __obj; break;
        case 15: comments = (java.lang.String) __obj; break;
        case 16: referedExternal = (java.lang.String) __obj; break;
        case 17: tags = (java.lang.String) __obj; break;
        case 19: categoryId = (java.lang.Integer) __obj; break;
        case 20: HD = (java.lang.Integer) __obj; break;
        case 21: videoSourceSD = (java.lang.String) __obj; break;
        case 22: videoSourceHD = (java.lang.String) __obj; break;
        case 23: canPublish = (java.lang.Integer) __obj; break;
        case 24: canShare = (java.lang.Integer) __obj; break;
        case 25: resultTotalVideos = (java.lang.Integer) __obj; break;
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
            __info.name = "creationDate";
            __info.type = java.lang.String.class; break;
        case 3:
            __info.name = "length";
            __info.type = Integer.class; break;
        case 4:
            __info.name = "pending";
            __info.type = java.lang.Integer.class; break;
        case 5:
            __info.name = "randname";
            __info.type = java.lang.String.class; break;
        case 6:
            __info.name = "subtitle";
            __info.type = java.lang.String.class; break;
        case 7:
            __info.name = "synopse";
            __info.type = java.lang.String.class; break;
        case 8:
            __info.name = "title";
            __info.type = java.lang.String.class; break;
        case 9:
            __info.name = "username";
            __info.type = java.lang.String.class; break;
        case 10:
            __info.name = "URL";
            __info.type = java.lang.String.class; break;
        case 11:
            __info.name = "thumbnail";
            __info.type = java.lang.String.class; break;
        case 12:
            __info.name = "embed";
            __info.type = java.lang.String.class; break;
        case 13:
            __info.name = "rating";
            __info.type = java.lang.String.class; break;
        case 14:
            __info.name = "views";
            __info.type = java.lang.String.class; break;
        case 15:
            __info.name = "comments";
            __info.type = java.lang.String.class; break;
        case 16:
            __info.name = "referedExternal";
            __info.type = java.lang.String.class; break;
        case 17:
            __info.name = "tags";
            __info.type = java.lang.String.class; break;
        case 18:
            __info.name = "commentsContent";
        case 19:
            __info.name = "categoryId";
            __info.type = java.lang.Integer.class; break;
        case 20:
            __info.name = "HD";
            __info.type = java.lang.Integer.class; break;
        case 21:
            __info.name = "videoSourceSD";
            __info.type = java.lang.String.class; break;
        case 22:
            __info.name = "videoSourceHD";
            __info.type = java.lang.String.class; break;
        case 23:
            __info.name = "canPublish";
            __info.type = java.lang.Integer.class; break;
        case 24:
            __info.name = "canShare";
            __info.type = java.lang.Integer.class; break;
        case 25:
            __info.name = "resultTotalVideos";
            __info.type = java.lang.Integer.class; break;
        }
    }

}
