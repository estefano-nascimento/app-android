package androidx.view;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 12\u00020\u0001:\u00042134B'\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0004\u001a\u00060\bj\u0002`\t2\u0006\u0010\u0005\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0003\u001a\u00020\u00102\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020 8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010!R\u0016\u0010\u001a\u001a\u00020\u000b8G@@X\u0087\f¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\"\u001a\u00020\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u001c\u0010%\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u0014\u0010\u001fR\u0018\u0010'\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001dR\u001d\u0010\u001c\u001a\u0004\u0018\u00010\n8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\f\u0010)R \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020+0*8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010,R\u001d\u0010&\u001a\u0004\u0018\u00010\n8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b\u001a\u0010)R\u0018\u0010/\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b.\u0010\u001dR\u001c\u0010.\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010\u001d\u001a\u0004\b\"\u0010\u001f"}, d2 = {"Landroidx/navigation/NavDeepLink;", "", "", "p0", "p1", "p2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/StringBuilder;", "Lkotlin/text/ColorUtils;", "Ljava/util/regex/Pattern;", "", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/regex/Pattern;)Z", "equals", "(Ljava/lang/Object;)Z", "Landroid/net/Uri;", "", "Landroidx/navigation/NavArgument;", "Landroid/os/Bundle;", "ColorUtilsCompanion", "(Landroid/net/Uri;Ljava/util/Map;)Landroid/os/Bundle;", "", "hashCode", "()I", "p3", "FlutterError", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Landroidx/navigation/NavArgument;)Z", "WakelockPlusApiCompanion", "Ljava/lang/String;", "IsEnabledMessageCompanion", "()Ljava/lang/String;", "", "Ljava/util/List;", "ColorUtils", "Z", "ToggleMessageCompanion", "WakelockPlusApi", "ToggleMessage", "Messages_gKt", "Lkotlin/Lazy;", "()Ljava/util/regex/Pattern;", "", "Landroidx/navigation/NavDeepLink$ParamQuery;", "Ljava/util/Map;", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Companion", "Builder", "MimeType", "ParamQuery"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NavDeepLink {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final Pattern IsEnabledMessage = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final String WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private String Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private boolean ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private String ArtificialStackFrames;
    final List<String> ColorUtilsCompanion = new ArrayList();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final Map<String, ParamQuery> ToggleMessageCompanion = new LinkedHashMap();

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Lazy ToggleMessage = LazyKt.lazy(new Function0<Pattern>() { // from class: androidx.navigation.NavDeepLink$pattern$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final Pattern invoke() {
            String str = this.ColorUtils.ArtificialStackFrames;
            if (str != null) {
                return Pattern.compile(str, 2);
            }
            return null;
        }

        {
            super(0);
        }
    });

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion = LazyKt.lazy(new Function0<Pattern>() { // from class: androidx.navigation.NavDeepLink$mimeTypePattern$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final Pattern invoke() {
            String str = this.ColorUtils.Messages_gKt;
            if (str != null) {
                return Pattern.compile(str);
            }
            return null;
        }

        {
            super(0);
        }
    });

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0006"}, d2 = {"Landroidx/navigation/NavDeepLink$Builder;", "", "<init>", "()V", "", "ColorUtils", "Ljava/lang/String;", "FlutterError", "IsEnabledMessage", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Builder {
        String ColorUtils;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        String IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        String IsEnabledMessage;
    }

    public NavDeepLink(String str, String str2, String str3) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = str;
        this.IsEnabledMessageCompanion = str2;
        this.WakelockPlusApi = str3;
        if (str != null) {
            Uri uri = Uri.parse(str);
            this.ColorUtils = uri.getQuery() != null;
            StringBuilder sb = new StringBuilder("^");
            String str4 = str;
            if (!IsEnabledMessage.matcher(str4).find()) {
                sb.append("http[s]?://");
            }
            Pattern patternCompile = Pattern.compile("\\{(.+?)\\}");
            if (this.ColorUtils) {
                Matcher matcher = Pattern.compile("(\\?)").matcher(str4);
                if (matcher.find()) {
                    String strSubstring = str.substring(0, matcher.start());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                    Intrinsics.checkNotNullExpressionValue(patternCompile, "");
                    this.FlutterError = IsEnabledMessage(strSubstring, sb, patternCompile);
                }
                for (String str5 : uri.getQueryParameterNames()) {
                    StringBuilder sb2 = new StringBuilder();
                    String queryParameter = uri.getQueryParameter(str5);
                    if (queryParameter == null) {
                        this.IsEnabledMessage = true;
                        queryParameter = str5;
                    }
                    Matcher matcher2 = patternCompile.matcher(queryParameter);
                    ParamQuery paramQuery = new ParamQuery();
                    int iEnd = 0;
                    while (matcher2.find()) {
                        String strGroup = matcher2.group(1);
                        if (strGroup == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        Intrinsics.checkNotNullParameter(strGroup, "");
                        paramQuery.ColorUtilsCompanion.add(strGroup);
                        Intrinsics.checkNotNullExpressionValue(queryParameter, "");
                        String strSubstring2 = queryParameter.substring(iEnd, matcher2.start());
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "");
                        sb2.append(Pattern.quote(strSubstring2));
                        sb2.append("(.+?)?");
                        iEnd = matcher2.end();
                    }
                    if (iEnd < queryParameter.length()) {
                        Intrinsics.checkNotNullExpressionValue(queryParameter, "");
                        String strSubstring3 = queryParameter.substring(iEnd);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "");
                        sb2.append(Pattern.quote(strSubstring3));
                    }
                    String string = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    paramQuery.ColorUtils = StringsKt.replace$default(string, ".*", "\\E.*\\Q", false, 4, (Object) null);
                    Map<String, ParamQuery> map = this.ToggleMessageCompanion;
                    Intrinsics.checkNotNullExpressionValue(str5, "");
                    map.put(str5, paramQuery);
                }
            } else {
                Intrinsics.checkNotNullExpressionValue(patternCompile, "");
                this.FlutterError = IsEnabledMessage(str, sb, patternCompile);
            }
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "");
            this.ArtificialStackFrames = StringsKt.replace$default(string2, ".*", "\\E.*\\Q", false, 4, (Object) null);
        }
        if (this.WakelockPlusApi != null) {
            if (!Pattern.compile("^[\\s\\S]+/[\\s\\S]+$").matcher(this.WakelockPlusApi).matches()) {
                StringBuilder sb3 = new StringBuilder("The given mimeType ");
                sb3.append(this.WakelockPlusApi);
                sb3.append(" does not match to required \"type/subtype\" format");
                throw new IllegalArgumentException(sb3.toString().toString());
            }
            MimeType mimeType = new MimeType(this.WakelockPlusApi);
            StringBuilder sb4 = new StringBuilder("^(");
            sb4.append(mimeType.IsEnabledMessageCompanion);
            sb4.append("|[*]+)/(");
            sb4.append(mimeType.FlutterError);
            sb4.append("|[*]+)$");
            this.Messages_gKt = StringsKt.replace$default(sb4.toString(), "*|[*]", "[\\s\\S]", false, 4, (Object) null);
        }
    }

    private final Pattern FlutterError() {
        return (Pattern) this.ToggleMessage.getValue();
    }

    final Pattern IsEnabledMessage() {
        return (Pattern) this.WakelockPlusApiCompanion.getValue();
    }

    private final boolean IsEnabledMessage(String p0, StringBuilder p1, Pattern p2) {
        String str = p0;
        Matcher matcher = p2.matcher(str);
        boolean z = !StringsKt.contains$default((CharSequence) str, (CharSequence) ".*", false, 2, (Object) null);
        int iEnd = 0;
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (strGroup == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            this.ColorUtilsCompanion.add(strGroup);
            String strSubstring = p0.substring(iEnd, matcher.start());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            p1.append(Pattern.quote(strSubstring));
            p1.append("([^/]+?)");
            iEnd = matcher.end();
            z = false;
        }
        if (iEnd < p0.length()) {
            String strSubstring2 = p0.substring(iEnd);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "");
            p1.append(Pattern.quote(strSubstring2));
        }
        p1.append("($|(\\?(.)*)|(\\#(.)*))");
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.os.Bundle, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.regex.Matcher] */
    public final Bundle ColorUtilsCompanion(Uri p0, Map<String, NavArgument> p1) {
        ?? r7;
        ?? r13;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Pattern patternFlutterError = FlutterError();
        ?? r5 = 0;
        Matcher matcher = patternFlutterError != null ? patternFlutterError.matcher(p0.toString()) : null;
        if (matcher == null || !matcher.matches()) {
            return null;
        }
        Bundle bundle = new Bundle();
        int size = this.ColorUtilsCompanion.size();
        int i = 0;
        while (i < size) {
            String str = this.ColorUtilsCompanion.get(i);
            i++;
            String strDecode = Uri.decode(matcher.group(i));
            NavArgument navArgument = p1.get(str);
            try {
                Intrinsics.checkNotNullExpressionValue(strDecode, "");
                FlutterError(bundle, str, strDecode, navArgument);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        if (this.ColorUtils) {
            for (String str2 : this.ToggleMessageCompanion.keySet()) {
                ParamQuery paramQuery = this.ToggleMessageCompanion.get(str2);
                String queryParameter = p0.getQueryParameter(str2);
                if (this.IsEnabledMessage) {
                    String string = p0.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    String strSubstringAfter$default = StringsKt.substringAfter$default(string, '?', (String) r5, 2, (Object) r5);
                    if (!Intrinsics.areEqual(strSubstringAfter$default, string)) {
                        queryParameter = strSubstringAfter$default;
                    }
                }
                if (queryParameter != null) {
                    Intrinsics.checkNotNull(paramQuery);
                    Matcher matcher2 = Pattern.compile(paramQuery.ColorUtils, 32).matcher(queryParameter);
                    boolean zMatches = matcher2.matches();
                    r7 = matcher2;
                    if (!zMatches) {
                        return r5;
                    }
                } else {
                    r7 = r5;
                }
                Bundle bundle2 = new Bundle();
                try {
                    Intrinsics.checkNotNull(paramQuery);
                    int size2 = paramQuery.ColorUtilsCompanion.size();
                    int i2 = 0;
                    ?? r52 = r5;
                    while (i2 < size2) {
                        if (r7 != 0) {
                            String strGroup = r7.group(i2 + 1);
                            r13 = strGroup;
                            if (strGroup == null) {
                                r13 = "";
                            }
                        } else {
                            r13 = r52;
                        }
                        String str3 = paramQuery.ColorUtilsCompanion.get(i2);
                        NavArgument navArgument2 = p1.get(str3);
                        if (r13 != 0) {
                            StringBuilder sb = new StringBuilder();
                            sb.append('{');
                            sb.append(str3);
                            sb.append('}');
                            if (!Intrinsics.areEqual((Object) r13, sb.toString())) {
                                FlutterError(bundle2, str3, r13, navArgument2);
                            }
                        }
                        i2++;
                        r52 = 0;
                    }
                    bundle.putAll(bundle2);
                } catch (IllegalArgumentException unused2) {
                }
                r5 = 0;
            }
        }
        for (Map.Entry<String, NavArgument> entry : p1.entrySet()) {
            String key = entry.getKey();
            NavArgument value = entry.getValue();
            if (value != null && !value.getIsEnabledMessageCompanion() && !value.getFlutterError() && !bundle.containsKey(key)) {
                return null;
            }
        }
        return bundle;
    }

    private static boolean FlutterError(Bundle p0, String p1, String p2, NavArgument p3) {
        if (p3 != null) {
            NavType<Object> navTypeColorUtilsCompanion = p3.ColorUtilsCompanion();
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            navTypeColorUtilsCompanion.FlutterError(p0, p1, navTypeColorUtilsCompanion.IsEnabledMessageCompanion(p2));
            return false;
        }
        p0.putString(p1, p2);
        return false;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0007\u0010\n"}, d2 = {"Landroidx/navigation/NavDeepLink$MimeType;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "ColorUtilsCompanion", "(Landroidx/navigation/NavDeepLink$MimeType;)I", "ColorUtils", "Ljava/lang/String;", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 6, 0}, xi = 48)
    static final class MimeType implements Comparable<MimeType> {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        String FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        String IsEnabledMessageCompanion;

        public MimeType(String str) {
            List listEmptyList;
            Intrinsics.checkNotNullParameter(str, "");
            List<String> listSplit = new Regex("/").split(str, 0);
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            this.IsEnabledMessageCompanion = (String) listEmptyList.get(0);
            this.FlutterError = (String) listEmptyList.get(1);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final int compareTo(MimeType p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            int i = Intrinsics.areEqual(this.IsEnabledMessageCompanion, p0.IsEnabledMessageCompanion) ? 2 : 0;
            return Intrinsics.areEqual(this.FlutterError, p0.FlutterError) ? i + 1 : i;
        }
    }

    public final boolean equals(Object p0) {
        if (p0 == null || !(p0 instanceof NavDeepLink)) {
            return false;
        }
        NavDeepLink navDeepLink = (NavDeepLink) p0;
        return Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda1, navDeepLink.WakelockPlusApiCompanionExternalSyntheticLambda1) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, navDeepLink.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.WakelockPlusApi, navDeepLink.WakelockPlusApi);
    }

    public final int hashCode() {
        String str = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int iHashCode = str != null ? str.hashCode() : 0;
        String str2 = this.IsEnabledMessageCompanion;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        String str3 = this.WakelockPlusApi;
        return (((iHashCode * 31) + iHashCode2) * 31) + (str3 != null ? str3.hashCode() : 0);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0006*\u00020\u00040\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/navigation/NavDeepLink$Companion;", "", "<init>", "()V", "Ljava/util/regex/Pattern;", "IsEnabledMessage", "Ljava/util/regex/Pattern;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final String getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/navigation/NavDeepLink$ParamQuery;", "", "<init>", "()V", "", "", "ColorUtilsCompanion", "Ljava/util/List;", "IsEnabledMessageCompanion", "()Ljava/util/List;", "FlutterError", "Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {1, 6, 0}, xi = 48)
    static final class ParamQuery {
        final List<String> ColorUtilsCompanion = new ArrayList();

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        String ColorUtils;

        public final List<String> IsEnabledMessageCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final String getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final String getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
