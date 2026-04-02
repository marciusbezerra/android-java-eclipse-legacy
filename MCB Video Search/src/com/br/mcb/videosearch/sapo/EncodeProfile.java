package com.br.mcb.videosearch.sapo;

import java.util.Hashtable;
import org.ksoap2.serialization.PropertyInfo;
import org.ksoap2.serialization.SoapObject;

public final class EncodeProfile extends SoapObject {
    private int id;

    private java.lang.String name;

    private java.lang.String extension;

    private int toEncode;

    public EncodeProfile() {
        super("", "");
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getId(int id) {
        return this.id;
    }

    public void setName(java.lang.String name) {
        this.name = name;
    }

    public java.lang.String getName(java.lang.String name) {
        return this.name;
    }

    public void setExtension(java.lang.String extension) {
        this.extension = extension;
    }

    public java.lang.String getExtension(java.lang.String extension) {
        return this.extension;
    }

    public void setToEncode(int toEncode) {
        this.toEncode = toEncode;
    }

    public int getToEncode(int toEncode) {
        return this.toEncode;
    }

    public int getPropertyCount() {
        return 4;
    }

    public Object getProperty(int __index) {
        switch(__index)  {
        case 0: return new Integer(id);
        case 1: return name;
        case 2: return extension;
        case 3: return new Integer(toEncode);
        }
        return null;
    }

    public void setProperty(int __index, Object __obj) {
        switch(__index)  {
        case 0: id = Integer.parseInt(__obj.toString()); break;
        case 1: name = (java.lang.String) __obj; break;
        case 2: extension = (java.lang.String) __obj; break;
        case 3: toEncode = Integer.parseInt(__obj.toString()); break;
        }
    }

    public void getPropertyInfo(int __index, Hashtable __table, PropertyInfo __info) {
        switch(__index)  {
        case 0:
            __info.name = "id";
            __info.type = Integer.class; break;
        case 1:
            __info.name = "name";
            __info.type = java.lang.String.class; break;
        case 2:
            __info.name = "extension";
            __info.type = java.lang.String.class; break;
        case 3:
            __info.name = "toEncode";
            __info.type = Integer.class; break;
        }
    }

}
