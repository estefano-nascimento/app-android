package com.appsamurai.storyly.util;

import android.net.Uri;
import com.dynatrace.android.agent.Global;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class s {
    public static final String a(String str) {
        String host;
        String scheme;
        Intrinsics.checkNotNullParameter(str, "");
        Uri uri = Uri.parse(str);
        if (uri == null || (host = uri.getHost()) == null || (scheme = uri.getScheme()) == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(uri.getPort());
        Integer num = numValueOf.intValue() != -1 ? numValueOf : null;
        StringBuilder sb = new StringBuilder();
        sb.append(scheme);
        sb.append("://");
        sb.append(host);
        if (num != null) {
            sb.append(Intrinsics.stringPlus(Global.COLON, num));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }
}
