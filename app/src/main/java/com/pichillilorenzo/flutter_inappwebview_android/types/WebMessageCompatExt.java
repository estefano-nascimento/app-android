package com.pichillilorenzo.flutter_inappwebview_android.types;

import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebViewFeature;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class WebMessageCompatExt {
    private Object data;
    private List<WebMessagePortCompatExt> ports;
    private int type;

    public String toString() {
        StringBuilder sb = new StringBuilder("WebMessageCompatExt{data=");
        sb.append(this.data);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", ports=");
        sb.append(this.ports);
        sb.append('}');
        return sb.toString();
    }

    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put("data", this.data);
        map.put("type", Integer.valueOf(this.type));
        return map;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setPorts(List<WebMessagePortCompatExt> list) {
        this.ports = list;
    }

    public void setData(Object obj) {
        this.data = obj;
    }

    public int hashCode() {
        Object obj = this.data;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int i = this.type;
        List<WebMessagePortCompatExt> list = this.ports;
        return (((iHashCode * 31) + i) * 31) + (list != null ? list.hashCode() : 0);
    }

    public int getType() {
        return this.type;
    }

    public List<WebMessagePortCompatExt> getPorts() {
        return this.ports;
    }

    public Object getData() {
        return this.data;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WebMessageCompatExt webMessageCompatExt = (WebMessageCompatExt) obj;
        if (this.type == webMessageCompatExt.type && Objects.equals(this.data, webMessageCompatExt.data)) {
            return Objects.equals(this.ports, webMessageCompatExt.ports);
        }
        return false;
    }

    public static WebMessageCompatExt fromMapWebMessageCompat(WebMessageCompat webMessageCompat) {
        return new WebMessageCompatExt((WebViewFeature.FlutterError("WEB_MESSAGE_ARRAY_BUFFER") && webMessageCompat.ColorUtils() == 1) ? webMessageCompat.FlutterError() : webMessageCompat.IsEnabledMessageCompanion(), webMessageCompat.ColorUtils(), null);
    }

    public static WebMessageCompatExt fromMap(Map<String, Object> map) {
        ArrayList arrayList = null;
        if (map == null) {
            return null;
        }
        Object obj = map.get("data");
        Integer num = (Integer) map.get("type");
        List list = (List) map.get("ports");
        if (list != null && !list.isEmpty()) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(WebMessagePortCompatExt.fromMap((Map) it.next()));
            }
        }
        return new WebMessageCompatExt(obj, num.intValue(), arrayList);
    }

    public WebMessageCompatExt(Object obj, int i, List<WebMessagePortCompatExt> list) {
        this.data = obj;
        this.type = i;
        this.ports = list;
    }
}
