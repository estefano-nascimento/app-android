package br.com.xpinc.stock.analysis.watchlist.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda10;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.extensions.FragmentManagerExtensionsKt;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.stock.analysis.watchlist.R;
import br.com.xpinc.stock.analysis.watchlist.databinding.WatchlistActivityBinding;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment;
import br.com.xpinc.stock.commons.navigation.flutter.StocksFlutterRoutes;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.toolbar.SomaToolbar;
import io.ktor.client.request.BuildersKt$post$$inlined$request$5;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0010R\"\u0010\u0013\u001a\u00020\u00128\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/presentation/StockAnalysisWatchlistActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ColorUtilsCompanion", "onBackPressed", "IsEnabledMessage", "Lbr/com/xpinc/stock/analysis/watchlist/databinding/WatchlistActivityBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/analysis/watchlist/databinding/WatchlistActivityBinding;", "ColorUtils", "()Lbr/com/xpinc/stock/analysis/watchlist/databinding/WatchlistActivityBinding;", "FlutterError", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "remoteConfig", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "getRemoteConfig", "()Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "setRemoteConfig", "(Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "flutterCrossingManager", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "getFlutterCrossingManager", "()Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "setFlutterCrossingManager", "(Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;)V", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAnalysisWatchlistActivity extends BaseMvvmActivity {
    private static int ColorUtils;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private WatchlistActivityBinding ColorUtils;

    @Inject
    public FlutterCrossingManager flutterCrossingManager;

    @Inject
    public RemoteConfigRepository remoteConfig;
    private static final byte[] $$c = {66, -19, -32, -78};
    private static final int $$d = 223;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {97, Ascii.DC4, Ascii.DC2, -95, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 186;
    private static int FlutterError = 0;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r6, byte r7, short r8) {
        /*
            byte[] r0 = br.com.xpinc.stock.analysis.watchlist.presentation.StockAnalysisWatchlistActivity.$$c
            int r8 = r8 * 3
            int r8 = 70 - r8
            int r7 = r7 * 2
            int r7 = 3 - r7
            int r6 = r6 * 2
            int r6 = 1 - r6
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r8
            r4 = r2
            r8 = r6
            goto L29
        L17:
            r3 = r2
        L18:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            int r7 = r7 + 1
            if (r4 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L27:
            r3 = r0[r7]
        L29:
            int r8 = r8 + r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.presentation.StockAnalysisWatchlistActivity.$$e(int, byte, short):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i2) | i | i3);
        int i8 = ~((~i) | i2);
        int i9 = ~i3;
        int i10 = i8 | (~(i9 | i2));
        int i11 = ~(i9 | i);
        int i12 = i2 + i + i6 + ((-1568348280) * i5) + (1617068012 * i4);
        int i13 = i12 * i12;
        int i14 = (((-430874860) * i2) - 739508224) + (1544986862 * i) + (i7 * 987930861) + ((-987930861) * i10) + (987930861 * i11) + (557056000 * i6) + ((-1885339648) * i5) + (1743781888 * i4) + (858456064 * i13);
        int i15 = (i2 * (-973781596)) + 539565670 + (i * (-973779706)) + (i7 * 945) + (i10 * (-945)) + (i11 * 945) + (i6 * (-973780651)) + (i5 * 424585256) + (i4 * 537576796) + (i13 * 1078394880);
        return i14 + ((i15 * i15) * 192741376) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 67
            int r8 = r8 * 3
            int r8 = r8 + 4
            byte[] r0 = br.com.xpinc.stock.analysis.watchlist.presentation.StockAnalysisWatchlistActivity.$$a
            int r1 = r6 + 10
            byte[] r1 = new byte[r1]
            int r6 = r6 + 9
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r8
            r4 = r2
            goto L2c
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L26:
            r3 = r0[r8]
            r5 = r8
            r8 = r7
            r7 = r3
            r3 = r5
        L2c:
            int r7 = r7 + r8
            int r8 = r3 + 1
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.presentation.StockAnalysisWatchlistActivity.a(byte, byte, short, java.lang.Object[]):void");
    }

    private final WatchlistActivityBinding IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNull(this.ColorUtils);
            throw null;
        }
        WatchlistActivityBinding watchlistActivityBinding = this.ColorUtils;
        Intrinsics.checkNotNull(watchlistActivityBinding);
        return watchlistActivityBinding;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r2 = r2 + 113;
        br.com.xpinc.stock.analysis.watchlist.presentation.StockAnalysisWatchlistActivity.ColorUtilsCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository getRemoteConfig() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.presentation.StockAnalysisWatchlistActivity.ColorUtilsCompanion
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.presentation.StockAnalysisWatchlistActivity.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r1 = r4.remoteConfig
            r3 = 95
            int r3 = r3 / 0
            if (r1 == 0) goto L23
            goto L1b
        L17:
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r1 = r4.remoteConfig
            if (r1 == 0) goto L23
        L1b:
            int r2 = r2 + 113
            int r3 = r2 % 128
            br.com.xpinc.stock.analysis.watchlist.presentation.StockAnalysisWatchlistActivity.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            return r1
        L23:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.presentation.StockAnalysisWatchlistActivity.getRemoteConfig():br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository");
    }

    public final FlutterCrossingManager getFlutterCrossingManager() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        FlutterCrossingManager flutterCrossingManager = this.flutterCrossingManager;
        if (flutterCrossingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i3 + 125;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return flutterCrossingManager;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        if (!getRemoteConfig().IsEnabledMessage("stocks_show_flutter_watchlist")) {
            this.ColorUtils = WatchlistActivityBinding.ColorUtils(getLayoutInflater());
            setContentView(IsEnabledMessageCompanion().ColorUtilsCompanion());
            ColorUtilsCompanion();
            IsEnabledMessage();
            int i4 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        FlutterCrossingManager.DefaultImpls.crossToFlutter$default(getFlutterCrossingManager(), this, StocksFlutterRoutes.StocksWatchList.INSTANCE.FlutterError(), false, 4, null);
        finish();
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        SomaToolbar somaToolbar = IsEnabledMessageCompanion().IsEnabledMessage;
        Intrinsics.checkNotNull(somaToolbar);
        String string = getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaToolbarExtensionsKt.FlutterError(somaToolbar, this, string, false, 4);
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.presentation.StockAnalysisWatchlistActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 47;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockAnalysisWatchlistActivity.ColorUtilsCompanion(this.IsEnabledMessage, view);
                int i5 = ColorUtilsCompanion + 105;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(StockAnalysisWatchlistActivity stockAnalysisWatchlistActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockAnalysisWatchlistActivity, "");
        stockAnalysisWatchlistActivity.onBackPressed();
        int i4 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        setResult(-1);
        super.onBackPressed();
        int i4 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WatchlistFragment.Companion companion = WatchlistFragment.INSTANCE;
        WatchlistFragment watchlistFragmentColorUtilsCompanion = WatchlistFragment.Companion.ColorUtilsCompanion();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        FragmentManagerExtensionsKt.ColorUtilsCompanion(supportFragmentManager, IsEnabledMessageCompanion().ColorUtils.getId(), watchlistFragmentColorUtilsCompanion, "");
        int i4 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.analysis.watchlist.presentation.StockAnalysisWatchlistActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/presentation/StockAnalysisWatchlistActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public static Intent ColorUtilsCompanion(Context p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = new Intent(p0, (Class<?>) StockAnalysisWatchlistActivity.class);
            intent.putExtra("PRE_SELECTED_WATCHLIST", p1);
            int i2 = FlutterError + 123;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(int r20, boolean r21, int r22, int r23, char[] r24, java.lang.Object[] r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.presentation.StockAnalysisWatchlistActivity.b(int, boolean, int, int, char[], java.lang.Object[]):void");
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
            int iBlue = 872 - Color.blue(0);
            int iRed = 35 - Color.red(0);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[23]), (byte) (-bArr[18]), bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(capsMode, iBlue, iRed, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_year_picker_pane_title).substring(1, 2).length() + 21, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_scroll_to_earlier_years).substring(6, 8).codePointAt(1) + PaymentManager.ERROR_MAKING_SHEET_FAILED, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.preference_copied).substring(0, 11).length() + 286, new char[]{'\b', 65534, 11, 1, 15, '\f', 6, 1, 65483, '\f', 16, 65483, 65520, 22, 16, 17, 2, '\n', 65504, '\t', '\f', 0}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 3, false, ((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.SI, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(10) + 190, new char[]{5, 65530, '\t', '\f', 65534, 65533, 65515, 65534, 65530, 5, '\r', 2, 6, 65534, 65534}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) TextUtils.indexOf("", "", 0, 0);
            int i2 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 871;
            int i3 = 35 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            byte b = $$a[15];
            byte b2 = b;
            Object[] objArr5 = new Object[1];
            a(b, b2, (byte) (b2 | 8), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i2, i3, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                int edgeSlop = 872 - (ViewConfiguration.getEdgeSlop() >> 16);
                int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a((byte) (-bArr2[18]), bArr2[8], (byte) (-bArr2[34]), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, edgeSlop, scrollBarSize, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().orientation;
            int i7 = 1287145788 + (((~(1054926847 | i6)) | 100663685) * (-756)) + (((~i6) | 1054926847) * 756) + 528850386;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_share_sheet_screenshot_via).substring(13, 14).length() + 3, KeyEvent.normalizeMetaState(0) + 296, new char[]{65535, 20, 65535, '\b', 11, 3, 18, 17, 23, 65521, 65484, 5, '\f', 65535, '\n', 65484}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_headline_description).substring(2, 3).length() + 11, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_failed).substring(8, 9).length() + 299, new char[]{14, 3, 14, 19, 65506, 65531, '\r', 2, 65501, '\t', 65534, 65535, 3, 65534, 65535, '\b'}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-1443299457};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) View.resolveSizeAndState(0, 0, 0), View.MeasureSpec.makeMeasureSpec(0, 0) + 1188, 33 - (Process.myTid() >> 22), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 528850386, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cIndexOf2 = (char) TextUtils.indexOf("", "", 0);
                    int iRgb = (-16776344) - Color.rgb(0, 0, 0);
                    int i10 = 35 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a((byte) (-bArr3[18]), bArr3[8], (byte) (-bArr3[34]), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, iRgb, i10, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), (ViewConfiguration.getTouchSlop() >> 8) + 1090, View.getDefaultSize(0, 0) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1);
                    int iMyTid = 872 - (Process.myTid() >> 22);
                    int capsMode2 = TextUtils.getCapsMode("", 0, 0) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a((byte) (-bArr4[18]), bArr4[8], (byte) (-bArr4[34]), objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iMyTid, capsMode2, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(View.getDefaultSize(0, 0) + 22, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_shift_shortcut_label).substring(0, 6).length() - 5, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_error_hw_not_present).substring(4, 6).length() + 295, new char[]{'\b', 65534, 11, 1, 15, '\f', 6, 1, 65483, '\f', 16, 65483, 65520, 22, 16, 17, 2, '\n', 65504, '\t', '\f', 0}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.confirm_device_credential_password).substring(0, 2).length() + 13, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_completed).substring(0, 11).length() + 3, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 266, new char[]{5, 65530, '\t', '\f', 65534, 65533, 65515, 65534, 65530, 5, '\r', 2, 6, 65534, 65534}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char offsetAfter = (char) TextUtils.getOffsetAfter("", 0);
                        int offsetBefore = TextUtils.getOffsetBefore("", 0) + 872;
                        int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 35;
                        byte b3 = $$a[15];
                        byte b4 = b3;
                        Object[] objArr17 = new Object[1];
                        a(b3, b4, (byte) (b4 | 8), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(offsetAfter, offsetBefore, jumpTapTimeout, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cAlpha = (char) Color.alpha(0);
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 873;
                        int iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 36;
                        byte[] bArr5 = $$a;
                        Object[] objArr18 = new Object[1];
                        a((byte) (-bArr5[23]), (byte) (-bArr5[18]), bArr5[15], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, packedPositionChild, iIndexOf, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
                    c = 3;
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
        int i11 = ((int[]) objArr[c])[0];
        int i12 = ((int[]) objArr[2])[0];
        if (i12 == i11) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i13 = ((int[]) objArr[0])[0];
            int i14 = ((int[]) objArr[2])[0];
            int i15 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i16 = i13 + (((944668740 | r1) * (-196)) - 1943449740) + (((~((((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.minutes_text).substring(0, 5).length() - 1638653959) | 1028624972)) | 83956232) * 196);
            int i17 = (i16 << 13) ^ i16;
            int i18 = i17 ^ (i17 >>> 17);
            ((int[]) objArr19[0])[0] = i18 ^ (i18 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i19 = IsEnabledMessage + 91;
            ColorUtilsCompanion = i19 % 128;
            int i20 = i19 % 2 != 0 ? 1 : 0;
            while (i20 < strArr3.length) {
                int i21 = IsEnabledMessage + 59;
                ColorUtilsCompanion = i21 % 128;
                if (i21 % 2 != 0) {
                    arrayList.add(strArr3[i20]);
                    i20 += 89;
                } else {
                    arrayList.add(strArr3[i20]);
                    i20++;
                }
            }
        }
        Toast.makeText((Context) null, i12 / (((i12 - 1) * i12) % 2), 0).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i22 = ((int[]) objArr[0])[0];
        int i23 = ((int[]) objArr[2])[0];
        int i24 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int i25 = i22 + (((33867314 | r1) * (-970)) - 185892602) + (((~((~Process.myTid()) | 117823415)) | 83956101) * 970);
        int i26 = (i25 << 13) ^ i25;
        int i27 = i26 ^ (i26 >>> 17);
        ((int[]) objArr20[0])[0] = i27 ^ (i27 << 5);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockAnalysisWatchlistActivity stockAnalysisWatchlistActivity = (StockAnalysisWatchlistActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockAnalysisWatchlistActivity stockAnalysisWatchlistActivity = (StockAnalysisWatchlistActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    static void FlutterError() {
        ColorUtils = -1358414454;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        ColorUtils(2059630302, new Object[]{this}, -2059630302, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_activity_chooser_view_see_all).substring(1, 2).codePointAt(0) + 495719732, BuildersKt$post$$inlined$request$5.FlutterError());
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 48 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        ColorUtils(-998522920, new Object[]{this}, 998522921, FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda10.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1420675216, BuildersKt$post$$inlined$request$5.FlutterError(), FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda10.ColorUtils());
    }

    public final void setRemoteConfig(RemoteConfigRepository remoteConfigRepository) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.remoteConfig = remoteConfigRepository;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setFlutterCrossingManager(FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        this.flutterCrossingManager = flutterCrossingManager;
        if (i3 == 0) {
            int i4 = 55 / 0;
        }
        int i5 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(StockAnalysisWatchlistActivity stockAnalysisWatchlistActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(stockAnalysisWatchlistActivity);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 91;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 11 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        WakelockPlusApi = 1;
        FlutterError();
        INSTANCE = new Companion(null);
        int i = FlutterError + 111;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(StockAnalysisWatchlistActivity stockAnalysisWatchlistActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(stockAnalysisWatchlistActivity, view);
        int i4 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
