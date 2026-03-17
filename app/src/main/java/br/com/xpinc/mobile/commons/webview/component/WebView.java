package br.com.xpinc.mobile.commons.webview.component;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.webkit.CookieManager;
import android.webkit.WebResourceError;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 @2\u00020\u0001:\u0001@B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0017H\u0016¢\u0006\u0004\b\u0011\u0010\u0018J?\u0010\u001b\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010\u001eJ\u000f\u0010$\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010\u000eJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u000eJ\u001d\u0010'\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000f¢\u0006\u0004\b'\u0010(R*\u0010*\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010)8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R7\u00103\u001a\u0017\u0012\u000b\u0012\t\u0018\u000101¢\u0006\u0002\b2\u0012\u0004\u0012\u00020\n\u0018\u0001008\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R5\u0010:\u001a\u0015\u0012\t\u0012\u000709¢\u0006\u0002\b2\u0012\u0004\u0012\u00020\n\u0018\u0001008\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u00104\u001a\u0004\b;\u00106\"\u0004\b<\u00108R\u001b\u0010\u001f\u001a\u00020=8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010>\u001a\u0004\b!\u0010?"}, d2 = {"Lbr/com/xpinc/mobile/commons/webview/component/WebView;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewRequest;", "request", "", "setWebViewContent", "(Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewRequest;)V", "onDetachedFromWindow", "()V", "", "p0", "loadUrl", "(Ljava/lang/String;)V", "p1", "p2", "loadData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "(Ljava/lang/String;Ljava/util/Map;)V", "p3", "p4", "loadDataWithBaseURL", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "ColorUtils", "(Ljava/lang/String;)Ljava/lang/String;", "FlutterError", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Z", "IsEnabledMessageCompanion", "setupWebView", DynamicLink.Builder.KEY_DOMAIN, "cookie", "setCookies", "(Ljava/lang/String;Ljava/lang/String;)V", "Lkotlin/Function0;", "finishLoading", "Lkotlin/jvm/functions/Function0;", "getFinishLoading", "()Lkotlin/jvm/functions/Function0;", "setFinishLoading", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "Landroid/webkit/WebResourceError;", "Lkotlin/ParameterName;", "webViewError", "Lkotlin/jvm/functions/Function1;", "getWebViewError", "()Lkotlin/jvm/functions/Function1;", "setWebViewError", "(Lkotlin/jvm/functions/Function1;)V", "", "onError", "getOnError", "setOnError", "Landroid/webkit/CookieManager;", "Lkotlin/Lazy;", "()Landroid/webkit/CookieManager;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class WebView extends android.webkit.WebView {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy FlutterError;
    private Function0<Unit> finishLoading;
    private Function1<? super Throwable, Unit> onError;
    private Function1<? super WebResourceError, Unit> webViewError;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String[] IsEnabledMessageCompanion = {"xpi.com.br", "w2.digital", "rico.com.vc", "blob.core.windows.net", "clear.com.br", "baas.solutions"};

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i6 | i2;
        int i8 = ~((~i2) | i6);
        int i9 = ~i6;
        int i10 = i8 | (~(i9 | i | i2));
        int i11 = (~(i2 | i9)) | i;
        int i12 = i6 + i + i4 + (2127773517 * i3) + (1026174006 * i5);
        int i13 = i12 * i12;
        int i14 = (i6 * (-484454144)) + 743702528 + ((-484454144) * i) + (i7 * (-1605095679)) + (1605095679 * i10) + ((-1605095679) * i11) + ((-2089549824) * i4) + (367263744 * i3) + ((-1434976256) * i5) + (1105526784 * i13);
        int i15 = (i6 * 21308160) + 1622758390 + (i * 21308160) + (i7 * 947) + (i10 * (-947)) + (i11 * 947) + (i4 * 21309107) + (i3 * 1708896471) + (i5 * 664464834) + (i13 * 287244288);
        return i14 + ((i15 * i15) * 966983680) != 1 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WebView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 35;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 17;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.commons.webview.component.WebView$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 27;
                FlutterError = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    WebView.FlutterError();
                    obj.hashCode();
                    throw null;
                }
                CookieManager cookieManagerFlutterError = WebView.FlutterError();
                int i3 = FlutterError + 121;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    return cookieManagerFlutterError;
                }
                throw null;
            }
        });
        setupWebView();
    }

    private CookieManager ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object value = this.FlutterError.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        CookieManager cookieManager = (CookieManager) value;
        int i4 = ColorUtilsCompanion + 75;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return cookieManager;
    }

    private static final CookieManager IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CookieManager cookieManager = CookieManager.getInstance();
        int i4 = FlutterError + 115;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return cookieManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b A[PHI: r1
      0x002b: PHI (r1v9 android.net.Uri) = (r1v8 android.net.Uri), (r1v11 android.net.Uri) binds: [B:10:0x0029, B:7:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setWebViewContent(br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            java.lang.String r1 = r6.getUrl()
            r2 = 0
            if (r1 == 0) goto L39
            int r3 = br.com.xpinc.mobile.commons.webview.component.WebView.ColorUtilsCompanion
            int r3 = r3 + 77
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.webview.component.WebView.FlutterError = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L25
            android.net.Uri r1 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessageCompanion(r1)
            r3 = 49
            int r3 = r3 / 0
            if (r1 == 0) goto L39
            goto L2b
        L25:
            android.net.Uri r1 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessageCompanion(r1)
            if (r1 == 0) goto L39
        L2b:
            br.com.xpinc.mobile.commons.webview.component.model.WebViewContent r1 = br.com.xpinc.mobile.commons.webview.component.extension.WebviewExtKt.ColorUtils(r1, r6)
            int r3 = br.com.xpinc.mobile.commons.webview.component.WebView.ColorUtilsCompanion
            int r3 = r3 + 87
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.webview.component.WebView.FlutterError = r4
            int r3 = r3 % r0
            goto L3a
        L39:
            r1 = r2
        L3a:
            boolean r3 = r1 instanceof br.com.xpinc.mobile.commons.webview.component.model.WebViewContent.WithCookie
            if (r3 == 0) goto L50
            br.com.xpinc.mobile.commons.webview.component.model.WebViewContent$WithCookie r1 = (br.com.xpinc.mobile.commons.webview.component.model.WebViewContent.WithCookie) r1
            java.lang.String r6 = r1.getDomain()
            java.lang.String r3 = r1.getCookie()
            r5.setCookies(r6, r3)
            java.lang.String r6 = r1.getUrl()
            goto L5f
        L50:
            boolean r3 = r1 instanceof br.com.xpinc.mobile.commons.webview.component.model.WebViewContent.WithoutCookie
            if (r3 == 0) goto L5b
            br.com.xpinc.mobile.commons.webview.component.model.WebViewContent$WithoutCookie r1 = (br.com.xpinc.mobile.commons.webview.component.model.WebViewContent.WithoutCookie) r1
            java.lang.String r6 = r1.getUrl()
            goto L5f
        L5b:
            java.lang.String r6 = r6.getUrl()
        L5f:
            java.lang.String r6 = FlutterError(r6)
            super.loadUrl(r6)
            int r6 = br.com.xpinc.mobile.commons.webview.component.WebView.FlutterError
            int r6 = r6 + 35
            int r1 = r6 % 128
            br.com.xpinc.mobile.commons.webview.component.WebView.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L72
            return
        L72:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.webview.component.WebView.setWebViewContent(br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion().removeAllCookies(null);
        super.onDetachedFromWindow();
        int i4 = FlutterError + 29;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.webkit.WebView
    public void loadUrl(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (ColorUtils(p0) != null) {
            int i2 = FlutterError + 21;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            super.loadUrl(FlutterError(p0));
        }
        int i4 = FlutterError + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.webkit.WebView
    public void loadData(String p0, String p1, String p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (ColorUtils(getUrl()) != null) {
            int i4 = ColorUtilsCompanion + 83;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                super.loadData(FlutterError(getUrl()), p1, p2);
            } else {
                super.loadData(FlutterError(getUrl()), p1, p2);
                throw null;
            }
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String p0, Map<String, String> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (ColorUtils(p0) != null) {
            int i2 = ColorUtilsCompanion + 33;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            super.loadUrl(FlutterError(p0), p1);
            if (i3 == 0) {
                int i4 = 19 / 0;
            }
        }
        int i5 = ColorUtilsCompanion + 21;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String p0, String p1, String p2, String p3, String p4) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        if (ColorUtils(p0) != null) {
            int i4 = ColorUtilsCompanion + 29;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                super.loadDataWithBaseURL(FlutterError(p0), p1, p2, p3, p4);
                return;
            }
            super.loadDataWithBaseURL(FlutterError(p0), p1, p2, p3, p4);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String ColorUtils(java.lang.String r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            if (r3 == 0) goto L2b
            int r1 = br.com.xpinc.mobile.commons.webview.component.WebView.FlutterError
            int r1 = r1 + 63
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.webview.component.WebView.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            java.lang.String r1 = IsEnabledMessageCompanion(r3)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            if (r1 != 0) goto L2c
            goto L2b
        L1d:
            java.lang.String r1 = IsEnabledMessageCompanion(r3)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            r1 = r1 ^ 1
            if (r1 != 0) goto L2c
        L2b:
            r3 = 0
        L2c:
            int r1 = br.com.xpinc.mobile.commons.webview.component.WebView.ColorUtilsCompanion
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.webview.component.WebView.FlutterError = r2
            int r1 = r1 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.webview.component.WebView.ColorUtils(java.lang.String):java.lang.String");
    }

    private static String FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = "https://www.xpi.com.br";
        if (p0 != null) {
            int i5 = i3 + 89;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            if (!ColorUtilsCompanion(IsEnabledMessageCompanion(p0))) {
                int i7 = FlutterError + 65;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                p0 = "https://www.xpi.com.br";
            }
            str = p0;
        }
        int i9 = ColorUtilsCompanion + 83;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return str;
    }

    private static boolean ColorUtilsCompanion(String p0) {
        Object obj;
        String str;
        int i = 2 % 2;
        String[] strArr = IsEnabledMessageCompanion;
        int length = strArr.length;
        boolean z = false;
        int i2 = 0;
        while (true) {
            obj = null;
            if (i2 >= length) {
                str = null;
                break;
            }
            str = strArr[i2];
            if (StringsKt.contains$default((CharSequence) p0, (CharSequence) str, false, 2, (Object) null)) {
                break;
            }
            i2++;
        }
        if (str != null) {
            int i3 = FlutterError + 89;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            z = true;
        }
        int i5 = ColorUtilsCompanion + 1;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    private static String IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        FlutterError = i2 % 128;
        String str = "";
        Object obj = null;
        if (i2 % 2 == 0) {
            Uri.parse(p0).getHost();
            throw null;
        }
        String host = Uri.parse(p0).getHost();
        if (host != null) {
            str = host;
        }
        int i3 = FlutterError + 45;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(WebView webView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(webView, "");
        Function0<Unit> function0 = webView.finishLoading;
        if (function0 != null) {
            int i4 = ColorUtilsCompanion + 31;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            function0.invoke();
            if (i5 == 0) {
                int i6 = 52 / 0;
            }
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        WebView webView = (WebView) objArr[0];
        WebResourceError webResourceError = (WebResourceError) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(webView, "");
        Function1<? super WebResourceError, Unit> function1 = webView.webViewError;
        if (function1 != null) {
            int i4 = FlutterError + 109;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(webResourceError);
            if (i5 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        return Unit.INSTANCE;
    }

    public void setupWebView() {
        int i = 2 % 2;
        ColorUtils();
        try {
            getSettings().setJavaScriptEnabled(true);
            setWebViewClient(new WebViewClient(new Function0() { // from class: br.com.xpinc.mobile.commons.webview.component.WebView$$ExternalSyntheticLambda1
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 29;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unit = (Unit) WebView.ColorUtils(1626917935, new Object[]{this.IsEnabledMessageCompanion}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1626917934);
                    int i5 = IsEnabledMessage + 111;
                    FlutterError = i5 % 128;
                    if (i5 % 2 == 0) {
                        return unit;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }, new Function1() { // from class: br.com.xpinc.mobile.commons.webview.component.WebView$$ExternalSyntheticLambda2
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 51;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unitColorUtils = WebView.ColorUtils(this.IsEnabledMessageCompanion, (WebResourceError) obj);
                    int i5 = FlutterError + 115;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return unitColorUtils;
                }
            }, null, 4, null));
            int i2 = FlutterError + 43;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
        } catch (Exception e) {
            Function1<? super Throwable, Unit> function1 = this.onError;
            if (function1 != null) {
                function1.invoke(e);
                int i3 = FlutterError + 111;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 2 / 5;
                }
            }
            int i5 = FlutterError + 75;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0 ? (getContext().getApplicationInfo().flags & 2) != 0 : (getContext().getApplicationInfo().flags & 4) != 0) {
            int i3 = ColorUtilsCompanion + 61;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            android.webkit.WebView.setWebContentsDebuggingEnabled(true);
        }
        int i5 = ColorUtilsCompanion + 97;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCookies(String domain, String cookie) {
        CookieManager cookieManagerColorUtilsCompanion;
        WebView webView;
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(domain, "");
            Intrinsics.checkNotNullParameter(cookie, "");
            cookieManagerColorUtilsCompanion = ColorUtilsCompanion();
            cookieManagerColorUtilsCompanion.acceptCookie();
            cookieManagerColorUtilsCompanion.setCookie(domain, cookie);
            webView = this;
            z = false;
        } else {
            Intrinsics.checkNotNullParameter(domain, "");
            Intrinsics.checkNotNullParameter(cookie, "");
            cookieManagerColorUtilsCompanion = ColorUtilsCompanion();
            cookieManagerColorUtilsCompanion.acceptCookie();
            cookieManagerColorUtilsCompanion.setCookie(domain, cookie);
            webView = this;
            z = true;
        }
        cookieManagerColorUtilsCompanion.setAcceptThirdPartyCookies(webView, z);
        cookieManagerColorUtilsCompanion.flush();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/webview/component/WebView$Companion;", "", "<init>", "()V", "", "", "IsEnabledMessageCompanion", "[Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessageCompanion + 119;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        WebView webView = (WebView) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(webView);
        int i4 = ColorUtilsCompanion + 19;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public final void setWebViewError(Function1<? super WebResourceError, Unit> function1) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 55;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.webViewError = function1;
        int i5 = i2 + 35;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOnError(Function1<? super Throwable, Unit> function1) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.onError = function1;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 9;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setFinishLoading(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.finishLoading = function0;
        int i5 = i3 + 21;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 30 / 0;
        }
    }

    public final Function1<WebResourceError, Unit> getWebViewError() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.webViewError;
        int i5 = i3 + 41;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 98 / 0;
        }
        return function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Function1<Throwable, Unit> getOnError() {
        Function1 function1;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            int i4 = 87 / 0;
            function1 = this.onError;
        } else {
            function1 = this.onError;
        }
        int i5 = i3 + 63;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 46 / 0;
        }
        return function1;
    }

    public final Function0<Unit> getFinishLoading() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.finishLoading;
        int i5 = i3 + 61;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    private static final Unit IsEnabledMessageCompanion(WebView webView, WebResourceError webResourceError) {
        return (Unit) ColorUtils(-999642098, new Object[]{webView, webResourceError}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 999642098);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ CookieManager FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        CookieManager cookieManagerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 15;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 45 / 0;
        }
        return cookieManagerIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(WebView webView) {
        return (Unit) ColorUtils(1626917935, new Object[]{webView}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1626917934);
    }

    public static /* synthetic */ Unit ColorUtils(WebView webView, WebResourceError webResourceError) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(-999642098, new Object[]{webView, webResourceError}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 999642098);
        int i4 = FlutterError + 39;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }
}
