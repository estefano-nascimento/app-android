package br.com.xpinc.mobile.commons.webview.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import br.com.xp.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.webview.R;
import br.com.xpinc.mobile.commons.webview.component.WebView;
import br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest;
import br.com.xpinc.mobile.commons.webview.databinding.WebviewActivityBinding;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import com.appsamurai.storyly.exoplayer2.extractor.text.cea.Cea708Decoder$Cea708CueInfo$$ExternalSyntheticLambda0;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\t\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00158GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\t\u001a\u00020\u001a8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0018\u0010\u001b"}, d2 = {"Lbr/com/xpinc/mobile/commons/webview/presentation/WebViewActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "FlutterError", "ColorUtilsCompanion", "onBackPressed", "Messages_gKt", "IsEnabledMessage", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Lbr/com/xpinc/mobile/commons/webview/presentation/WebViewStatus;", "(Lbr/com/xpinc/mobile/commons/webview/presentation/WebViewStatus;)V", "Lbr/com/xpinc/mobile/commons/webview/presentation/WebViewViewModel;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "ColorUtils", "()Lbr/com/xpinc/mobile/commons/webview/presentation/WebViewViewModel;", "Lbr/com/xpinc/mobile/commons/webview/databinding/WebviewActivityBinding;", "Lbr/com/xpinc/mobile/commons/webview/databinding/WebviewActivityBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WebViewActivity extends BaseMvvmActivity {
    private static char ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] FlutterError;
    private static char[] IsEnabledMessage;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private WebviewActivityBinding FlutterError;
    private final ViewModelDelegate IsEnabledMessageCompanion;
    private static final byte[] $$c = {51, 59, 75, -124};
    private static final int $$d = 79;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {Ascii.EM, -66, 52, -56, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 20;
    private static int ToggleMessageCompanion = 0;
    private static int ToggleMessage = 0;
    private static int Messages_gKt = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r6, int r7, int r8) {
        /*
            int r6 = r6 * 4
            int r0 = 1 - r6
            byte[] r1 = br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity.$$c
            int r8 = r8 * 3
            int r8 = 4 - r8
            int r7 = 120 - r7
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L17
            r7 = r6
            r3 = r8
            r4 = r2
            goto L2a
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L25:
            r3 = r1[r8]
            r5 = r3
            r3 = r8
            r8 = r5
        L2a:
            int r8 = -r8
            int r3 = r3 + 1
            int r7 = r7 + r8
            r8 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity.$$e(short, int, int):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i)) | i9;
        int i11 = (~((~i) | i7 | i4)) | (~(i8 | i3));
        int i12 = i3 + i4 + i5 + (531708263 * i6) + ((-608630064) * i2);
        int i13 = i12 * i12;
        int i14 = (i3 * (-228234701)) + 730857472 + ((-228234701) * i4) + (i9 * (-1010133554)) + (i10 * (-1010133554)) + ((-1010133554) * i11) + ((-1238368256) * i5) + ((-45088768) * i6) + ((-419430400) * i2) + ((-1471938560) * i13);
        int i15 = ((i3 * (-1679524527)) - 150938974) + (i4 * (-1679524527)) + (i9 * 282) + (i10 * 282) + (i11 * 282) + (i5 * (-1679524245)) + (i6 * (-166744051)) + (i2 * 2062148848) + (i13 * (-865337344));
        int i16 = i14 + (i15 * i15 * (-1617166336));
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r7, byte r8, byte r9, java.lang.Object[] r10) {
        /*
            int r7 = r7 + 10
            int r8 = r8 * 3
            int r8 = r8 + 67
            int r9 = r9 * 3
            int r9 = 37 - r9
            byte[] r0 = br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity.$$a
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r7
            r8 = r9
            r4 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L25:
            r3 = r0[r9]
            r6 = r9
            r9 = r8
            r8 = r6
        L2a:
            int r9 = r9 + r3
            int r8 = r8 + 1
            r3 = r4
            r6 = r9
            r9 = r8
            r8 = r6
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity.a(short, byte, byte, java.lang.Object[]):void");
    }

    public WebViewActivity() {
        final WebViewActivity webViewActivity = this;
        this.IsEnabledMessageCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(WebViewViewModel.class), webViewActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 65;
                ColorUtilsCompanion = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    webViewActivity.getVmFactory();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = webViewActivity.getVmFactory();
                int i3 = ColorUtilsCompanion + 109;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return vmFactory;
                }
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 109;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
                int i4 = IsEnabledMessageCompanion + 121;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryColorUtils;
            }
        });
    }

    static {
        WakelockPlusApiCompanion = 1;
        IsEnabledMessageCompanion();
        FlutterError = new KProperty[]{Reflection.property1(new PropertyReference1Impl(WebViewActivity.class, "vm", "getVm()Lbr/com/xpinc/mobile/commons/webview/presentation/WebViewViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = ToggleMessageCompanion + 37;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public final WebViewViewModel ColorUtils() {
        ViewModelDelegate viewModelDelegate;
        WebViewActivity webViewActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            viewModelDelegate = this.IsEnabledMessageCompanion;
            webViewActivity = this;
            kProperty = FlutterError[0];
        } else {
            viewModelDelegate = this.IsEnabledMessageCompanion;
            webViewActivity = this;
            kProperty = FlutterError[0];
        }
        return (WebViewViewModel) viewModelDelegate.FlutterError(webViewActivity, kProperty);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Uri data;
        WebViewActivity webViewActivity = (WebViewActivity) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            super.onCreate(bundle);
            webViewActivity.getLifecycle().addObserver(webViewActivity.ColorUtils());
            WebviewActivityBinding webviewActivityBinding = (WebviewActivityBinding) DataBindingUtil.setContentView(webViewActivity, R.layout.ColorUtilsCompanion);
            webViewActivity.FlutterError = webviewActivityBinding;
            if (webviewActivityBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = Messages_gKt + 125;
                ToggleMessage = i3 % 128;
                int i4 = i3 % 2;
                webviewActivityBinding = null;
            }
            webviewActivityBinding.setLifecycleOwner(webViewActivity);
            webViewActivity.FlutterError();
            webViewActivity.IsEnabledMessage();
            WebViewViewModel webViewViewModelColorUtils = webViewActivity.ColorUtils();
            Intent intent = webViewActivity.getIntent();
            if (intent != null) {
                int i5 = Messages_gKt + 5;
                ToggleMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    intent.getData();
                    obj.hashCode();
                    throw null;
                }
                data = intent.getData();
            } else {
                data = null;
            }
            webViewViewModelColorUtils.IsEnabledMessageCompanion(data);
            return null;
        }
        super.onCreate(bundle);
        webViewActivity.getLifecycle().addObserver(webViewActivity.ColorUtils());
        webViewActivity.FlutterError = (WebviewActivityBinding) DataBindingUtil.setContentView(webViewActivity, R.layout.ColorUtilsCompanion);
        throw null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        ToggleMessage = i2 % 128;
        WebviewActivityBinding webviewActivityBinding = null;
        if (i2 % 2 == 0) {
            FlutterError(Cea708Decoder$Cea708CueInfo$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SafeObserver.ColorUtils(), new Object[]{this}, 616320404, -616320403, Cea708Decoder$Cea708CueInfo$$ExternalSyntheticLambda0.ColorUtilsCompanion(), Cea708Decoder$Cea708CueInfo$$ExternalSyntheticLambda0.ColorUtilsCompanion());
            Messages_gKt();
            WebviewActivityBinding webviewActivityBinding2 = this.FlutterError;
            if (webviewActivityBinding2 == null) {
                int i3 = Messages_gKt + 119;
                ToggleMessage = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                webviewActivityBinding = webviewActivityBinding2;
            }
            webviewActivityBinding.ColorUtils.setRetryClickListener(new SomaXpErrorView.RetryClickListener() { // from class: br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity$setupComponents$1
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // br.com.xpinc.mobile.soma.error.SomaXpErrorView.RetryClickListener
                public final void IsEnabledMessageCompanion() {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessage + 103;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    this.ColorUtilsCompanion.ColorUtils().Messages_gKt();
                    int i8 = ColorUtils + 27;
                    IsEnabledMessage = i8 % 128;
                    if (i8 % 2 == 0) {
                        int i9 = 44 / 0;
                    }
                }
            });
            return;
        }
        FlutterError(Cea708Decoder$Cea708CueInfo$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SafeObserver.ColorUtils(), new Object[]{this}, 616320404, -616320403, Cea708Decoder$Cea708CueInfo$$ExternalSyntheticLambda0.ColorUtilsCompanion(), Cea708Decoder$Cea708CueInfo$$ExternalSyntheticLambda0.ColorUtilsCompanion());
        Messages_gKt();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(WebViewActivity webViewActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(webViewActivity, "");
        webViewActivity.onBackPressed();
        int i4 = Messages_gKt + 11;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ColorUtils(WebViewActivity webViewActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(webViewActivity, "");
        webViewActivity.finish();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 105;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final WebViewActivity webViewActivity = (WebViewActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        WebviewActivityBinding webviewActivityBinding = webViewActivity.FlutterError;
        if (webviewActivityBinding == null) {
            int i5 = i3 + 35;
            ToggleMessage = i5 % 128;
            if (i5 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            webviewActivityBinding = null;
        }
        SomaToolbar somaToolbar = webviewActivityBinding.IsEnabledMessage;
        webViewActivity.setSupportActionBar(somaToolbar);
        SomaToolbar.setBackEnabled$default(somaToolbar, webViewActivity, true, null, 4, null);
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 111;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                WebViewActivity.IsEnabledMessage(this.ColorUtils, view);
                int i9 = IsEnabledMessageCompanion + 125;
                FlutterError = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = 14 / 0;
                }
            }
        });
        somaToolbar.setRightActionIcon(ContextCompat.getDrawable(webViewActivity, R.drawable.ColorUtils), new Function0() { // from class: br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 49;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                Unit unitFlutterError = WebViewActivity.FlutterError(this.ColorUtils);
                int i9 = IsEnabledMessage + 35;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 52 / 0;
                }
                return unitFlutterError;
            }
        });
        webViewActivity.setTitle("Sample WebView");
        return null;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        WebviewActivityBinding webviewActivityBinding = this.FlutterError;
        WebviewActivityBinding webviewActivityBinding2 = null;
        if (webviewActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessage + 99;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            webviewActivityBinding = null;
        }
        if (!webviewActivityBinding.IsEnabledMessageCompanion.canGoBack()) {
            super.onBackPressed();
            return;
        }
        WebviewActivityBinding webviewActivityBinding3 = this.FlutterError;
        if (webviewActivityBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            webviewActivityBinding2 = webviewActivityBinding3;
        }
        webviewActivityBinding2.IsEnabledMessageCompanion.goBack();
        int i6 = Messages_gKt + 71;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    private static final Unit Messages_gKt(WebViewActivity webViewActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(webViewActivity, "");
        webViewActivity.ColorUtils().FlutterError();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 11;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ToggleMessageCompanion(WebViewActivity webViewActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(webViewActivity, "");
            webViewActivity.ColorUtils().IsEnabledMessage();
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(webViewActivity, "");
        webViewActivity.ColorUtils().IsEnabledMessage();
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 19;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final Unit FlutterError(WebViewActivity webViewActivity, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(webViewActivity, "");
            Intrinsics.checkNotNullParameter(th, "");
            webViewActivity.ColorUtils().IsEnabledMessage();
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(webViewActivity, "");
        Intrinsics.checkNotNullParameter(th, "");
        webViewActivity.ColorUtils().IsEnabledMessage();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 93;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        WebviewActivityBinding webviewActivityBinding = this.FlutterError;
        if (webviewActivityBinding == null) {
            int i5 = i3 + 59;
            Messages_gKt = i5 % 128;
            Object obj = null;
            if (i5 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            webviewActivityBinding = null;
        }
        WebView webView = webviewActivityBinding.IsEnabledMessageCompanion;
        webView.setFinishLoading(new Function0() { // from class: br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitIsEnabledMessage;
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 101;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    unitIsEnabledMessage = WebViewActivity.IsEnabledMessage(this.FlutterError);
                    int i8 = 93 / 0;
                } else {
                    unitIsEnabledMessage = WebViewActivity.IsEnabledMessage(this.FlutterError);
                }
                int i9 = ColorUtils + 79;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 20 / 0;
                }
                return unitIsEnabledMessage;
            }
        });
        webView.setWebViewError(new Function1() { // from class: br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 85;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                WebViewActivity webViewActivity = this.ColorUtils;
                if (i8 != 0) {
                    return WebViewActivity.ColorUtilsCompanion(webViewActivity);
                }
                Unit unitColorUtilsCompanion = WebViewActivity.ColorUtilsCompanion(webViewActivity);
                int i9 = 17 / 0;
                return unitColorUtilsCompanion;
            }
        });
        webView.setOnError(new Function1() { // from class: br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 15;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                Unit unit = (Unit) WebViewActivity.FlutterError(SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), new Object[]{this.FlutterError, (Throwable) obj2}, -198611828, 198611828, SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
                int i9 = ColorUtils + 39;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 67 / 0;
                }
                return unit;
            }
        });
        int i6 = Messages_gKt + 67;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtilsCompanion(br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity r3, br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity.ToggleMessage
            int r1 = r1 + 19
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity.Messages_gKt = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xpinc.mobile.commons.webview.databinding.WebviewActivityBinding r3 = r3.FlutterError
            r1 = 81
            int r1 = r1 / 0
            if (r3 != 0) goto L30
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xpinc.mobile.commons.webview.databinding.WebviewActivityBinding r3 = r3.FlutterError
            if (r3 != 0) goto L30
        L23:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            int r3 = br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity.Messages_gKt
            int r3 = r3 + 39
            int r1 = r3 % 128
            br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity.ToggleMessage = r1
            int r3 = r3 % r0
            r3 = 0
        L30:
            br.com.xpinc.mobile.commons.webview.component.WebView r3 = r3.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r3.setWebViewContent(r4)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity.ColorUtilsCompanion(br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity, br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest):kotlin.Unit");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        WebViewActivity webViewActivity = (WebViewActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(webViewActivity, "");
        webViewActivity.setTitle(str);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 31;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        WebViewActivity webViewActivity = this;
        ColorUtils().ColorUtils().observe(webViewActivity, new br.com.xpinc.mobile.commons.livedata.SafeObserver(new Function1() { // from class: br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                WebViewActivity webViewActivity2 = this.ColorUtilsCompanion;
                WebViewRequest webViewRequest = (WebViewRequest) obj;
                if (i4 == 0) {
                    return WebViewActivity.IsEnabledMessageCompanion(webViewActivity2, webViewRequest);
                }
                WebViewActivity.IsEnabledMessageCompanion(webViewActivity2, webViewRequest);
                throw null;
            }
        }));
        ColorUtils().ColorUtilsCompanion().observe(webViewActivity, new br.com.xpinc.mobile.commons.livedata.SafeObserver(new Function1() { // from class: br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 85;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                Unit unit = (Unit) WebViewActivity.FlutterError(SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), new Object[]{this.FlutterError, (String) obj}, 781881895, -781881891, SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
                int i4 = ColorUtilsCompanion + 11;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        }));
        ColorUtils().IsEnabledMessageCompanion().observe(webViewActivity, new br.com.xpinc.mobile.commons.livedata.SafeObserver(new Function1() { // from class: br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 35;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = WebViewActivity.IsEnabledMessage(this.ColorUtils, (WebViewStatus) obj);
                int i5 = IsEnabledMessageCompanion + 35;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 62 / 0;
                }
                return unitIsEnabledMessage;
            }
        }));
        int i2 = ToggleMessage + 35;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(WebViewActivity webViewActivity, WebViewStatus webViewStatus) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(webViewActivity, "");
            Intrinsics.checkNotNull(webViewStatus);
            webViewActivity.FlutterError(webViewStatus);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(webViewActivity, "");
        Intrinsics.checkNotNull(webViewStatus);
        webViewActivity.FlutterError(webViewStatus);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(item, "");
            item.getItemId();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            finish();
        }
        boolean zOnOptionsItemSelected = super.onOptionsItemSelected(item);
        int i3 = ToggleMessage + 99;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return zOnOptionsItemSelected;
        }
        throw null;
    }

    private final void FlutterError(WebViewStatus p0) {
        int i;
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 101;
        ToggleMessage = i3 % 128;
        WebviewActivityBinding webviewActivityBinding = null;
        if (i3 % 2 == 0 ? (i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()]) == 1 : (i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()]) == 0) {
            WebviewActivityBinding webviewActivityBinding2 = this.FlutterError;
            if (webviewActivityBinding2 == null) {
                int i4 = Messages_gKt + 25;
                ToggleMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                webviewActivityBinding2 = null;
            }
            webviewActivityBinding2.FlutterError.animate().alpha(1.0f).start();
            WebviewActivityBinding webviewActivityBinding3 = this.FlutterError;
            if (webviewActivityBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                webviewActivityBinding3 = null;
            }
            webviewActivityBinding3.IsEnabledMessageCompanion.animate().alpha(0.0f).start();
            WebviewActivityBinding webviewActivityBinding4 = this.FlutterError;
            if (webviewActivityBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = ToggleMessage + 105;
                Messages_gKt = i5 % 128;
                int i6 = i5 % 2;
            } else {
                webviewActivityBinding = webviewActivityBinding4;
            }
            SomaXpErrorView somaXpErrorView = webviewActivityBinding.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaXpErrorView, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaXpErrorView);
            return;
        }
        int i7 = ToggleMessage;
        int i8 = i7 + 21;
        int i9 = i8 % 128;
        Messages_gKt = i9;
        if (i8 % 2 != 0 ? i == 2 : i == 2) {
            WebviewActivityBinding webviewActivityBinding5 = this.FlutterError;
            if (webviewActivityBinding5 == null) {
                int i10 = i7 + 125;
                Messages_gKt = i10 % 128;
                int i11 = i10 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                webviewActivityBinding5 = null;
            }
            webviewActivityBinding5.FlutterError.animate().alpha(0.0f).start();
            WebviewActivityBinding webviewActivityBinding6 = this.FlutterError;
            if (webviewActivityBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i12 = Messages_gKt + 125;
                ToggleMessage = i12 % 128;
                if (i12 % 2 != 0) {
                    int i13 = 3 % 3;
                }
                webviewActivityBinding6 = null;
            }
            webviewActivityBinding6.IsEnabledMessageCompanion.animate().alpha(1.0f).start();
            WebviewActivityBinding webviewActivityBinding7 = this.FlutterError;
            if (webviewActivityBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                webviewActivityBinding = webviewActivityBinding7;
            }
            SomaXpErrorView somaXpErrorView2 = webviewActivityBinding.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaXpErrorView2, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaXpErrorView2);
            return;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        int i14 = i9 + 41;
        ToggleMessage = i14 % 128;
        if (i14 % 2 != 0) {
            throw null;
        }
        WebviewActivityBinding webviewActivityBinding8 = this.FlutterError;
        if (webviewActivityBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            webviewActivityBinding8 = null;
        }
        webviewActivityBinding8.FlutterError.animate().alpha(0.0f).start();
        WebviewActivityBinding webviewActivityBinding9 = this.FlutterError;
        if (webviewActivityBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            webviewActivityBinding9 = null;
        }
        webviewActivityBinding9.IsEnabledMessageCompanion.animate().alpha(0.0f).start();
        WebviewActivityBinding webviewActivityBinding10 = this.FlutterError;
        if (webviewActivityBinding10 == null) {
            int i15 = ToggleMessage + 9;
            Messages_gKt = i15 % 128;
            int i16 = i15 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            webviewActivityBinding = webviewActivityBinding10;
        }
        SomaXpErrorView somaXpErrorView3 = webviewActivityBinding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaXpErrorView3, "");
        ViewExtentionKt.FlutterError(somaXpErrorView3);
    }

    /* JADX INFO: renamed from: br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/webview/presentation/WebViewActivity$Companion_;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static void b(byte b, char[] cArr, int i, Object[] objArr) throws Throwable {
        int i2;
        int i3 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0 wakelockPlusApiCompanionExternalSyntheticLambda0 = new WakelockPlusApiCompanionExternalSyntheticLambda0();
        char[] cArr2 = IsEnabledMessage;
        int i4 = 64822;
        long j = 0;
        if (cArr2 != null) {
            int i5 = $10 + 125;
            $11 = i5 % 128;
            int i6 = i5 % 2;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i7 = 0;
            while (i7 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i7])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(115803413);
                    if (objColorUtils == null) {
                        byte b2 = (byte) 0;
                        byte b3 = (byte) (b2 + 1);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.uptimeMillis() > j ? 1 : (SystemClock.uptimeMillis() == j ? 0 : -1)) + i4), (ViewConfiguration.getLongPressTimeout() >> 16) + 1221, 26 - (ViewConfiguration.getEdgeSlop() >> 16), -44787503, false, $$e(b2, b3, (byte) (b3 - 1)), new Class[]{Integer.TYPE});
                    }
                    cArr3[i7] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i7++;
                    i4 = 64822;
                    j = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        try {
            Object[] objArr3 = {Integer.valueOf(ColorUtilsCompanion)};
            Object objColorUtils2 = ICustomTabsService.ColorUtils(115803413);
            if (objColorUtils2 == null) {
                byte b4 = (byte) 0;
                byte b5 = (byte) (b4 + 1);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (64822 - TextUtils.indexOf((CharSequence) "", '0', 0)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1221, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 26, -44787503, false, $$e(b4, b5, (byte) (b5 - 1)), new Class[]{Integer.TYPE});
            }
            char cCharValue = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
            char[] cArr4 = new char[i];
            if (i % 2 != 0) {
                i2 = i - 1;
                cArr4[i2] = (char) (cArr[i2] - b);
            } else {
                i2 = i;
            }
            if (i2 > 1) {
                wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion = 0;
                while (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion < i2) {
                    wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion];
                    wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1];
                    if (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError == wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage) {
                        int i8 = $11 + 89;
                        $10 = i8 % 128;
                        int i9 = i8 % 2;
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError - b);
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage - b);
                    } else {
                        Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(870301042);
                        if (objColorUtils3 == null) {
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), 132 - (ViewConfiguration.getLongPressTimeout() >> 16), ExpandableListView.getPackedPositionType(0L) + 24, -932437834, false, "v", new Class[]{Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class});
                        }
                        if (((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue() == wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion) {
                            Object[] objArr5 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                            Object objColorUtils4 = ICustomTabsService.ColorUtils(-884257853);
                            if (objColorUtils4 == null) {
                                byte b6 = (byte) 0;
                                byte b7 = b6;
                                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.myTid() >> 22) + 19931), 400 - (ViewConfiguration.getWindowTouchSlop() >> 8), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 29, 821614087, false, $$e(b6, b7, b7), new Class[]{Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Integer.TYPE, Object.class});
                            }
                            int iIntValue = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                            int i10 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[iIntValue];
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i10];
                        } else if (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion == wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                            int i11 = $10 + 67;
                            $11 = i11 % 128;
                            int i12 = i11 % 2;
                            wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion + cCharValue) - 1) % cCharValue;
                            wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion + cCharValue) - 1) % cCharValue;
                            int i13 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                            int i14 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[i13];
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i14];
                        } else {
                            int i15 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                            int i16 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[i15];
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i16];
                        }
                    }
                    wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion += 2;
                }
            }
            int i17 = 0;
            while (i17 < i) {
                int i18 = $10 + 45;
                $11 = i18 % 128;
                if (i18 % 2 == 0) {
                    cArr4[i17] = (char) (cArr4[i17] ^ 7650);
                } else {
                    cArr4[i17] = (char) (cArr4[i17] ^ 13722);
                    i17++;
                }
            }
            objArr[0] = new String(cArr4);
        } catch (Throwable th2) {
            Throwable cause2 = th2.getCause();
            if (cause2 == null) {
                throw th2;
            }
            throw cause2;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
            int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 872;
            int scrollBarFadeDuration = 35 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[23]), (byte) (-bArr[18]), (byte) (-bArr[34]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, keyRepeatTimeout, scrollBarFadeDuration, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_sym_shortcut_label).substring(0, 4).length() + 89), new char[]{'\f', 24, 5, '\t', 1, 21, '\b', 4, 22, 1, 1, '\b', 22, 0, 19, 15, '\f', 15, 11, 23, 20, '\n'}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((byte) (43 - (ViewConfiguration.getScrollBarSize() >> 8)), new char[]{18, 14, '\n', '\f', 4, 17, 5, 4, 24, 19, 18, 23, 15, 11, 13866}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cArgb = (char) Color.argb(0, 0, 0, 0);
            int i4 = 873 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
            int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 35;
            byte b = $$a[15];
            Object[] objArr5 = new Object[1];
            a(b, b, r12[22], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cArgb, i4, iNormalizeMetaState, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char offsetBefore = (char) TextUtils.getOffsetBefore("", 0);
                int iGreen = 872 - Color.green(0);
                int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0');
                Object[] objArr6 = new Object[1];
                a((byte) (-$$a[18]), r2[8], r2[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore, iGreen, iIndexOf, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i7 = 445247396 + (((-1109321337) | iIdentityHashCode) * 376) + (((~((~iIdentityHashCode) | 23659510)) | (-1132455935)) * (-376)) + (((~(iIdentityHashCode | (-23659511))) | 1131931022) * 376) + 673753640;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b((byte) (123 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), new char[]{4, 19, '\t', '\f', '\b', 18, '\f', 24, 2, 4, 5, 21, 3, 17, 15, 14}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(8) - 89, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.face_prompt_message).substring(0, 4).length() + 117), new char[]{19, 6, 17, 24, 19, 17, 15, 23, '\r', '\n', 3, 0, 16, 22, 14, 24}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {840302509};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), 1187 - TextUtils.lastIndexOf("", '0'), 33 - ((Process.getThreadPriority(0) + 20) >> 6), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 673753640, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                    int keyRepeatTimeout2 = 872 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int iRgb = (-16777181) - Color.rgb(0, 0, 0);
                    Object[] objArr12 = new Object[1];
                    a((byte) (-$$a[18]), r11[8], r11[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(jumpTapTimeout, keyRepeatTimeout2, iRgb, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.indexOf("", ""), 1090 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), TextUtils.lastIndexOf("", '0', 0) + 53), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cResolveSize = (char) View.resolveSize(0, 0);
                    int i10 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 871;
                    int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 35;
                    Object[] objArr13 = new Object[1];
                    a((byte) (-$$a[18]), r9[8], r9[15], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, i10, pressedStateDuration, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((byte) (93 - ((Process.getThreadPriority(0) + 20) >> 6)), new char[]{'\f', 24, 5, '\t', 1, 21, '\b', 4, 22, 1, 1, '\b', 22, 0, 19, 15, '\f', 15, 11, 23, 20, '\n'}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(15) - 62), new char[]{18, 14, '\n', '\f', 4, 17, 5, 4, 24, 19, 18, 23, 15, 11, 13866}, TextUtils.lastIndexOf("", '0') + 16, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        int iIndexOf2 = 871 - TextUtils.indexOf((CharSequence) "", '0');
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 36;
                        byte b2 = $$a[15];
                        Object[] objArr16 = new Object[1];
                        a(b2, b2, r11[22], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), iIndexOf2, packedPositionChild, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char defaultSize = (char) View.getDefaultSize(0, 0);
                        int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 872;
                        int iLastIndexOf = 34 - TextUtils.lastIndexOf("", '0', 0);
                        byte[] bArr2 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr2[23]), (byte) (-bArr2[18]), (byte) (-bArr2[34]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(defaultSize, maximumDrawingCacheSize, iLastIndexOf, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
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
        int i11 = ((int[]) objArr[3])[0];
        int i12 = ((int[]) objArr[2])[0];
        if (i12 == i11) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i13 = ((int[]) objArr[0])[0];
            int i14 = ((int[]) objArr[2])[0];
            int i15 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i16 = ~iIdentityHashCode2;
            int i17 = i13 + (-1595441432) + (((~((-803081148) | i16)) | 352509385) * 519) + (((~(i16 | (-719061555))) | (~(1071570939 | iIdentityHashCode2))) * AppToAppConstants.ERROR_AUTH_CODE_MAX_TRY_REACHED) + (((~(iIdentityHashCode2 | 352509385)) | 803081147) * 519);
            int i18 = (i17 << 13) ^ i17;
            int i19 = i18 ^ (i18 >>> 17);
            ((int[]) objArr18[0])[0] = i19 ^ (i19 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i20 = 0;
            while (i20 < strArr3.length) {
                int i21 = Messages_gKt + 67;
                ToggleMessage = i21 % 128;
                int i22 = i21 % 2;
                arrayList.add(strArr3[i20]);
                i20++;
                int i23 = ToggleMessage + 21;
                Messages_gKt = i23 % 128;
                int i24 = i23 % 2;
            }
        }
        Toast.makeText((Context) null, i12 / (((i12 - 1) * i12) % 2), 0).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i25 = ((int[]) objArr[0])[0];
        int i26 = ((int[]) objArr[2])[0];
        int i27 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        int i28 = i25 + (-138618928) + (((-1573233) | iElapsedRealtime) * (-627)) + (((~((-1130887180) | iElapsedRealtime)) | 24703353) * (-627)) + (((~(iElapsedRealtime | 24703353)) | (~((~iElapsedRealtime) | 1130887179))) * 627);
        int i29 = (i28 << 13) ^ i28;
        int i30 = i29 ^ (i29 >>> 17);
        ((int[]) objArr19[0])[0] = i30 ^ (i30 << 5);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        WebViewActivity webViewActivity = (WebViewActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), new Object[]{webViewActivity, str}, 827190000, -827189998, SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
        int i4 = ToggleMessage + 95;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        WebViewActivity webViewActivity = (WebViewActivity) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(webViewActivity, th);
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        int i5 = ToggleMessage + 9;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return unitFlutterError;
    }

    static void IsEnabledMessageCompanion() {
        IsEnabledMessage = new char[]{20850, 20807, 20819, 20750, 20808, 20811, 20851, 20822, 20818, 20804, 20813, 20816, 20840, 20812, 20801, 20803, 20809, 20835, 20820, 20805, 20825, 20815, 20814, 20848, 20810};
        ColorUtilsCompanion = (char) 25791;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ToggleMessage + 47;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = Messages_gKt + 109;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onStart();
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessage + 91;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        FlutterError(SafeObserver.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_hour_selection).substring(0, 5).codePointAt(4) - 1002727490, new Object[]{this, p0}, 1608574118, -1608574115, Cea708Decoder$Cea708CueInfo$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SafeObserver.ColorUtils());
    }

    private final void ColorUtilsCompanion() {
        FlutterError(Cea708Decoder$Cea708CueInfo$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SafeObserver.ColorUtils(), new Object[]{this}, 616320404, -616320403, Cea708Decoder$Cea708CueInfo$$ExternalSyntheticLambda0.ColorUtilsCompanion(), Cea708Decoder$Cea708CueInfo$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    private static final Unit ColorUtils(WebViewActivity webViewActivity, String str) {
        return (Unit) FlutterError(SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), new Object[]{webViewActivity, str}, 827190000, -827189998, SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
    }

    private static /* synthetic */ void FlutterError(WebViewActivity webViewActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(webViewActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 11;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WebViewActivity webViewActivity, Throwable th) {
        return (Unit) FlutterError(SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), new Object[]{webViewActivity, th}, -198611828, 198611828, SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WebViewActivity webViewActivity, WebViewRequest webViewRequest) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(webViewActivity, webViewRequest);
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(webViewActivity, webViewRequest);
        int i3 = ToggleMessage + 71;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(WebViewActivity webViewActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(webViewActivity);
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(webViewActivity);
        int i3 = Messages_gKt + 11;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unitColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(WebViewActivity webViewActivity, String str) {
        return (Unit) FlutterError(SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), new Object[]{webViewActivity, str}, 781881895, -781881891, SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessage(WebViewActivity webViewActivity, WebViewStatus webViewStatus) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(webViewActivity, webViewStatus);
        int i4 = ToggleMessage + 45;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WebViewActivity webViewActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(webViewActivity);
        int i4 = ToggleMessage + 97;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessageCompanion;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[WebViewStatus.values().length];
            try {
                iArr[WebViewStatus.IsEnabledMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WebViewStatus.ColorUtilsCompanion.ordinal()] = 2;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WebViewStatus.IsEnabledMessageCompanion.ordinal()] = 3;
                int i2 = IsEnabledMessage + 27;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 5 % 2;
                } else {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i5 = IsEnabledMessage + 43;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(WebViewActivity webViewActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(webViewActivity);
        int i4 = ToggleMessage + 7;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitMessages_gKt;
    }

    public static /* synthetic */ void IsEnabledMessage(WebViewActivity webViewActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(webViewActivity, view);
        if (i3 == 0) {
            throw null;
        }
    }
}
