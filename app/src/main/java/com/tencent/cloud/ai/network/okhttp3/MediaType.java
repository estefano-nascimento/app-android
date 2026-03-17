package com.tencent.cloud.ai.network.okhttp3;

import io.ktor.http.auth.HttpAuthHeader;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class MediaType {
    public final String ColorUtilsCompanion;
    public final String FlutterError;
    public final String IsEnabledMessage;

    @Nullable
    public final String ToggleMessage;
    public static final Pattern IsEnabledMessageCompanion = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    public static final Pattern ColorUtils = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    private MediaType(String str, String str2, String str3, @Nullable String str4) {
        this.ColorUtilsCompanion = str;
        this.FlutterError = str2;
        this.IsEnabledMessage = str3;
        this.ToggleMessage = str4;
    }

    @Nullable
    public static MediaType FlutterError(String str) {
        try {
            Matcher matcher = IsEnabledMessageCompanion.matcher(str);
            if (!matcher.lookingAt()) {
                StringBuilder sb = new StringBuilder("No subtype found for: \"");
                sb.append(str);
                sb.append('\"');
                throw new IllegalArgumentException(sb.toString());
            }
            String lowerCase = matcher.group(1).toLowerCase(Locale.US);
            String lowerCase2 = matcher.group(2).toLowerCase(Locale.US);
            Matcher matcher2 = ColorUtils.matcher(str);
            String str2 = null;
            for (int iEnd = matcher.end(); iEnd < str.length(); iEnd = matcher2.end()) {
                matcher2.region(iEnd, str.length());
                if (!matcher2.lookingAt()) {
                    StringBuilder sb2 = new StringBuilder("Parameter is not formatted correctly: \"");
                    sb2.append(str.substring(iEnd));
                    sb2.append("\" for: \"");
                    sb2.append(str);
                    sb2.append('\"');
                    throw new IllegalArgumentException(sb2.toString());
                }
                String strGroup = matcher2.group(1);
                if (strGroup != null && strGroup.equalsIgnoreCase(HttpAuthHeader.Parameters.Charset)) {
                    String strGroup2 = matcher2.group(2);
                    if (strGroup2 == null) {
                        strGroup2 = matcher2.group(3);
                    } else if (strGroup2.startsWith("'") && strGroup2.endsWith("'") && strGroup2.length() > 2) {
                        strGroup2 = strGroup2.substring(1, strGroup2.length() - 1);
                    }
                    if (str2 != null && !strGroup2.equalsIgnoreCase(str2)) {
                        StringBuilder sb3 = new StringBuilder("Multiple charsets defined: \"");
                        sb3.append(str2);
                        sb3.append("\" and: \"");
                        sb3.append(strGroup2);
                        sb3.append("\" for: \"");
                        sb3.append(str);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString());
                    }
                    str2 = strGroup2;
                }
            }
            return new MediaType(str, lowerCase, lowerCase2, str2);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof MediaType) && ((MediaType) obj).ColorUtilsCompanion.equals(this.ColorUtilsCompanion);
    }

    public final int hashCode() {
        return this.ColorUtilsCompanion.hashCode();
    }

    @Nullable
    public final Charset IsEnabledMessage(@Nullable Charset charset) {
        try {
            String str = this.ToggleMessage;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public final String toString() {
        return this.ColorUtilsCompanion;
    }
}
