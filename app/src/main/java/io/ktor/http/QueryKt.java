package io.ktor.http;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.gms.actions.SearchIntents;
import io.flutter.plugin.editing.SpellCheckPlugin;
import io.ktor.http.Parameters;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a)\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u000e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\r\u001a3\u0010\u0014\u001a\u00020\u0013*\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0016\u001a\u00020\u0013*\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017"}, d2 = {"", SearchIntents.EXTRA_QUERY, "", SpellCheckPlugin.START_INDEX_KEY, "limit", "Lio/ktor/http/Parameters;", "parseQueryString", "(Ljava/lang/String;II)Lio/ktor/http/Parameters;", "start", TtmlNode.END, "", "text", "trimEnd", "(IILjava/lang/CharSequence;)I", "trimStart", "Lio/ktor/http/ParametersBuilder;", "nameIndex", "equalIndex", SpellCheckPlugin.END_INDEX_KEY, "", "appendParam", "(Lio/ktor/http/ParametersBuilder;Ljava/lang/String;III)V", "parse", "(Lio/ktor/http/ParametersBuilder;Ljava/lang/String;II)V"}, k = 2, mv = {1, 4, 1})
public final class QueryKt {
    public static /* synthetic */ Parameters parseQueryString$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 1000;
        }
        return parseQueryString(str, i, i2);
    }

    public static final Parameters parseQueryString(String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "");
        if (i > StringsKt.getLastIndex(str)) {
            return Parameters.INSTANCE.getEmpty();
        }
        Parameters.Companion companion = Parameters.INSTANCE;
        ParametersBuilder parametersBuilder = new ParametersBuilder(0, 1, null);
        parse(parametersBuilder, str, i, i2);
        return parametersBuilder.build();
    }

    private static final void parse(ParametersBuilder parametersBuilder, String str, int i, int i2) {
        int lastIndex = StringsKt.getLastIndex(str);
        int i3 = 0;
        int i4 = -1;
        if (i <= lastIndex) {
            int i5 = 0;
            int i6 = -1;
            int i7 = i;
            while (i5 != i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt == '&') {
                    appendParam(parametersBuilder, str, i7, i6, i);
                    i7 = i + 1;
                    i5++;
                    i6 = -1;
                } else if (cCharAt == '=' && i6 == -1) {
                    i6 = i;
                }
                if (i != lastIndex) {
                    i++;
                } else {
                    i = i7;
                    i3 = i5;
                    i4 = i6;
                }
            }
            return;
        }
        if (i3 == i2) {
            return;
        }
        appendParam(parametersBuilder, str, i, i4, str.length());
    }

    private static final void appendParam(ParametersBuilder parametersBuilder, String str, int i, int i2, int i3) {
        if (i2 == -1) {
            String str2 = str;
            int iTrimStart = trimStart(i, i3, str2);
            int iTrimEnd = trimEnd(iTrimStart, i3, str2);
            if (iTrimEnd > iTrimStart) {
                parametersBuilder.appendAll(CodecsKt.decodeURLQueryComponent$default(str, iTrimStart, iTrimEnd, false, null, 12, null), CollectionsKt.emptyList());
                return;
            }
            return;
        }
        String str3 = str;
        int iTrimStart2 = trimStart(i, i2, str3);
        int iTrimEnd2 = trimEnd(iTrimStart2, i2, str3);
        if (iTrimEnd2 > iTrimStart2) {
            String strDecodeURLQueryComponent$default = CodecsKt.decodeURLQueryComponent$default(str, iTrimStart2, iTrimEnd2, false, null, 12, null);
            int iTrimStart3 = trimStart(i2 + 1, i3, str3);
            parametersBuilder.append(strDecodeURLQueryComponent$default, CodecsKt.decodeURLQueryComponent$default(str, iTrimStart3, trimEnd(iTrimStart3, i3, str3), true, null, 8, null));
        }
    }

    private static final int trimEnd(int i, int i2, CharSequence charSequence) {
        while (i2 > i && CharsKt.isWhitespace(charSequence.charAt(i2 - 1))) {
            i2--;
        }
        return i2;
    }

    private static final int trimStart(int i, int i2, CharSequence charSequence) {
        while (i < i2 && CharsKt.isWhitespace(charSequence.charAt(i))) {
            i++;
        }
        return i;
    }
}
