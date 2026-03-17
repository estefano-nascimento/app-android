package com.adobe.marketing.mobile.util;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lcom/adobe/marketing/mobile/util/StringEncoder;", "", "<init>", "()V", "", "input", "sha2hash", "(Ljava/lang/String;)Ljava/lang/String;", "LOG_TAG", "Ljava/lang/String;", "", "LSB_8_MASK", "I"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class StringEncoder {
    public static final int $stable = 0;
    public static final StringEncoder INSTANCE = new StringEncoder();
    private static final String LOG_TAG = "StringEncoder";
    private static final int LSB_8_MASK = 255;

    private StringEncoder() {
    }

    @JvmStatic
    public static final String sha2hash(String input) {
        String str = input;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "");
            byte[] bytes = input.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "");
            for (byte b : bArrDigest) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "");
                sb.append(str2);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            StringBuilder sb2 = new StringBuilder("Failed to create SHA-256 hash for input: '");
            sb2.append(input);
            sb2.append("', Error: ");
            sb2.append(e);
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, sb2.toString(), new Object[0]);
            return null;
        }
    }
}
