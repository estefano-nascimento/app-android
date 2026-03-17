package io.ktor.http;

import com.dynatrace.android.agent.Global;
import com.fasterxml.jackson.core.JsonPointer;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0005*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\t\u001a\u00020\u0005*\u00060\u0000j\u0002`\u00012\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\u0007\u001a+\u0010\r\u001a\u00020\u0005*\u00060\nj\u0002`\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u0010\u001a\u00020\u000f*\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0014\u001a\u00020\u000f*\u00020\u000f2\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0012\"\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0014\u001a\u00020\u000f*\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016¢\u0006\u0004\b\u0014\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00188\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\"\u0015\u0010\u001d\u001a\u00020\u0002*\u00020\u000f8G¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u0015\u0010\u001d\u001a\u00020\u0002*\u00020\u001e8G¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001f\"\u0018\u0010!\u001a\u00020\u0002*\u00020\u000f8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001c\"\u0018\u0010!\u001a\u00020\u0002*\u00020\u001e8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001f"}, d2 = {"Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, "encodedPath", "", "appendFile", "(Ljava/lang/Appendable;Ljava/lang/String;Ljava/lang/String;)V", "user", "appendMailto", "Ljava/lang/StringBuilder;", "Lkotlin/text/ColorUtils;", "password", "appendUserAndPassword", "(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V", "Lio/ktor/http/URLBuilder;", "clone", "(Lio/ktor/http/URLBuilder;)Lio/ktor/http/URLBuilder;", "", "components", "pathComponents", "(Lio/ktor/http/URLBuilder;[Ljava/lang/String;)Lio/ktor/http/URLBuilder;", "", "(Lio/ktor/http/URLBuilder;Ljava/util/List;)Lio/ktor/http/URLBuilder;", "", "DEFAULT_PORT", "I", "getAuthority", "(Lio/ktor/http/URLBuilder;)Ljava/lang/String;", "authority", "Lio/ktor/http/Url;", "(Lio/ktor/http/Url;)Ljava/lang/String;", "getUserAndPassword", "userAndPassword"}, k = 2, mv = {1, 4, 1})
public final class URLBuilderKt {
    public static final int DEFAULT_PORT = 0;

    public static final URLBuilder clone(URLBuilder uRLBuilder) {
        Intrinsics.checkNotNullParameter(uRLBuilder, "");
        return URLUtilsKt.takeFrom(new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null), uRLBuilder);
    }

    public static final void appendMailto(Appendable appendable, String str, String str2) throws IOException {
        appendable.append(Global.COLON);
        appendable.append(CodecsKt.encodeURLParameter$default(str, false, 1, null));
        appendable.append('@');
        appendable.append(str2);
    }

    public static final void appendFile(Appendable appendable, String str, String str2) throws IOException {
        appendable.append("://");
        appendable.append(str);
        appendable.append(str2);
    }

    public static final String getUserAndPassword(Url url) {
        Intrinsics.checkNotNullParameter(url, "");
        StringBuilder sb = new StringBuilder();
        appendUserAndPassword(sb, url.getUser(), url.getPassword());
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public static final String getUserAndPassword(URLBuilder uRLBuilder) {
        Intrinsics.checkNotNullParameter(uRLBuilder, "");
        StringBuilder sb = new StringBuilder();
        appendUserAndPassword(sb, uRLBuilder.getUser(), uRLBuilder.getPassword());
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    private static final void appendUserAndPassword(StringBuilder sb, String str, String str2) {
        if (str != null) {
            sb.append(CodecsKt.encodeURLParameter$default(str, false, 1, null));
            if (str2 != null) {
                sb.append(':');
                sb.append(CodecsKt.encodeURLParameter$default(str2, false, 1, null));
            }
            sb.append("@");
        }
    }

    public static final String getAuthority(Url url) {
        Intrinsics.checkNotNullParameter(url, "");
        StringBuilder sb = new StringBuilder();
        sb.append(getUserAndPassword(url));
        if (url.getSpecifiedPort() == 0) {
            sb.append(url.getHost());
        } else {
            sb.append(URLUtilsKt.getHostWithPort(url));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public static final String getAuthority(URLBuilder uRLBuilder) {
        Intrinsics.checkNotNullParameter(uRLBuilder, "");
        StringBuilder sb = new StringBuilder();
        sb.append(getUserAndPassword(uRLBuilder));
        sb.append(uRLBuilder.getHost());
        if (uRLBuilder.getPort() != 0 && uRLBuilder.getPort() != uRLBuilder.getProtocol().getDefaultPort()) {
            sb.append(Global.COLON);
            sb.append(String.valueOf(uRLBuilder.getPort()));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public static final URLBuilder pathComponents(URLBuilder uRLBuilder, List<String> list) {
        String strSubstring;
        String str;
        Intrinsics.checkNotNullParameter(uRLBuilder, "");
        Intrinsics.checkNotNullParameter(list, "");
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (String str2 : list2) {
            int length = str2.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    strSubstring = "";
                    break;
                }
                if (str2.charAt(i) != '/') {
                    strSubstring = str2.substring(i);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                    break;
                }
                i++;
            }
            int lastIndex = StringsKt.getLastIndex(strSubstring);
            while (true) {
                if (lastIndex < 0) {
                    str = "";
                    break;
                }
                if (strSubstring.charAt(lastIndex) != '/') {
                    String strSubstring2 = strSubstring.substring(0, lastIndex + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "");
                    str = strSubstring2;
                    break;
                }
                lastIndex--;
            }
            arrayList.add(CodecsKt.encodeURLQueryComponent$default(str, false, false, null, 7, null));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, "/", null, null, 0, null, null, 62, null);
        if (!StringsKt.endsWith$default((CharSequence) uRLBuilder.getEncodedPath(), JsonPointer.SEPARATOR, false, 2, (Object) null)) {
            StringBuilder sb = new StringBuilder("/");
            sb.append(strJoinToString$default);
            strJoinToString$default = sb.toString();
        }
        String encodedPath = uRLBuilder.getEncodedPath();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(encodedPath);
        sb2.append(strJoinToString$default);
        uRLBuilder.setEncodedPath(sb2.toString());
        return uRLBuilder;
    }

    public static final URLBuilder pathComponents(URLBuilder uRLBuilder, String... strArr) {
        Intrinsics.checkNotNullParameter(uRLBuilder, "");
        Intrinsics.checkNotNullParameter(strArr, "");
        return pathComponents(uRLBuilder, (List<String>) ArraysKt.toList(strArr));
    }
}
