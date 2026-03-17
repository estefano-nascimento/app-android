package com.adobe.marketing.mobile.internal.util;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.Global;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\u001a#\u0010\u0004\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\b\u0010\t\u001aC\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n*\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0014\u001a\u00020\u0013*\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u00020\r*\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u0018\u001a\u00020\u0002*\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a!\u0010\u001a\u001a\u00020\u0002*\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0000¢\u0006\u0004\b\u001a\u0010\u0019"}, d2 = {"", "elements", "", TtmlNode.RUBY_DELIMITER, "join", "(Ljava/lang/Iterable;Ljava/lang/String;)Ljava/lang/String;", Constants.KEY, "value", "serializeKeyValuePair", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "", "prefix", "", "flattenListAndArray", "flattening", "(Ljava/util/Map;Ljava/lang/String;Z)Ljava/util/Map;", "", "masks", "", "fnv1a32", "(Ljava/util/Map;[Ljava/lang/String;)J", "isNullOrEmptyString", "(Ljava/lang/Object;)Z", "prettify", "(Ljava/util/Map;)Ljava/lang/String;", "serializeToQueryString"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MapExtensionsKt {
    public static /* synthetic */ long fnv1a32$default(Map map, String[] strArr, int i, Object obj) {
        if ((i & 1) != 0) {
            strArr = null;
        }
        return fnv1a32(map, strArr);
    }

    public static final /* synthetic */ long fnv1a32(Map map, String[] strArr) {
        Intrinsics.checkNotNullParameter(map, "");
        Unit unit = null;
        Map mapFlattening$default = flattening$default(map, null, false, 3, null);
        StringBuilder sb = new StringBuilder();
        if (strArr != null) {
            for (Comparable comparable : ArraysKt.sortedArray(strArr)) {
                String str = (String) comparable;
                if (str.length() > 0 && !isNullOrEmptyString(mapFlattening$default.get(str))) {
                    sb.append(str);
                    sb.append(Global.COLON);
                    sb.append(String.valueOf(mapFlattening$default.get(str)));
                }
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            for (Map.Entry entry : MapsKt.toSortedMap(mapFlattening$default).entrySet()) {
                if (!isNullOrEmptyString(entry.getValue())) {
                    sb.append((String) entry.getKey());
                    sb.append(Global.COLON);
                    sb.append(String.valueOf(entry.getValue()));
                }
            }
        }
        return StringExtensionsKt.fnv1a32(sb.toString());
    }

    public static /* synthetic */ Map flattening$default(Map map, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return flattening(map, str, z);
    }

    public static final /* synthetic */ Map flattening(Map map, String str, boolean z) {
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(str, "");
        if (str.length() > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append('.');
            str = sb.toString();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append((String) entry.getKey());
            String string = sb2.toString();
            Object value = entry.getValue();
            if (value instanceof Map) {
                Map map2 = (Map) value;
                if (SetExtensionsKt.isAllString(map2.keySet())) {
                    linkedHashMap.putAll(flattening(map2, string, z));
                }
            }
            if ((value instanceof List) && z) {
                linkedHashMap.putAll(ListExtensionsKt.flattening((List) value, string));
            } else if ((value instanceof Object[]) && z) {
                linkedHashMap.putAll(ListExtensionsKt.flattening((Object[]) value, string));
            } else {
                linkedHashMap.put(string, value);
            }
        }
        return linkedHashMap;
    }

    public static final /* synthetic */ String serializeToQueryString(Map map) {
        String strUrlEncode;
        Intrinsics.checkNotNullParameter(map, "");
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            String strUrlEncode2 = UrlEncoder.urlEncode(str);
            if (strUrlEncode2 != null) {
                if (value instanceof List) {
                    strUrlEncode = UrlEncoder.urlEncode(join((Iterable) value, ","));
                } else {
                    strUrlEncode = UrlEncoder.urlEncode(value != null ? value.toString() : null);
                }
                String strSerializeKeyValuePair = serializeKeyValuePair(strUrlEncode2, strUrlEncode);
                if (strSerializeKeyValuePair != null) {
                    sb.append(strSerializeKeyValuePair);
                }
            }
        }
        if (sb.length() > 0) {
            return sb.substring(1).toString();
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public static final String prettify(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        try {
            String string = new JSONObject(map).toString(4);
            Intrinsics.checkNotNullExpressionValue(string, "");
            return string;
        } catch (Exception unused) {
            return map.toString();
        }
    }

    private static final String serializeKeyValuePair(String str, String str2) {
        String str3 = str;
        if (str3 == null || StringsKt.isBlank(str3) || str2 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder("&");
        sb.append(str);
        sb.append('=');
        sb.append(str2);
        return sb.toString();
    }

    private static final String join(Iterable<?> iterable, String str) {
        return CollectionsKt.joinToString$default(iterable, str, null, null, 0, null, null, 62, null);
    }

    private static final boolean isNullOrEmptyString(Object obj) {
        return obj == null || ((obj instanceof String) && ((CharSequence) obj).length() == 0);
    }
}
