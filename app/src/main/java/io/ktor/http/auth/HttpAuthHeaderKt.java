package io.ktor.http.auth;

import io.ktor.http.auth.HttpAuthHeader;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\"\u001a\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u0012\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u0012\u0004\b\u0011\u0010\u000f\"\u001a\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0012\u0010\r\u0012\u0004\b\u0013\u0010\u000f\"\u001a\u0010\u0014\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0014\u0010\r\u0012\u0004\b\u0015\u0010\u000f\"\u0014\u0010\u0016\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"", "headerValue", "Lio/ktor/http/auth/HttpAuthHeader;", "parseAuthorizationHeader", "(Ljava/lang/String;)Lio/ktor/http/auth/HttpAuthHeader;", "Lkotlin/text/MatchResult;", "result", "substringAfterMatch", "(Ljava/lang/String;Lkotlin/text/MatchResult;)Ljava/lang/String;", "unescapedIfQuoted", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/text/Regex;", "authSchemePattern", "Lkotlin/text/Regex;", "getAuthSchemePattern$annotations", "()V", "escapeRegex", "getEscapeRegex$annotations", "parameterPattern", "getParameterPattern$annotations", "token68Pattern", "getToken68Pattern$annotations", "valuePatternPart", "Ljava/lang/String;"}, k = 2, mv = {1, 4, 1})
public final class HttpAuthHeaderKt {
    private static final Regex authSchemePattern;
    private static final Regex escapeRegex;
    private static final Regex parameterPattern;
    private static final Regex token68Pattern;
    private static final String valuePatternPart = "(\"((\\\\.)|[^\\\\\"])*\")|[^\\s,]*";

    private static /* synthetic */ void getAuthSchemePattern$annotations() {
    }

    private static /* synthetic */ void getEscapeRegex$annotations() {
    }

    private static /* synthetic */ void getParameterPattern$annotations() {
    }

    private static /* synthetic */ void getToken68Pattern$annotations() {
    }

    static {
        Regex regex = new Regex("[a-zA-Z0-9\\-._~+/]+=*");
        token68Pattern = regex;
        authSchemePattern = new Regex("\\S+");
        StringBuilder sb = new StringBuilder("\\s*,?\\s*(");
        sb.append(regex);
        sb.append(")\\s*=\\s*((\"((\\\\.)|[^\\\\\"])*\")|[^\\s,]*)\\s*,?\\s*");
        parameterPattern = new Regex(sb.toString());
        escapeRegex = new Regex("\\\\.");
    }

    public static final HttpAuthHeader parseAuthorizationHeader(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        MatchResult matchResultFind$default = Regex.find$default(authSchemePattern, str, 0, 2, null);
        if (matchResultFind$default == null) {
            return null;
        }
        String value = matchResultFind$default.getValue();
        String strSubstringAfterMatch = substringAfterMatch(str, matchResultFind$default);
        if (strSubstringAfterMatch == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        String string = StringsKt.trimStart((CharSequence) strSubstringAfterMatch).toString();
        String str2 = string;
        MatchResult matchResultFind$default2 = Regex.find$default(token68Pattern, str2, 0, 2, null);
        if (matchResultFind$default2 != null && StringsKt.isBlank(substringAfterMatch(string, matchResultFind$default2))) {
            return new HttpAuthHeader.Single(value, matchResultFind$default2.getValue());
        }
        Sequence<MatchResult> sequenceFindAll$default = Regex.findAll$default(parameterPattern, str2, 0, 2, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (MatchResult matchResult : sequenceFindAll$default) {
            MatchGroup matchGroup = matchResult.getGroups().get(1);
            Intrinsics.checkNotNull(matchGroup);
            String value2 = matchGroup.getValue();
            MatchGroup matchGroup2 = matchResult.getGroups().get(2);
            Intrinsics.checkNotNull(matchGroup2);
            linkedHashMap.put(value2, unescapedIfQuoted(matchGroup2.getValue()));
        }
        return new HttpAuthHeader.Parameterized(value, linkedHashMap, (HeaderValueEncoding) null, 4, (DefaultConstructorMarker) null);
    }

    private static final String substringAfterMatch(String str, MatchResult matchResult) {
        return StringsKt.drop(str, matchResult.getRange().getLast() + (!matchResult.getRange().isEmpty()));
    }

    private static final String unescapedIfQuoted(String str) {
        String str2 = str;
        if (!StringsKt.startsWith$default((CharSequence) str2, '\"', false, 2, (Object) null) || !StringsKt.endsWith$default((CharSequence) str2, '\"', false, 2, (Object) null)) {
            return str;
        }
        return escapeRegex.replace(StringsKt.removeSurrounding(str, (CharSequence) "\""), new Function1<MatchResult, CharSequence>() { // from class: io.ktor.http.auth.HttpAuthHeaderKt.unescapedIfQuoted.1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(MatchResult matchResult) {
                Intrinsics.checkNotNullParameter(matchResult, "");
                return StringsKt.takeLast(matchResult.getValue(), 1);
            }
        });
    }
}
