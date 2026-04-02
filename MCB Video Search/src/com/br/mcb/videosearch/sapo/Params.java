package com.br.mcb.videosearch.sapo;

import java.util.Hashtable;
import org.ksoap2.serialization.PropertyInfo;
import org.ksoap2.serialization.SoapObject;

public final class Params extends SoapObject {
    private int expWidth;

    private int expHeight;

    private int scaleWidth;

    private int scaleHeight;

    private int soundRate;

    private int soundMode;

    private float videoFps;

    private java.lang.String videoExtension;

    private int videoBitrate;

    public Params() {
        super("", "");
    }
    public void setExpWidth(int expWidth) {
        this.expWidth = expWidth;
    }

    public int getExpWidth(int expWidth) {
        return this.expWidth;
    }

    public void setExpHeight(int expHeight) {
        this.expHeight = expHeight;
    }

    public int getExpHeight(int expHeight) {
        return this.expHeight;
    }

    public void setScaleWidth(int scaleWidth) {
        this.scaleWidth = scaleWidth;
    }

    public int getScaleWidth(int scaleWidth) {
        return this.scaleWidth;
    }

    public void setScaleHeight(int scaleHeight) {
        this.scaleHeight = scaleHeight;
    }

    public int getScaleHeight(int scaleHeight) {
        return this.scaleHeight;
    }

    public void setSoundRate(int soundRate) {
        this.soundRate = soundRate;
    }

    public int getSoundRate(int soundRate) {
        return this.soundRate;
    }

    public void setSoundMode(int soundMode) {
        this.soundMode = soundMode;
    }

    public int getSoundMode(int soundMode) {
        return this.soundMode;
    }

    public void setVideoFps(float videoFps) {
        this.videoFps = videoFps;
    }

    public float getVideoFps(float videoFps) {
        return this.videoFps;
    }

    public void setVideoExtension(java.lang.String videoExtension) {
        this.videoExtension = videoExtension;
    }

    public java.lang.String getVideoExtension(java.lang.String videoExtension) {
        return this.videoExtension;
    }

    public void setVideoBitrate(int videoBitrate) {
        this.videoBitrate = videoBitrate;
    }

    public int getVideoBitrate(int videoBitrate) {
        return this.videoBitrate;
    }

    public int getPropertyCount() {
        return 9;
    }

    public Object getProperty(int __index) {
        switch(__index)  {
        case 0: return new Integer(expWidth);
        case 1: return new Integer(expHeight);
        case 2: return new Integer(scaleWidth);
        case 3: return new Integer(scaleHeight);
        case 4: return new Integer(soundRate);
        case 5: return new Integer(soundMode);
        case 6: return new Float(videoFps);
        case 7: return videoExtension;
        case 8: return new Integer(videoBitrate);
        }
        return null;
    }

    public void setProperty(int __index, Object __obj) {
        switch(__index)  {
        case 0: expWidth = Integer.parseInt(__obj.toString()); break;
        case 1: expHeight = Integer.parseInt(__obj.toString()); break;
        case 2: scaleWidth = Integer.parseInt(__obj.toString()); break;
        case 3: scaleHeight = Integer.parseInt(__obj.toString()); break;
        case 4: soundRate = Integer.parseInt(__obj.toString()); break;
        case 5: soundMode = Integer.parseInt(__obj.toString()); break;
        case 6: videoFps = Float.parseFloat(__obj.toString()); break;
        case 7: videoExtension = (java.lang.String) __obj; break;
        case 8: videoBitrate = Integer.parseInt(__obj.toString()); break;
        }
    }

    public void getPropertyInfo(int __index, Hashtable __table, PropertyInfo __info) {
        switch(__index)  {
        case 0:
            __info.name = "expWidth";
            __info.type = Integer.class; break;
        case 1:
            __info.name = "expHeight";
            __info.type = Integer.class; break;
        case 2:
            __info.name = "scaleWidth";
            __info.type = Integer.class; break;
        case 3:
            __info.name = "scaleHeight";
            __info.type = Integer.class; break;
        case 4:
            __info.name = "soundRate";
            __info.type = Integer.class; break;
        case 5:
            __info.name = "soundMode";
            __info.type = Integer.class; break;
        case 6:
            __info.name = "videoFps";
            __info.type = Float.class; break;
        case 7:
            __info.name = "videoExtension";
            __info.type = java.lang.String.class; break;
        case 8:
            __info.name = "videoBitrate";
            __info.type = Integer.class; break;
        }
    }

}
