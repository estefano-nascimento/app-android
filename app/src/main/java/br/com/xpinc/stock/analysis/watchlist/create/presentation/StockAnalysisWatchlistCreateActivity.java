package br.com.xpinc.stock.analysis.watchlist.create.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.view.NavBackStackEntry;
import androidx.view.NavController;
import androidx.view.NavDestination;
import androidx.view.NavDirections;
import br.com.xpinc.commons.shared.navcontroller.NavControllerProvider;
import br.com.xpinc.commons.shared.navcontroller.NavControllerProviderKt;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.stock.analysis.watchlist.create.R;
import br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistCreateActivityBinding;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistCreateNameFragmentDirections;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistCreateViewModel;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateButtonState;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import br.com.xpinc.stock.widget.bottomsheet.BottomSheetAlertDialog;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import com.adobe.marketing.mobile.services.ui.common.PresentationObserver;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.common.util.concurrent.AggregateFutureState;
import com.xpinc.soma.toolbar.SomaToolbar;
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
import o.ICustomTabsCallbackDefault;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u0018H\u0014J\u0006\u0010\u001c\u001a\u00020\u0018J\u0006\u0010\u001d\u001a\u00020\u0018J\u0012\u0010\u001e\u001a\u00020\u00182\b\b\u0002\u0010\u001f\u001a\u00020 H\u0002J\u0012\u0010!\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020\u0018H\u0016J\b\u0010%\u001a\u00020\u0018H\u0016J\b\u0010&\u001a\u00020\u0018H\u0002J\u000e\u0010'\u001a\u00020\u00182\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020\u0018J\u0010\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020 H\u0002J\b\u0010-\u001a\u00020\u0018H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/StockAnalysisWatchlistCreateActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "vm", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistCreateViewModel;", "getVm", "()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistCreateViewModel;", "vm$delegate", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "_binding", "Lbr/com/xpinc/stock/analysis/watchlist/create/databinding/StockAnalysisWatchlistCreateActivityBinding;", "binding", "getBinding", "()Lbr/com/xpinc/stock/analysis/watchlist/create/databinding/StockAnalysisWatchlistCreateActivityBinding;", "navController", "Landroidx/navigation/NavController;", "getNavController", "()Landroidx/navigation/NavController;", "navController$delegate", "Lbr/com/xpinc/commons/shared/navcontroller/NavControllerProvider;", "showSearchView", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "setupWidgets", "setupToolbar", "setToolbarTitle", "title", "", "startActivity", "intent", "Landroid/content/Intent;", "finish", "onBackPressed", "setupObservers", "createWatchlistSuccess", "watchlist", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "showSymbolSearch", "showSymbolsListLimitReachedDialog", "description", "setupListeners", "Companion", "create_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAnalysisWatchlistCreateActivity extends BaseMvvmActivity {
    private static int ArtificialStackFrames;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;
    public static final Companion FlutterError;
    private static char Messages_gKt;
    private static long ToggleMessageCompanion;
    private static int WakelockPlusApiCompanion;
    private StockAnalysisWatchlistCreateActivityBinding ColorUtils;
    private boolean IsEnabledMessage;
    private final NavControllerProvider IsEnabledMessageCompanion = NavControllerProviderKt.ColorUtilsCompanion(this, R.id.IsEnabledMessageCompanion);
    private final ViewModelDelegate ToggleMessage;
    private static final byte[] $$c = {83, 112, 69, 120};
    private static final int $$d = 38;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {124, 80, -92, 124, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 119;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r6, byte r7, short r8) {
        /*
            byte[] r0 = br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity.$$c
            int r7 = r7 * 2
            int r1 = r7 + 1
            int r6 = r6 * 3
            int r6 = 3 - r6
            int r8 = 68 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r8 = r6
            r4 = r7
            r3 = r2
            goto L2a
        L15:
            r3 = r2
            r5 = r8
            r8 = r6
            r6 = r5
        L19:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r8 = r8 + 1
            if (r3 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L26:
            int r3 = r3 + 1
            r4 = r0[r8]
        L2a:
            int r6 = r6 + r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity.$$e(short, byte, short):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~i5;
        int i9 = (~(i7 | i8)) | (~(i8 | i6));
        int i10 = ~i6;
        int i11 = i9 | (~(i10 | i3 | i5));
        int i12 = i8 | i3;
        int i13 = (~(i6 | i3)) | (~i12);
        int i14 = i12 | i10;
        int i15 = i3 + i5 + i2 + ((-1468046718) * i4) + (327422179 * i);
        int i16 = i15 * i15;
        int i17 = (677926197 * i3) + 1810235392 + (1154460365 * i5) + (i11 * (-238267084)) + ((-238267084) * i13) + (238267084 * i14) + (916193280 * i2) + (1933049856 * i4) + (743702528 * i) + (286654464 * i16);
        int i18 = (i3 * (-645773371)) + 280972133 + (i5 * (-645772067)) + (i11 * (-652)) + (i13 * (-652)) + (i14 * 652) + (i2 * (-645772719)) + (i4 * 1523302178) + (i * 1475409363) + (i16 * (-1007288320));
        switch (i17 + (i18 * i18 * (-492175360))) {
            case 1:
                StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity = (StockAnalysisWatchlistCreateActivity) objArr[0];
                View view = (View) objArr[1];
                int i19 = 2 % 2;
                int i20 = WakelockPlusApi + 117;
                WakelockPlusApiCompanioncodec2 = i20 % 128;
                int i21 = i20 % 2;
                IsEnabledMessage(stockAnalysisWatchlistCreateActivity, view);
                int i22 = WakelockPlusApi + 29;
                WakelockPlusApiCompanioncodec2 = i22 % 128;
                int i23 = i22 % 2;
                return null;
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                return FlutterError(objArr);
            case 6:
                return Messages_gKt(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            int r0 = 25 - r6
            int r7 = r7 * 3
            int r7 = r7 + 67
            int r8 = r8 * 3
            int r8 = 36 - r8
            byte[] r1 = br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity.$$a
            byte[] r0 = new byte[r0]
            int r6 = 24 - r6
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r6
            r7 = r8
            r4 = r2
            goto L2e
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L27:
            int r8 = r8 + 1
            r3 = r1[r8]
            r5 = r8
            r8 = r7
            r7 = r5
        L2e:
            int r3 = -r3
            int r8 = r8 + r3
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity.a(byte, byte, int, java.lang.Object[]):void");
    }

    public StockAnalysisWatchlistCreateActivity() {
        final StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity = this;
        this.ToggleMessage = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(StockAnalysisWatchlistCreateViewModel.class), stockAnalysisWatchlistCreateActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int FlutterError;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtils + 45;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    stockAnalysisWatchlistCreateActivity.getVmFactory();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = stockAnalysisWatchlistCreateActivity.getVmFactory();
                int i3 = ColorUtils + 17;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 93;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    ColorUtils();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
                int i3 = ColorUtils + 89;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 82 / 0;
                }
                return daggerViewModelFactoryColorUtils;
            }
        });
    }

    static {
        ArtificialStackFrames = 1;
        IsEnabledMessageCompanion();
        ColorUtilsCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(StockAnalysisWatchlistCreateActivity.class, "vm", "getVm()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistCreateViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(StockAnalysisWatchlistCreateActivity.class, "navController", "getNavController()Landroidx/navigation/NavController;", 0))};
        FlutterError = new Companion(null);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        ArtificialStackFrames = i % 128;
        if (i % 2 == 0) {
            int i2 = 78 / 0;
        }
    }

    private final StockAnalysisWatchlistCreateViewModel FlutterError() {
        ViewModelDelegate viewModelDelegate;
        StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.ToggleMessage;
            stockAnalysisWatchlistCreateActivity = this;
            kProperty = ColorUtilsCompanion[0];
        } else {
            viewModelDelegate = this.ToggleMessage;
            stockAnalysisWatchlistCreateActivity = this;
            kProperty = ColorUtilsCompanion[0];
        }
        StockAnalysisWatchlistCreateViewModel stockAnalysisWatchlistCreateViewModel = (StockAnalysisWatchlistCreateViewModel) viewModelDelegate.FlutterError(stockAnalysisWatchlistCreateActivity, kProperty);
        int i3 = WakelockPlusApi + 99;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return stockAnalysisWatchlistCreateViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final StockAnalysisWatchlistCreateActivityBinding IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockAnalysisWatchlistCreateActivityBinding stockAnalysisWatchlistCreateActivityBinding = this.ColorUtils;
        Intrinsics.checkNotNull(stockAnalysisWatchlistCreateActivityBinding);
        int i4 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return stockAnalysisWatchlistCreateActivityBinding;
        }
        throw null;
    }

    private final NavController ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        NavController navControllerColorUtils = this.IsEnabledMessageCompanion.ColorUtils(this, ColorUtilsCompanion[1]);
        int i4 = WakelockPlusApi + 81;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return navControllerColorUtils;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle savedInstanceState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(savedInstanceState);
        this.ColorUtils = StockAnalysisWatchlistCreateActivityBinding.FlutterError(getLayoutInflater());
        setContentView(IsEnabledMessage().ColorUtilsCompanion());
        getLifecycle().addObserver(FlutterError());
        Messages_gKt();
        WakelockPlusApi();
        ToggleMessageCompanion();
        int i4 = WakelockPlusApi + 65;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        this.ColorUtils = null;
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApi + 67;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 4 / 0;
        }
    }

    private void Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 23;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage();
        int i4 = WakelockPlusApi + 87;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ToggleMessage() {
        int i = 2 % 2;
        SomaToolbar somaToolbar = IsEnabledMessage().FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        String string = getResources().getString(R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaToolbarExtensionsKt.FlutterError(somaToolbar, this, string, false, 4);
        IsEnabledMessage().FlutterError.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 85;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.ColorUtils, view};
                StockAnalysisWatchlistCreateActivity.ColorUtilsCompanion(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), -1018260293, PresentationObserver.Companion.IsEnabledMessageCompanion(), 1018260294, PresentationObserver.Companion.IsEnabledMessageCompanion(), objArr);
                int i5 = IsEnabledMessage + 89;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = WakelockPlusApiCompanioncodec2 + 5;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessageCompanion(StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockAnalysisWatchlistCreateActivity, "");
            stockAnalysisWatchlistCreateActivity.onBackPressed();
        } else {
            Intrinsics.checkNotNullParameter(stockAnalysisWatchlistCreateActivity, "");
            stockAnalysisWatchlistCreateActivity.onBackPressed();
            throw null;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        stockAnalysisWatchlistCreateActivity.ColorUtils("");
        int i4 = WakelockPlusApi + 107;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils(final String str) {
        int i = 2 % 2;
        ActivityExtensionsKt.ColorUtilsCompanion(this, 200L, new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 123;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.ColorUtilsCompanion, str};
                    return (Unit) StockAnalysisWatchlistCreateActivity.ColorUtilsCompanion(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), -2029524610, PresentationObserver.Companion.IsEnabledMessageCompanion(), 2029524616, PresentationObserver.Companion.IsEnabledMessageCompanion(), objArr);
                }
                Object[] objArr2 = {this.ColorUtilsCompanion, str};
                int i4 = 26 / 0;
                return (Unit) StockAnalysisWatchlistCreateActivity.ColorUtilsCompanion(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), -2029524610, PresentationObserver.Companion.IsEnabledMessageCompanion(), 2029524616, PresentationObserver.Companion.IsEnabledMessageCompanion(), objArr2);
            }
        });
        int i2 = WakelockPlusApi + 119;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Unit unit;
        StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity = (StockAnalysisWatchlistCreateActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockAnalysisWatchlistCreateActivity, "");
            Intrinsics.checkNotNullParameter(str, "");
            stockAnalysisWatchlistCreateActivity.IsEnabledMessage().FlutterError.setTitle(str);
            unit = Unit.INSTANCE;
            int i3 = 98 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockAnalysisWatchlistCreateActivity, "");
            Intrinsics.checkNotNullParameter(str, "");
            stockAnalysisWatchlistCreateActivity.IsEnabledMessage().FlutterError.setTitle(str);
            unit = Unit.INSTANCE;
        }
        int i4 = WakelockPlusApi + 7;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            super.startActivity(intent);
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
            int i3 = 33 / 0;
        } else {
            super.startActivity(intent);
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.finish();
        overridePendingTransition(br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessage);
        int i4 = WakelockPlusApi + 53;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        NavDestination navDestination;
        int i = 2 % 2;
        NavBackStackEntry navBackStackEntryLastOrNull = ColorUtils().IsEnabledMessage().lastOrNull();
        if (navBackStackEntryLastOrNull != null) {
            navDestination = navBackStackEntryLastOrNull.ColorUtilsCompanion;
            int i2 = WakelockPlusApiCompanioncodec2 + 15;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
        } else {
            navDestination = null;
        }
        Integer numValueOf = navDestination != null ? Integer.valueOf(navDestination.Messages_gKt) : null;
        int i4 = R.id.ICustomTabsServiceDefault;
        if (numValueOf != null) {
            int i5 = WakelockPlusApi + 45;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            if (numValueOf.intValue() == i4) {
                FlutterError().ColorUtilsCompanion();
                int i7 = WakelockPlusApi + 109;
                WakelockPlusApiCompanioncodec2 = i7 % 128;
                int i8 = i7 % 2;
                return;
            }
        }
        int i9 = R.id.ICustomTabsCallbackStubProxy;
        if (numValueOf != null) {
            int i10 = WakelockPlusApi + 71;
            WakelockPlusApiCompanioncodec2 = i10 % 128;
            int i11 = i10 % 2;
            if (numValueOf.intValue() == i9) {
                finish();
                return;
            }
        }
        onSupportNavigateUp();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity r4, br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity.WakelockPlusApi
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState$CreateName r1 = br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.CreateName.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            r3 = 13
            int r3 = r3 / 0
            r3 = 1
            r1 = r1 ^ r3
            if (r1 == r3) goto L35
            goto L2d
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState$CreateName r1 = br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.CreateName.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r1 == 0) goto L35
        L2d:
            androidx.navigation.NavController r4 = r4.ColorUtils()
            r4.WakelockPlusApi()
            goto L95
        L35:
            br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState$ChooseSymbols r1 = br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.ChooseSymbols.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r1 == 0) goto L4a
            r4.WakelockPlusApiCompanionExternalSyntheticLambda1()
            int r4 = br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity.WakelockPlusApiCompanioncodec2
            int r4 = r4 + 53
            int r5 = r4 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity.WakelockPlusApi = r5
            int r4 = r4 % r0
            goto L95
        L4a:
            br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState$Error r1 = br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.Error.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r1 == 0) goto L6f
            br.com.xpinc.stock.widget.xpviewcomponents.XPSnackBar r5 = br.com.xpinc.stock.widget.xpviewcomponents.XPSnackBar.INSTANCE
            br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistCreateActivityBinding r0 = r4.IsEnabledMessage()
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.ColorUtilsCompanion()
            android.view.View r0 = (android.view.View) r0
            android.content.res.Resources r4 = r4.getResources()
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.R.string.FlutterError
            java.lang.String r4 = r4.getString(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            br.com.xpinc.stock.widget.xpviewcomponents.XPSnackBarKt.ColorUtils(r5, r0, r4)
            goto L95
        L6f:
            boolean r1 = r5 instanceof br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.SymbolsListLimitReached
            if (r1 == 0) goto L7d
            br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState$SymbolsListLimitReached r5 = (br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.SymbolsListLimitReached) r5
            java.lang.String r5 = r5.FlutterError()
            r4.IsEnabledMessage(r5)
            goto L95
        L7d:
            boolean r1 = r5 instanceof br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.Success
            if (r1 == 0) goto La3
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity.WakelockPlusApi
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L98
            br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState$Success r5 = (br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.Success) r5
            br.com.xpinc.stock.exchange.domain.model.Watchlist r5 = r5.ColorUtils()
            r4.IsEnabledMessageCompanion(r5)
        L95:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L98:
            br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState$Success r5 = (br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState.Success) r5
            br.com.xpinc.stock.exchange.domain.model.Watchlist r5 = r5.ColorUtils()
            r4.IsEnabledMessageCompanion(r5)
            r4 = 0
            throw r4
        La3:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity.ColorUtils(br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity, br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.WatchlistCreateViewModelState):kotlin.Unit");
    }

    private static void b(char c, char[] cArr, int i, char[] cArr2, char[] cArr3, Object[] objArr) throws Throwable {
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
        while (iCustomTabsCallbackDefault.FlutterError < length3) {
            int i4 = $11 + 95;
            $10 = i4 % 128;
            int i5 = i4 % 2;
            try {
                Object[] objArr2 = new Object[1];
                objArr2[i3] = iCustomTabsCallbackDefault;
                Object objColorUtils = ICustomTabsService.ColorUtils(977067508);
                if (objColorUtils == null) {
                    char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
                    int iKeyCodeFromString = 807 - KeyEvent.keyCodeFromString("");
                    int i6 = 36 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                    byte b = (byte) i3;
                    byte b2 = b;
                    String str$$e = $$e(b, b2, (byte) (b2 + 1));
                    Class[] clsArr = new Class[1];
                    clsArr[i3] = Object.class;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(tapTimeout, iKeyCodeFromString, i6, -1047576528, false, str$$e, clsArr);
                }
                int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                try {
                    Object[] objArr3 = new Object[1];
                    objArr3[i3] = iCustomTabsCallbackDefault;
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(1440359986);
                    if (objColorUtils2 == null) {
                        char scrollBarSize = (char) (46053 - (ViewConfiguration.getScrollBarSize() >> 8));
                        int i7 = (TypedValue.complexToFraction(i3, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i3, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 3120;
                        int capsMode = 63 - TextUtils.getCapsMode("", i3, i3);
                        byte b3 = (byte) i3;
                        byte b4 = b3;
                        String str$$e2 = $$e(b3, b4, (byte) (b4 + 3));
                        Class[] clsArr2 = new Class[1];
                        clsArr2[i3] = Object.class;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize, i7, capsMode, -1368802314, false, str$$e2, clsArr2);
                    }
                    int iIntValue2 = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                    int i8 = cArr4[iCustomTabsCallbackDefault.FlutterError % 4] * 32718;
                    try {
                        Object[] objArr4 = new Object[3];
                        objArr4[2] = Integer.valueOf(cArr5[iIntValue]);
                        objArr4[1] = Integer.valueOf(i8);
                        objArr4[i3] = iCustomTabsCallbackDefault;
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(-2132468917);
                        if (objColorUtils3 == null) {
                            byte b5 = (byte) i3;
                            byte b6 = b5;
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (27399 - TextUtils.getOffsetBefore("", i3)), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1246, ImageFormat.getBitsPerPixel(i3) + 7, 2069268111, false, $$e(b5, b6, b6), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                        }
                        ((Method) objColorUtils3).invoke(null, objArr4);
                        try {
                            Object[] objArr5 = {Integer.valueOf(cArr4[iIntValue2] * 32718), Integer.valueOf(cArr5[iIntValue])};
                            Object objColorUtils4 = ICustomTabsService.ColorUtils(1246256507);
                            if (objColorUtils4 == null) {
                                byte b7 = (byte) 0;
                                byte b8 = b7;
                                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 64823), (ViewConfiguration.getTapTimeout() >> 16) + 1221, TextUtils.indexOf("", "") + 26, -1308901185, false, $$e(b7, b8, (byte) (b8 + 2)), new Class[]{Integer.TYPE, Integer.TYPE});
                            }
                            cArr5[iIntValue2] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                            cArr4[iIntValue2] = iCustomTabsCallbackDefault.ColorUtils;
                            cArr6[iCustomTabsCallbackDefault.FlutterError] = (char) (((((long) (cArr4[iIntValue2] ^ cArr3[iCustomTabsCallbackDefault.FlutterError])) ^ (ToggleMessageCompanion ^ 4626249980785337113L)) ^ ((long) ((int) (((long) WakelockPlusApiCompanion) ^ 4626249980785337113L)))) ^ ((long) ((char) (((long) Messages_gKt) ^ 4626249980785337113L))));
                            iCustomTabsCallbackDefault.FlutterError++;
                            i3 = 0;
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause == null) {
                                throw th;
                            }
                            throw cause;
                        }
                    } catch (Throwable th2) {
                        Throwable cause2 = th2.getCause();
                        if (cause2 == null) {
                            throw th2;
                        }
                        throw cause2;
                    }
                } catch (Throwable th3) {
                    Throwable cause3 = th3.getCause();
                    if (cause3 == null) {
                        throw th3;
                    }
                    throw cause3;
                }
            } catch (Throwable th4) {
                Throwable cause4 = th4.getCause();
                if (cause4 == null) {
                    throw th4;
                }
                throw cause4;
            }
        }
        String str = new String(cArr6);
        int i9 = $10 + 41;
        $11 = i9 % 128;
        int i10 = i9 % 2;
        objArr[0] = str;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity = (StockAnalysisWatchlistCreateActivity) objArr[0];
        WatchlistCreateButtonState watchlistCreateButtonState = (WatchlistCreateButtonState) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 21;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockAnalysisWatchlistCreateActivity, "");
        stockAnalysisWatchlistCreateActivity.IsEnabledMessage().ColorUtils.setLoading(false);
        if (!(!Intrinsics.areEqual(watchlistCreateButtonState, WatchlistCreateButtonState.Disable.INSTANCE))) {
            stockAnalysisWatchlistCreateActivity.IsEnabledMessage().ColorUtils.setEnabled(false);
        } else if (Intrinsics.areEqual(watchlistCreateButtonState, WatchlistCreateButtonState.Enable.INSTANCE)) {
            int i4 = WakelockPlusApiCompanioncodec2 + 59;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            stockAnalysisWatchlistCreateActivity.IsEnabledMessage().ColorUtils.setEnabled(true);
        } else {
            if (!Intrinsics.areEqual(watchlistCreateButtonState, WatchlistCreateButtonState.Loading.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            int i6 = WakelockPlusApiCompanioncodec2 + 117;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 != 0) {
                stockAnalysisWatchlistCreateActivity.IsEnabledMessage().ColorUtils.setLoading(true);
                stockAnalysisWatchlistCreateActivity.IsEnabledMessage().ColorUtils.setEnabled(true);
            } else {
                stockAnalysisWatchlistCreateActivity.IsEnabledMessage().ColorUtils.setLoading(true);
                stockAnalysisWatchlistCreateActivity.IsEnabledMessage().ColorUtils.setEnabled(false);
            }
        }
        return Unit.INSTANCE;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity = this;
        FlutterError().FlutterError().observe(stockAnalysisWatchlistCreateActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.IsEnabledMessage, (WatchlistCreateViewModelState) obj};
                    unit = (Unit) StockAnalysisWatchlistCreateActivity.ColorUtilsCompanion(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), 228793137, PresentationObserver.Companion.IsEnabledMessageCompanion(), -228793137, PresentationObserver.Companion.IsEnabledMessageCompanion(), objArr);
                    int i4 = 84 / 0;
                } else {
                    Object[] objArr2 = {this.IsEnabledMessage, (WatchlistCreateViewModelState) obj};
                    unit = (Unit) StockAnalysisWatchlistCreateActivity.ColorUtilsCompanion(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), 228793137, PresentationObserver.Companion.IsEnabledMessageCompanion(), -228793137, PresentationObserver.Companion.IsEnabledMessageCompanion(), objArr2);
                }
                int i5 = ColorUtils + 35;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }));
        FlutterError().IsEnabledMessage().observe(stockAnalysisWatchlistCreateActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 83;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockAnalysisWatchlistCreateActivity.IsEnabledMessage(this.ColorUtils, (WatchlistCreateButtonState) obj);
                int i5 = IsEnabledMessageCompanion + 21;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }));
        FlutterError().ColorUtils().observe(stockAnalysisWatchlistCreateActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 61;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockAnalysisWatchlistCreateActivity.IsEnabledMessage(this.FlutterError, (Integer) obj);
                int i5 = ColorUtilsCompanion + 29;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }));
        int i2 = WakelockPlusApiCompanioncodec2 + 67;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockAnalysisWatchlistCreateActivity, "");
        stockAnalysisWatchlistCreateActivity.IsEnabledMessage().ColorUtilsCompanion.setProgress(num.intValue());
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 43;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void IsEnabledMessageCompanion(Watchlist watchlist) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlist, "");
        Intent intent = new Intent();
        intent.putExtra("watchlist", watchlist);
        setResult(-1, intent);
        finish();
        int i2 = WakelockPlusApi + 99;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 49 / 0;
        }
    }

    private void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 91;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(this);
        this.IsEnabledMessage = true;
        invalidateOptionsMenu();
        NavController navControllerColorUtils = ColorUtils();
        StockAnalysisWatchlistCreateNameFragmentDirections.Companion companion = StockAnalysisWatchlistCreateNameFragmentDirections.INSTANCE;
        NavDirections navDirectionsIsEnabledMessageCompanion = StockAnalysisWatchlistCreateNameFragmentDirections.Companion.IsEnabledMessageCompanion();
        Intrinsics.checkNotNullParameter(navDirectionsIsEnabledMessageCompanion, "");
        navControllerColorUtils.IsEnabledMessageCompanion(navDirectionsIsEnabledMessageCompanion.getIsEnabledMessageCompanion(), navDirectionsIsEnabledMessageCompanion.getColorUtils(), null);
        int i4 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 49 / 0;
        }
    }

    private static final Unit WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 27;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(String str) {
        int i = 2 % 2;
        BottomSheetAlertDialog.Builder builder = new BottomSheetAlertDialog.Builder();
        String string = getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string, "");
        BottomSheetAlertDialog.Builder builderIsEnabledMessageCompanion = builder.ColorUtilsCompanion(string).ColorUtils(str).IsEnabledMessageCompanion(true);
        String string2 = getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        BottomSheetAlertDialog.Builder.ColorUtils(builderIsEnabledMessageCompanion, string2, new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 119;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockAnalysisWatchlistCreateActivity.ColorUtilsCompanion();
                if (i4 != 0) {
                    int i5 = 22 / 0;
                }
                return unitColorUtilsCompanion;
            }
        }).ColorUtilsCompanion().ColorUtils().show(getSupportFragmentManager(), Reflection.getOrCreateKotlinClass(BottomSheetAlertDialog.class).getSimpleName());
        int i2 = WakelockPlusApi + 101;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        IsEnabledMessage().ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.StockAnalysisWatchlistCreateActivity$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 91;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockAnalysisWatchlistCreateActivity.IsEnabledMessageCompanion(this.FlutterError, view);
                if (i4 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = WakelockPlusApi + 107;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtilsCompanion(StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 97;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockAnalysisWatchlistCreateActivity, "");
            stockAnalysisWatchlistCreateActivity.FlutterError().IsEnabledMessage(stockAnalysisWatchlistCreateActivity.IsEnabledMessage().ColorUtils.getText().toString());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockAnalysisWatchlistCreateActivity, "");
        stockAnalysisWatchlistCreateActivity.FlutterError().IsEnabledMessage(stockAnalysisWatchlistCreateActivity.IsEnabledMessage().ColorUtils.getText().toString());
        int i3 = WakelockPlusApi + 113;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/StockAnalysisWatchlistCreateActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/content/Intent;", "ColorUtils", "(Landroid/content/Context;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static Intent ColorUtils(Context p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = new Intent(p0, (Class<?>) StockAnalysisWatchlistCreateActivity.class);
            int i2 = ColorUtils + 33;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i;
        int i2 = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
            int iRed = Color.red(0) + 872;
            int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[15], bArr[18], bArr[34], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, iRed, jumpTapTimeout, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((char) KeyEvent.getDeadChar(0, 0), new char[]{58360, 34890, 26363, 33298}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, new char[]{47540, 21539, 64572, 24649}, new char[]{40208, 34987, 30071, 53729, 41498, 29455, 5715, 64862, 49428, 64136, 33591, 44534, 23205, 13870, 34557, 32862, 46107, 56506, 17397, 42760, 24715, 19270}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 10348), new char[]{58360, 34890, 26363, 33298}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 1450440243, new char[]{17679, 29686, 36694, 41512}, new char[]{54134, 1881, 40183, 42978, 27188, 38675, 54322, 65215, 31489, 25357, 63759, 31240, 53852, 17575, 29328}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char size = (char) View.MeasureSpec.getSize(0);
            int modifierMetaStateMask = 871 - ((byte) KeyEvent.getModifierMetaStateMask());
            int iMyTid = (Process.myTid() >> 22) + 35;
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[23], bArr2[15], bArr2[29], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(size, modifierMetaStateMask, iMyTid, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
                int i3 = 872 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                int iKeyCodeFromString = 35 - KeyEvent.keyCodeFromString("");
                byte[] bArr3 = $$a;
                byte b = bArr3[7];
                byte b2 = bArr3[11];
                byte b3 = bArr3[15];
                Object[] objArr6 = new Object[1];
                a(b, b2, b3, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(mirror, i3, iKeyCodeFromString, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int streamVolume = ((AudioManager) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getStreamVolume(3);
            int i6 = (((513515504 + (((~(streamVolume | 433479823)) | (-722110710)) * (-668))) + ((433479823 | (~((-722110710) | streamVolume))) * 1336)) + ((streamVolume | (-570984561)) * 668)) - 1555155000;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr[0])[0] = i8 ^ (i8 << 5);
            i = 2;
        } else {
            Object[] objArr8 = new Object[1];
            b((char) (23824 - ExpandableListView.getPackedPositionType(0L)), new char[]{58360, 34890, 26363, 33298}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_period_toggle_description).substring(0, 5).length() - 5, new char[]{15976, 6505, 4148, 44637}, new char[]{51366, 3747, 60438, 20865, 51943, 62014, 58672, 29521, 3353, 43319, 27025, 1978, 44604, 24399, 24656, 23941}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 45572), new char[]{58360, 34890, 26363, 33298}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_error_hw_not_present).substring(4, 6).codePointAt(1) - 100, new char[]{44825, 58333, 5659, 42674}, new char[]{43806, 8269, 43992, 2459, 20085, 18754, 17309, 58316, 3931, 235, 9711, 58331, 59092, 64092, 144, 13705}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {622776972};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ExpandableListView.getPackedPositionType(0L), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1188, 34 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1555155000, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 872;
                    int maxKeyCode = 35 - (KeyEvent.getMaxKeyCode() >> 16);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[7], bArr4[11], bArr4[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), scrollBarSize, maxKeyCode, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ExpandableListView.getPackedPositionChild(0L) + 1), 1091 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), TextUtils.getCapsMode("", 0, 0) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char mode = (char) View.MeasureSpec.getMode(0);
                    int iIndexOf = TextUtils.indexOf("", "", 0, 0) + 872;
                    int doubleTapTimeout = 35 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[7], bArr5[11], bArr5[15], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(mode, iIndexOf, doubleTapTimeout, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_paused_for_network).substring(0, 10).codePointAt(6) - 97), new char[]{58360, 34890, 26363, 33298}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18, new char[]{47540, 21539, 64572, 24649}, new char[]{40208, 34987, 30071, 53729, 41498, 29455, 5715, 64862, 49428, 64136, 33591, 44534, 23205, 13870, 34557, 32862, 46107, 56506, 17397, 42760, 24715, 19270}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 10348), new char[]{58360, 34890, 26363, 33298}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_alt_shortcut_label).substring(0, 4).codePointAt(0) + 1450440196, new char[]{17679, 29686, 36694, 41512}, new char[]{54134, 1881, 40183, 42978, 27188, 38675, 54322, 65215, 31489, 25357, 63759, 31240, 53852, 17575, 29328}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c = (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                        int iResolveSize = View.resolveSize(0, 0) + 872;
                        int iMyPid = 35 - (Process.myPid() >> 22);
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr6[23], bArr6[15], bArr6[29], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c, iResolveSize, iMyPid, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(0L));
                        int offsetBefore = TextUtils.getOffsetBefore("", 0) + 872;
                        int iIndexOf2 = 35 - TextUtils.indexOf("", "");
                        byte[] bArr7 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr7[15], bArr7[18], bArr7[34], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, offsetBefore, iIndexOf2, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i9 = WakelockPlusApi + 51;
                    WakelockPlusApiCompanioncodec2 = i9 % 128;
                    i = 2;
                    int i10 = i9 % 2;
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
        int i12 = ((int[]) objArr[i])[0];
        if (i12 != i11) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i13 = WakelockPlusApiCompanioncodec2 + 27;
                WakelockPlusApi = i13 % 128;
                int i14 = i13 % 2;
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i12));
        }
        int i15 = WakelockPlusApi + 59;
        WakelockPlusApiCompanioncodec2 = i15 % 128;
        int i16 = i15 % i;
        Object[] objArr18 = new Object[4];
        objArr18[0] = new int[1];
        objArr18[i] = new int[]{i};
        objArr18[3] = new int[]{i};
        int i17 = ((int[]) objArr[0])[0];
        int i18 = ((int[]) objArr[i])[0];
        int i19 = ((int[]) objArr[3])[0];
        objArr18[1] = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i20 = ~iIdentityHashCode;
        int i21 = i17 + 749965636 + ((iIdentityHashCode | 427067068) * 140) + (((~(427067068 | i20)) | 570974272) * (-280)) + (((~(iIdentityHashCode | (-570974273))) | (~(728523464 | i20)) | 269517876) * 140);
        int i22 = (i21 << 13) ^ i21;
        int i23 = i22 ^ (i22 >>> 17);
        ((int[]) objArr18[0])[0] = i23 ^ (i23 << 5);
        int i24 = WakelockPlusApiCompanioncodec2 + 71;
        WakelockPlusApi = i24 % 128;
        if (i24 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity = (StockAnalysisWatchlistCreateActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 11;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = PresentationObserver.Companion.IsEnabledMessageCompanion();
        Unit unit = (Unit) ColorUtilsCompanion(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), 713618076, PresentationObserver.Companion.IsEnabledMessageCompanion(), -713618071, iIsEnabledMessageCompanion, new Object[]{stockAnalysisWatchlistCreateActivity, str});
        int i4 = WakelockPlusApi + 15;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity = (StockAnalysisWatchlistCreateActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 121;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = WakelockPlusApi + 109;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity = (StockAnalysisWatchlistCreateActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(stockAnalysisWatchlistCreateActivity);
                Callback.onClick_exit();
                int i4 = 17 / 0;
            } else {
                ColorUtilsCompanion(stockAnalysisWatchlistCreateActivity);
                Callback.onClick_exit();
            }
            int i5 = WakelockPlusApi + 57;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 48 / 0;
            }
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity = (StockAnalysisWatchlistCreateActivity) objArr[0];
        WatchlistCreateViewModelState watchlistCreateViewModelState = (WatchlistCreateViewModelState) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 51;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stockAnalysisWatchlistCreateActivity, watchlistCreateViewModelState);
        int i4 = WakelockPlusApi + 33;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    static void IsEnabledMessageCompanion() {
        ToggleMessageCompanion = -4458041211901132575L;
        WakelockPlusApiCompanion = -1159847143;
        Messages_gKt = (char) 8985;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 79;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 79;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        ColorUtilsCompanion(AggregateFutureState.AnonymousClass1.ColorUtilsCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), -1853605402, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 1701200368, 1853605406, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 377914225, new Object[]{this});
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = WakelockPlusApiCompanioncodec2 + 95;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ColorUtils(StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity, WatchlistCreateButtonState watchlistCreateButtonState) {
        Object[] objArr = {stockAnalysisWatchlistCreateActivity, watchlistCreateButtonState};
        return (Unit) ColorUtilsCompanion(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), 1601101074, PresentationObserver.Companion.IsEnabledMessageCompanion(), -1601101072, PresentationObserver.Companion.IsEnabledMessageCompanion(), objArr);
    }

    private static final Unit ColorUtilsCompanion(StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity, String str) {
        Object[] objArr = {stockAnalysisWatchlistCreateActivity, str};
        return (Unit) ColorUtilsCompanion(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), 713618076, PresentationObserver.Companion.IsEnabledMessageCompanion(), -713618071, PresentationObserver.Companion.IsEnabledMessageCompanion(), objArr);
    }

    private static /* synthetic */ void IsEnabledMessage(StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(stockAnalysisWatchlistCreateActivity);
                Callback.onClick_exit();
                int i4 = 79 / 0;
            } else {
                IsEnabledMessageCompanion(stockAnalysisWatchlistCreateActivity);
                Callback.onClick_exit();
            }
            int i5 = WakelockPlusApi + 119;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void FlutterError(StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity, View view) {
        int iIsEnabledMessageCompanion = PresentationObserver.Companion.IsEnabledMessageCompanion();
        ColorUtilsCompanion(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), 256143976, PresentationObserver.Companion.IsEnabledMessageCompanion(), -256143973, iIsEnabledMessageCompanion, new Object[]{stockAnalysisWatchlistCreateActivity, view});
    }

    public static /* synthetic */ void ColorUtils(StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity, View view) {
        int iIsEnabledMessageCompanion = PresentationObserver.Companion.IsEnabledMessageCompanion();
        ColorUtilsCompanion(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), -1018260293, PresentationObserver.Companion.IsEnabledMessageCompanion(), 1018260294, iIsEnabledMessageCompanion, new Object[]{stockAnalysisWatchlistCreateActivity, view});
    }

    public static /* synthetic */ Unit ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 23;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanion();
        }
        WakelockPlusApiCompanion();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 27;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(stockAnalysisWatchlistCreateActivity, num);
            throw null;
        }
        Unit unitFlutterError = FlutterError(stockAnalysisWatchlistCreateActivity, num);
        int i3 = WakelockPlusApi + 121;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity, String str) {
        Object[] objArr = {stockAnalysisWatchlistCreateActivity, str};
        return (Unit) ColorUtilsCompanion(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), -2029524610, PresentationObserver.Companion.IsEnabledMessageCompanion(), 2029524616, PresentationObserver.Companion.IsEnabledMessageCompanion(), objArr);
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity, WatchlistCreateButtonState watchlistCreateButtonState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = PresentationObserver.Companion.IsEnabledMessageCompanion();
        Unit unit = (Unit) ColorUtilsCompanion(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), 1601101074, PresentationObserver.Companion.IsEnabledMessageCompanion(), -1601101072, iIsEnabledMessageCompanion, new Object[]{stockAnalysisWatchlistCreateActivity, watchlistCreateButtonState});
        int i4 = WakelockPlusApi + 95;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
        return unit;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 == 0) {
            objArr[0] = stockAnalysisWatchlistCreateActivity;
            objArr[1] = view;
            int iIsEnabledMessageCompanion = PresentationObserver.Companion.IsEnabledMessageCompanion();
            ColorUtilsCompanion(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), 256143976, PresentationObserver.Companion.IsEnabledMessageCompanion(), -256143973, iIsEnabledMessageCompanion, objArr);
            throw null;
        }
        objArr[0] = stockAnalysisWatchlistCreateActivity;
        objArr[1] = view;
        int iIsEnabledMessageCompanion2 = PresentationObserver.Companion.IsEnabledMessageCompanion();
        ColorUtilsCompanion(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), 256143976, PresentationObserver.Companion.IsEnabledMessageCompanion(), -256143973, iIsEnabledMessageCompanion2, objArr);
        int i3 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockAnalysisWatchlistCreateActivity stockAnalysisWatchlistCreateActivity, WatchlistCreateViewModelState watchlistCreateViewModelState) {
        Object[] objArr = {stockAnalysisWatchlistCreateActivity, watchlistCreateViewModelState};
        return (Unit) ColorUtilsCompanion(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), 228793137, PresentationObserver.Companion.IsEnabledMessageCompanion(), -228793137, PresentationObserver.Companion.IsEnabledMessageCompanion(), objArr);
    }
}
