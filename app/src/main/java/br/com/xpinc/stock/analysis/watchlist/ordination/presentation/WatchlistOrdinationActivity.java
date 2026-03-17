package br.com.xpinc.stock.analysis.watchlist.ordination.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import br.com.topaz.heartbeat.sensors.a;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.databinding.ActivityWatchlistOrdinationBinding;
import br.com.xpinc.stock.analysis.watchlist.ordination.presentation.model.SymbolArgs;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter;
import br.com.xpinc.stock.widget.bottomsheet.BottomSheetAlertDialog;
import br.com.xpinc.stock.widget.xpviewcomponents.XPSnackBar;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.google.common.base.Ascii;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003R\u001b\u0010\u0010\u001a\u00020\u00148CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0017\u001a\u00020\u00198\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0013\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/WatchlistOrdinationActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "WakelockPlusApiCompanion", "ColorUtilsCompanion", "Messages_gKt", "ToggleMessage", "FlutterError", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/WatchlistOrdinationViewModel;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "ColorUtils", "()Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/WatchlistOrdinationViewModel;", "Lbr/com/xpinc/stock/analysis/databinding/ActivityWatchlistOrdinationBinding;", "Lbr/com/xpinc/stock/analysis/databinding/ActivityWatchlistOrdinationBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistOrdinationActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] ColorUtils;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static long IsEnabledMessageCompanion;
    private static int ToggleMessage;
    private static char WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ActivityWatchlistOrdinationBinding ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtilsCompanion;
    private static final byte[] $$c = {72, -116, 71, 34};
    private static final int $$d = 241;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {48, 66, -28, -40, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 66;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int Messages_gKt = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r7, short r8, byte r9) {
        /*
            int r8 = r8 * 3
            int r8 = r8 + 4
            int r7 = 68 - r7
            int r9 = r9 * 4
            int r9 = r9 + 1
            byte[] r0 = br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.$$c
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L27
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r9) goto L22
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L22:
            r3 = r0[r8]
            r6 = r3
            r3 = r8
            r8 = r6
        L27:
            int r8 = -r8
            int r7 = r7 + r8
            int r8 = r3 + 1
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.$$e(short, short, byte):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~((~i5) | i4 | i);
        int i8 = i5 | i4 | i;
        int i9 = (~((~i4) | (~i))) | i7;
        int i10 = i4 + i + i2 + (1512347918 * i3) + (2033855975 * i6);
        int i11 = i10 * i10;
        int i12 = ((i4 * 1295388527) - 26148864) + (1295388527 * i) + (2139102940 * i7) + (i8 * 1077932178) + (1077932178 * i9) + ((-1921646592) * i2) + (1114898432 * i3) + (1668939776 * i6) + (346619904 * i11);
        int i13 = ((i4 * 1848112433) - 751391395) + (i * 1848112433) + (i7 * (-92)) + (i8 * 46) + (i9 * 46) + (i2 * 1848112479) + (i3 * (-818859470)) + (i6 * (-357164103)) + (i11 * 1740046336);
        int i14 = i12 + (i13 * i13 * 1721171968);
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r7, int r8, short r9, java.lang.Object[] r10) {
        /*
            byte[] r0 = br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.$$a
            int r8 = r8 * 3
            int r8 = r8 + 4
            int r7 = 25 - r7
            int r9 = r9 * 3
            int r9 = r9 + 67
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r7
            r9 = r8
            r4 = r2
            goto L2a
        L15:
            r3 = r2
            r6 = r9
            r9 = r8
            r8 = r6
        L19:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L28
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L28:
            r3 = r0[r9]
        L2a:
            int r3 = -r3
            int r8 = r8 + r3
            int r9 = r9 + 1
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.a(int, int, short, java.lang.Object[]):void");
    }

    public WatchlistOrdinationActivity() {
        final WatchlistOrdinationActivity watchlistOrdinationActivity = this;
        this.ColorUtilsCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(WatchlistOrdinationViewModel.class), watchlistOrdinationActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity$special$$inlined$appViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = FlutterError + 41;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return watchlistOrdinationActivity.getVmFactory();
                }
                watchlistOrdinationActivity.getVmFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 71;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryFlutterError = FlutterError();
                int i4 = IsEnabledMessageCompanion + 105;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 95 / 0;
                }
                return daggerViewModelFactoryFlutterError;
            }
        });
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/WatchlistOrdinationActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/model/SymbolArgs;", "p1", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Ljava/util/List;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static Intent IsEnabledMessageCompanion(Context p0, List<SymbolArgs> p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intent = new Intent(p0, (Class<?>) WatchlistOrdinationActivity.class);
            intent.putParcelableArrayListExtra("symbols", new ArrayList<>(p1));
            int i2 = FlutterError + 33;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        ToggleMessage = 1;
        IsEnabledMessageCompanion();
        ColorUtils = new KProperty[]{Reflection.property1(new PropertyReference1Impl(WatchlistOrdinationActivity.class, "vm", "getVm()Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/WatchlistOrdinationViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = ToggleMessageCompanion + 59;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 69 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ViewModelDelegate viewModelDelegate;
        WatchlistOrdinationActivity watchlistOrdinationActivity;
        KProperty<?> kProperty;
        WatchlistOrdinationActivity watchlistOrdinationActivity2 = (WatchlistOrdinationActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = watchlistOrdinationActivity2.ColorUtilsCompanion;
            watchlistOrdinationActivity = watchlistOrdinationActivity2;
            kProperty = ColorUtils[1];
        } else {
            viewModelDelegate = watchlistOrdinationActivity2.ColorUtilsCompanion;
            watchlistOrdinationActivity = watchlistOrdinationActivity2;
            kProperty = ColorUtils[0];
        }
        WatchlistOrdinationViewModel watchlistOrdinationViewModel = (WatchlistOrdinationViewModel) viewModelDelegate.FlutterError(watchlistOrdinationActivity, kProperty);
        int i3 = Messages_gKt + 29;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 53 / 0;
        }
        return watchlistOrdinationViewModel;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        WatchlistOrdinationActivity watchlistOrdinationActivity = this;
        this.ColorUtils = (ActivityWatchlistOrdinationBinding) DataBindingUtil.setContentView(watchlistOrdinationActivity, R.layout.ColorUtils);
        getLifecycle().addObserver((WatchlistOrdinationViewModel) FlutterError(1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this}, -1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion()));
        ActivityWatchlistOrdinationBinding activityWatchlistOrdinationBinding = this.ColorUtils;
        Object obj = null;
        if (activityWatchlistOrdinationBinding == null) {
            int i2 = WakelockPlusApi + 75;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistOrdinationBinding = null;
        }
        activityWatchlistOrdinationBinding.setLifecycleOwner(this);
        ActivityWatchlistOrdinationBinding activityWatchlistOrdinationBinding2 = this.ColorUtils;
        if (activityWatchlistOrdinationBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistOrdinationBinding2 = null;
        }
        activityWatchlistOrdinationBinding2.ColorUtilsCompanion((WatchlistOrdinationViewModel) FlutterError(1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this}, -1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion()));
        ActivityExtensionsKt.IsEnabledMessageCompanion(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -1271219204, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{watchlistOrdinationActivity}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1271219204);
        WakelockPlusApiCompanion();
        ColorUtilsCompanion();
        FlutterError();
        FlutterError(120981854, CalendarAdapter.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 1868058861, new Object[]{this}, -120981851, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_picker_scroll_to_previous_month).substring(6, 8).codePointAt(1) - 562442801, a.IsEnabledMessageCompanion());
        int i3 = WakelockPlusApi + 101;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onOptionsItemSelected(android.view.MenuItem r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.Messages_gKt
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.WakelockPlusApi = r2
            int r1 = r1 % r0
            r2 = 16908332(0x102002c, float:2.3877352E-38)
            java.lang.String r3 = ""
            if (r1 == 0) goto L21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            int r1 = r5.getItemId()
            r3 = 15
            int r3 = r3 / 0
            if (r1 != r2) goto L36
            goto L2a
        L21:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            int r1 = r5.getItemId()
            if (r1 != r2) goto L36
        L2a:
            int r1 = br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.WakelockPlusApi
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.Messages_gKt = r2
            int r1 = r1 % r0
            r4.onBackPressed()
        L36:
            boolean r5 = super.onOptionsItemSelected(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.onOptionsItemSelected(android.view.MenuItem):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    @Override // androidx.view.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onBackPressed() {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            android.content.Intent r1 = r10.getIntent()
            if (r1 == 0) goto L28
            int r2 = br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.WakelockPlusApi
            int r2 = r2 + 99
            int r3 = r2 % 128
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.Messages_gKt = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L23
            android.os.Bundle r1 = r1.getExtras()
            if (r1 == 0) goto L28
            java.lang.String r2 = "symbols"
            java.util.ArrayList r1 = r1.getParcelableArrayList(r2)
            if (r1 != 0) goto L2d
            goto L28
        L23:
            r1.getExtras()
            r0 = 0
            throw r0
        L28:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L2d:
            r2 = 1
            java.lang.Object[] r6 = new java.lang.Object[r2]
            r2 = 0
            r6[r2] = r10
            int r8 = br.com.topaz.heartbeat.sensors.a.IsEnabledMessageCompanion()
            int r4 = br.com.topaz.heartbeat.sensors.a.IsEnabledMessageCompanion()
            int r5 = br.com.topaz.heartbeat.sensors.a.IsEnabledMessageCompanion()
            int r9 = br.com.topaz.heartbeat.sensors.a.IsEnabledMessageCompanion()
            r7 = -1973136978(0xffffffff8a6451ae, float:-1.0993163E-32)
            r3 = 1973136978(0x759bae52, float:3.9469807E32)
            java.lang.Object r2 = FlutterError(r3, r4, r5, r6, r7, r8, r9)
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel r2 = (br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel) r2
            java.util.List r1 = (java.util.List) r1
            r2.ColorUtils(r1)
            int r1 = br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.Messages_gKt
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.WakelockPlusApi = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.onBackPressed():void");
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        ActivityWatchlistOrdinationBinding activityWatchlistOrdinationBinding = this.ColorUtils;
        if (activityWatchlistOrdinationBinding == null) {
            int i2 = WakelockPlusApi + 91;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistOrdinationBinding = null;
        }
        SomaToolbar somaToolbar = activityWatchlistOrdinationBinding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        String string = getResources().getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaToolbarExtensionsKt.FlutterError(somaToolbar, this, string, false, 4);
        int i4 = Messages_gKt + 117;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 69 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion() {
        /*
            r13 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.stock.analysis.databinding.ActivityWatchlistOrdinationBinding r1 = r13.ColorUtils
            java.lang.String r2 = ""
            r3 = 0
            if (r1 != 0) goto L17
            int r1 = br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.Messages_gKt
            int r1 = r1 + 37
            int r4 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.WakelockPlusApi = r4
            int r1 = r1 % r0
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r1 = r3
        L17:
            androidx.recyclerview.widget.RecyclerView r1 = r1.IsEnabledMessageCompanion
            android.content.Intent r4 = r13.getIntent()
            if (r4 == 0) goto L46
            int r5 = br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.WakelockPlusApi
            int r5 = r5 + 29
            int r6 = r5 % 128
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.Messages_gKt = r6
            int r5 = r5 % r0
            android.os.Bundle r4 = r4.getExtras()
            if (r4 == 0) goto L46
            int r5 = br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.Messages_gKt
            int r5 = r5 + 43
            int r6 = r5 % 128
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.WakelockPlusApi = r6
            int r5 = r5 % r0
            java.lang.String r6 = "symbols"
            if (r5 != 0) goto L42
            java.util.ArrayList r4 = r4.getParcelableArrayList(r6)
            if (r4 != 0) goto L54
            goto L46
        L42:
            r4.getParcelableArrayList(r6)
            throw r3
        L46:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r5 = br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.WakelockPlusApi
            int r5 = r5 + 17
            int r6 = r5 % 128
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.Messages_gKt = r6
            int r5 = r5 % r0
        L54:
            java.util.List r4 = (java.util.List) r4
            r5 = 1
            java.lang.Object[] r9 = new java.lang.Object[r5]
            r5 = 0
            r9[r5] = r13
            int r11 = br.com.topaz.heartbeat.sensors.a.IsEnabledMessageCompanion()
            int r7 = br.com.topaz.heartbeat.sensors.a.IsEnabledMessageCompanion()
            int r8 = br.com.topaz.heartbeat.sensors.a.IsEnabledMessageCompanion()
            int r12 = br.com.topaz.heartbeat.sensors.a.IsEnabledMessageCompanion()
            r10 = -1973136978(0xffffffff8a6451ae, float:-1.0993163E-32)
            r6 = 1973136978(0x759bae52, float:3.9469807E32)
            java.lang.Object r6 = FlutterError(r6, r7, r8, r9, r10, r11, r12)
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel r6 = (br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel) r6
            androidx.lifecycle.MutableLiveData r6 = r6.IsEnabledMessage()
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.adapter.WatchlistOrdinationAdapter r7 = new br.com.xpinc.stock.analysis.watchlist.ordination.presentation.adapter.WatchlistOrdinationAdapter
            r7.<init>(r4, r6)
            androidx.recyclerview.widget.RecyclerView$Adapter r7 = (androidx.recyclerview.widget.RecyclerView.Adapter) r7
            r1.setAdapter(r7)
            br.com.xpinc.stock.analysis.databinding.ActivityWatchlistOrdinationBinding r1 = r13.ColorUtils
            if (r1 != 0) goto L8e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r1 = r3
        L8e:
            androidx.recyclerview.widget.RecyclerView r1 = r1.IsEnabledMessageCompanion
            androidx.recyclerview.widget.RecyclerView$Adapter r1 = r1.getAdapter()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            br.com.xpinc.stock.widget.xpviewcomponents.touchhelper.SimpleItemTouchHelperCallback r4 = new br.com.xpinc.stock.widget.xpviewcomponents.touchhelper.SimpleItemTouchHelperCallback
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.adapter.WatchlistOrdinationAdapter r1 = (br.com.xpinc.stock.analysis.watchlist.ordination.presentation.adapter.WatchlistOrdinationAdapter) r1
            br.com.xpinc.stock.widget.xpviewcomponents.touchhelper.ItemTouchHelperListener r1 = (br.com.xpinc.stock.widget.xpviewcomponents.touchhelper.ItemTouchHelperListener) r1
            r4.<init>(r1, r5, r0, r3)
            androidx.recyclerview.widget.ItemTouchHelper r1 = new androidx.recyclerview.widget.ItemTouchHelper
            androidx.recyclerview.widget.ItemTouchHelper$Callback r4 = (androidx.recyclerview.widget.ItemTouchHelper.Callback) r4
            r1.<init>(r4)
            br.com.xpinc.stock.analysis.databinding.ActivityWatchlistOrdinationBinding r4 = r13.ColorUtils
            if (r4 != 0) goto Laf
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            goto Lb0
        Laf:
            r3 = r4
        Lb0:
            androidx.recyclerview.widget.RecyclerView r2 = r3.IsEnabledMessageCompanion
            r1.ColorUtilsCompanion(r2)
            int r1 = br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.Messages_gKt
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 == 0) goto Lc3
            r0 = 72
            int r0 = r0 / r5
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.ColorUtilsCompanion():void");
    }

    private static final Unit ColorUtils(WatchlistOrdinationActivity watchlistOrdinationActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistOrdinationActivity, "");
        watchlistOrdinationActivity.finish();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 25;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 7;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        BottomSheetAlertDialog.Builder builder = new BottomSheetAlertDialog.Builder();
        String string = getString(R.string.IPostMessageServiceDefault);
        Intrinsics.checkNotNullExpressionValue(string, "");
        BottomSheetAlertDialog.Builder builderIsEnabledMessageCompanion = builder.ColorUtilsCompanion(string).IsEnabledMessageCompanion(true);
        String string2 = getString(R.string.ICustomTabsCallback_Parcel);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        BottomSheetAlertDialog.Builder builderIsEnabledMessageCompanion2 = builderIsEnabledMessageCompanion.IsEnabledMessageCompanion(string2, false, new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 121;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) WatchlistOrdinationActivity.FlutterError(1044870164, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this.IsEnabledMessage}, -1044870162, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
                int i5 = ColorUtilsCompanion + 53;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        String string3 = getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        builderIsEnabledMessageCompanion2.IsEnabledMessage(string3, new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    unitIsEnabledMessage = WatchlistOrdinationActivity.IsEnabledMessage();
                    int i4 = 3 / 0;
                } else {
                    unitIsEnabledMessage = WatchlistOrdinationActivity.IsEnabledMessage();
                }
                int i5 = IsEnabledMessageCompanion + 115;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        }).ColorUtilsCompanion().ColorUtils().show(getSupportFragmentManager(), Reflection.getOrCreateKotlinClass(BottomSheetAlertDialog.class).getSimpleName());
        int i2 = Messages_gKt + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i;
        ArrayList arrayList;
        WatchlistOrdinationActivity watchlistOrdinationActivity = (WatchlistOrdinationActivity) objArr[0];
        WatchlistOrdinationState watchlistOrdinationState = (WatchlistOrdinationState) objArr[1];
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistOrdinationActivity, "");
        if (watchlistOrdinationState == null) {
            int i3 = Messages_gKt + 81;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[watchlistOrdinationState.ordinal()];
        }
        ActivityWatchlistOrdinationBinding activityWatchlistOrdinationBinding = null;
        if (i != 1) {
            int i5 = Messages_gKt + 33;
            int i6 = i5 % 128;
            WakelockPlusApi = i6;
            if (i5 % 2 == 0 ? i == 2 : i == 2) {
                XPSnackBar xPSnackBar = XPSnackBar.INSTANCE;
                ActivityWatchlistOrdinationBinding activityWatchlistOrdinationBinding2 = watchlistOrdinationActivity.ColorUtils;
                if (activityWatchlistOrdinationBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    activityWatchlistOrdinationBinding = activityWatchlistOrdinationBinding2;
                }
                ConstraintLayout constraintLayout = activityWatchlistOrdinationBinding.FlutterError;
                Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
                String string = watchlistOrdinationActivity.getString(R.string.WakelockPlusApiCodec);
                Intrinsics.checkNotNullExpressionValue(string, "");
                XPSnackBar.FlutterError(constraintLayout, string).show();
            } else {
                int i7 = i6 + 117;
                Messages_gKt = i7 % 128;
                int i8 = i7 % 2;
                if (i != 3) {
                    int i9 = i6 + 27;
                    Messages_gKt = i9 % 128;
                    if (i9 % 2 != 0 ? i != 4 : i != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    watchlistOrdinationActivity.finish();
                } else {
                    watchlistOrdinationActivity.Messages_gKt();
                }
            }
        } else {
            Intent intent = new Intent();
            List<SymbolArgs> value = ((WatchlistOrdinationViewModel) FlutterError(1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{watchlistOrdinationActivity}, -1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion())).IsEnabledMessage().getValue();
            if (value != null) {
                List<SymbolArgs> list = value;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((SymbolArgs) it.next()).getSymbol());
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            ArrayList arrayList3 = arrayList instanceof ArrayList ? arrayList : null;
            if (arrayList3 == null) {
                arrayList3 = new ArrayList<>();
            }
            intent.putStringArrayListExtra("symbols_list", arrayList3);
            Unit unit = Unit.INSTANCE;
            watchlistOrdinationActivity.setResult(-1, intent);
            watchlistOrdinationActivity.finish();
        }
        return Unit.INSTANCE;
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
            int i4 = $11 + 103;
            $10 = i4 % 128;
            int i5 = i4 % 2;
            try {
                Object[] objArr2 = new Object[1];
                objArr2[i3] = iCustomTabsCallbackDefault;
                Object objColorUtils = ICustomTabsService.ColorUtils(977067508);
                if (objColorUtils == null) {
                    char threadPriority = (char) ((Process.getThreadPriority(i3) + 20) >> 6);
                    int i6 = (ExpandableListView.getPackedPositionForGroup(i3) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i3) == 0L ? 0 : -1)) + 807;
                    int mirror = AndroidCharacter.getMirror('0') - '\r';
                    byte b = (byte) ($$d & 7);
                    byte b2 = (byte) (b - 1);
                    String str$$e = $$e(b, b2, b2);
                    Class[] clsArr = new Class[1];
                    clsArr[i3] = Object.class;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, i6, mirror, -1047576528, false, str$$e, clsArr);
                }
                int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                Object[] objArr3 = new Object[1];
                objArr3[i3] = iCustomTabsCallbackDefault;
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1440359986);
                if (objColorUtils2 == null) {
                    char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(i3) + 46054);
                    int iIndexOf = TextUtils.indexOf("", "", i3) + 3120;
                    int maximumDrawingCacheSize = 63 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    byte b3 = (byte) 3;
                    byte b4 = (byte) (b3 - 3);
                    String str$$e2 = $$e(b3, b4, b4);
                    Class[] clsArr2 = new Class[1];
                    clsArr2[i3] = Object.class;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, iIndexOf, maximumDrawingCacheSize, -1368802314, false, str$$e2, clsArr2);
                }
                int iIntValue2 = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                int i7 = cArr4[iCustomTabsCallbackDefault.FlutterError % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[2] = Integer.valueOf(cArr5[iIntValue]);
                objArr4[1] = Integer.valueOf(i7);
                objArr4[i3] = iCustomTabsCallbackDefault;
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-2132468917);
                if (objColorUtils3 == null) {
                    char c2 = (char) (27398 - (ExpandableListView.getPackedPositionForChild(i3, i3) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i3, i3) == 0L ? 0 : -1)));
                    int scrollBarFadeDuration = 1247 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    int deadChar = 6 - KeyEvent.getDeadChar(i3, i3);
                    byte b5 = (byte) i3;
                    byte b6 = b5;
                    String str$$e3 = $$e(b5, b6, b6);
                    Class[] clsArr3 = new Class[3];
                    clsArr3[i3] = Object.class;
                    clsArr3[1] = Integer.TYPE;
                    clsArr3[2] = Integer.TYPE;
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c2, scrollBarFadeDuration, deadChar, 2069268111, false, str$$e3, clsArr3);
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
                int i8 = cArr4[iIntValue2] * 32718;
                Object[] objArr5 = new Object[2];
                objArr5[1] = Integer.valueOf(cArr5[iIntValue]);
                objArr5[i3] = Integer.valueOf(i8);
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1246256507);
                if (objColorUtils4 == null) {
                    byte b7 = (byte) 2;
                    byte b8 = (byte) (b7 - 2);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (64823 - (ViewConfiguration.getFadingEdgeLength() >> 16)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1221, 26 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), -1308901185, false, $$e(b7, b8, b8), new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr5[iIntValue2] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                cArr4[iIntValue2] = iCustomTabsCallbackDefault.ColorUtils;
                cArr6[iCustomTabsCallbackDefault.FlutterError] = (char) (((((long) (cArr4[iIntValue2] ^ cArr3[iCustomTabsCallbackDefault.FlutterError])) ^ (IsEnabledMessageCompanion ^ 4626249980785337113L)) ^ ((long) ((int) (((long) ColorUtilsCompanion) ^ 4626249980785337113L)))) ^ ((long) ((char) (((long) WakelockPlusApiCompanion) ^ 4626249980785337113L))));
                iCustomTabsCallbackDefault.FlutterError++;
                int i9 = $11 + 101;
                $10 = i9 % 128;
                int i10 = i9 % 2;
                i3 = 0;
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

    private static final Unit IsEnabledMessageCompanion(WatchlistOrdinationActivity watchlistOrdinationActivity, List list) {
        boolean z;
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistOrdinationActivity, "");
        ActivityWatchlistOrdinationBinding activityWatchlistOrdinationBinding = watchlistOrdinationActivity.ColorUtils;
        if (activityWatchlistOrdinationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityWatchlistOrdinationBinding = null;
        }
        SomaLoadingButton somaLoadingButton = activityWatchlistOrdinationBinding.ColorUtilsCompanion;
        if (list.size() >= 0) {
            int i4 = Messages_gKt + 103;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 / 5;
            }
            z = true;
        } else {
            int i6 = Messages_gKt + 23;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            z = false;
        }
        somaLoadingButton.setEnabled(z);
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final WatchlistOrdinationActivity watchlistOrdinationActivity = (WatchlistOrdinationActivity) objArr[0];
        int i = 2 % 2;
        WatchlistOrdinationActivity watchlistOrdinationActivity2 = watchlistOrdinationActivity;
        ((WatchlistOrdinationViewModel) FlutterError(1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{watchlistOrdinationActivity}, -1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion())).ColorUtils().observe(watchlistOrdinationActivity2, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 7;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = WatchlistOrdinationActivity.FlutterError(this.FlutterError, (WatchlistOrdinationState) obj);
                int i5 = IsEnabledMessageCompanion + 7;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        }));
        ((WatchlistOrdinationViewModel) FlutterError(1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{watchlistOrdinationActivity}, -1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion())).IsEnabledMessage().observe(watchlistOrdinationActivity2, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 41;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistOrdinationActivity watchlistOrdinationActivity3 = this.ColorUtils;
                List list = (List) obj;
                if (i4 != 0) {
                    return WatchlistOrdinationActivity.ColorUtilsCompanion(watchlistOrdinationActivity3, list);
                }
                WatchlistOrdinationActivity.ColorUtilsCompanion(watchlistOrdinationActivity3, list);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        ((WatchlistOrdinationViewModel) FlutterError(1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{watchlistOrdinationActivity}, -1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion())).IsEnabledMessageCompanion().observe(watchlistOrdinationActivity2, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 39;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = WatchlistOrdinationActivity.IsEnabledMessageCompanion(this.ColorUtils, (OrdinationButtonState) obj);
                int i5 = ColorUtilsCompanion + 63;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }));
        int i2 = Messages_gKt + 55;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if ((r1 % 2) != 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
    
        r4 = r4.ColorUtils;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        if (r4 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r4 = br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.Messages_gKt + 59;
        br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.WakelockPlusApi = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        r3 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        r3.ColorUtilsCompanion.setLoading(((br.com.xpinc.stock.analysis.watchlist.ordination.presentation.OrdinationButtonState.Loading) r5).FlutterError());
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        r4 = r4.ColorUtils;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if ((r5 instanceof br.com.xpinc.stock.analysis.watchlist.ordination.presentation.OrdinationButtonState.Loading) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
    
        if ((!(r5 instanceof br.com.xpinc.stock.analysis.watchlist.ordination.presentation.OrdinationButtonState.Loading)) != true) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        r1 = br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.Messages_gKt + 3;
        br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.WakelockPlusApi = r1 % 128;
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtilsCompanion(br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity r4, br.com.xpinc.stock.analysis.watchlist.ordination.presentation.OrdinationButtonState r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.Messages_gKt
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.WakelockPlusApi = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            boolean r1 = r5 instanceof br.com.xpinc.stock.analysis.watchlist.ordination.presentation.OrdinationButtonState.Loading
            r3 = 88
            int r3 = r3 / 0
            if (r1 == 0) goto L54
            goto L25
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            boolean r1 = r5 instanceof br.com.xpinc.stock.analysis.watchlist.ordination.presentation.OrdinationButtonState.Loading
            r3 = 1
            r1 = r1 ^ r3
            if (r1 == r3) goto L54
        L25:
            int r1 = br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.Messages_gKt
            int r1 = r1 + 3
            int r3 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.WakelockPlusApi = r3
            int r1 = r1 % r0
            r3 = 0
            if (r1 != 0) goto L51
            br.com.xpinc.stock.analysis.databinding.ActivityWatchlistOrdinationBinding r4 = r4.ColorUtils
            if (r4 != 0) goto L42
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            int r4 = br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.Messages_gKt
            int r4 = r4 + 59
            int r1 = r4 % 128
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.WakelockPlusApi = r1
            int r4 = r4 % r0
            goto L43
        L42:
            r3 = r4
        L43:
            com.xpinc.soma.buttons.SomaLoadingButton r4 = r3.ColorUtilsCompanion
            br.com.xpinc.stock.analysis.watchlist.ordination.presentation.OrdinationButtonState$Loading r5 = (br.com.xpinc.stock.analysis.watchlist.ordination.presentation.OrdinationButtonState.Loading) r5
            boolean r5 = r5.FlutterError()
            r4.setLoading(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L51:
            br.com.xpinc.stock.analysis.databinding.ActivityWatchlistOrdinationBinding r4 = r4.ColorUtils
            throw r3
        L54:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity.ColorUtilsCompanion(br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity, br.com.xpinc.stock.analysis.watchlist.ordination.presentation.OrdinationButtonState):kotlin.Unit");
    }

    private final void FlutterError() {
        int i = 2 % 2;
        ActivityWatchlistOrdinationBinding activityWatchlistOrdinationBinding = this.ColorUtils;
        if (activityWatchlistOrdinationBinding == null) {
            int i2 = WakelockPlusApi + 83;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                throw null;
            }
            activityWatchlistOrdinationBinding = null;
        }
        activityWatchlistOrdinationBinding.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 31;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                WatchlistOrdinationActivity.FlutterError(this.IsEnabledMessageCompanion, view);
                int i7 = ColorUtilsCompanion + 25;
                ColorUtils = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 69 / 0;
                }
            }
        });
        int i4 = WakelockPlusApi + 53;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessage(WatchlistOrdinationActivity watchlistOrdinationActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistOrdinationActivity, "");
            ((WatchlistOrdinationViewModel) FlutterError(1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{watchlistOrdinationActivity}, -1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion())).FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistOrdinationActivity, "");
        ((WatchlistOrdinationViewModel) FlutterError(1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{watchlistOrdinationActivity}, -1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion())).FlutterError();
        int i3 = Messages_gKt + 9;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i2 = 0;
        if (objColorUtils == null) {
            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1);
            int i3 = 873 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
            int edgeSlop = 35 - (ViewConfiguration.getEdgeSlop() >> 16);
            byte b = $$a[15];
            Object[] objArr2 = new Object[1];
            a(b, b, r1[18], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i3, edgeSlop, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.not_selected).substring(3, 9).codePointAt(2) - 101), new char[]{0, 0, 0, 0}, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1, new char[]{61950, 6253, 5119, 22876}, new char[]{8576, 59192, 3663, 54846, 26445, 63184, 19558, 13786, 36258, 39143, 40409, 34462, 25969, 56550, 4836, 54420, 34001, 38633, 10343, 33293, 45298, 38817}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 6309), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_hour_text_field).substring(1, 6).length() + 126217656, new char[]{48428, 34285, 51207, 43544}, new char[]{52919, 64455, 12773, 36594, 't', 41240, 2832, 6277, 14430, 30729, 7410, 19229, 27617, 61267, 42988}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            int deadChar = KeyEvent.getDeadChar(0, 0) + 872;
            int i4 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 34;
            byte b2 = $$a[23];
            Object[] objArr5 = new Object[1];
            a(b2, (byte) (b2 & 56), r19[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), deadChar, i4, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c = (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
                int i5 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 872;
                int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0', 0);
                byte[] bArr = $$a;
                byte b3 = bArr[7];
                byte b4 = bArr[34];
                byte b5 = bArr[11];
                Object[] objArr6 = new Object[1];
                a(b3, b4, b5, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c, i5, iIndexOf, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i8 = ((((~(r0 | 822093687)) * 420) - 987866576) + (((~((~((int) Runtime.getRuntime().totalMemory())) | 822093687)) | 285213189) * 420)) - 321281471;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 54363), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18, new char[]{4998, 50966, 27960, 15828}, new char[]{50007, 35650, 20934, 46954, 23724, 37900, 46331, 45439, 64004, 45132, 9789, 13061, 60825, 13146, 13239, 29645}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 2620), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_picker_title).substring(0, 5).length() - 5, new char[]{34831, 27094, 24329, 3082}, new char[]{55762, 39869, 29710, 28498, 37413, 42243, 50533, 14592, 19414, 42797, 38740, 28443, 51202, 47252, 25673, 36774}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {391900544};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), View.getDefaultSize(0, 0) + 1188, 33 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -321281471, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char gidForName = (char) (Process.getGidForName("") + 1);
                    int i11 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 871;
                    int i12 = 36 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                    byte[] bArr2 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr2[7], bArr2[34], bArr2[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(gidForName, i11, i12, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1089, 52 - View.MeasureSpec.getMode(0)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c2 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                    int scrollDefaultDelay = 872 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    int iAxisFromString = MotionEvent.axisFromString("") + 36;
                    byte[] bArr3 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr3[7], bArr3[34], bArr3[11], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c2, scrollDefaultDelay, iAxisFromString, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b((char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), new char[]{0, 0, 0, 0}, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1, new char[]{61950, 6253, 5119, 22876}, new char[]{8576, 59192, 3663, 54846, 26445, 63184, 19558, 13786, 36258, 39143, 40409, 34462, 25969, 56550, 4836, 54420, 34001, 38633, 10343, 33293, 45298, 38817}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_bottom_sheet_drag_handle_description).substring(4, 5).codePointAt(0) + 6312), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 126217643, new char[]{48428, 34285, 51207, 43544}, new char[]{52919, 64455, 12773, 36594, 't', 41240, 2832, 6277, 14430, 30729, 7410, 19229, 27617, 61267, 42988}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        int iRed = Color.red(0) + 872;
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 35;
                        byte b6 = $$a[23];
                        Object[] objArr17 = new Object[1];
                        a(b6, (byte) (b6 & 56), r14[15], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), iRed, scrollBarSize, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0', 0) + 873;
                        int i13 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 35;
                        byte b7 = $$a[15];
                        Object[] objArr18 = new Object[1];
                        a(b7, b7, r6[18], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), iIndexOf2, i13, 573025130, false, (String) objArr18[0], null);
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
        int i14 = ((int[]) objArr[3])[0];
        int i15 = ((int[]) objArr[2])[0];
        if (i15 != i14) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                while (i2 < strArr2.length) {
                    int i16 = Messages_gKt + 69;
                    WakelockPlusApi = i16 % 128;
                    int i17 = i16 % 2;
                    arrayList.add(strArr2[i2]);
                    i2++;
                    int i18 = WakelockPlusApi + 107;
                    Messages_gKt = i18 % 128;
                    int i19 = i18 % 2;
                }
            }
            throw new RuntimeException(String.valueOf(i15));
        }
        int i20 = WakelockPlusApi + 7;
        Messages_gKt = i20 % 128;
        int i21 = i20 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i22 = ((int[]) objArr[0])[0];
        int i23 = ((int[]) objArr[2])[0];
        int i24 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int i25 = ~((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().navigation;
        int i26 = i22 + (((206844020 + (((~(998227710 | i25)) | 157362822) * (-828))) + ((i25 | 998227710) * (-828))) - 1898823876);
        int i27 = (i26 << 13) ^ i26;
        int i28 = i27 ^ (i27 >>> 17);
        ((int[]) objArr19[0])[0] = i28 ^ (i28 << 5);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        WatchlistOrdinationActivity watchlistOrdinationActivity = (WatchlistOrdinationActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(watchlistOrdinationActivity);
        int i4 = Messages_gKt + 101;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
        return unitColorUtils;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        WatchlistOrdinationActivity watchlistOrdinationActivity = (WatchlistOrdinationActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    static void IsEnabledMessageCompanion() {
        IsEnabledMessageCompanion = 4626249980785337113L;
        ColorUtilsCompanion = -1159847143;
        WakelockPlusApiCompanion = (char) 14284;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        FlutterError(-1556798928, a.IsEnabledMessageCompanion(), CalendarAdapter.IsEnabledMessageCompanion(), new Object[]{this}, 1556798929, CalendarAdapter.IsEnabledMessageCompanion(), CalendarAdapter.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            int i4 = 7 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            int i4 = 90 / 0;
        }
    }

    private void ToggleMessage() {
        FlutterError(120981854, CalendarAdapter.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 1868058861, new Object[]{this}, -120981851, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_picker_scroll_to_previous_month).substring(6, 8).codePointAt(1) - 562442801, a.IsEnabledMessageCompanion());
    }

    private static final Unit ColorUtils(WatchlistOrdinationActivity watchlistOrdinationActivity, WatchlistOrdinationState watchlistOrdinationState) {
        return (Unit) FlutterError(93493708, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{watchlistOrdinationActivity, watchlistOrdinationState}, -93493704, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtils(WatchlistOrdinationActivity watchlistOrdinationActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(watchlistOrdinationActivity);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            IsEnabledMessage(watchlistOrdinationActivity);
            Callback.onClick_exit();
            int i4 = Messages_gKt + 15;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final WatchlistOrdinationViewModel ColorUtils() {
        return (WatchlistOrdinationViewModel) FlutterError(1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this}, -1973136978, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void FlutterError(WatchlistOrdinationActivity watchlistOrdinationActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(watchlistOrdinationActivity, view);
        int i4 = WakelockPlusApi + 37;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WatchlistOrdinationActivity watchlistOrdinationActivity, OrdinationButtonState ordinationButtonState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(watchlistOrdinationActivity, ordinationButtonState);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(watchlistOrdinationActivity, ordinationButtonState);
        int i3 = Messages_gKt + 101;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WatchlistOrdinationActivity watchlistOrdinationActivity, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(watchlistOrdinationActivity, list);
        int i4 = WakelockPlusApi + 105;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WatchlistOrdinationActivity watchlistOrdinationActivity) {
        return (Unit) FlutterError(1044870164, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{watchlistOrdinationActivity}, -1044870162, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[WatchlistOrdinationState.values().length];
            try {
                iArr[WatchlistOrdinationState.ColorUtilsCompanion.ordinal()] = 1;
                int i = IsEnabledMessage + 39;
                ColorUtilsCompanion = i % 128;
                if (i % 2 == 0) {
                    int i2 = 4 % 2;
                } else {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatchlistOrdinationState.IsEnabledMessage.ordinal()] = 2;
                int i4 = ColorUtilsCompanion + 81;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WatchlistOrdinationState.IsEnabledMessageCompanion.ordinal()] = 3;
                int i7 = ColorUtilsCompanion + 99;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WatchlistOrdinationState.ColorUtils.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return ToggleMessageCompanion();
        }
        ToggleMessageCompanion();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(WatchlistOrdinationActivity watchlistOrdinationActivity, WatchlistOrdinationState watchlistOrdinationState) {
        Unit unit;
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            unit = (Unit) FlutterError(93493708, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{watchlistOrdinationActivity, watchlistOrdinationState}, -93493704, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
            int i3 = 66 / 0;
        } else {
            unit = (Unit) FlutterError(93493708, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{watchlistOrdinationActivity, watchlistOrdinationState}, -93493704, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
        }
        int i4 = WakelockPlusApi + 35;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }
}
