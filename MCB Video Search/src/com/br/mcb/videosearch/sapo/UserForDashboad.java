package com.br.mcb.videosearch.sapo;

import java.util.Hashtable;
import org.ksoap2.serialization.PropertyInfo;
import org.ksoap2.serialization.SoapObject;

public final class UserForDashboad extends SoapObject {
    private int totalPublicVideos;

    private int totalPrivateVideos;

    private int totalPublicPlaylist;

    private int totalPrivatePlaylist;

    private int totalComments;

    private int totalFavorites;

    public UserForDashboad() {
        super("", "");
    }
    public void setTotalPublicVideos(int totalPublicVideos) {
        this.totalPublicVideos = totalPublicVideos;
    }

    public int getTotalPublicVideos(int totalPublicVideos) {
        return this.totalPublicVideos;
    }

    public void setTotalPrivateVideos(int totalPrivateVideos) {
        this.totalPrivateVideos = totalPrivateVideos;
    }

    public int getTotalPrivateVideos(int totalPrivateVideos) {
        return this.totalPrivateVideos;
    }

    public void setTotalPublicPlaylist(int totalPublicPlaylist) {
        this.totalPublicPlaylist = totalPublicPlaylist;
    }

    public int getTotalPublicPlaylist(int totalPublicPlaylist) {
        return this.totalPublicPlaylist;
    }

    public void setTotalPrivatePlaylist(int totalPrivatePlaylist) {
        this.totalPrivatePlaylist = totalPrivatePlaylist;
    }

    public int getTotalPrivatePlaylist(int totalPrivatePlaylist) {
        return this.totalPrivatePlaylist;
    }

    public void setTotalComments(int totalComments) {
        this.totalComments = totalComments;
    }

    public int getTotalComments(int totalComments) {
        return this.totalComments;
    }

    public void setTotalFavorites(int totalFavorites) {
        this.totalFavorites = totalFavorites;
    }

    public int getTotalFavorites(int totalFavorites) {
        return this.totalFavorites;
    }

    public int getPropertyCount() {
        return 6;
    }

    public Object getProperty(int __index) {
        switch(__index)  {
        case 0: return new Integer(totalPublicVideos);
        case 1: return new Integer(totalPrivateVideos);
        case 2: return new Integer(totalPublicPlaylist);
        case 3: return new Integer(totalPrivatePlaylist);
        case 4: return new Integer(totalComments);
        case 5: return new Integer(totalFavorites);
        }
        return null;
    }

    public void setProperty(int __index, Object __obj) {
        switch(__index)  {
        case 0: totalPublicVideos = Integer.parseInt(__obj.toString()); break;
        case 1: totalPrivateVideos = Integer.parseInt(__obj.toString()); break;
        case 2: totalPublicPlaylist = Integer.parseInt(__obj.toString()); break;
        case 3: totalPrivatePlaylist = Integer.parseInt(__obj.toString()); break;
        case 4: totalComments = Integer.parseInt(__obj.toString()); break;
        case 5: totalFavorites = Integer.parseInt(__obj.toString()); break;
        }
    }

    public void getPropertyInfo(int __index, Hashtable __table, PropertyInfo __info) {
        switch(__index)  {
        case 0:
            __info.name = "totalPublicVideos";
            __info.type = Integer.class; break;
        case 1:
            __info.name = "totalPrivateVideos";
            __info.type = Integer.class; break;
        case 2:
            __info.name = "totalPublicPlaylist";
            __info.type = Integer.class; break;
        case 3:
            __info.name = "totalPrivatePlaylist";
            __info.type = Integer.class; break;
        case 4:
            __info.name = "totalComments";
            __info.type = Integer.class; break;
        case 5:
            __info.name = "totalFavorites";
            __info.type = Integer.class; break;
        }
    }

}
