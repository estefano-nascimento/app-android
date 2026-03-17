package com.pichillilorenzo.flutter_inappwebview_android.types;

import com.microsoft.appcenter.analytics.ingestion.models.PageLog;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ContentWorld {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private String name;
    public static final ContentWorld PAGE = new ContentWorld(PageLog.TYPE);
    public static final ContentWorld DEFAULT_CLIENT = new ContentWorld("defaultClient");

    public String toString() {
        StringBuilder sb = new StringBuilder("ContentWorld{name='");
        sb.append(this.name);
        sb.append("'}");
        return sb.toString();
    }

    public void setName(String str) {
        this.name = str;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public String getName() {
        return this.name;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.name.equals(((ContentWorld) obj).name);
    }

    public static ContentWorld world(String str) {
        return new ContentWorld(str);
    }

    public static ContentWorld fromMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new ContentWorld((String) map.get("name"));
    }

    private ContentWorld(String str) {
        this.name = str;
    }
}
