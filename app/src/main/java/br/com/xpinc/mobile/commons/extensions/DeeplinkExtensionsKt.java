package br.com.xpinc.mobile.commons.extensions;

import android.content.Intent;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u001b\b\u0002\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\b\u0007\u001a\u0016\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u000b\u001a\u0015\u0010\f\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\t\u001a\u00020\nH\u0086\u0004\u001a\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002\u001a\u001a\u0010\u000f\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013\u001a\n\u0010\u0014\u001a\u00020\u0003*\u00020\u000b\u001a\u000e\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u000b\"\u000e\u0010\u0017\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010 \u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"buildDeeplinkIntent", "Landroid/content/Intent;", "deeplink", "Landroid/net/Uri;", "func", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "replaceDeeplinkScheme", "context", "Landroid/content/Context;", "", "openWith", "verifyDeeplinkWithEmailScheme", "it", "startForResult", "activity", "Landroid/app/Activity;", "code", "", "toUri", "buildSharingIntent", "content", "SHARING_MIME_TYPE", "BASE_DEEPLINK", "BASE_RICO_DEEPLINK", "BASE_CLEAR_DEEPLINK", "HTTPS_SCHEME", "MAIL_SCHEME", "SEND_EMAIL_SCHEME", "PHONE_SCHEME", "META_DATA_SCHEME_APP", "MARKET_SCHEME", "extensions_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DeeplinkExtensionsKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public static /* synthetic */ Intent ColorUtils(Uri uri) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intent intentFlutterError = FlutterError(uri, (Function1<? super Intent, Unit>) null);
        int i4 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return intentFlutterError;
        }
        throw null;
    }

    public static final Intent FlutterError(Uri uri, Function1<? super Intent, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(uri, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(uri, "");
        if (function1 != null) {
            Intent intent = new Intent();
            intent.setData(uri);
            function1.invoke(intent);
            return intent;
        }
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setData(uri);
        int i3 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return intent2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f A[PHI: r8
      0x002f: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v8 java.lang.String) binds: [B:8:0x002d, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final android.net.Uri FlutterError(android.content.Context r8, java.lang.String r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessage
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = "scheme_app"
            java.lang.String r3 = ""
            if (r1 != 0) goto L23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r3)
            java.lang.String r8 = br.com.xpinc.mobile.commons.extensions.ContextExtKt.IsEnabledMessageCompanion(r8, r2)
            r1 = 22
            int r1 = r1 / 0
            if (r8 == 0) goto L50
            goto L2f
        L23:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r3)
            java.lang.String r8 = br.com.xpinc.mobile.commons.extensions.ContextExtKt.IsEnabledMessageCompanion(r8, r2)
            if (r8 == 0) goto L50
        L2f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r8)
            java.lang.String r8 = "://"
            r1.append(r8)
            java.lang.String r3 = "appxpinvestimentos://"
            java.lang.String r4 = r1.toString()
            r5 = 0
            r6 = 4
            r7 = 0
            r2 = r9
            java.lang.String r8 = kotlin.text.StringsKt.replace$default(r2, r3, r4, r5, r6, r7)
            android.net.Uri r8 = IsEnabledMessageCompanion(r8)
            if (r8 != 0) goto L5d
        L50:
            android.net.Uri r8 = IsEnabledMessageCompanion(r9)
            int r9 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessage
            int r9 = r9 + 91
            int r1 = r9 % 128
            br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.ColorUtilsCompanion = r1
            int r9 = r9 % r0
        L5d:
            int r9 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessage
            int r9 = r9 + 41
            int r1 = r9 % 128
            br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.ColorUtilsCompanion = r1
            int r9 = r9 % r0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.FlutterError(android.content.Context, java.lang.String):android.net.Uri");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048 A[Catch: Exception -> 0x009f, PHI: r1
      0x0048: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v7 java.lang.String) binds: [B:13:0x0046, B:10:0x0036] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x009f, blocks: (B:3:0x000b, B:5:0x0012, B:9:0x0026, B:25:0x0095, B:14:0x0048, B:16:0x0055, B:19:0x006b, B:21:0x0078, B:24:0x008e, B:12:0x0039, B:26:0x0099), top: B:29:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IsEnabledMessage(android.content.Intent r8, android.content.Context r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            android.net.Uri r1 = r8.getData()     // Catch: java.lang.Exception -> L9f
            r2 = 0
            if (r1 == 0) goto L99
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L9f
            if (r1 == 0) goto L99
            int r3 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.ColorUtilsCompanion
            int r3 = r3 + 15
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessage = r4
            int r3 = r3 % r0
            java.lang.String r4 = "https://"
            r5 = 0
            if (r3 == 0) goto L39
            java.lang.String r1 = ColorUtils(r1)     // Catch: java.lang.Exception -> L9f
            r3 = r1
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Exception -> L9f
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.Exception -> L9f
            r6 = 3
            r7 = 1
            boolean r3 = kotlin.text.StringsKt.contains$default(r3, r4, r7, r6, r2)     // Catch: java.lang.Exception -> L9f
            r3 = r3 ^ r7
            if (r3 == r7) goto L48
            goto L95
        L39:
            java.lang.String r1 = ColorUtils(r1)     // Catch: java.lang.Exception -> L9f
            r3 = r1
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Exception -> L9f
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.Exception -> L9f
            boolean r3 = kotlin.text.StringsKt.contains$default(r3, r4, r5, r0, r2)     // Catch: java.lang.Exception -> L9f
            if (r3 != 0) goto L95
        L48:
            r3 = r1
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Exception -> L9f
            java.lang.String r4 = "mailto:"
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.Exception -> L9f
            boolean r3 = kotlin.text.StringsKt.contains$default(r3, r4, r5, r0, r2)     // Catch: java.lang.Exception -> L9f
            if (r3 != 0) goto L95
            r3 = r1
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Exception -> L9f
            java.lang.String r4 = "sendEmail?url="
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.Exception -> L9f
            boolean r3 = kotlin.text.StringsKt.contains$default(r3, r4, r5, r0, r2)     // Catch: java.lang.Exception -> L9f
            if (r3 != 0) goto L95
            int r3 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.ColorUtilsCompanion
            int r3 = r3 + 85
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessage = r4
            int r3 = r3 % r0
            r3 = r1
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Exception -> L9f
            java.lang.String r4 = "tel:"
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.Exception -> L9f
            boolean r3 = kotlin.text.StringsKt.contains$default(r3, r4, r5, r0, r2)     // Catch: java.lang.Exception -> L9f
            if (r3 != 0) goto L95
            r3 = r1
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Exception -> L9f
            java.lang.String r4 = "market://"
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.Exception -> L9f
            boolean r2 = kotlin.text.StringsKt.contains$default(r3, r4, r5, r0, r2)     // Catch: java.lang.Exception -> L9f
            if (r2 != 0) goto L95
            int r2 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.ColorUtilsCompanion
            int r2 = r2 + 117
            int r3 = r2 % 128
            br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessage = r3
            int r2 = r2 % r0
            java.lang.String r0 = r9.getPackageName()     // Catch: java.lang.Exception -> L9f
            r8.setPackage(r0)     // Catch: java.lang.Exception -> L9f
        L95:
            android.net.Uri r2 = FlutterError(r9, r1)     // Catch: java.lang.Exception -> L9f
        L99:
            r8.setData(r2)     // Catch: java.lang.Exception -> L9f
            r9.startActivity(r8)     // Catch: java.lang.Exception -> L9f
        L9f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessage(android.content.Intent, android.content.Context):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003b A[PHI: r11
      0x003b: PHI (r11v14 java.lang.String) = (r11v2 java.lang.String), (r11v19 java.lang.String) binds: [B:12:0x0054, B:8:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.lang.String ColorUtils(java.lang.String r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            r1 = r11
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.String r2 = "sendEmail?url="
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3 = 0
            r4 = 0
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r2, r3, r0, r4)
            r1 = r1 ^ 1
            if (r1 == 0) goto L16
            goto Laa
        L16:
            int r1 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.ColorUtilsCompanion
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = "appxpinvestimentos://"
            if (r1 == 0) goto L3f
            java.lang.String r6 = "sendEmail?url="
            java.lang.String r7 = "mailto:"
            r8 = 0
            r9 = 5
            r10 = 0
            r5 = r11
            java.lang.String r11 = kotlin.text.StringsKt.replace$default(r5, r6, r7, r8, r9, r10)
            r1 = r11
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r5 = 5
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r2, r3, r5, r4)
            if (r1 == 0) goto L3d
        L3b:
            r5 = r11
            goto L57
        L3d:
            r5 = r11
            goto L75
        L3f:
            java.lang.String r6 = "sendEmail?url="
            java.lang.String r7 = "mailto:"
            r8 = 0
            r9 = 4
            r10 = 0
            r5 = r11
            java.lang.String r11 = kotlin.text.StringsKt.replace$default(r5, r6, r7, r8, r9, r10)
            r1 = r11
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r2, r3, r0, r4)
            if (r1 == 0) goto L3d
            goto L3b
        L57:
            int r11 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.ColorUtilsCompanion
            int r11 = r11 + 43
            int r1 = r11 % 128
            br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessage = r1
            int r11 = r11 % r0
            java.lang.String r6 = "appxpinvestimentos://"
            java.lang.String r7 = ""
            r8 = 0
            r9 = 4
            r10 = 0
            java.lang.String r11 = kotlin.text.StringsKt.replace$default(r5, r6, r7, r8, r9, r10)
            int r1 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.ColorUtilsCompanion
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            goto L3d
        L75:
            r11 = r5
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            java.lang.String r1 = "rico://"
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r11 = kotlin.text.StringsKt.contains$default(r11, r1, r3, r0, r4)
            if (r11 == 0) goto L8e
            java.lang.String r6 = "rico://"
            java.lang.String r7 = ""
            r8 = 0
            r9 = 4
            r10 = 0
            java.lang.String r11 = kotlin.text.StringsKt.replace$default(r5, r6, r7, r8, r9, r10)
            r5 = r11
        L8e:
            r11 = r5
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            java.lang.String r1 = "appclear://"
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r11 = kotlin.text.StringsKt.contains$default(r11, r1, r3, r0, r4)
            r11 = r11 ^ 1
            if (r11 == 0) goto L9f
            r11 = r5
            goto Laa
        L9f:
            java.lang.String r6 = "appclear://"
            java.lang.String r7 = ""
            r8 = 0
            r9 = 4
            r10 = 0
            java.lang.String r11 = kotlin.text.StringsKt.replace$default(r5, r6, r7, r8, r9, r10)
        Laa:
            int r1 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.ColorUtilsCompanion
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto Lb6
            return r11
        Lb6:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.ColorUtils(java.lang.String):java.lang.String");
    }

    public static final Uri IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "");
        int i4 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return uri;
    }

    public static final Intent ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setType("text/plain");
        Intent intentCreateChooser = Intent.createChooser(intent, null);
        Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "");
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return intentCreateChooser;
    }
}
