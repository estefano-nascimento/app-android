package io.ktor.http;

import com.fasterxml.jackson.core.JsonPointer;
import io.flutter.plugin.editing.SpellCheckPlugin;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.util.CharsetKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\u001a/\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\r\u001a\u00020\f*\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u000f\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\n\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a3\u0010\u0014\u001a\u00020\f*\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0016\u001a\u00020\f*\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u000e\u001a+\u0010\u0017\u001a\u00020\f*\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u000e\u001a+\u0010\u0018\u001a\u00020\u0002*\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001a\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001c\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001c\u0010\u001b"}, d2 = {"", "urlString", "", SpellCheckPlugin.START_INDEX_KEY, SpellCheckPlugin.END_INDEX_KEY, "", "char", "count", "(Ljava/lang/String;IIC)I", "findScheme", "(Ljava/lang/String;II)I", "Lio/ktor/http/URLBuilder;", "", "fillHost", "(Lio/ktor/http/URLBuilder;Ljava/lang/String;II)V", "indexOfColonInHostPort", "", "isLetter", "(C)Z", "slashCount", "parseFile", "(Lio/ktor/http/URLBuilder;Ljava/lang/String;III)V", "parseFragment", "parseMailto", "parseQuery", "(Lio/ktor/http/URLBuilder;Ljava/lang/String;II)I", "takeFrom", "(Lio/ktor/http/URLBuilder;Ljava/lang/String;)Lio/ktor/http/URLBuilder;", "takeFromUnsafe"}, k = 2, mv = {1, 4, 1})
public final class URLParserKt {
    public static final URLBuilder takeFrom(URLBuilder uRLBuilder, String str) {
        Intrinsics.checkNotNullParameter(uRLBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        try {
            return takeFromUnsafe(uRLBuilder, str);
        } catch (Throwable th) {
            throw new URLParserException(str, th);
        }
    }

    public static final URLBuilder takeFromUnsafe(URLBuilder uRLBuilder, String str) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(uRLBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        String str2 = str;
        int length = str2.length();
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                i3 = -1;
                break;
            }
            if (!CharsKt.isWhitespace(str2.charAt(i3))) {
                break;
            }
            i3++;
        }
        int length2 = str2.length() - 1;
        while (true) {
            if (length2 < 0) {
                i = -1;
                break;
            }
            if (!CharsKt.isWhitespace(str2.charAt(length2))) {
                i = length2;
                break;
            }
            length2--;
        }
        int i4 = i + 1;
        int iFindScheme = findScheme(str, i3, i4);
        if (iFindScheme > 0) {
            String strSubstring = str.substring(i3, i3 + iFindScheme);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            uRLBuilder.setProtocol(URLProtocol.INSTANCE.createOrDefault(strSubstring));
            i3 += iFindScheme + 1;
        }
        int iCount = count(str, i3, i4, JsonPointer.SEPARATOR);
        int iIntValue = i3 + iCount;
        if (Intrinsics.areEqual(uRLBuilder.getProtocol().getName(), Constants.FILE)) {
            parseFile(uRLBuilder, str, iIntValue, i4, iCount);
            return uRLBuilder;
        }
        if (Intrinsics.areEqual(uRLBuilder.getProtocol().getName(), "mailto")) {
            if (iCount != 0) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            parseMailto(uRLBuilder, str, iIntValue, i4);
            return uRLBuilder;
        }
        if (iCount >= 2) {
            int i5 = iIntValue;
            while (true) {
                i2 = i5;
                Integer numValueOf = Integer.valueOf(StringsKt.indexOfAny$default((CharSequence) str2, CharsetKt.toCharArray("@/\\?#"), i5, false, 4, (Object) null));
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : i4;
                if (iIntValue >= i4 || str.charAt(iIntValue) != '@') {
                    break;
                }
                int iIndexOfColonInHostPort = indexOfColonInHostPort(str, i2, iIntValue);
                if (iIndexOfColonInHostPort != -1) {
                    String strSubstring2 = str.substring(i2, iIndexOfColonInHostPort);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "");
                    uRLBuilder.setUser(CodecsKt.decodeURLPart$default(strSubstring2, 0, 0, null, 7, null));
                    String strSubstring3 = str.substring(iIndexOfColonInHostPort + 1, iIntValue);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "");
                    uRLBuilder.setPassword(CodecsKt.decodeURLPart$default(strSubstring3, 0, 0, null, 7, null));
                } else {
                    String strSubstring4 = str.substring(i2, iIntValue);
                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "");
                    uRLBuilder.setUser(CodecsKt.decodeURLPart$default(strSubstring4, 0, 0, null, 7, null));
                }
                i5 = iIntValue + 1;
            }
            fillHost(uRLBuilder, str, i2, iIntValue);
        }
        int i6 = iIntValue;
        String encodedPath = "/";
        if (i6 >= i4) {
            uRLBuilder.setEncodedPath(str.charAt(i) == '/' ? "/" : "");
            return uRLBuilder;
        }
        if (iCount == 0) {
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) uRLBuilder.getEncodedPath(), JsonPointer.SEPARATOR, 0, false, 6, (Object) null);
            if (iLastIndexOf$default == uRLBuilder.getEncodedPath().length() - 1) {
                encodedPath = uRLBuilder.getEncodedPath();
            } else if (iLastIndexOf$default != -1) {
                String encodedPath2 = uRLBuilder.getEncodedPath();
                if (encodedPath2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                encodedPath = encodedPath2.substring(0, iLastIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(encodedPath, "");
            }
        } else {
            encodedPath = "";
        }
        uRLBuilder.setEncodedPath(encodedPath);
        Integer numValueOf2 = Integer.valueOf(StringsKt.indexOfAny$default((CharSequence) str2, CharsetKt.toCharArray("?#"), i6, false, 4, (Object) null));
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        int iIntValue2 = num != null ? num.intValue() : i4;
        String strSubstring5 = str.substring(i6, iIntValue2);
        Intrinsics.checkNotNullExpressionValue(strSubstring5, "");
        String encodedPath3 = uRLBuilder.getEncodedPath();
        StringBuilder sb = new StringBuilder();
        sb.append(encodedPath3);
        sb.append(CodecsKt.encodeURLPath(strSubstring5));
        uRLBuilder.setEncodedPath(sb.toString());
        if (iIntValue2 < i4 && str.charAt(iIntValue2) == '?') {
            iIntValue2 = parseQuery(uRLBuilder, str, iIntValue2, i4);
        }
        parseFragment(uRLBuilder, str, iIntValue2, i4);
        return uRLBuilder;
    }

    private static final void parseFile(URLBuilder uRLBuilder, String str, int i, int i2, int i3) {
        if (i3 != 2) {
            if (i3 == 3) {
                uRLBuilder.setHost("");
                StringBuilder sb = new StringBuilder("/");
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String strSubstring = str.substring(i, i2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                sb.append(strSubstring);
                uRLBuilder.setEncodedPath(sb.toString());
                return;
            }
            StringBuilder sb2 = new StringBuilder("Invalid file url: ");
            sb2.append(str);
            throw new IllegalArgumentException(sb2.toString());
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, JsonPointer.SEPARATOR, i, false, 4, (Object) null);
        if (iIndexOf$default == -1 || iIndexOf$default == i2) {
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring2 = str.substring(i, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "");
            uRLBuilder.setHost(strSubstring2);
            return;
        }
        if (str != null) {
            String strSubstring3 = str.substring(i, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "");
            uRLBuilder.setHost(strSubstring3);
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring4 = str.substring(iIndexOf$default, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "");
            uRLBuilder.setEncodedPath(strSubstring4);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    private static final void parseMailto(URLBuilder uRLBuilder, String str, int i, int i2) {
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, "@", i, false, 4, (Object) null);
        if (iIndexOf$default == -1) {
            StringBuilder sb = new StringBuilder("Invalid mailto url: ");
            sb.append(str);
            sb.append(", it should contain '@'.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (str != null) {
            String strSubstring = str.substring(i, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            uRLBuilder.setUser(CodecsKt.decodeURLPart$default(strSubstring, 0, 0, null, 7, null));
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring2 = str.substring(iIndexOf$default + 1, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "");
            uRLBuilder.setHost(strSubstring2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    private static final int parseQuery(final URLBuilder uRLBuilder, String str, int i, int i2) {
        int i3 = i + 1;
        if (i3 == i2) {
            uRLBuilder.setTrailingQuery(true);
            return i2;
        }
        Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) str, '#', i3, false, 4, (Object) null));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            i2 = numValueOf.intValue();
        }
        if (str != null) {
            String strSubstring = str.substring(i3, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            QueryKt.parseQueryString$default(strSubstring, 0, 0, 6, null).forEach(new Function2<String, List<? extends String>, Unit>() { // from class: io.ktor.http.URLParserKt.parseQuery.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(String str2, List<String> list) {
                    Intrinsics.checkNotNullParameter(str2, "");
                    Intrinsics.checkNotNullParameter(list, "");
                    uRLBuilder.getParameters().appendAll(str2, list);
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* bridge */ /* synthetic */ Unit invoke(String str2, List<? extends String> list) {
                    invoke2(str2, (List<String>) list);
                    return Unit.INSTANCE;
                }

                {
                    super(2);
                }
            });
            return i2;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    private static final void parseFragment(URLBuilder uRLBuilder, String str, int i, int i2) {
        if (i >= i2 || str.charAt(i) != '#') {
            return;
        }
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(i + 1, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
        uRLBuilder.setFragment(strSubstring);
    }

    private static final void fillHost(URLBuilder uRLBuilder, String str, int i, int i2) {
        Integer numValueOf = Integer.valueOf(indexOfColonInHostPort(str, i, i2));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : i2;
        if (str != null) {
            String strSubstring = str.substring(i, iIntValue);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            uRLBuilder.setHost(strSubstring);
            int i3 = iIntValue + 1;
            if (i3 >= i2) {
                uRLBuilder.setPort(0);
                return;
            } else {
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String strSubstring2 = str.substring(i3, i2);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "");
                uRLBuilder.setPort(Integer.parseInt(strSubstring2));
                return;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    private static final int findScheme(String str, int i, int i2) {
        int i3;
        int i4;
        char cCharAt = str.charAt(i);
        if (('a' > cCharAt || 'z' < cCharAt) && ('A' > cCharAt || 'Z' < cCharAt)) {
            i3 = i;
            i4 = i3;
        } else {
            i3 = i;
            i4 = -1;
        }
        while (i3 < i2) {
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 == ':') {
                if (i4 == -1) {
                    return i3 - i;
                }
                StringBuilder sb = new StringBuilder("Illegal character in scheme at position ");
                sb.append(i4);
                throw new IllegalArgumentException(sb.toString());
            }
            if (cCharAt2 == '/' || cCharAt2 == '?' || cCharAt2 == '#') {
                break;
            }
            if (i4 == -1 && (('a' > cCharAt2 || 'z' < cCharAt2) && (('A' > cCharAt2 || 'Z' < cCharAt2) && (('0' > cCharAt2 || '9' < cCharAt2) && cCharAt2 != '.' && cCharAt2 != '+' && cCharAt2 != '-')))) {
                i4 = i3;
            }
            i3++;
        }
        return -1;
    }

    private static final int count(String str, int i, int i2, char c) {
        int i3 = 0;
        while (true) {
            int i4 = i + i3;
            if (i4 >= i2 || str.charAt(i4) != c) {
                break;
            }
            i3++;
        }
        return i3;
    }

    private static final int indexOfColonInHostPort(String str, int i, int i2) {
        boolean z = false;
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != ':') {
                if (cCharAt == '[') {
                    z = true;
                } else if (cCharAt == ']') {
                    z = false;
                }
            } else if (!z) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private static final boolean isLetter(char c) {
        char lowerCase = Character.toLowerCase(c);
        return 'a' <= lowerCase && 'z' >= lowerCase;
    }
}
