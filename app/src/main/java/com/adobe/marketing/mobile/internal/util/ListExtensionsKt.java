package com.adobe.marketing.mobile.internal.util;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\u001a5\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a3\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\b"}, d2 = {"", "", "", "prefix", "", "flattening", "([Ljava/lang/Object;Ljava/lang/String;)Ljava/util/Map;", "", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/Map;"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ListExtensionsKt {
    public static /* synthetic */ Map flattening$default(List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return flattening(list, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.util.Map flattening(java.util.List r7, java.lang.String r8) {
        /*
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
            r1 = 0
            r2 = r1
        L17:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L85
            java.lang.Object r3 = r7.next()
            if (r2 >= 0) goto L26
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L26:
            r4 = r8
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            int r4 = r4.length()
            if (r4 <= 0) goto L44
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r8)
            r5 = 46
            r4.append(r5)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            goto L48
        L44:
            java.lang.String r4 = java.lang.String.valueOf(r2)
        L48:
            boolean r5 = r3 instanceof java.util.Map
            if (r5 == 0) goto L63
            r5 = r3
            java.util.Map r5 = (java.util.Map) r5
            java.util.Set r6 = r5.keySet()
            boolean r6 = com.adobe.marketing.mobile.internal.util.SetExtensionsKt.isAllString(r6)
            if (r6 == 0) goto L63
            r3 = 2
            r6 = 0
            java.util.Map r3 = com.adobe.marketing.mobile.internal.util.MapExtensionsKt.flattening$default(r5, r4, r1, r3, r6)
            r0.putAll(r3)
            goto L82
        L63:
            boolean r5 = r3 instanceof java.util.List
            if (r5 == 0) goto L71
            java.util.List r3 = (java.util.List) r3
            java.util.Map r3 = flattening(r3, r4)
            r0.putAll(r3)
            goto L82
        L71:
            boolean r5 = r3 instanceof java.lang.Object[]
            if (r5 == 0) goto L7f
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            java.util.Map r3 = flattening(r3, r4)
            r0.putAll(r3)
            goto L82
        L7f:
            r0.put(r4, r3)
        L82:
            int r2 = r2 + 1
            goto L17
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.internal.util.ListExtensionsKt.flattening(java.util.List, java.lang.String):java.util.Map");
    }

    public static final /* synthetic */ Map flattening(Object[] objArr, String str) {
        Intrinsics.checkNotNullParameter(objArr, "");
        Intrinsics.checkNotNullParameter(str, "");
        return flattening(ArraysKt.toList(objArr), str);
    }

    public static /* synthetic */ Map flattening$default(Object[] objArr, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return flattening(objArr, str);
    }
}
