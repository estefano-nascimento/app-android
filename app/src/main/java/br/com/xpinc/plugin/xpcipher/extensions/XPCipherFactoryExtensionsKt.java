package br.com.xpinc.plugin.xpcipher.extensions;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Lbr/com/xpinc/plugin/xpcipher/XPCipher;", "ColorUtils", "(Ljava/lang/String;)Lbr/com/xpinc/plugin/xpcipher/XPCipher;"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class XPCipherFactoryExtensionsKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0052, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4, "rsa") == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005b, code lost:
    
        return new br.com.xpinc.plugin.xpcipher.algorithms.XPCipherRSA();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0063, code lost:
    
        throw new java.lang.Exception("Invalid cipher method");
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0026, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4, "aes") != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0039, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4, "aes") != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003b, code lost:
    
        r4 = new br.com.xpinc.plugin.xpcipher.algorithms.XPCipherAES();
        r1 = br.com.xpinc.plugin.xpcipher.extensions.XPCipherFactoryExtensionsKt.ColorUtilsCompanion + 25;
        br.com.xpinc.plugin.xpcipher.extensions.XPCipherFactoryExtensionsKt.IsEnabledMessage = r1 % 128;
        r1 = r1 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final br.com.xpinc.plugin.xpcipher.XPCipher ColorUtils(java.lang.String r4) throws java.lang.Exception {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.plugin.xpcipher.extensions.XPCipherFactoryExtensionsKt.ColorUtilsCompanion
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.plugin.xpcipher.extensions.XPCipherFactoryExtensionsKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = "aes"
            java.lang.String r3 = ""
            if (r1 == 0) goto L29
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r4 = r4.toLowerCase(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r3)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            r2 = 68
            int r2 = r2 / 0
            if (r1 == 0) goto L4c
            goto L3b
        L29:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r4 = r4.toLowerCase(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r3)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            if (r1 == 0) goto L4c
        L3b:
            br.com.xpinc.plugin.xpcipher.algorithms.XPCipherAES r4 = new br.com.xpinc.plugin.xpcipher.algorithms.XPCipherAES
            r4.<init>()
            br.com.xpinc.plugin.xpcipher.XPCipher r4 = (br.com.xpinc.plugin.xpcipher.XPCipher) r4
            int r1 = br.com.xpinc.plugin.xpcipher.extensions.XPCipherFactoryExtensionsKt.ColorUtilsCompanion
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.plugin.xpcipher.extensions.XPCipherFactoryExtensionsKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            goto L5b
        L4c:
            java.lang.String r0 = "rsa"
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r4 == 0) goto L5c
            br.com.xpinc.plugin.xpcipher.algorithms.XPCipherRSA r4 = new br.com.xpinc.plugin.xpcipher.algorithms.XPCipherRSA
            r4.<init>()
            br.com.xpinc.plugin.xpcipher.XPCipher r4 = (br.com.xpinc.plugin.xpcipher.XPCipher) r4
        L5b:
            return r4
        L5c:
            java.lang.Exception r4 = new java.lang.Exception
            java.lang.String r0 = "Invalid cipher method"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.xpcipher.extensions.XPCipherFactoryExtensionsKt.ColorUtils(java.lang.String):br.com.xpinc.plugin.xpcipher.XPCipher");
    }
}
