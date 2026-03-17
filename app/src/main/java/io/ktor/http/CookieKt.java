package io.ktor.http;

import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.google.firebase.dynamiclinks.DynamicLink;
import io.ktor.util.Base64Kt;
import io.ktor.util.KtorExperimentalAPI;
import io.ktor.util.TextKt;
import io.ktor.util.date.GMTDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0005\u001a*\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a*\u0010\b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\b\u0010\t\u001a \u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\nH\u0082\b¢\u0006\u0004\b\u000b\u0010\f\u001a\"\u0010\r\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0082\b¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0011\u001a-\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u00152\u0006\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001e\u0010\u001d\u001a\u008d\u0001\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010%\u001a\u00020\n2\b\b\u0002\u0010&\u001a\u00020\n2\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00152\b\b\u0002\u0010(\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001e\u0010)\u001a\u0013\u0010*\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0013\u0010-\u001a\u00020\n*\u00020,H\u0002¢\u0006\u0004\b-\u0010.\"\u001a\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b0\u00101\u0012\u0004\b2\u00103\" \u00105\u001a\b\u0012\u0004\u0012\u00020,048\u0002X\u0082\u0004¢\u0006\f\n\u0004\b5\u00106\u0012\u0004\b7\u00103\" \u00108\u001a\b\u0012\u0004\u0012\u00020\u0000048\u0002X\u0082\u0004¢\u0006\f\n\u0004\b8\u00106\u0012\u0004\b9\u00103"}, d2 = {"", "name", "", "value", "Lio/ktor/http/CookieEncoding;", "encoding", "cookiePart", "(Ljava/lang/String;Ljava/lang/Object;Lio/ktor/http/CookieEncoding;)Ljava/lang/String;", "cookiePartExt", "(Ljava/lang/String;Ljava/lang/String;Lio/ktor/http/CookieEncoding;)Ljava/lang/String;", "", "cookiePartFlag", "(Ljava/lang/String;Z)Ljava/lang/String;", "cookiePartUnencoded", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;", "encodedValue", "decodeCookieValue", "(Ljava/lang/String;Lio/ktor/http/CookieEncoding;)Ljava/lang/String;", "encodeCookieValue", "cookiesHeader", "skipEscaped", "", "parseClientCookiesHeader", "(Ljava/lang/String;Z)Ljava/util/Map;", "Lio/ktor/http/Cookie;", "parseServerSetCookieHeader", "(Ljava/lang/String;)Lio/ktor/http/Cookie;", "cookie", "renderCookieHeader", "(Lio/ktor/http/Cookie;)Ljava/lang/String;", "renderSetCookieHeader", "", "maxAge", "Lio/ktor/util/date/GMTDate;", "expires", DynamicLink.Builder.KEY_DOMAIN, "path", "secure", "httpOnly", EventHubConstants.EventDataKeys.EXTENSIONS, "includeEncoding", "(Ljava/lang/String;Ljava/lang/String;Lio/ktor/http/CookieEncoding;ILio/ktor/util/date/GMTDate;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/Map;Z)Ljava/lang/String;", "assertCookieName", "(Ljava/lang/String;)Ljava/lang/String;", "", "shouldEscapeInCookies", "(C)Z", "Lkotlin/text/Regex;", "clientCookieHeaderPattern", "Lkotlin/text/Regex;", "getClientCookieHeaderPattern$annotations", "()V", "", "cookieCharsShouldBeEscaped", "Ljava/util/Set;", "getCookieCharsShouldBeEscaped$annotations", "loweredPartNames", "getLoweredPartNames$annotations"}, k = 2, mv = {1, 4, 1})
public final class CookieKt {
    private static final Set<String> loweredPartNames = SetsKt.setOf((Object[]) new String[]{io.ktor.client.utils.CacheControl.MAX_AGE, "expires", DynamicLink.Builder.KEY_DOMAIN, "path", "secure", "httponly", "$x-enc"});
    private static final Regex clientCookieHeaderPattern = new Regex("(^|;)\\s*([^()<>@;:/\\\\\"\\[\\]\\?=\\{\\}\\s]+)\\s*(=\\s*(\"[^\"]*\"|[^;]*))?");
    private static final Set<Character> cookieCharsShouldBeEscaped = SetsKt.setOf((Object[]) new Character[]{';', ',', '\"'});

    private static /* synthetic */ void getClientCookieHeaderPattern$annotations() {
    }

    private static /* synthetic */ void getCookieCharsShouldBeEscaped$annotations() {
    }

    private static /* synthetic */ void getLoweredPartNames$annotations() {
    }

    @KtorExperimentalAPI
    public static final Cookie parseServerSetCookieHeader(String str) {
        CookieEncoding cookieEncodingValueOf;
        Intrinsics.checkNotNullParameter(str, "");
        Map<String, String> clientCookiesHeader = parseClientCookiesHeader(str, false);
        Iterator<T> it = clientCookiesHeader.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!StringsKt.startsWith$default((String) entry.getKey(), "$", false, 2, (Object) null)) {
                String str2 = clientCookiesHeader.get("$x-enc");
                if (str2 == null || (cookieEncodingValueOf = CookieEncoding.valueOf(str2)) == null) {
                    cookieEncodingValueOf = CookieEncoding.RAW;
                }
                CookieEncoding cookieEncoding = cookieEncodingValueOf;
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(clientCookiesHeader.size()));
                Iterator<T> it2 = clientCookiesHeader.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    linkedHashMap.put(TextKt.toLowerCasePreservingASCIIRules((String) entry2.getKey()), entry2.getValue());
                }
                String str3 = (String) entry.getKey();
                String strDecodeCookieValue = decodeCookieValue((String) entry.getValue(), cookieEncoding);
                String str4 = (String) linkedHashMap.get(io.ktor.client.utils.CacheControl.MAX_AGE);
                int i = str4 != null ? Integer.parseInt(str4) : 0;
                String str5 = (String) linkedHashMap.get("expires");
                GMTDate gMTDateFromCookieToGmtDate = str5 != null ? DateUtilsKt.fromCookieToGmtDate(str5) : null;
                String str6 = (String) linkedHashMap.get(DynamicLink.Builder.KEY_DOMAIN);
                String str7 = (String) linkedHashMap.get("path");
                boolean zContainsKey = linkedHashMap.containsKey("secure");
                boolean zContainsKey2 = linkedHashMap.containsKey("httponly");
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, String> entry3 : clientCookiesHeader.entrySet()) {
                    if (!loweredPartNames.contains(TextKt.toLowerCasePreservingASCIIRules(entry3.getKey())) && (!Intrinsics.areEqual(r4, (String) entry.getKey()))) {
                        linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                    }
                }
                return new Cookie(str3, strDecodeCookieValue, cookieEncoding, i, gMTDateFromCookieToGmtDate, str6, str7, zContainsKey, zContainsKey2, linkedHashMap2);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static /* synthetic */ Map parseClientCookiesHeader$default(String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return parseClientCookiesHeader(str, z);
    }

    @KtorExperimentalAPI
    public static final Map<String, String> parseClientCookiesHeader(String str, final boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        return MapsKt.toMap(SequencesKt.map(SequencesKt.filter(SequencesKt.map(Regex.findAll$default(clientCookieHeaderPattern, str, 0, 2, null), new Function1<MatchResult, Pair<? extends String, ? extends String>>() { // from class: io.ktor.http.CookieKt.parseClientCookiesHeader.1
            @Override // kotlin.jvm.functions.Function1
            public final Pair<String, String> invoke(MatchResult matchResult) {
                String value;
                String value2;
                String str2 = "";
                Intrinsics.checkNotNullParameter(matchResult, "");
                MatchGroup matchGroup = matchResult.getGroups().get(2);
                if (matchGroup == null || (value = matchGroup.getValue()) == null) {
                    value = "";
                }
                MatchGroup matchGroup2 = matchResult.getGroups().get(4);
                if (matchGroup2 != null && (value2 = matchGroup2.getValue()) != null) {
                    str2 = value2;
                }
                return TuplesKt.to(value, str2);
            }
        }), new Function1<Pair<? extends String, ? extends String>, Boolean>() { // from class: io.ktor.http.CookieKt.parseClientCookiesHeader.2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2(Pair<String, String> pair) {
                Intrinsics.checkNotNullParameter(pair, "");
                return (z && StringsKt.startsWith$default(pair.getFirst(), "$", false, 2, (Object) null)) ? false : true;
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Boolean invoke(Pair<? extends String, ? extends String> pair) {
                return Boolean.valueOf(invoke2((Pair<String, String>) pair));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }), new Function1<Pair<? extends String, ? extends String>, Pair<? extends String, ? extends String>>() { // from class: io.ktor.http.CookieKt.parseClientCookiesHeader.3
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Pair<String, String> invoke2(Pair<String, String> pair) {
                Intrinsics.checkNotNullParameter(pair, "");
                return (StringsKt.startsWith$default(pair.getSecond(), "\"", false, 2, (Object) null) && StringsKt.endsWith$default(pair.getSecond(), "\"", false, 2, (Object) null)) ? Pair.copy$default(pair, null, StringsKt.removeSurrounding(pair.getSecond(), (CharSequence) "\""), 1, null) : pair;
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Pair<? extends String, ? extends String> invoke(Pair<? extends String, ? extends String> pair) {
                return invoke2((Pair<String, String>) pair);
            }
        }));
    }

    @KtorExperimentalAPI
    public static final String renderSetCookieHeader(Cookie cookie) {
        Intrinsics.checkNotNullParameter(cookie, "");
        return renderSetCookieHeader$default(cookie.getName(), cookie.getValue(), cookie.getEncoding(), cookie.getMaxAgeInt(), cookie.getExpires(), cookie.getDomain(), cookie.getPath(), cookie.getSecure(), cookie.getHttpOnly(), cookie.getExtensions(), false, 1024, null);
    }

    @KtorExperimentalAPI
    public static final String renderCookieHeader(Cookie cookie) {
        Intrinsics.checkNotNullParameter(cookie, "");
        return renderSetCookieHeader(cookie.getName(), cookie.getValue(), cookie.getEncoding(), cookie.getMaxAgeInt(), cookie.getExpires(), cookie.getDomain(), cookie.getPath(), cookie.getSecure(), cookie.getHttpOnly(), cookie.getExtensions(), false);
    }

    public static /* synthetic */ String renderSetCookieHeader$default(String str, String str2, CookieEncoding cookieEncoding, int i, GMTDate gMTDate, String str3, String str4, boolean z, boolean z2, Map map, boolean z3, int i2, Object obj) {
        return renderSetCookieHeader(str, str2, (i2 & 4) != 0 ? CookieEncoding.URI_ENCODING : cookieEncoding, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? null : gMTDate, (i2 & 32) != 0 ? null : str3, (i2 & 64) == 0 ? str4 : null, (i2 & 128) != 0 ? false : z, (i2 & 256) == 0 ? z2 : false, (i2 & 512) != 0 ? MapsKt.emptyMap() : map, (i2 & 1024) != 0 ? true : z3);
    }

    @KtorExperimentalAPI
    public static final String renderSetCookieHeader(String str, String str2, CookieEncoding cookieEncoding, int i, GMTDate gMTDate, String str3, String str4, boolean z, boolean z2, Map<String, String> map, boolean z3) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5 = "";
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(cookieEncoding, "");
        Intrinsics.checkNotNullParameter(map, "");
        String[] strArr = new String[7];
        String strAssertCookieName = assertCookieName(str);
        StringBuilder sb = new StringBuilder();
        sb.append(strAssertCookieName);
        sb.append('=');
        sb.append(encodeCookieValue(str2.toString(), cookieEncoding));
        strArr[0] = sb.toString();
        Integer numValueOf = i > 0 ? Integer.valueOf(i) : null;
        if (numValueOf != null) {
            StringBuilder sb2 = new StringBuilder("Max-Age=");
            sb2.append(numValueOf);
            string = sb2.toString();
        } else {
            string = "";
        }
        strArr[1] = string;
        String httpDate = gMTDate != null ? DateUtilsKt.toHttpDate(gMTDate) : null;
        if (httpDate != null) {
            StringBuilder sb3 = new StringBuilder("Expires=");
            sb3.append((Object) httpDate);
            string2 = sb3.toString();
        } else {
            string2 = "";
        }
        strArr[2] = string2;
        CookieEncoding cookieEncoding2 = CookieEncoding.RAW;
        if (str3 != null) {
            StringBuilder sb4 = new StringBuilder("Domain=");
            sb4.append(encodeCookieValue(str3.toString(), cookieEncoding2));
            string3 = sb4.toString();
        } else {
            string3 = "";
        }
        strArr[3] = string3;
        CookieEncoding cookieEncoding3 = CookieEncoding.RAW;
        if (str4 != null) {
            StringBuilder sb5 = new StringBuilder("Path=");
            sb5.append(encodeCookieValue(str4.toString(), cookieEncoding3));
            string4 = sb5.toString();
        } else {
            string4 = "";
        }
        strArr[4] = string4;
        strArr[5] = z ? "Secure" : "";
        strArr[6] = z2 ? "HttpOnly" : "";
        List listListOf = CollectionsKt.listOf((Object[]) strArr);
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String strAssertCookieName2 = assertCookieName(entry.getKey());
            String value = entry.getValue();
            if (value != null) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(strAssertCookieName2);
                sb6.append('=');
                sb6.append(encodeCookieValue(value.toString(), cookieEncoding));
                strAssertCookieName2 = sb6.toString();
            }
            arrayList.add(strAssertCookieName2);
        }
        List listPlus = CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList);
        if (z3) {
            String strName = cookieEncoding.name();
            CookieEncoding cookieEncoding4 = CookieEncoding.RAW;
            if (strName == null) {
                string5 = "$x-enc";
            } else {
                StringBuilder sb7 = new StringBuilder("$x-enc=");
                sb7.append(encodeCookieValue(strName.toString(), cookieEncoding4));
                string5 = sb7.toString();
            }
        }
        List listPlus2 = CollectionsKt.plus((Collection<? extends String>) listPlus, string5);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listPlus2) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList2, "; ", null, null, 0, null, null, 62, null);
    }

    @KtorExperimentalAPI
    public static final String encodeCookieValue(String str, CookieEncoding cookieEncoding) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(cookieEncoding, "");
        int i = WhenMappings.$EnumSwitchMapping$0[cookieEncoding.ordinal()];
        int i2 = 0;
        if (i == 1) {
            String str2 = str;
            while (i2 < str2.length()) {
                if (shouldEscapeInCookies(str2.charAt(i2))) {
                    throw new IllegalArgumentException("The cookie value contains characters that couldn't be encoded in RAW format.  Consider URL_ENCODING mode");
                }
                i2++;
            }
            return str;
        }
        if (i != 2) {
            if (i == 3) {
                return Base64Kt.encodeBase64(str);
            }
            if (i == 4) {
                return CodecsKt.encodeURLQueryComponent$default(str, true, true, null, 4, null);
            }
            throw new NoWhenBranchMatchedException();
        }
        String str3 = str;
        if (StringsKt.contains$default((CharSequence) str3, '\"', false, 2, (Object) null)) {
            throw new IllegalArgumentException("The cookie value contains characters that couldn't be encoded in DQUOTES format. Consider URL_ENCODING mode");
        }
        while (i2 < str3.length()) {
            if (shouldEscapeInCookies(str3.charAt(i2))) {
                StringBuilder sb = new StringBuilder("\"");
                sb.append(str);
                sb.append('\"');
                return sb.toString();
            }
            i2++;
        }
        return str;
    }

    @KtorExperimentalAPI
    public static final String decodeCookieValue(String str, CookieEncoding cookieEncoding) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(cookieEncoding, "");
        int i = WhenMappings.$EnumSwitchMapping$1[cookieEncoding.ordinal()];
        if (i == 1 || i == 2) {
            String str2 = str;
            return (StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) str2).toString(), "\"", false, 2, (Object) null) && StringsKt.endsWith$default(StringsKt.trimEnd((CharSequence) str2).toString(), "\"", false, 2, (Object) null)) ? StringsKt.removeSurrounding(StringsKt.trim((CharSequence) str2).toString(), (CharSequence) "\"") : str;
        }
        if (i == 3) {
            return CodecsKt.decodeURLQueryComponent$default(str, 0, 0, true, null, 11, null);
        }
        if (i == 4) {
            return Base64Kt.decodeBase64String(str);
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final String assertCookieName(String str) {
        String str2 = str;
        for (int i = 0; i < str2.length(); i++) {
            if (shouldEscapeInCookies(str2.charAt(i))) {
                StringBuilder sb = new StringBuilder("Cookie name is not valid: ");
                sb.append(str);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        return str;
    }

    private static final boolean shouldEscapeInCookies(char c) {
        return CharsKt.isWhitespace(c) || Intrinsics.compare((int) c, 32) < 0 || cookieCharsShouldBeEscaped.contains(Character.valueOf(c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cookiePart(String str, Object obj, CookieEncoding cookieEncoding) {
        if (obj == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append('=');
        sb.append(encodeCookieValue(obj.toString(), cookieEncoding));
        return sb.toString();
    }

    private static final String cookiePartUnencoded(String str, Object obj) {
        if (obj == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append('=');
        sb.append(obj);
        return sb.toString();
    }

    private static final String cookiePartExt(String str, String str2, CookieEncoding cookieEncoding) {
        if (str2 == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append('=');
        sb.append(encodeCookieValue(str2.toString(), cookieEncoding));
        return sb.toString();
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CookieEncoding.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[CookieEncoding.RAW.ordinal()] = 1;
            iArr[CookieEncoding.DQUOTES.ordinal()] = 2;
            iArr[CookieEncoding.BASE64_ENCODING.ordinal()] = 3;
            iArr[CookieEncoding.URI_ENCODING.ordinal()] = 4;
            int[] iArr2 = new int[CookieEncoding.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[CookieEncoding.RAW.ordinal()] = 1;
            iArr2[CookieEncoding.DQUOTES.ordinal()] = 2;
            iArr2[CookieEncoding.URI_ENCODING.ordinal()] = 3;
            iArr2[CookieEncoding.BASE64_ENCODING.ordinal()] = 4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cookiePartFlag(String str, boolean z) {
        return !z ? "" : str;
    }
}
