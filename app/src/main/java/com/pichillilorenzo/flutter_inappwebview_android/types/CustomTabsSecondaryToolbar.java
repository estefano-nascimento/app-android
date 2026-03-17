package com.pichillilorenzo.flutter_inappwebview_android.types;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class CustomTabsSecondaryToolbar {
    private List<AndroidResource> clickableIDs;
    private AndroidResource layout;

    public String toString() {
        StringBuilder sb = new StringBuilder("CustomTabsSecondaryToolbar{layout=");
        sb.append(this.layout);
        sb.append(", clickableIDs=");
        sb.append(this.clickableIDs);
        sb.append('}');
        return sb.toString();
    }

    public void setLayout(AndroidResource androidResource) {
        this.layout = androidResource;
    }

    public void setClickableIDs(List<AndroidResource> list) {
        this.clickableIDs = list;
    }

    public int hashCode() {
        return (this.layout.hashCode() * 31) + this.clickableIDs.hashCode();
    }

    public AndroidResource getLayout() {
        return this.layout;
    }

    public List<AndroidResource> getClickableIDs() {
        return this.clickableIDs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CustomTabsSecondaryToolbar customTabsSecondaryToolbar = (CustomTabsSecondaryToolbar) obj;
        if (this.layout.equals(customTabsSecondaryToolbar.layout)) {
            return this.clickableIDs.equals(customTabsSecondaryToolbar.clickableIDs);
        }
        return false;
    }

    public static CustomTabsSecondaryToolbar fromMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        AndroidResource androidResourceFromMap = AndroidResource.fromMap((Map) map.get(TtmlNode.TAG_LAYOUT));
        ArrayList arrayList = new ArrayList();
        List list = (List) map.get("clickableIDs");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AndroidResource androidResourceFromMap2 = AndroidResource.fromMap((Map) ((Map) it.next()).get("id"));
                if (androidResourceFromMap2 != null) {
                    arrayList.add(androidResourceFromMap2);
                }
            }
        }
        return new CustomTabsSecondaryToolbar(androidResourceFromMap, arrayList);
    }

    public CustomTabsSecondaryToolbar(AndroidResource androidResource, List<AndroidResource> list) {
        new ArrayList();
        this.layout = androidResource;
        this.clickableIDs = list;
    }
}
