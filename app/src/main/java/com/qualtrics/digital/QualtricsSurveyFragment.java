package com.qualtrics.digital;

import android.animation.Animator;
import android.app.Activity;
import android.app.Fragment;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import com.google.common.base.Ascii;
import com.qualtrics.digital.utils.WebViewUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URISyntaxException;
import java.util.ArrayList;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;

/* JADX INFO: loaded from: classes10.dex */
public class QualtricsSurveyFragment extends Fragment {
    public static final int FILE_CHOOSER_REQUEST_CODE_LOLLIPOP = 1;
    public static final String INTERCEPT_REQUEST_OVERRIDE = "XMLHttpRequest.prototype.origOpen = XMLHttpRequest.prototype.open;\nXMLHttpRequest.prototype.open = function(method, url, async, user, password) {\n    // these will be the key to retrieve the payload\n    this.recordedMethod = method;\n    this.recordedUrl = url;\n    this.origOpen(method, url, async, user, password);\n};\nXMLHttpRequest.prototype.origSend = XMLHttpRequest.prototype.send;\nXMLHttpRequest.prototype.send = function(body) {\n    // interceptor is a Kotlin interface added in WebView\n    if(body) android.recordPayload(this.recordedMethod, this.recordedUrl, body);\n    this.origSend(body);\n};";
    public static final String LOG_TAG = "Qualtrics";
    private WebView a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private boolean h;
    private ValueCallback i;
    private ValueCallback j;
    private static final byte[] $$c = {113, -67, 19, -102};
    private static final int $$d = 146;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {65, -97, -66, -108, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 56;
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static char[] IsEnabledMessageCompanion = {37256, 37255, 37261, 37275, 37254, 37248, 37319, 37274, 37370, 37264, 37277, 37260, 37252, 37354, 37253, 37258, 37250, 37273, 37371, 37251, 37279, 37262, 37345, 37249};
    private static int FlutterError = -1799253975;
    private static boolean ColorUtilsCompanion = true;
    private static boolean ColorUtils = true;
    private boolean g = false;
    public String webRequestBody = null;

    class a implements Animator.AnimatorListener {
        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Activity activity = QualtricsSurveyFragment.this.getActivity();
            if (activity == null || activity.getWindow() == null) {
                return;
            }
            activity.getWindow().setBackgroundDrawable(new ColorDrawable(-1));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    class b extends WebChromeClient {
        b() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            if (QualtricsSurveyFragment.a(QualtricsSurveyFragment.this) != null) {
                QualtricsSurveyFragment.a(QualtricsSurveyFragment.this).onReceiveValue(null);
            }
            QualtricsSurveyFragment.a(QualtricsSurveyFragment.this, valueCallback);
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("*/*");
            Intent intent2 = new Intent("android.intent.action.CHOOSER");
            intent2.putExtra("android.intent.extra.INTENT", intent);
            intent2.putExtra("android.intent.extra.TITLE", "File Chooser");
            QualtricsSurveyFragment.this.startActivityForResult(intent2, 1);
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r5, short r6, short r7) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 1
            byte[] r0 = com.qualtrics.digital.QualtricsSurveyFragment.$$c
            int r5 = r5 * 4
            int r5 = 4 - r5
            int r6 = r6 * 2
            int r6 = r6 + 117
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r6
            r6 = r7
            r3 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L25:
            r4 = r0[r5]
        L27:
            int r6 = r6 + r4
            int r5 = r5 + 1
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsSurveyFragment.$$e(byte, short, short):java.lang.String");
    }

    static /* synthetic */ ValueCallback a(QualtricsSurveyFragment qualtricsSurveyFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ValueCallback valueCallback = qualtricsSurveyFragment.i;
        if (i3 == 0) {
            int i4 = 40 / 0;
        }
        return valueCallback;
    }

    static /* synthetic */ boolean b(QualtricsSurveyFragment qualtricsSurveyFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        Object obj = null;
        boolean z = qualtricsSurveyFragment.g;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 5;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    static /* synthetic */ String c(QualtricsSurveyFragment qualtricsSurveyFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strC = qualtricsSurveyFragment.c();
        if (i3 == 0) {
            int i4 = 16 / 0;
        }
        int i5 = IsEnabledMessage + 17;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return strC;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void k(int r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            int r0 = 25 - r8
            int r6 = r6 * 3
            int r6 = 73 - r6
            byte[] r1 = com.qualtrics.digital.QualtricsSurveyFragment.$$a
            int r7 = r7 + 4
            byte[] r0 = new byte[r0]
            int r8 = 24 - r8
            r2 = 0
            if (r1 != 0) goto L15
            r3 = r7
            r6 = r8
            r4 = r2
            goto L2c
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            int r7 = r7 + 1
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L27:
            r3 = r1[r7]
            r5 = r3
            r3 = r7
            r7 = r5
        L2c:
            int r6 = r6 + r7
            r7 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsSurveyFragment.k(int, int, short, java.lang.Object[]):void");
    }

    class c extends WebViewClient {
        c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            webView.loadUrl("javascript:window.addEventListener('message', function(postMessage) {var postMsgData = postMessage.data.split('|');if (postMsgData.includes('QualtricsEOS')) {android.postMessage(postMsgData.find(value => /^SV_/.match(value)))}})");
            QualtricsSurveyFragment.a(QualtricsSurveyFragment.this, webView);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            if (webResourceError.getDescription() != null) {
                StringBuilder sb = new StringBuilder("There was an error reported when loading the survey: ");
                sb.append(webResourceError.getDescription().toString());
                B.a(sb.toString());
            }
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return RequestInterceptorProvider.getInstance().getRequestHandler() != null ? RequestInterceptorProvider.getInstance().getRequestHandler().handleRequest(webResourceRequest, QualtricsSurveyFragment.c(QualtricsSurveyFragment.this)) : super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            Uri url = webResourceRequest.getUrl();
            if (url != null && QualtricsSurveyFragment.b(QualtricsSurveyFragment.this)) {
                return QualtricsSurveyFragment.a(QualtricsSurveyFragment.this, url.toString());
            }
            return false;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            StringBuilder sb = new StringBuilder("There was an error reported when loading the survey: ");
            sb.append(str);
            B.a(sb.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    @Override // android.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator onCreateAnimator(int r4, boolean r5, int r6) {
        /*
            r3 = this;
            r4 = 2
            int r0 = r4 % r4
            int r0 = com.qualtrics.digital.QualtricsSurveyFragment.ToggleMessageCompanion
            int r1 = r0 + 107
            int r2 = r1 % 128
            com.qualtrics.digital.QualtricsSurveyFragment.IsEnabledMessage = r2
            int r1 = r1 % r4
            r2 = 17498112(0x10b0000, float:2.5530268E-38)
            if (r1 == 0) goto L17
            r1 = 36
            int r1 = r1 / 0
            if (r6 != r2) goto L2c
            goto L19
        L17:
            if (r6 != r2) goto L2c
        L19:
            if (r5 == 0) goto L2c
            android.app.Activity r4 = r3.getActivity()
            android.animation.Animator r4 = android.animation.AnimatorInflater.loadAnimator(r4, r6)
            com.qualtrics.digital.QualtricsSurveyFragment$a r5 = new com.qualtrics.digital.QualtricsSurveyFragment$a
            r5.<init>()
            r4.addListener(r5)
            return r4
        L2c:
            int r0 = r0 + 81
            int r5 = r0 % 128
            com.qualtrics.digital.QualtricsSurveyFragment.IsEnabledMessage = r5
            int r0 = r0 % r4
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsSurveyFragment.onCreateAnimator(int, boolean, int):android.animation.Animator");
    }

    private void d() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActionBar supportActionBar = ((AppCompatActivity) getActivity()).getSupportActionBar();
        if (supportActionBar != null) {
            int i4 = IsEnabledMessage + 115;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            supportActionBar.IsEnabledMessageCompanion("Close");
            if (i5 == 0) {
                throw null;
            }
        }
    }

    public static QualtricsSurveyFragment newInstance(String str, String str2, String str3, String str4, String str5, boolean z) {
        int i = 2 % 2;
        QualtricsSurveyFragment qualtricsSurveyFragment = new QualtricsSurveyFragment();
        Bundle bundle = new Bundle(5);
        bundle.putString("URL", str);
        bundle.putString("interceptID", str2);
        bundle.putString("creativeID", str3);
        bundle.putString("actionSetID", str4);
        bundle.putString("appPackageName", str5);
        bundle.putBoolean("autoCloseAtEndOfSurvey", z);
        qualtricsSurveyFragment.setArguments(bundle);
        int i2 = IsEnabledMessage + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return qualtricsSurveyFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    @Override // android.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r4, int r5, android.content.Intent r6) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            super.onActivityResult(r4, r5, r6)
            r1 = 1
            r2 = 0
            if (r4 == r1) goto L2b
            if (r4 == r0) goto Ld
            return
        Ld:
            if (r6 == 0) goto L14
            android.net.Uri r4 = r6.getData()
            goto L23
        L14:
            int r4 = com.qualtrics.digital.QualtricsSurveyFragment.IsEnabledMessage
            int r4 = r4 + 53
            int r5 = r4 % 128
            com.qualtrics.digital.QualtricsSurveyFragment.ToggleMessageCompanion = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L22
            r4 = 5
            int r4 = r4 / 4
        L22:
            r4 = r2
        L23:
            android.webkit.ValueCallback r5 = r3.j
            r5.onReceiveValue(r4)
            r3.j = r2
            return
        L2b:
            r4 = -1
            if (r5 != r4) goto L5b
            int r4 = com.qualtrics.digital.QualtricsSurveyFragment.ToggleMessageCompanion
            int r4 = r4 + 33
            int r5 = r4 % 128
            com.qualtrics.digital.QualtricsSurveyFragment.IsEnabledMessage = r5
            int r4 = r4 % r0
            java.lang.String r4 = r6.getDataString()
            if (r4 == 0) goto L5b
            int r5 = com.qualtrics.digital.QualtricsSurveyFragment.ToggleMessageCompanion
            int r5 = r5 + 85
            int r6 = r5 % 128
            com.qualtrics.digital.QualtricsSurveyFragment.IsEnabledMessage = r6
            int r5 = r5 % r0
            r6 = 0
            if (r5 == 0) goto L52
            android.net.Uri r4 = android.net.Uri.parse(r4)
            android.net.Uri[] r5 = new android.net.Uri[r1]
            r5[r6] = r4
            goto L5c
        L52:
            android.net.Uri r4 = android.net.Uri.parse(r4)
            android.net.Uri[] r5 = new android.net.Uri[r1]
            r5[r6] = r4
            goto L5c
        L5b:
            r5 = r2
        L5c:
            android.webkit.ValueCallback r4 = r3.i
            r4.onReceiveValue(r5)
            r3.i = r2
            int r4 = com.qualtrics.digital.QualtricsSurveyFragment.IsEnabledMessage
            int r4 = r4 + 33
            int r5 = r4 % 128
            com.qualtrics.digital.QualtricsSurveyFragment.ToggleMessageCompanion = r5
            int r4 = r4 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsSurveyFragment.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // android.app.Fragment
    public void onHiddenChanged(boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onHiddenChanged(z);
        if (!z) {
            if (e()) {
                D.a().b(this.b, this.c, this.d);
            }
            AppCompatActivity appCompatActivity = (AppCompatActivity) getActivity();
            ActionBar supportActionBar = appCompatActivity.getSupportActionBar();
            if (supportActionBar != null) {
                int i4 = ToggleMessageCompanion + 83;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                supportActionBar.WakelockPlusApiCompanioncodec2();
                supportActionBar.ColorUtilsCompanion(R.drawable.ic_close_black_24dp);
                supportActionBar.ColorUtilsCompanion(true);
                supportActionBar.FlutterError(false);
                a(appCompatActivity);
            }
        }
        int i6 = IsEnabledMessage + 113;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = 2 % 2;
        getActivity().getWindow().setSoftInputMode(16);
        this.b = getArguments().getString("interceptID");
        this.c = getArguments().getString("creativeID");
        this.d = getArguments().getString("actionSetID");
        this.e = getArguments().getString("URL");
        this.f = getArguments().getString("appPackageName");
        this.h = getArguments().getBoolean("autoCloseAtEndOfSurvey");
        WebView webView = new WebView(getActivity());
        this.a = webView;
        webView.setBackgroundColor(-1);
        this.a.getSettings().setJavaScriptEnabled(true);
        this.a.addJavascriptInterface(new J(getActivity(), this, this.h), EventMetricsAggregator.TECHNOLOGY_TYPE);
        this.a.getSettings().setDomStorageEnabled(true);
        this.a.getSettings().setAllowFileAccess(false);
        this.a.getSettings().setLoadWithOverviewMode(true);
        this.a.getSettings().setUseWideViewPort(true);
        a(this.a);
        this.a.setWebViewClient(b());
        this.a.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.a.setFocusable(true);
        this.a.setFocusableInTouchMode(true);
        this.a.requestLayout();
        this.a.setWebChromeClient(a());
        LinearLayout linearLayout = new LinearLayout(getActivity());
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        linearLayout.setFitsSystemWindows(true);
        linearLayout.setBackgroundColor(-1);
        linearLayout.addView(this.a);
        linearLayout.setFocusable(true);
        linearLayout.setFocusableInTouchMode(true);
        this.a.loadUrl(this.e);
        int i2 = ToggleMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return linearLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void l(int[] iArr, int i, byte[] bArr, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2;
        int i3 = 2 % 2;
        WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
        char[] cArr2 = IsEnabledMessageCompanion;
        if (cArr2 != null) {
            int i4 = $10 + 13;
            $11 = i4 % 128;
            int i5 = i4 % 2;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i6 = 0;
            while (i6 < length) {
                int i7 = $10 + 15;
                $11 = i7 % 128;
                if (i7 % i2 == 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i6])};
                        Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                        if (objColorUtils == null) {
                            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (37382 - TextUtils.getOffsetBefore("", 0)), 2474 - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getTouchSlop() >> 8) + 42, -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                        }
                        cArr3[i6] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                        i6 >>>= 1;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr3 = {Integer.valueOf(cArr2[i6])};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(1327456273);
                    if (objColorUtils2 == null) {
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (MotionEvent.axisFromString("") + 37383), 2475 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), Color.blue(0) + 42, -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                    }
                    cArr3[i6] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i6++;
                }
                i2 = 2;
            }
            cArr2 = cArr3;
        }
        Object[] objArr4 = {Integer.valueOf(FlutterError)};
        Object objColorUtils3 = ICustomTabsService.ColorUtils(-753343651);
        if (objColorUtils3 == null) {
            byte b2 = (byte) 0;
            byte b3 = b2;
            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (1429 - View.resolveSizeAndState(0, 0, 0)), 574 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), MotionEvent.axisFromString("") + 30, 682327705, false, $$e(b2, b3, b3), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
        if (!(!ColorUtils)) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
            char[] cArr4 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                int i8 = $10 + 71;
                $11 = i8 % 128;
                int i9 = i8 % 2;
                cArr4[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf("", "", 0) + 46848), Drawable.resolveOpacity(0, 0) + 74, 29 - TextUtils.lastIndexOf("", '0'), -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
                int i10 = $10 + 15;
                $11 = i10 % 128;
                int i11 = i10 % 2;
            }
            objArr[0] = new String(cArr4);
            return;
        }
        if (!ColorUtilsCompanion) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = iArr.length;
            char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion++;
            }
            objArr[0] = new String(cArr5);
            return;
        }
        wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
        char[] cArr6 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
        wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
        while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
            int i12 = $10 + 121;
            $11 = i12 % 128;
            int i13 = i12 % 2;
            cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
            Object[] objArr6 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
            Object objColorUtils5 = ICustomTabsService.ColorUtils(278207165);
            if (objColorUtils5 == null) {
                objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 46849), (ViewConfiguration.getLongPressTimeout() >> 16) + 74, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 29, -349796487, false, "y", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils5).invoke(null, objArr6);
        }
        objArr[0] = new String(cArr6);
    }

    public boolean performRedirectIfNeeded() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return b(this.e);
        }
        int i3 = 63 / 0;
        return b(this.e);
    }

    static /* synthetic */ ValueCallback a(QualtricsSurveyFragment qualtricsSurveyFragment, ValueCallback valueCallback) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        qualtricsSurveyFragment.i = valueCallback;
        int i5 = i3 + 103;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return valueCallback;
        }
        throw null;
    }

    static /* synthetic */ void a(QualtricsSurveyFragment qualtricsSurveyFragment, WebView webView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        qualtricsSurveyFragment.a(webView);
        int i4 = ToggleMessageCompanion + 45;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 40 / 0;
        }
    }

    static /* synthetic */ boolean a(QualtricsSurveyFragment qualtricsSurveyFragment, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zB = qualtricsSurveyFragment.b(str);
        int i4 = ToggleMessageCompanion + 43;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return zB;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.app.Fragment
    public void onStart() throws Throwable {
        Object[] objArr;
        char c2;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        d();
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char offsetBefore = (char) TextUtils.getOffsetBefore("", 0);
            int iResolveSize = View.resolveSize(0, 0) + 872;
            int iArgb = Color.argb(0, 0, 0, 0) + 35;
            byte b2 = $$a[15];
            Object[] objArr2 = new Object[1];
            k(b2, r2[11], b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore, iResolveSize, iArgb, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        l(null, 127 - (ViewConfiguration.getTapTimeout() >> 16), new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        l(null, 127 - TextUtils.indexOf("", "", 0), new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0'));
            int capsMode = 872 - TextUtils.getCapsMode("", 0, 0);
            int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0');
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            k((byte) (-bArr[18]), (byte) (-bArr[12]), (byte) (-bArr[23]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, capsMode, iIndexOf, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char trimmedLength = (char) TextUtils.getTrimmedLength("");
                int bitsPerPixel = 871 - ImageFormat.getBitsPerPixel(0);
                int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                k(bArr2[8], (byte) ($$b & 224), bArr2[24], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength, bitsPerPixel, scrollDefaultDelay, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i6 = ~System.identityHashCode(this);
            int i7 = 649779300 + (((~(i6 | 842932409)) | (-851372284)) * (-160)) + (((~(i6 | (-312658124))) | 842932409) * 160) + 2134972703;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            c2 = 3;
        } else {
            Object[] objArr8 = new Object[1];
            l(null, 127 - TextUtils.getTrimmedLength(""), new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            l(null, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 126, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-2028954497};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getTapTimeout() >> 16), MotionEvent.axisFromString("") + 1189, 33 - KeyEvent.normalizeMetaState(0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 2134972703, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                    int pressedStateDuration = 872 - (ViewConfiguration.getPressedStateDuration() >> 16);
                    int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    k(bArr3[8], (byte) ($$b & 224), bArr3[24], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, pressedStateDuration, maximumFlingVelocity, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Color.argb(0, 0, 0, 0), (ViewConfiguration.getTouchSlop() >> 8) + 1090, 52 - (ViewConfiguration.getLongPressTimeout() >> 16)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c3 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    int i10 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 871;
                    int iAxisFromString = MotionEvent.axisFromString("") + 36;
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    k(bArr4[8], (byte) ($$b & 224), bArr4[24], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c3, i10, iAxisFromString, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    l(null, View.resolveSize(0, 0) + 127, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    l(null, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 127, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                        int i11 = 873 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 35;
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        k((byte) (-bArr5[18]), (byte) (-bArr5[12]), (byte) (-bArr5[23]), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, i11, iMakeMeasureSpec, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cRed = (char) Color.red(0);
                        int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 873;
                        int maxKeyCode = 35 - (KeyEvent.getMaxKeyCode() >> 16);
                        byte b3 = $$a[15];
                        Object[] objArr18 = new Object[1];
                        k(b3, r3[11], b3, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cRed, modifierMetaStateMask, maxKeyCode, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
                    c2 = 3;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i12 = ((int[]) objArr[c2])[0];
        int i13 = ((int[]) objArr[2])[0];
        if (i13 != i12) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i14 = ToggleMessageCompanion + 33;
                IsEnabledMessage = i14 % 128;
                int i15 = i14 % 2;
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i13));
        }
        int i16 = IsEnabledMessage + 111;
        ToggleMessageCompanion = i16 % 128;
        int i17 = i16 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i18 = ((int[]) objArr[0])[0];
        int i19 = ((int[]) objArr[2])[0];
        int i20 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        int i21 = ~iMaxMemory;
        int i22 = i18 + (-849351306) + (((~((-1111521674) | i21)) | (~(1122009083 | iMaxMemory))) * (-831)) + ((~((-1077940225) | iMaxMemory)) * (-1662)) + (((~(iMaxMemory | 1111521673)) | (~(i21 | (-44068860))) | (~(44068859 | iMaxMemory))) * 831);
        int i23 = (i22 << 13) ^ i22;
        int i24 = i23 ^ (i23 >>> 17);
        ((int[]) objArr19[0])[0] = i24 ^ (i24 << 5);
        int i25 = ToggleMessageCompanion + 81;
        IsEnabledMessage = i25 % 128;
        if (i25 % 2 == 0) {
            if (isHidden() || !e()) {
                return;
            }
            D.a().b(this.b, this.c, this.d);
            return;
        }
        isHidden();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Intent a(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Activity activity = getActivity();
        if (activity == null) {
            int i4 = IsEnabledMessage + 113;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 8 / 0;
            }
            return null;
        }
        return WebViewUtils.INSTANCE.createBrowsingIntent(activity.getApplicationContext(), str);
    }

    private void a(AppCompatActivity appCompatActivity) {
        View viewFindViewById;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            viewFindViewById = appCompatActivity.findViewById(R.id.action_bar);
            int i3 = 17 / 0;
            if (viewFindViewById == null) {
                return;
            }
        } else {
            viewFindViewById = appCompatActivity.findViewById(R.id.action_bar);
            if (viewFindViewById == null) {
                return;
            }
        }
        viewFindViewById.setFocusable(true);
        viewFindViewById.setFocusableInTouchMode(true);
        viewFindViewById.requestFocus();
        int i4 = IsEnabledMessage + 41;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private void a(WebView webView) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (RequestInterceptorProvider.getInstance().getRequestHandler() != null) {
            try {
                webView.evaluateJavascript(INTERCEPT_REQUEST_OVERRIDE, null);
                int i4 = IsEnabledMessage + 63;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder("Error loading request intercepting javascript: ");
                sb.append(e);
                B.a(sb.toString());
            }
        }
    }

    private WebChromeClient a() {
        int i = 2 % 2;
        b bVar = new b();
        int i2 = ToggleMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return bVar;
    }

    private boolean b(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = IsEnabledMessage + 3;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        try {
            Intent intentA = a(str);
            if (intentA != null) {
                startActivity(intentA, null);
                return true;
            }
            int i4 = ToggleMessageCompanion + 91;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        } catch (ActivityNotFoundException unused) {
            StringBuilder sb = new StringBuilder("Exception during redirection in WebView:\n");
            sb.append(String.format("No application can handle %s", str));
            B.b(sb.toString());
            Toast.makeText(getActivity().getApplicationContext(), getString(R.string.unable_to_open_web_view_link_no_app), 0).show();
            return false;
        } catch (SecurityException unused2) {
            StringBuilder sb2 = new StringBuilder("Exception during redirection in WebView:\n");
            sb2.append(String.format("SecurityException when starting intent for %s", str));
            B.b(sb2.toString());
            Toast.makeText(getActivity().getApplicationContext(), getString(R.string.unable_to_open_web_view_link_no_app), 0).show();
            return false;
        } catch (URISyntaxException unused3) {
            StringBuilder sb3 = new StringBuilder("Exception during redirection in WebView:\n");
            sb3.append(String.format("Bad URI %s", str));
            B.b(sb3.toString());
            Toast.makeText(getActivity().getApplicationContext(), getString(R.string.unable_to_open_web_view_link_malformed), 0).show();
            return false;
        }
    }

    private WebViewClient b() {
        int i = 2 % 2;
        c cVar = new c();
        int i2 = IsEnabledMessage + 3;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return cVar;
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(bundle);
        int i4 = IsEnabledMessage + 47;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 26 / 0;
        }
    }

    public void setWebViewShown(boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.g = z;
        if (i4 != 0) {
            int i5 = 99 / 0;
        }
        int i6 = i2 + 43;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    boolean e() {
        int i = 2 % 2;
        if (this.b != null && this.c != null && this.d != null) {
            int i2 = ToggleMessageCompanion + 53;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        int i4 = IsEnabledMessage + 101;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private String c() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            this.webRequestBody = null;
            throw null;
        }
        String str = this.webRequestBody;
        this.webRequestBody = null;
        int i4 = i2 + 11;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
