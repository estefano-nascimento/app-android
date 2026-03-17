package com.pichillilorenzo.flutter_inappwebview_android.types;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class AndroidResource {
    private String defPackage;
    private String defType;
    private String name;

    public String toString() {
        StringBuilder sb = new StringBuilder("AndroidResource{name='");
        sb.append(this.name);
        sb.append("', type='");
        sb.append(this.defType);
        sb.append("', defPackage='");
        sb.append(this.defPackage);
        sb.append("'}");
        return sb.toString();
    }

    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put("name", this.name);
        map.put("defType", this.defType);
        map.put("defPackage", this.defPackage);
        return map;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setDefType(String str) {
        this.defType = str;
    }

    public void setDefPackage(String str) {
        this.defPackage = str;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode();
        String str = this.defType;
        int iHashCode2 = str != null ? str.hashCode() : 0;
        String str2 = this.defPackage;
        return (((iHashCode * 31) + iHashCode2) * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public String getName() {
        return this.name;
    }

    public int getIdentifier(Context context) {
        return context.getResources().getIdentifier(this.name, this.defType, this.defPackage);
    }

    public String getDefType() {
        return this.defType;
    }

    public String getDefPackage() {
        return this.defPackage;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AndroidResource androidResource = (AndroidResource) obj;
        if (!this.name.equals(androidResource.name)) {
            return false;
        }
        String str = this.defType;
        if (str == null ? androidResource.defType != null : !str.equals(androidResource.defType)) {
            return false;
        }
        String str2 = this.defPackage;
        String str3 = androidResource.defPackage;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public static AndroidResource fromMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new AndroidResource((String) map.get("name"), (String) map.get("defType"), (String) map.get("defPackage"));
    }

    public AndroidResource(String str, String str2, String str3) {
        this.name = str;
        this.defType = str2;
        this.defPackage = str3;
    }
}
