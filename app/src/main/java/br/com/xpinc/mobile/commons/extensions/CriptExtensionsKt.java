package br.com.xpinc.mobile.commons.extensions;

import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "IsEnabledMessage", "(Ljava/lang/String;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CriptExtensionsKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public static final String IsEnabledMessage(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        int length = bArrDigest.length;
        String string = "";
        int i2 = 0;
        while (i2 < length) {
            String str2 = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(bArrDigest[i2])}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "");
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(str2);
            string = sb.toString();
            i2++;
            int i3 = IsEnabledMessage + 13;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return string;
    }
}
