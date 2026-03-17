package br.com.xpinc.stock.analysis.watchlistdetail.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.transition.TransitionInflater;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.ViewFlipper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.xp.repository.BuildConfig;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics$$ExternalSyntheticLambda0;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler;
import br.com.xpinc.stock.analysis.watchlistdetail.R;
import br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBinding;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchListDetailState;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.WatchlistDetailTabFragment;
import br.com.xpinc.stock.commons.extensions.FragmentManagerExtensionsKt;
import br.com.xpinc.stock.commonsui.selectionfilter.ActionBottomSheet;
import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionView;
import br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity;
import br.com.xpinc.stock.widget.input.options.OptionsBottomSheetDialog;
import br.com.xpinc.stock.widget.input.options.model.BottomSheetOption;
import br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.MaxLengthChartAdapter;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAdapter;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.guide.GuideLineAdapter;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartAdapter;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import com.dynatrace.android.callback.Callback;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.tooltip.SomaTooltip;
import com.xpinc.soma.tooltip.VerticalPosition;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import javax.inject.Inject;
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
import o.ICustomTabsCallbackDefault;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\rH\u0002¢\u0006\u0004\b\n\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003R\u0016\u0010\u000b\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u001b\u0010\u001a\u001a\u00020\u00188CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0016\u0010\n\u001a\u00020\u001c8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\"\u0010$\u001a\u00020#8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchlistDetailActivity;", "Lbr/com/xpinc/mobile/commons/linkhandler/base/BaseMvvmActivityWithLinkHandler;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "IsEnabledMessage", "FlutterError", "IsEnabledMessageCompanion", "WakelockPlusApi", "Landroid/content/Intent;", "(Landroid/content/Intent;)V", "finish", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "ToggleMessageCompanion", "Lbr/com/xpinc/stock/analysis/watchlistdetail/databinding/ActivityWatchlistDetailBinding;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/databinding/ActivityWatchlistDetailBinding;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchlistDetailViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchlistDetailViewModel;", "", "quoteName", "Ljava/lang/String;", "getQuoteName", "()Ljava/lang/String;", "setQuoteName", "(Ljava/lang/String;)V", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionView;", "loadingSelectionView", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionView;", "getLoadingSelectionView", "()Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionView;", "setLoadingSelectionView", "(Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionView;)V", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistDetailActivity extends BaseMvvmActivityWithLinkHandler {
    static final /* synthetic */ KProperty<Object>[] ColorUtils;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static long FlutterError;
    private static char ToggleMessage;
    private static int ToggleMessageCompanion;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtilsCompanion;
    private ActivityWatchlistDetailBinding IsEnabledMessageCompanion;

    @Inject
    public LoadingSelectionView loadingSelectionView;

    @Inject
    public String quoteName;
    private static final byte[] $$c = {46, 4, -30, -61};
    private static final int $$f = 59;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {83, 112, 69, 120, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 10;
    private static int ArtificialStackFrames = 1;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$i(byte r5, byte r6, short r7) {
        /*
            int r6 = 68 - r6
            int r5 = r5 * 4
            int r5 = r5 + 4
            byte[] r0 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity.$$c
            int r7 = r7 * 2
            int r7 = r7 + 1
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L14
            r4 = r7
            r3 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L22:
            r4 = r0[r5]
        L24:
            int r4 = -r4
            int r6 = r6 + r4
            int r5 = r5 + 1
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity.$$i(byte, byte, short):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~(i7 | i2);
        int i9 = ~i6;
        int i10 = (~(i9 | i5)) | i8;
        int i11 = ~i2;
        int i12 = i11 | i5;
        int i13 = i10 | (~i12);
        int i14 = i7 | i6;
        int i15 = i8 | (~i14);
        int i16 = (~(i2 | i14)) | (~(i7 | i9 | i11)) | (~(i12 | i6));
        int i17 = i5 + i6 + i + ((-1254723898) * i4) + ((-1667789834) * i3);
        int i18 = i17 * i17;
        int i19 = ((-534547663) * i5) + 1379663872 + ((-481802647) * i6) + ((-17581672) * i13) + (35163344 * i15) + (17581672 * i16) + ((-499384320) * i) + ((-1033371648) * i4) + ((-106430464) * i3) + (1552875520 * i18);
        int i20 = ((i5 * (-402395399)) - 1316031342) + (i6 * (-402392591)) + (i13 * (-936)) + (i15 * 1872) + (i16 * 936) + (i * (-402393527)) + (i4 * (-1219896714)) + (i3 * (-610841306)) + (i18 * (-825819136));
        switch (i19 + (i20 * i20 * (-1063190528))) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                WatchlistDetailActivity watchlistDetailActivity = (WatchlistDetailActivity) objArr[0];
                String str = (String) objArr[1];
                int i21 = 2 % 2;
                int i22 = Messages_gKt + 123;
                WakelockPlusApiCompanion = i22 % 128;
                int i23 = i22 % 2;
                Unit unit = (Unit) FlutterError(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{watchlistDetailActivity, str}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1621635190, -1621635185);
                int i24 = Messages_gKt + 103;
                WakelockPlusApiCompanion = i24 % 128;
                int i25 = i24 % 2;
                return unit;
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                return FlutterError(objArr);
            case 6:
                return ToggleMessageCompanion(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    private static void a(byte b, int i, short s, Object[] objArr) {
        int i2 = i + 4;
        byte[] bArr = $$a;
        int i3 = (s * 3) + 67;
        byte[] bArr2 = new byte[b + 10];
        int i4 = b + 9;
        int i5 = -1;
        if (bArr == null) {
            i3 = (-i3) + i4;
            i5 = -1;
        }
        while (true) {
            i2++;
            int i6 = i5 + 1;
            bArr2[i6] = (byte) i3;
            if (i6 == i4) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i3 = (-bArr[i2]) + i3;
                i5 = i6;
            }
        }
    }

    public WatchlistDetailActivity() {
        final WatchlistDetailActivity watchlistDetailActivity = this;
        this.ColorUtilsCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(WatchlistDetailViewModel.class), watchlistDetailActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity$special$$inlined$appViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = FlutterError + 93;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return watchlistDetailActivity.getVmFactory();
                }
                watchlistDetailActivity.getVmFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 65;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
                int i4 = FlutterError + 71;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryColorUtils;
            }
        });
    }

    public static final /* synthetic */ ActivityWatchlistDetailBinding ColorUtils(WatchlistDetailActivity watchlistDetailActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 31;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding = watchlistDetailActivity.IsEnabledMessageCompanion;
        int i5 = i2 + 15;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 52 / 0;
        }
        return activityWatchlistDetailBinding;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        WatchlistDetailActivity watchlistDetailActivity = (WatchlistDetailActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String str = watchlistDetailActivity.FlutterError;
        if (i3 != 0) {
            int i4 = 68 / 0;
        }
        return str;
    }

    public static final /* synthetic */ WatchlistDetailViewModel FlutterError(WatchlistDetailActivity watchlistDetailActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            watchlistDetailActivity.ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        WatchlistDetailViewModel watchlistDetailViewModelColorUtilsCompanion = watchlistDetailActivity.ColorUtilsCompanion();
        int i3 = Messages_gKt + 37;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return watchlistDetailViewModelColorUtilsCompanion;
        }
        throw null;
    }

    static {
        WakelockPlusApi = 0;
        ColorUtils();
        ColorUtils = new KProperty[]{Reflection.property1(new PropertyReference1Impl(WatchlistDetailActivity.class, "vm", "getVm()Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchlistDetailViewModel;", 0))};
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ArtificialStackFrames + 89;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    private final WatchlistDetailViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) this.ColorUtilsCompanion.FlutterError(this, ColorUtils[0]);
        int i4 = Messages_gKt + 49;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return watchlistDetailViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getQuoteName() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        String str = this.quoteName;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 33;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final LoadingSelectionView getLoadingSelectionView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        LoadingSelectionView loadingSelectionView = this.loadingSelectionView;
        if (loadingSelectionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = Messages_gKt + 21;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            return null;
        }
        int i6 = i3 + 23;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return loadingSelectionView;
        }
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtilsCompanion(WatchlistDetailActivity watchlistDetailActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailActivity, "");
        watchlistDetailActivity.onBackPressed();
        int i4 = Messages_gKt + 21;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        ActivityWatchlistDetailBinding activityWatchlistDetailBindingIsEnabledMessage = ActivityWatchlistDetailBinding.IsEnabledMessage(getLayoutInflater());
        this.IsEnabledMessageCompanion = activityWatchlistDetailBindingIsEnabledMessage;
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding = null;
        if (activityWatchlistDetailBindingIsEnabledMessage == null) {
            int i4 = Messages_gKt + 69;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBindingIsEnabledMessage = null;
        }
        setContentView(activityWatchlistDetailBindingIsEnabledMessage.getRoot());
        getLifecycle().addObserver(ColorUtilsCompanion());
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding2 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding2 = null;
        }
        activityWatchlistDetailBinding2.setLifecycleOwner(this);
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding3 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding3 == null) {
            int i6 = WakelockPlusApiCompanion + 19;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding3 = null;
        }
        activityWatchlistDetailBinding3.IsEnabledMessage(ColorUtilsCompanion());
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding4 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding4 = null;
        }
        SomaToolbar somaToolbar = activityWatchlistDetailBinding4.IEngagementSignalsCallbackDefault;
        Intrinsics.checkNotNull(somaToolbar);
        SomaToolbarExtensionsKt.FlutterError(somaToolbar, this, null, false, 6);
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = FlutterError + 13;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                WatchlistDetailActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion, view);
                int i11 = ColorUtils + 59;
                FlutterError = i11 % 128;
                int i12 = i11 % 2;
            }
        });
        WakelockPlusApi();
        IsEnabledMessage();
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding5 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding5 == null) {
            int i8 = Messages_gKt + 73;
            WakelockPlusApiCompanion = i8 % 128;
            int i9 = i8 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding5 = null;
        }
        activityWatchlistDetailBinding5.ICustomTabsServiceStubProxy.setScrubEnabled(true);
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding6 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding6 = null;
        }
        activityWatchlistDetailBinding6.ICustomTabsServiceStubProxy.setBarAdapter(new MaxLengthChartAdapter());
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding7 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding7 = null;
        }
        activityWatchlistDetailBinding7.IsEnabledMessage.setScrubEnabled(true);
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding8 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding8 = null;
        }
        activityWatchlistDetailBinding8.IsEnabledMessage.setCandleAdapter(new CandleChartAdapter());
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding9 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding9 = null;
        }
        activityWatchlistDetailBinding9.ICustomTabsCallback.setScrubEnabled(true);
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding10 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding10 == null) {
            int i10 = Messages_gKt + 73;
            WakelockPlusApiCompanion = i10 % 128;
            int i11 = i10 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding10 = null;
        }
        activityWatchlistDetailBinding10.ICustomTabsCallback.setLineWidth(getResources().getDimension(R.dimen.IsEnabledMessageCompanion));
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding11 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding11 = null;
        }
        activityWatchlistDetailBinding11.ICustomTabsCallback.setLineColor(ContextExtensionKt.IsEnabledMessageCompanion(this, R.attr.ColorUtils));
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding12 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding12 = null;
        }
        activityWatchlistDetailBinding12.ICustomTabsCallback.setScrubEnabled(true);
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding13 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding13 = null;
        }
        activityWatchlistDetailBinding13.ICustomTabsCallback.setClipOnScrub(true);
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding14 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding14 = null;
        }
        activityWatchlistDetailBinding14.ICustomTabsCallback.setAdapter(new LineChartAdapter());
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding15 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding15 = null;
        }
        activityWatchlistDetailBinding15.WakelockPlusApiCodec.setAdapter(new GuideLineAdapter());
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding16 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding16 = null;
        }
        GuideLineAdapter adapter = activityWatchlistDetailBinding16.WakelockPlusApiCodec.getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        adapter.FlutterError(0, new ArrayList());
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding17 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding17 = null;
        }
        activityWatchlistDetailBinding17.IEngagementSignalsCallbackStubProxy.setAlpha(0.0f);
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding18 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding18 = null;
        }
        activityWatchlistDetailBinding18._BOUNDARY.setVisibility(8);
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding19 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding19 == null) {
            int i12 = WakelockPlusApiCompanion + 37;
            Messages_gKt = i12 % 128;
            int i13 = i12 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i14 = WakelockPlusApiCompanion + 5;
            Messages_gKt = i14 % 128;
            int i15 = i14 % 2;
            activityWatchlistDetailBinding19 = null;
        }
        activityWatchlistDetailBinding19.ICustomTabsCallback_Parcel.setXpLoadingListener(new XPProgressView.XPLoadingListener() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity.onCreate.2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView.XPLoadingListener
            public final void ColorUtils() {
                int i16 = 2 % 2;
                ActivityWatchlistDetailBinding activityWatchlistDetailBindingColorUtils = WatchlistDetailActivity.ColorUtils(WatchlistDetailActivity.this);
                String str = null;
                if (activityWatchlistDetailBindingColorUtils == null) {
                    int i17 = IsEnabledMessage + 113;
                    ColorUtilsCompanion = i17 % 128;
                    int i18 = i17 % 2;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i19 = IsEnabledMessage + 57;
                    ColorUtilsCompanion = i19 % 128;
                    int i20 = i19 % 2;
                    activityWatchlistDetailBindingColorUtils = null;
                }
                activityWatchlistDetailBindingColorUtils.IEngagementSignalsCallbackStubProxy.animate().alpha(1.0f).start();
                WatchlistDetailActivity.FlutterError(WatchlistDetailActivity.this).ITrustedWebActivityCallbackDefault();
                if (((String) WatchlistDetailActivity.FlutterError(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{WatchlistDetailActivity.this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 538216181, -538216177)) != null) {
                    ActivityWatchlistDetailBinding activityWatchlistDetailBindingColorUtils2 = WatchlistDetailActivity.ColorUtils(WatchlistDetailActivity.this);
                    if (activityWatchlistDetailBindingColorUtils2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        activityWatchlistDetailBindingColorUtils2 = null;
                    }
                    SomaToolbar somaToolbar2 = activityWatchlistDetailBindingColorUtils2.IEngagementSignalsCallbackDefault;
                    String str2 = (String) WatchlistDetailActivity.FlutterError(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{WatchlistDetailActivity.this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 538216181, -538216177);
                    if (str2 == null) {
                        int i21 = ColorUtilsCompanion + 105;
                        IsEnabledMessage = i21 % 128;
                        int i22 = i21 % 2;
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        if (i22 != 0) {
                            str.hashCode();
                            throw null;
                        }
                    } else {
                        str = str2;
                    }
                    somaToolbar2.setTitle(str);
                }
            }
        });
        FlutterError();
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding20 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityWatchlistDetailBinding = activityWatchlistDetailBinding20;
        }
        activityWatchlistDetailBinding.ICustomTabsCallbackStub.setTransitionListener(new MotionLayout.TransitionListener() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity.onCreate.3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
            public final void ColorUtils(float f) {
                int i16 = 2 % 2;
                int i17 = FlutterError + 57;
                ColorUtilsCompanion = i17 % 128;
                int i18 = i17 % 2;
                WatchlistDetailActivity.FlutterError(WatchlistDetailActivity.this).ColorUtils(f);
                int i19 = FlutterError + 15;
                ColorUtilsCompanion = i19 % 128;
                int i20 = i19 % 2;
            }
        });
    }

    private static void b(char c, char[] cArr, int i, char[] cArr2, char[] cArr3, Object[] objArr) throws Throwable {
        char c2;
        int i2 = 2 % 2;
        ICustomTabsCallbackDefault iCustomTabsCallbackDefault = new ICustomTabsCallbackDefault();
        int length = cArr2.length;
        char[] cArr4 = new char[length];
        int length2 = cArr.length;
        char[] cArr5 = new char[length2];
        int i3 = 0;
        System.arraycopy(cArr2, 0, cArr4, 0, length);
        System.arraycopy(cArr, 0, cArr5, 0, length2);
        cArr4[0] = (char) (cArr4[0] ^ c);
        cArr5[2] = (char) (cArr5[2] + ((char) i));
        int length3 = cArr3.length;
        char[] cArr6 = new char[length3];
        iCustomTabsCallbackDefault.FlutterError = 0;
        int i4 = 1;
        int i5 = $10 + 1;
        $11 = i5 % 128;
        int i6 = i5 % 2;
        while (iCustomTabsCallbackDefault.FlutterError < length3) {
            int i7 = $10 + 23;
            $11 = i7 % 128;
            int i8 = i7 % 2;
            try {
                Object[] objArr2 = new Object[i4];
                objArr2[i3] = iCustomTabsCallbackDefault;
                Object objColorUtils = ICustomTabsService.ColorUtils(977067508);
                if (objColorUtils == null) {
                    char c3 = (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                    int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 807;
                    int trimmedLength = 35 - TextUtils.getTrimmedLength("");
                    byte b = (byte) i3;
                    byte b2 = (byte) (b + 1);
                    String str$$i = $$i(b, b2, (byte) (b2 - 1));
                    Class[] clsArr = new Class[i4];
                    clsArr[i3] = Object.class;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c3, pressedStateDuration, trimmedLength, -1047576528, false, str$$i, clsArr);
                }
                int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                Object[] objArr3 = new Object[i4];
                objArr3[i3] = iCustomTabsCallbackDefault;
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1440359986);
                if (objColorUtils2 == null) {
                    char mirror = (char) (AndroidCharacter.getMirror('0') + 46005);
                    int i9 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 3119;
                    int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + SignedBytes.MAX_POWER_OF_TWO;
                    byte b3 = (byte) i3;
                    byte b4 = (byte) (b3 + 3);
                    String str$$i2 = $$i(b3, b4, (byte) (b4 - 3));
                    Class[] clsArr2 = new Class[i4];
                    clsArr2[i3] = Object.class;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(mirror, i9, modifierMetaStateMask, -1368802314, false, str$$i2, clsArr2);
                }
                int iIntValue2 = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                int i10 = cArr4[iCustomTabsCallbackDefault.FlutterError % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[2] = Integer.valueOf(cArr5[iIntValue]);
                objArr4[i4] = Integer.valueOf(i10);
                objArr4[i3] = iCustomTabsCallbackDefault;
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-2132468917);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) i3;
                    byte b6 = b5;
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 27399), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1247, (ViewConfiguration.getJumpTapTimeout() >> 16) + 6, 2069268111, false, $$i(b5, b6, b6), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr4[iIntValue2] * 32718), Integer.valueOf(cArr5[iIntValue])};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1246256507);
                if (objColorUtils4 == null) {
                    char cIndexOf = (char) (64822 - TextUtils.indexOf((CharSequence) "", '0', 0));
                    int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 1221;
                    int iCombineMeasuredStates = 26 - View.combineMeasuredStates(0, 0);
                    byte b7 = (byte) 0;
                    byte b8 = (byte) (b7 + 2);
                    String str$$i3 = $$i(b7, b8, (byte) (b8 - 2));
                    c2 = 2;
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, edgeSlop, iCombineMeasuredStates, -1308901185, false, str$$i3, new Class[]{Integer.TYPE, Integer.TYPE});
                } else {
                    c2 = 2;
                }
                cArr5[iIntValue2] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                cArr4[iIntValue2] = iCustomTabsCallbackDefault.ColorUtils;
                cArr6[iCustomTabsCallbackDefault.FlutterError] = (char) (((((long) (cArr4[iIntValue2] ^ cArr3[iCustomTabsCallbackDefault.FlutterError])) ^ (FlutterError ^ 4626249980785337113L)) ^ ((long) ((int) (((long) ToggleMessageCompanion) ^ 4626249980785337113L)))) ^ ((long) ((char) (((long) ToggleMessage) ^ 4626249980785337113L))));
                iCustomTabsCallbackDefault.FlutterError++;
                i3 = 0;
                i4 = 1;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr6);
    }

    private static final void WakelockPlusApiCompanion(WatchlistDetailActivity watchlistDetailActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailActivity, "");
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding = watchlistDetailActivity.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding == null) {
            int i2 = WakelockPlusApiCompanion + 35;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding = null;
        }
        watchlistDetailActivity.ColorUtilsCompanion().IsEnabledMessage(activityWatchlistDetailBinding.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage());
        watchlistDetailActivity.ColorUtilsCompanion().IPostMessageServiceStubProxy();
        int i4 = Messages_gKt + 3;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding = this.IsEnabledMessageCompanion;
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding2 = null;
        if (activityWatchlistDetailBinding == null) {
            int i5 = i3 + 71;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding = null;
        }
        activityWatchlistDetailBinding.ToggleMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 17;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                WatchlistDetailActivity.FlutterError(this.ColorUtilsCompanion, view);
                int i9 = FlutterError + 55;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
            }
        });
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding3 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding3 == null) {
            int i6 = WakelockPlusApiCompanion + 11;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityWatchlistDetailBinding2 = activityWatchlistDetailBinding3;
        }
        activityWatchlistDetailBinding2.ICustomTabsCallbackStubProxy.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = ColorUtils + 71;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                WatchlistDetailActivity.ColorUtils(this.FlutterError, view);
                int i11 = ColorUtils + 105;
                IsEnabledMessage = i11 % 128;
                int i12 = i11 % 2;
            }
        });
    }

    private static final void ToggleMessage(WatchlistDetailActivity watchlistDetailActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailActivity, "");
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding = watchlistDetailActivity.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding == null) {
            int i4 = Messages_gKt + 13;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding = null;
        }
        activityWatchlistDetailBinding.ICustomTabsCallbackStub.ColorUtilsCompanion(1.0f);
        watchlistDetailActivity.ColorUtilsCompanion().ITrustedWebActivityService();
    }

    private final void FlutterError() {
        int i = 2 % 2;
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding = this.IsEnabledMessageCompanion;
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding2 = null;
        if (activityWatchlistDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding = null;
        }
        WatchlistDetailActivity watchlistDetailActivity = this;
        activityWatchlistDetailBinding.IEngagementSignalsCallbackStub.setInAnimation(AnimationUtils.loadAnimation(watchlistDetailActivity, R.anim.ToggleMessageCompanion));
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding3 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding3 == null) {
            int i2 = WakelockPlusApiCompanion + 67;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCompanion + 5;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        } else {
            activityWatchlistDetailBinding2 = activityWatchlistDetailBinding3;
        }
        activityWatchlistDetailBinding2.IEngagementSignalsCallbackStub.setOutAnimation(AnimationUtils.loadAnimation(watchlistDetailActivity, R.anim.WakelockPlusApi));
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 41;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding = this.IsEnabledMessageCompanion;
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding2 = null;
        if (activityWatchlistDetailBinding == null) {
            int i5 = i2 + 79;
            Messages_gKt = i5 % 128;
            if (i5 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = 73 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activityWatchlistDetailBinding = null;
        }
        ViewFlipper viewFlipper = activityWatchlistDetailBinding.IEngagementSignalsCallbackStub;
        WatchlistDetailActivity watchlistDetailActivity = this;
        viewFlipper.setInAnimation(AnimationUtils.loadAnimation(watchlistDetailActivity, R.anim.Messages_gKt));
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding3 = this.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding3 == null) {
            int i7 = Messages_gKt + 43;
            WakelockPlusApiCompanion = i7 % 128;
            int i8 = i7 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityWatchlistDetailBinding2 = activityWatchlistDetailBinding3;
        }
        activityWatchlistDetailBinding2.IEngagementSignalsCallbackStub.setOutAnimation(AnimationUtils.loadAnimation(watchlistDetailActivity, R.anim.WakelockPlusApiCompanionExternalSyntheticLambda1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Unit IsEnabledMessage(final WatchlistDetailActivity watchlistDetailActivity, WatchListDetailState watchListDetailState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailActivity, "");
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding = null;
        if (Intrinsics.areEqual(watchListDetailState, WatchListDetailState.Loading.INSTANCE)) {
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding2 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityWatchlistDetailBinding = activityWatchlistDetailBinding2;
            }
            activityWatchlistDetailBinding.ICustomTabsCallback_Parcel.ColorUtils();
        } else if (Intrinsics.areEqual(watchListDetailState, WatchListDetailState.RemoveLoading.INSTANCE)) {
            int i2 = Messages_gKt + 125;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding3 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityWatchlistDetailBinding = activityWatchlistDetailBinding3;
            }
            activityWatchlistDetailBinding.ICustomTabsCallback_Parcel.ColorUtilsCompanion();
        } else if (Intrinsics.areEqual(watchListDetailState, WatchListDetailState.LoadingGraph.INSTANCE)) {
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding4 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding4 == null) {
                int i4 = Messages_gKt + 67;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityWatchlistDetailBinding = activityWatchlistDetailBinding4;
            }
            activityWatchlistDetailBinding.ICustomTabsService.ColorUtils();
        } else if (Intrinsics.areEqual(watchListDetailState, WatchListDetailState.RemoveLoadingGraph.INSTANCE)) {
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding5 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityWatchlistDetailBinding = activityWatchlistDetailBinding5;
            }
            activityWatchlistDetailBinding.ICustomTabsService.ColorUtilsCompanion();
        } else if (watchListDetailState instanceof WatchListDetailState.Success) {
            int i6 = Messages_gKt + 21;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            FragmentManager supportFragmentManager = watchlistDetailActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
            int i8 = R.id.WakelockPlusApi;
            WatchlistDetailTabFragment.Companion companion = WatchlistDetailTabFragment.INSTANCE;
            FragmentManagerExtensionsKt.FlutterError(supportFragmentManager, i8, WatchlistDetailTabFragment.Companion.IsEnabledMessage(), "WatchlistDetailTabFragment", null, 56);
            watchlistDetailActivity.FlutterError = ((WatchListDetailState.Success) watchListDetailState).IsEnabledMessageCompanion();
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding6 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityWatchlistDetailBinding6 = null;
            }
            activityWatchlistDetailBinding6.ICustomTabsServiceDefault.setLayoutManager(new FlexboxLayoutManager(watchlistDetailActivity));
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding7 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityWatchlistDetailBinding7 = null;
            }
            RecyclerView.LayoutManager layoutManager = activityWatchlistDetailBinding7.ICustomTabsServiceDefault.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "");
            ((FlexboxLayoutManager) layoutManager).setFlexDirection(0);
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding8 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding8 == null) {
                int i9 = Messages_gKt + 9;
                WakelockPlusApiCompanion = i9 % 128;
                int i10 = i9 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityWatchlistDetailBinding8 = null;
            }
            RecyclerView.LayoutManager layoutManager2 = activityWatchlistDetailBinding8.ICustomTabsServiceDefault.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager2, "");
            ((FlexboxLayoutManager) layoutManager2).setFlexWrap(0);
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding9 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityWatchlistDetailBinding = activityWatchlistDetailBinding9;
            }
            RecyclerView.LayoutManager layoutManager3 = activityWatchlistDetailBinding.ICustomTabsServiceDefault.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager3, "");
            ((FlexboxLayoutManager) layoutManager3).setJustifyContent(3);
        } else if (Intrinsics.areEqual(watchListDetailState, WatchListDetailState.ShowFilter.INSTANCE)) {
            OptionsBottomSheetDialog.Builder builder = new OptionsBottomSheetDialog.Builder(watchlistDetailActivity);
            String string = watchlistDetailActivity.getString(R.string.ArtificialStackFrames);
            Intrinsics.checkNotNullExpressionValue(string, "");
            builder.ColorUtils(string).IsEnabledMessageCompanion(watchlistDetailActivity.ColorUtilsCompanion().WakelockPlusApiCompanionExternalSyntheticLambda1()).ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity$$ExternalSyntheticLambda8
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i11 = 2 % 2;
                    int i12 = ColorUtils + 111;
                    FlutterError = i12 % 128;
                    if (i12 % 2 == 0) {
                        return (Unit) WatchlistDetailActivity.FlutterError(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this.ColorUtilsCompanion, (BottomSheetOption) obj}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -297628596, 297628602);
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            }).IsEnabledMessageCompanion().ColorUtils();
        } else if (Intrinsics.areEqual(watchListDetailState, WatchListDetailState.ShowChartFilter.INSTANCE)) {
            WatchlistDetailViewModel.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -1024961771, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), new Object[]{watchlistDetailActivity.ColorUtilsCompanion()}, 1024961800);
            ActionBottomSheet.Builder builder2 = new ActionBottomSheet.Builder();
            String string2 = watchlistDetailActivity.getString(R.string.ColorUtils);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            ActionBottomSheet.Builder builderColorUtilsCompanion = builder2.ColorUtilsCompanion(string2);
            int i11 = R.drawable.ColorUtilsCompanion;
            String string3 = watchlistDetailActivity.getString(R.string.ToggleMessageCompanion);
            Intrinsics.checkNotNullExpressionValue(string3, "");
            WatchlistDetailActivity watchlistDetailActivity2 = watchlistDetailActivity;
            int iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(watchlistDetailActivity2, android.R.attr.textColorPrimary);
            WatchlistDetailActivity$setupObserver$1$2 watchlistDetailActivity$setupObserver$1$2 = new WatchlistDetailActivity$setupObserver$1$2(watchlistDetailActivity.ColorUtilsCompanion());
            Integer num = (Integer) ((MutableLiveData) WatchlistDetailViewModel.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -2090635876, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), new Object[]{watchlistDetailActivity.ColorUtilsCompanion()}, 2090635879)).getValue();
            ActionBottomSheet.Builder builderIsEnabledMessageCompanion = builderColorUtilsCompanion.IsEnabledMessageCompanion(Integer.valueOf(i11), string3, iIsEnabledMessageCompanion, watchlistDetailActivity$setupObserver$1$2, true, num != null && num.intValue() == 0);
            int i12 = R.drawable.ColorUtils;
            String string4 = watchlistDetailActivity.getString(R.string.WakelockPlusApiCompanion);
            Intrinsics.checkNotNullExpressionValue(string4, "");
            int iIsEnabledMessageCompanion2 = ContextExtensionKt.IsEnabledMessageCompanion(watchlistDetailActivity2, android.R.attr.textColorPrimary);
            WatchlistDetailActivity$setupObserver$1$3 watchlistDetailActivity$setupObserver$1$3 = new WatchlistDetailActivity$setupObserver$1$3(watchlistDetailActivity.ColorUtilsCompanion());
            Integer num2 = (Integer) ((MutableLiveData) WatchlistDetailViewModel.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -2090635876, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), new Object[]{watchlistDetailActivity.ColorUtilsCompanion()}, 2090635879)).getValue();
            ActionBottomSheet actionBottomSheetIsEnabledMessage = builderIsEnabledMessageCompanion.ColorUtilsCompanion(Integer.valueOf(i12), string4, iIsEnabledMessageCompanion2, watchlistDetailActivity$setupObserver$1$3, true, num2 != null && num2.intValue() == 1).IsEnabledMessage();
            FragmentManager supportFragmentManager2 = watchlistDetailActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "");
            actionBottomSheetIsEnabledMessage.ColorUtils(supportFragmentManager2);
        } else if (Intrinsics.areEqual(watchListDetailState, WatchListDetailState.EndFlipperAnimation.INSTANCE)) {
            int i13 = WakelockPlusApiCompanion + 85;
            Messages_gKt = i13 % 128;
            int i14 = i13 % 2;
            watchlistDetailActivity.FlutterError();
        } else if (Intrinsics.areEqual(watchListDetailState, WatchListDetailState.StartFlipperAnimation.INSTANCE)) {
            int i15 = WakelockPlusApiCompanion + 123;
            Messages_gKt = i15 % 128;
            int i16 = i15 % 2;
            watchlistDetailActivity.IsEnabledMessageCompanion();
        } else if (watchListDetailState instanceof WatchListDetailState.OpenStockTrading) {
            int i17 = Messages_gKt + 121;
            WakelockPlusApiCompanion = i17 % 128;
            if (i17 % 2 == 0) {
                ActivityWatchlistDetailBinding activityWatchlistDetailBinding10 = watchlistDetailActivity.IsEnabledMessageCompanion;
                activityWatchlistDetailBinding.hashCode();
                throw null;
            }
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding11 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityWatchlistDetailBinding = activityWatchlistDetailBinding11;
            }
            activityWatchlistDetailBinding.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage();
            StockBaseTradeActivity.Companion companion2 = StockBaseTradeActivity.INSTANCE;
            watchlistDetailActivity.FlutterError(StockBaseTradeActivity.Companion.IsEnabledMessage(watchlistDetailActivity, watchlistDetailActivity.getQuoteName()));
        } else if (Intrinsics.areEqual(watchListDetailState, WatchListDetailState.Connecting.INSTANCE)) {
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding12 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityWatchlistDetailBinding12 = null;
            }
            XPStatusView xPStatusView = activityWatchlistDetailBinding12._BOUNDARY;
            String string5 = watchlistDetailActivity.getString(R.string.FlutterError);
            Intrinsics.checkNotNullExpressionValue(string5, "");
            xPStatusView.setStatusText(string5);
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding13 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityWatchlistDetailBinding = activityWatchlistDetailBinding13;
            }
            activityWatchlistDetailBinding._BOUNDARY.ColorUtils();
        } else if (Intrinsics.areEqual(watchListDetailState, WatchListDetailState.Connected.INSTANCE)) {
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding14 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityWatchlistDetailBinding14 = null;
            }
            XPStatusView xPStatusView2 = activityWatchlistDetailBinding14._BOUNDARY;
            String string6 = watchlistDetailActivity.getString(R.string.ColorUtilsCompanion);
            Intrinsics.checkNotNullExpressionValue(string6, "");
            xPStatusView2.setStatusText(string6);
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding15 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding15 == null) {
                int i18 = Messages_gKt + 47;
                WakelockPlusApiCompanion = i18 % 128;
                if (i18 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityWatchlistDetailBinding15 = null;
            }
            activityWatchlistDetailBinding15._BOUNDARY.ColorUtils();
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding16 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityWatchlistDetailBinding = activityWatchlistDetailBinding16;
            }
            activityWatchlistDetailBinding._BOUNDARY.ColorUtils(1000L);
        } else if (Intrinsics.areEqual(watchListDetailState, WatchListDetailState.Disconnect.INSTANCE)) {
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding17 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityWatchlistDetailBinding17 = null;
            }
            XPStatusView xPStatusView3 = activityWatchlistDetailBinding17._BOUNDARY;
            String string7 = watchlistDetailActivity.getString(R.string.IsEnabledMessageCompanion);
            Intrinsics.checkNotNullExpressionValue(string7, "");
            xPStatusView3.setStatusText(string7);
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding18 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityWatchlistDetailBinding = activityWatchlistDetailBinding18;
            }
            activityWatchlistDetailBinding._BOUNDARY.ColorUtils();
        } else if (Intrinsics.areEqual(watchListDetailState, WatchListDetailState.DisabledScrub.INSTANCE)) {
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding19 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityWatchlistDetailBinding19 = null;
            }
            activityWatchlistDetailBinding19.IsEnabledMessage.setScrubEnabled(false);
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding20 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityWatchlistDetailBinding20 = null;
            }
            activityWatchlistDetailBinding20.ICustomTabsCallback.setScrubEnabled(false);
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding21 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityWatchlistDetailBinding = activityWatchlistDetailBinding21;
            }
            activityWatchlistDetailBinding.ICustomTabsServiceStubProxy.setScrubEnabled(false);
        } else {
            if (!Intrinsics.areEqual(watchListDetailState, WatchListDetailState.EnabledScrub.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding22 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding22 == null) {
                int i19 = WakelockPlusApiCompanion + 117;
                Messages_gKt = i19 % 128;
                int i20 = i19 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityWatchlistDetailBinding22 = null;
            }
            activityWatchlistDetailBinding22.IsEnabledMessage.setScrubEnabled(true);
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding23 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityWatchlistDetailBinding23 = null;
            }
            activityWatchlistDetailBinding23.ICustomTabsCallback.setScrubEnabled(true);
            ActivityWatchlistDetailBinding activityWatchlistDetailBinding24 = watchlistDetailActivity.IsEnabledMessageCompanion;
            if (activityWatchlistDetailBinding24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityWatchlistDetailBinding = activityWatchlistDetailBinding24;
            }
            activityWatchlistDetailBinding.ICustomTabsServiceStubProxy.setScrubEnabled(true);
        }
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtilsCompanion(WatchlistDetailActivity watchlistDetailActivity, BottomSheetOption bottomSheetOption) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailActivity, "");
        Intrinsics.checkNotNullParameter(bottomSheetOption, "");
        watchlistDetailActivity.ColorUtilsCompanion().WakelockPlusApiCodec().setValue(bottomSheetOption.getTitle());
        watchlistDetailActivity.ColorUtilsCompanion().ColorUtils(bottomSheetOption.getTitle());
        Object[] objArr = {watchlistDetailActivity.ColorUtilsCompanion(), bottomSheetOption.getPrimaryTag(), bottomSheetOption.getSecondaryTag()};
        WatchlistDetailViewModel.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -1950165116, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, 1950165139);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 25;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        WatchlistDetailActivity watchlistDetailActivity = (WatchlistDetailActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailActivity, "");
        Paint paint = new Paint();
        paint.setTextSize(watchlistDetailActivity.getResources().getDimension(R.dimen.IsEnabledMessage));
        int iMeasureText = (int) (paint.measureText(str) + watchlistDetailActivity.getResources().getDimension(R.dimen.FlutterError));
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding = watchlistDetailActivity.IsEnabledMessageCompanion;
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding2 = null;
        if (activityWatchlistDetailBinding == null) {
            int i2 = Messages_gKt + 53;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 13 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            int i4 = WakelockPlusApiCompanion + 113;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            activityWatchlistDetailBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = activityWatchlistDetailBinding.IsEnabledMessage.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.setMarginEnd(iMeasureText);
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding3 = watchlistDetailActivity.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding3 == null) {
            int i6 = Messages_gKt + 9;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding3 = null;
        }
        activityWatchlistDetailBinding3.IsEnabledMessage.setLayoutParams(layoutParams2);
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding4 = watchlistDetailActivity.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding4 == null) {
            int i8 = WakelockPlusApiCompanion + 69;
            Messages_gKt = i8 % 128;
            int i9 = i8 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding4 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = activityWatchlistDetailBinding4.ICustomTabsCallback.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "");
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        layoutParams4.setMarginEnd(iMeasureText);
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding5 = watchlistDetailActivity.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding5 == null) {
            int i10 = WakelockPlusApiCompanion + 85;
            Messages_gKt = i10 % 128;
            int i11 = i10 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i12 = Messages_gKt + 45;
            WakelockPlusApiCompanion = i12 % 128;
            int i13 = i12 % 2;
            activityWatchlistDetailBinding5 = null;
        }
        activityWatchlistDetailBinding5.ICustomTabsCallback.setLayoutParams(layoutParams4);
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding6 = watchlistDetailActivity.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistDetailBinding6 = null;
        }
        ViewGroup.LayoutParams layoutParams5 = activityWatchlistDetailBinding6.ICustomTabsServiceStubProxy.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "");
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
        layoutParams6.setMarginEnd(iMeasureText);
        ActivityWatchlistDetailBinding activityWatchlistDetailBinding7 = watchlistDetailActivity.IsEnabledMessageCompanion;
        if (activityWatchlistDetailBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityWatchlistDetailBinding2 = activityWatchlistDetailBinding7;
        }
        activityWatchlistDetailBinding2.ICustomTabsServiceStubProxy.setLayoutParams(layoutParams6);
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        WatchlistDetailActivity watchlistDetailActivity = (WatchlistDetailActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistDetailActivity, "");
            Intrinsics.checkNotNullParameter(str, "");
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtilsCompanion(str), watchlistDetailActivity);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistDetailActivity, "");
        Intrinsics.checkNotNullParameter(str, "");
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtilsCompanion(str), watchlistDetailActivity);
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 71;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 36 / 0;
        }
        return unit2;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        WatchlistDetailActivity watchlistDetailActivity = this;
        ColorUtilsCompanion().IEngagementSignalsCallbackDefault().observe(watchlistDetailActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 107;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = WatchlistDetailActivity.ColorUtils(this.ColorUtilsCompanion, (WatchListDetailState) obj);
                int i5 = IsEnabledMessageCompanion + 119;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }));
        ColorUtilsCompanion().ICustomTabsCallback().observe(watchlistDetailActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 27;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = WatchlistDetailActivity.ColorUtilsCompanion(this.FlutterError, (String) obj);
                int i5 = ColorUtilsCompanion + 105;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        ColorUtilsCompanion().ICustomTabsCallbackStubProxy().observe(watchlistDetailActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 125;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) WatchlistDetailActivity.FlutterError(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{this.ColorUtils, (String) obj}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -523731857, 523731859);
                int i5 = IsEnabledMessage + 101;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                throw null;
            }
        }));
        ColorUtilsCompanion().ICustomTabsService().observe(watchlistDetailActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 27;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unitIsEnabledMessage = WatchlistDetailActivity.IsEnabledMessage(this.FlutterError);
                    int i4 = 71 / 0;
                } else {
                    unitIsEnabledMessage = WatchlistDetailActivity.IsEnabledMessage(this.FlutterError);
                }
                int i5 = IsEnabledMessageCompanion + 55;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }));
        int i2 = WakelockPlusApiCompanion + 75;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit Messages_gKt(WatchlistDetailActivity watchlistDetailActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailActivity, "");
        watchlistDetailActivity.ToggleMessageCompanion();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 97;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void FlutterError(Intent p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Window window = getWindow();
            if (window != null) {
                window.setExitTransition(TransitionInflater.from(this).inflateTransition(R.transition.ColorUtils));
                int i3 = Messages_gKt + 33;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
            startActivity(p0);
            overridePendingTransition(R.anim.IsEnabledMessageCompanion, R.anim.ColorUtils);
            return;
        }
        getWindow();
        throw null;
    }

    @Override // android.app.Activity
    public final void finish() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            super.finish();
            overridePendingTransition(R.anim.ColorUtils, R.anim.IsEnabledMessage);
            int i3 = Messages_gKt + 113;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.finish();
        overridePendingTransition(R.anim.ColorUtils, R.anim.IsEnabledMessage);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            int i4 = WakelockPlusApiCompanion + 27;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                finish();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            finish();
        }
        return super.onOptionsItemSelected(item);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        WatchlistDetailActivity watchlistDetailActivity = (WatchlistDetailActivity) objArr[0];
        float fFloatValue = ((Number) objArr[1]).floatValue();
        float fFloatValue2 = ((Number) objArr[2]).floatValue();
        SomaTooltip somaTooltip = (SomaTooltip) objArr[3];
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        WakelockPlusApiCompanion = i2 % 128;
        String string = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistDetailActivity, "");
            Intrinsics.checkNotNullParameter(somaTooltip, "");
            VerticalPosition verticalPosition = VerticalPosition.IsEnabledMessage;
            Intrinsics.checkNotNullParameter(verticalPosition, "");
            somaTooltip.IsEnabledMessage = verticalPosition;
            watchlistDetailActivity.getBaseContext();
            string.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistDetailActivity, "");
        Intrinsics.checkNotNullParameter(somaTooltip, "");
        VerticalPosition verticalPosition2 = VerticalPosition.IsEnabledMessage;
        Intrinsics.checkNotNullParameter(verticalPosition2, "");
        somaTooltip.IsEnabledMessage = verticalPosition2;
        Context baseContext = watchlistDetailActivity.getBaseContext();
        if (baseContext != null) {
            int i3 = Messages_gKt + 97;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 48 / 0;
                string = baseContext.getString(R.string.Messages_gKt);
            } else {
                string = baseContext.getString(R.string.Messages_gKt);
            }
        }
        somaTooltip.IsEnabledMessage(string);
        somaTooltip.ICustomTabsCallbackDefault = Float.valueOf(fFloatValue);
        somaTooltip._BOUNDARY = Float.valueOf(fFloatValue2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ToggleMessageCompanion() {
        /*
            r22 = this;
            r0 = r22
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity.WakelockPlusApiCompanion
            int r2 = r2 + 51
            int r3 = r2 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity.Messages_gKt = r3
            int r2 = r2 % r1
            r3 = 0
            r4 = 0
            java.lang.String r5 = ""
            if (r2 == 0) goto L1c
            br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBinding r2 = r0.IsEnabledMessageCompanion
            r6 = 84
            int r6 = r6 / r4
            if (r2 != 0) goto L24
            goto L20
        L1c:
            br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBinding r2 = r0.IsEnabledMessageCompanion
            if (r2 != 0) goto L24
        L20:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r2 = r3
        L24:
            com.xpinc.soma.toolbar.SomaToolbar r2 = r2.IEngagementSignalsCallbackDefault
            r6 = 3
            android.view.View r2 = r2.getChildAt(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)
            r7 = 1
            java.lang.Object[] r13 = new java.lang.Object[r7]
            r13[r4] = r2
            int r10 = br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()
            int r9 = br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()
            int r14 = br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()
            int r11 = br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()
            r19 = -1233743108(0xffffffffb67692fc, float:-3.6742413E-6)
            r15 = 1233743112(0x49896d08, float:1125793.0)
            r8 = r15
            r12 = r19
            java.lang.Object r2 = br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtils(r8, r9, r10, r11, r12, r13, r14)
            android.graphics.RectF r2 = (android.graphics.RectF) r2
            float r2 = r2.centerX()
            br.com.xpinc.stock.analysis.watchlistdetail.databinding.ActivityWatchlistDetailBinding r8 = r0.IsEnabledMessageCompanion
            if (r8 != 0) goto L70
            int r8 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity.WakelockPlusApiCompanion
            int r8 = r8 + 37
            int r9 = r8 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity.Messages_gKt = r9
            int r8 = r8 % r1
            if (r8 != 0) goto L69
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            goto L71
        L69:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r3.hashCode()
            throw r3
        L70:
            r3 = r8
        L71:
            com.xpinc.soma.toolbar.SomaToolbar r3 = r3.IEngagementSignalsCallbackDefault
            android.view.View r3 = r3.getChildAt(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
            java.lang.Object[] r6 = new java.lang.Object[r7]
            r6[r4] = r3
            int r17 = br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()
            int r16 = br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()
            int r21 = br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()
            int r18 = br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()
            r20 = r6
            java.lang.Object r3 = br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtils(r15, r16, r17, r18, r19, r20, r21)
            android.graphics.RectF r3 = (android.graphics.RectF) r3
            float r3 = r3.bottom
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity$$ExternalSyntheticLambda0 r6 = new br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity$$ExternalSyntheticLambda0
            r6.<init>()
            com.xpinc.soma.tooltip.SomaTooltip r2 = com.xpinc.soma.tooltip.SomaTooltipKt.IsEnabledMessage(r6)
            androidx.fragment.app.FragmentManager r3 = r22.getSupportFragmentManager()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r5)
            java.lang.String r5 = "SomaTooltip"
            r2.show(r3, r5)
            int r2 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity.WakelockPlusApiCompanion
            int r2 = r2 + 29
            int r3 = r2 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity.Messages_gKt = r3
            int r2 = r2 % r1
            if (r2 == 0) goto Lbe
            r1 = 86
            int r1 = r1 / r4
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity.ToggleMessageCompanion():void");
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchlistDetailActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static Intent ColorUtilsCompanion(Context p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intent = new Intent(p0, (Class<?>) WatchlistDetailActivity.class);
            intent.putExtra("QUOTE_NAME", p1);
            int i2 = IsEnabledMessage + 113;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return intent;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            int packedPositionType = 872 - ExpandableListView.getPackedPositionType(0L);
            int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[23], bArr[8], bArr[18], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), packedPositionType, tapTimeout, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((char) (ViewConfiguration.getLongPressTimeout() >> 16), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_search_bar_search).substring(1, 2).codePointAt(0) - 101, new char[]{35002, 52945, 19478, 28029}, new char[]{39869, 44363, 39332, 34527, 53176, 49455, 38618, 22007, 5953, 15324, 16264, 45859, 30799, 32807, 54311, 9905, 46581, 38775, 26317, 2512, 55287, 48491}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_dialog_touch_sensor).substring(0, 2).codePointAt(0) + 63362), new char[]{0, 0, 0, 0}, 786741394 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length(), new char[]{42037, 58552, 54830, 5367}, new char[]{5223, 50409, 43905, 31909, 39714, 64640, 35618, 12900, 47816, 26331, 3631, 8189, 63948, 44561, 24788}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cAlpha = (char) Color.alpha(0);
            int iIndexOf = 871 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
            int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 35;
            byte b = $$a[15];
            Object[] objArr5 = new Object[1];
            a(b, r15[12], b, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, iIndexOf, iResolveSizeAndState, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cMyPid = (char) (Process.myPid() >> 22);
                int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 873;
                int mode = View.MeasureSpec.getMode(0) + 35;
                byte b2 = $$a[11];
                Object[] objArr6 = new Object[1];
                a(r4[18], (byte) 32, b2, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cMyPid, iIndexOf2, mode, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i2 = ((int[]) objArr7[2])[0];
            int i3 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i4 = ~new Random().nextInt();
            int i5 = 206844020 + (((~(1054793588 | i4)) | 100796944) * (-828)) + ((i4 | 1054793588) * (-828)) + 878643484;
            int i6 = (i5 << 13) ^ i5;
            int i7 = i6 ^ (i6 >>> 17);
            ((int[]) objArr[0])[0] = i7 ^ (i7 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b((char) (Color.alpha(0) + 7303), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) + PaymentManager.ERROR_SESSION_LOCKED, new char[]{40981, 6731, 34683, 15644}, new char[]{40440, 40111, 49029, 25798, 53970, 39580, 60206, 61599, 35267, 26751, 40709, 4773, 61625, 20221, 62277, 60201}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 31897), new char[]{0, 0, 0, 0}, Color.blue(0), new char[]{53606, 45251, 43984, 52860}, new char[]{61665, 44393, 2491, 2624, 6067, 48466, 40522, 57156, 52179, 17631, 33940, 37320, 50767, 64000, 16439, 46463}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1071309709};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-16777216) - Color.rgb(0, 0, 0)), 1189 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 33 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1925593208, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                    int iIndexOf3 = 872 - TextUtils.indexOf("", "", 0);
                    int defaultSize = 35 - View.getDefaultSize(0, 0);
                    byte[] bArr2 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr2[18], (byte) 32, bArr2[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, iIndexOf3, defaultSize, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 1090 - Drawable.resolveOpacity(0, 0), ExpandableListView.getPackedPositionGroup(0L) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
                    int iMyPid = 872 - (Process.myPid() >> 22);
                    int i8 = 36 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    byte[] bArr3 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr3[18], (byte) 32, bArr3[11], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(mirror, iMyPid, i8, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_prompt_message).substring(0, 4).codePointAt(2) - 101), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.nav_app_bar_open_drawer_description).substring(15, 16).length() - 1, new char[]{35002, 52945, 19478, 28029}, new char[]{39869, 44363, 39332, 34527, 53176, 49455, 38618, 22007, 5953, 15324, 16264, 45859, 30799, 32807, 54311, 9905, 46581, 38775, 26317, 2512, 55287, 48491}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.generic_error_no_keyguard).substring(4, 6).codePointAt(1) + 63346), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.default_error_message).substring(7, 8).length() + 786741411, new char[]{42037, 58552, 54830, 5367}, new char[]{5223, 50409, 43905, 31909, 39714, 64640, 35618, 12900, 47816, 26331, 3631, 8189, 63948, 44561, 24788}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 873;
                        int iIndexOf4 = TextUtils.indexOf("", "", 0, 0) + 35;
                        byte b3 = $$a[15];
                        Object[] objArr17 = new Object[1];
                        a(b3, r11[12], b3, objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), modifierMetaStateMask, iIndexOf4, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char modifierMetaStateMask2 = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                        int i9 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 872;
                        int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 36;
                        byte[] bArr4 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr4[23], bArr4[8], bArr4[18], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask2, i9, iLastIndexOf, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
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
        if (((int[]) objArr[2])[0] == ((int[]) objArr[3])[0]) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i10 = ((int[]) objArr[0])[0];
            int i11 = ((int[]) objArr[2])[0];
            int i12 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iNextInt = new Random().nextInt(667103188);
            int i13 = ~iNextInt;
            int i14 = 135219446 + (((~(824424913 | i13)) | 43779618) * (-1188));
            int i15 = (~(iNextInt | (-824424914))) | 43779618;
            int i16 = ~(331165619 | i13);
            int i17 = i10 + i14 + ((i15 | i16) * 594) + (((~((-824424914) | i13)) | 537038912 | i16) * 594);
            int i18 = (i17 << 13) ^ i17;
            int i19 = i18 ^ (i18 >>> 17);
            ((int[]) objArr19[0])[0] = i19 ^ (i19 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 == null) {
            throw null;
        }
        int i20 = Messages_gKt + 5;
        WakelockPlusApiCompanion = i20 % 128;
        int i21 = 2;
        int i22 = i20 % 2 != 0 ? 0 : 1;
        while (i22 < strArr3.length) {
            int i23 = WakelockPlusApiCompanion + 35;
            Messages_gKt = i23 % 128;
            int i24 = i23 % i21;
            arrayList.add(strArr3[i22]);
            i22++;
            int i25 = Messages_gKt + 49;
            WakelockPlusApiCompanion = i25 % 128;
            i21 = 2;
            int i26 = i25 % 2;
        }
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        WatchlistDetailActivity watchlistDetailActivity = (WatchlistDetailActivity) objArr[0];
        BottomSheetOption bottomSheetOption = (BottomSheetOption) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(watchlistDetailActivity, bottomSheetOption);
        }
        ColorUtilsCompanion(watchlistDetailActivity, bottomSheetOption);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        WatchlistDetailActivity watchlistDetailActivity = (WatchlistDetailActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ToggleMessage(watchlistDetailActivity);
            Callback.onClick_exit();
            int i4 = Messages_gKt + 57;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return null;
            }
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static void ColorUtils() {
        FlutterError = 4626249980785337113L;
        ToggleMessageCompanion = 1705719595;
        ToggleMessage = (char) 8985;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = WakelockPlusApiCompanion + 55;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 == 0) {
            throw null;
        }
        int i4 = Messages_gKt + 27;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = Messages_gKt + 61;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setQuoteName(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.quoteName = str;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = Messages_gKt + 45;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setLoadingSelectionView(LoadingSelectionView loadingSelectionView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(loadingSelectionView, "");
        this.loadingSelectionView = loadingSelectionView;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 31;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(WatchlistDetailActivity watchlistDetailActivity, float f, float f2, SomaTooltip somaTooltip) {
        return (Unit) FlutterError(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{watchlistDetailActivity, Float.valueOf(f), Float.valueOf(f2), somaTooltip}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1699668799, -1699668799);
    }

    private static final Unit IsEnabledMessageCompanion(WatchlistDetailActivity watchlistDetailActivity, String str) {
        return (Unit) FlutterError(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{watchlistDetailActivity, str}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1621635190, -1621635185);
    }

    private static final Unit FlutterError(WatchlistDetailActivity watchlistDetailActivity, String str) {
        return (Unit) FlutterError(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{watchlistDetailActivity, str}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1454033601, -1454033600);
    }

    private static /* synthetic */ void ToggleMessage(WatchlistDetailActivity watchlistDetailActivity, View view) {
        int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        FlutterError(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{watchlistDetailActivity, view}, iFlutterError, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1374279301, -1374279298);
    }

    private static /* synthetic */ void IsEnabledMessage(WatchlistDetailActivity watchlistDetailActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                WakelockPlusApiCompanion(watchlistDetailActivity);
                Callback.onClick_exit();
            } else {
                WakelockPlusApiCompanion(watchlistDetailActivity);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(WatchlistDetailActivity watchlistDetailActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(watchlistDetailActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanion + 9;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static final /* synthetic */ String IsEnabledMessageCompanion(WatchlistDetailActivity watchlistDetailActivity) {
        return (String) FlutterError(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{watchlistDetailActivity}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 538216181, -538216177);
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistDetailActivity watchlistDetailActivity, WatchListDetailState watchListDetailState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(watchlistDetailActivity, watchListDetailState);
        }
        IsEnabledMessage(watchlistDetailActivity, watchListDetailState);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(WatchlistDetailActivity watchlistDetailActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        FlutterError(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{watchlistDetailActivity, view}, iFlutterError, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1374279301, -1374279298);
        int i4 = WakelockPlusApiCompanion + 67;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(WatchlistDetailActivity watchlistDetailActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(watchlistDetailActivity, view);
        int i4 = Messages_gKt + 73;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistDetailActivity watchlistDetailActivity, float f, float f2, SomaTooltip somaTooltip) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) FlutterError(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{watchlistDetailActivity, Float.valueOf(f), Float.valueOf(f2), somaTooltip}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1699668799, -1699668799);
        }
        int i3 = 24 / 0;
        return (Unit) FlutterError(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{watchlistDetailActivity, Float.valueOf(f), Float.valueOf(f2), somaTooltip}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1699668799, -1699668799);
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistDetailActivity watchlistDetailActivity, String str) {
        return (Unit) FlutterError(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{watchlistDetailActivity, str}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -523731857, 523731859);
    }

    public static /* synthetic */ Unit IsEnabledMessage(WatchlistDetailActivity watchlistDetailActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(watchlistDetailActivity);
        int i4 = Messages_gKt + 35;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitMessages_gKt;
    }

    public static /* synthetic */ void FlutterError(WatchlistDetailActivity watchlistDetailActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(watchlistDetailActivity, view);
        int i4 = Messages_gKt + 89;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistDetailActivity watchlistDetailActivity, BottomSheetOption bottomSheetOption) {
        return (Unit) FlutterError(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), new Object[]{watchlistDetailActivity, bottomSheetOption}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -297628596, 297628602);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WatchlistDetailActivity watchlistDetailActivity, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        Messages_gKt = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = watchlistDetailActivity;
            objArr[1] = str;
            int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
            obj.hashCode();
            throw null;
        }
        objArr[0] = watchlistDetailActivity;
        objArr[1] = str;
        int iFlutterError2 = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        Unit unit = (Unit) FlutterError(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), objArr, iFlutterError2, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1454033601, -1454033600);
        int i3 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        throw null;
    }
}
