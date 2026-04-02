package com.br.mcb.videosearch.sapo;

import java.util.Hashtable;
import org.ksoap2.serialization.PropertyInfo;
import org.ksoap2.serialization.SoapObject;

public final class Tag extends SoapObject {
    private java.lang.String tag;

    private java.lang.Integer count;

    public Tag() {
        super("", "");
    }
    public void setTag(java.lang.String tag) {
        this.tag = tag;
    }

    public java.lang.String getTag(java.lang.String tag) {
        return this.tag;
    }

    public void setCount(java.lang.Integer count) {
        this.count = count;
    }

    public java.lang.Integer getCount(java.lang.Integer count) {
        return this.count;
    }

    public int getPropertyCount() {
        return 2;
    }

    public Object getProperty(int __index) {
        switch(__index)  {
        case 0: return tag;
        case 1: return count;
        }
        return null;
    }

    public void setProperty(int __index, Object __obj) {
        switch(__index)  {
        case 0: tag = (java.lang.String) __obj; break;
        case 1: count = (java.lang.Integer) __obj; break;
        }
    }

    public void getPropertyInfo(int __index, Hashtable __table, PropertyInfo __info) {
        switch(__index)  {
        case 0:
            __info.name = "tag";
            __info.type = java.lang.String.class; break;
        case 1:
            __info.name = "count";
            __info.type = java.lang.Integer.class; break;
        }
    }

}
