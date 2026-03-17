package com.appsflyer.internal;

import com.dynatrace.android.callback.Callback;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public final class AFd1cSDK {
    public static final JSONArray AFInAppEventParameterName(List<AFd1lSDK> list) {
        Intrinsics.checkNotNullParameter(list, "");
        List<AFd1lSDK> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((AFd1lSDK) it.next()).AFInAppEventParameterName());
        }
        return new JSONArray((Collection) arrayList);
    }

    public static final boolean values(HttpURLConnection httpURLConnection) {
        Intrinsics.checkNotNullParameter(httpURLConnection, "");
        return Callback.getResponseCode(httpURLConnection) / 100 == 2;
    }
}
