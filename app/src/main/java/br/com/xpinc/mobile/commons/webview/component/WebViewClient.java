package br.com.xpinc.mobile.commons.webview.component;

import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001BR\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u001d\b\u0002\u0010\b\u001a\u0017\u0012\u000b\u0012\t\u0018\u00010\u0006¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0012\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R&\u0010\u0018\u001a\u0017\u0012\u000b\u0012\t\u0018\u00010\u0006¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR!\u0010\u001c\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00058\u0006¢\u0006\u0006\n\u0004\b\u001c\u0010\u001b"}, d2 = {"Lbr/com/xpinc/mobile/commons/webview/component/WebViewClient;", "Landroid/webkit/WebViewClient;", "Lkotlin/Function0;", "", "p0", "Lkotlin/Function1;", "Landroid/webkit/WebResourceError;", "Lkotlin/ParameterName;", "p1", "", "", "p2", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroid/webkit/WebView;", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Landroid/webkit/WebResourceRequest;", "onReceivedError", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V", Promotion.ACTION_VIEW, "url", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "FlutterError", "Lkotlin/jvm/functions/Function0;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class WebViewClient extends android.webkit.WebViewClient {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Function1<String, Boolean> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function0<Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function1<WebResourceError, Unit> FlutterError;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WebViewClient(Function0 function0, Function1 function1, Function1 function12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 31;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 / 3;
            } else {
                int i4 = 2 % 2;
            }
            function0 = null;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 119;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            function1 = null;
        }
        this(function0, function1, (i & 4) != 0 ? null : function12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private WebViewClient(Function0<Unit> function0, Function1<? super WebResourceError, Unit> function1, Function1<? super String, Boolean> function12) {
        this.IsEnabledMessage = function0;
        this.FlutterError = function1;
        this.ColorUtilsCompanion = function12;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[PHI: r4
      0x0021: PHI (r4v2 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r4v1 kotlin.jvm.functions.Function0<kotlin.Unit>), (r4v11 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:8:0x001f, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPageFinished(android.webkit.WebView r4, java.lang.String r5) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.webview.component.WebViewClient.ColorUtils
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.webview.component.WebViewClient.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1a
            super.onPageFinished(r4, r5)
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r3.IsEnabledMessage
            r5 = 58
            int r5 = r5 / 0
            if (r4 == 0) goto L2d
            goto L21
        L1a:
            super.onPageFinished(r4, r5)
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r3.IsEnabledMessage
            if (r4 == 0) goto L2d
        L21:
            r4.invoke()
            int r4 = br.com.xpinc.mobile.commons.webview.component.WebViewClient.ColorUtils
            int r4 = r4 + 79
            int r5 = r4 % 128
            br.com.xpinc.mobile.commons.webview.component.WebViewClient.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
        L2d:
            int r4 = br.com.xpinc.mobile.commons.webview.component.WebViewClient.ColorUtils
            int r4 = r4 + 43
            int r5 = r4 % 128
            br.com.xpinc.mobile.commons.webview.component.WebViewClient.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L3c
            r4 = 67
            int r4 = r4 / 0
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.webview.component.WebViewClient.onPageFinished(android.webkit.WebView, java.lang.String):void");
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(android.webkit.WebView p0, WebResourceRequest p1, WebResourceError p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            super.onReceivedError(p0, p1, p2);
            Function1<WebResourceError, Unit> function1 = this.FlutterError;
            if (function1 != null) {
                int i3 = ColorUtils + 41;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                function1.invoke(p2);
                if (i4 == 0) {
                    throw null;
                }
                return;
            }
            return;
        }
        super.onReceivedError(p0, p1, p2);
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        if (kotlin.text.StringsKt.contains$default((java.lang.CharSequence) r9, (java.lang.CharSequence) "appcleardebug://", false, 2, (java.lang.Object) null) == true) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean shouldOverrideUrlLoading(android.webkit.WebView r8, java.lang.String r9) {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            r1 = 1
            r2 = 0
            r3 = 0
            if (r9 == 0) goto L15
            r4 = r9
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.String r5 = "rico://"
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            boolean r4 = kotlin.text.StringsKt.contains$default(r4, r5, r3, r0, r2)
            if (r4 == r1) goto L63
        L15:
            if (r9 == 0) goto L24
            r4 = r9
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.String r5 = "appxpinvestimentos://"
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            boolean r4 = kotlin.text.StringsKt.contains$default(r4, r5, r3, r0, r2)
            if (r4 == r1) goto L63
        L24:
            if (r9 == 0) goto L4b
            int r4 = br.com.xpinc.mobile.commons.webview.component.WebViewClient.IsEnabledMessageCompanion
            int r4 = r4 + 111
            int r5 = r4 % 128
            br.com.xpinc.mobile.commons.webview.component.WebViewClient.ColorUtils = r5
            int r4 = r4 % r0
            java.lang.String r5 = "appclear://"
            if (r4 == 0) goto L40
            r4 = r9
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r6 = 5
            boolean r4 = kotlin.text.StringsKt.contains$default(r4, r5, r1, r6, r2)
            if (r4 == 0) goto L63
            goto L4b
        L40:
            r4 = r9
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            boolean r4 = kotlin.text.StringsKt.contains$default(r4, r5, r3, r0, r2)
            if (r4 == r1) goto L63
        L4b:
            if (r9 == 0) goto L88
            int r4 = br.com.xpinc.mobile.commons.webview.component.WebViewClient.IsEnabledMessageCompanion
            int r4 = r4 + 75
            int r5 = r4 % 128
            br.com.xpinc.mobile.commons.webview.component.WebViewClient.ColorUtils = r5
            int r4 = r4 % r0
            r4 = r9
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.String r5 = "appcleardebug://"
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            boolean r4 = kotlin.text.StringsKt.contains$default(r4, r5, r3, r0, r2)
            if (r4 != r1) goto L88
        L63:
            if (r8 == 0) goto L79
            android.net.Uri r9 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessageCompanion(r9)
            android.content.Intent r9 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.ColorUtils(r9)
            android.content.Context r8 = r8.getContext()
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r2)
            br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessage(r9, r8)
        L79:
            int r8 = br.com.xpinc.mobile.commons.webview.component.WebViewClient.ColorUtils
            int r8 = r8 + 47
            int r9 = r8 % 128
            br.com.xpinc.mobile.commons.webview.component.WebViewClient.IsEnabledMessageCompanion = r9
            int r8 = r8 % r0
            if (r8 != 0) goto L87
            r8 = 76
            int r8 = r8 / r3
        L87:
            return r1
        L88:
            kotlin.jvm.functions.Function1<java.lang.String, java.lang.Boolean> r8 = r7.ColorUtilsCompanion
            if (r8 == 0) goto Lb5
            int r1 = br.com.xpinc.mobile.commons.webview.component.WebViewClient.ColorUtils
            int r1 = r1 + 33
            int r3 = r1 % 128
            br.com.xpinc.mobile.commons.webview.component.WebViewClient.IsEnabledMessageCompanion = r3
            int r1 = r1 % r0
            if (r1 == 0) goto Lab
            java.lang.Object r8 = r8.invoke(r9)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r3 = r8.booleanValue()
            int r8 = br.com.xpinc.mobile.commons.webview.component.WebViewClient.IsEnabledMessageCompanion
            int r8 = r8 + 67
            int r9 = r8 % 128
            br.com.xpinc.mobile.commons.webview.component.WebViewClient.ColorUtils = r9
            int r8 = r8 % r0
            goto Lb5
        Lab:
            java.lang.Object r8 = r8.invoke(r9)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            r8.booleanValue()
            throw r2
        Lb5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.webview.component.WebViewClient.shouldOverrideUrlLoading(android.webkit.WebView, java.lang.String):boolean");
    }

    public WebViewClient() {
        this(null, null, null, 7, null);
    }
}
