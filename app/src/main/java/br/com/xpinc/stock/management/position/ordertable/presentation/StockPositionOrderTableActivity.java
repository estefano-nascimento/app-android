package br.com.xpinc.stock.management.position.ordertable.presentation;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.databinding.ActivityOrderpositionOrderatableBinding;
import br.com.xpinc.stock.widget.bottomsheet.BottomSheetAlertDialog;
import br.com.xpinc.stock.widget.xpviewcomponents.ActionSnack;
import br.com.xpinc.stock.widget.xpviewcomponents.SimpleItemTouchHelperCallback;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import br.com.xpinc.treasury.confirmation.di.WLTreasuryConfirmationModule_ProvideFragment;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.internal.measurement.zzee;
import com.google.common.base.Ascii;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.toolbar.SomaToolbar;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o._CREATION;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u001b\u0010\u0011\u001a\u00020\u00198CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0016\u0010\u0013\u001a\u00020\u001d8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u0014\u0010\u0010\u001a\u00020\u001f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 "}, d2 = {"Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderAction;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "IsEnabledMessageCompanion", "IsEnabledMessage", "ToggleMessageCompanion", "FlutterError", "Messages_gKt", "(Z)V", "Lbr/com/xpinc/stock/widget/bottomsheet/BottomSheetAlertDialog;", "Lbr/com/xpinc/stock/widget/bottomsheet/BottomSheetAlertDialog;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableViewModel;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableViewModel;", "Lbr/com/xpinc/stock/management/databinding/ActivityOrderpositionOrderatableBinding;", "Lbr/com/xpinc/stock/management/databinding/ActivityOrderpositionOrderatableBinding;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionOrderTableActivity extends BaseMvvmActivity implements StockPositionOrderAction {
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion;
    private static char[] ToggleMessage;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ViewModelDelegate IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ActivityOrderpositionOrderatableBinding FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CompositeDisposable IsEnabledMessageCompanion = new CompositeDisposable();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private BottomSheetAlertDialog ColorUtilsCompanion;
    private static final byte[] $$c = {108, PSSSigner.TRAILER_IMPLICIT, 74, -36};
    private static final int $$d = 3;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {Ascii.RS, 122, 113, -56, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 79;
    private static int WakelockPlusApiCompanion = 1;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r6, int r7, int r8) {
        /*
            int r6 = r6 * 3
            int r0 = r6 + 1
            int r7 = r7 + 104
            int r8 = r8 * 4
            int r8 = r8 + 4
            byte[] r1 = br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableActivity.$$c
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r7 = r6
            r3 = r8
            r4 = r2
            goto L29
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L21:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r3
            r3 = r8
            r8 = r4
            r4 = r5
        L29:
            int r7 = r7 + r8
            int r8 = r3 + 1
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableActivity.$$e(short, int, int):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i2;
        int i9 = i7 | i8;
        int i10 = ~(i9 | i3);
        int i11 = ~i3;
        int i12 = (~(i7 | i2)) | (~(i8 | i11)) | (~(i8 | i));
        int i13 = ~(i11 | i9);
        int i14 = i + i2 + i4 + (1938118820 * i6) + ((-1869228383) * i5);
        int i15 = i14 * i14;
        int i16 = (i * (-1046486968)) + 2037645312 + ((-1046486968) * i2) + (1604861810 * i10) + (i12 * (-1345052743)) + ((-1345052743) * i13) + (1903427584 * i4) + ((-1907359744) * i6) + (1374945280 * i5) + (1516044288 * i15);
        int i17 = ((i * 647972376) - 1941852458) + (i2 * 647972376) + (i10 * 1702) + (i12 * 851) + (i13 * 851) + (i4 * 647973227) + (i6 * (-1260466036)) + (i5 * 1557372491) + (i15 * 1239351296);
        int i18 = i16 + (i17 * i17 * 490405888);
        if (i18 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i18 == 2) {
            return IsEnabledMessage(objArr);
        }
        if (i18 != 3) {
            return i18 != 4 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
        }
        StockPositionOrderTableActivity stockPositionOrderTableActivity = (StockPositionOrderTableActivity) objArr[0];
        int i19 = 2 % 2;
        int i20 = Messages_gKt + 1;
        WakelockPlusApi = i20 % 128;
        int i21 = i20 % 2;
        if (!stockPositionOrderTableActivity.ColorUtils().FlutterError()) {
            stockPositionOrderTableActivity.Messages_gKt();
        } else {
            int i22 = Messages_gKt + 111;
            WakelockPlusApi = i22 % 128;
            int i23 = i22 % 2;
            stockPositionOrderTableActivity.finish();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r5, int r6, byte r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableActivity.$$a
            int r5 = r5 * 3
            int r5 = 73 - r5
            int r7 = r7 * 3
            int r7 = 37 - r7
            int r1 = r6 + 10
            byte[] r1 = new byte[r1]
            int r6 = r6 + 9
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r6
            r5 = r7
            r3 = r2
            goto L29
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r6) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L25:
            int r3 = r3 + 1
            r4 = r0[r7]
        L29:
            int r7 = r7 + 1
            int r5 = r5 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableActivity.a(byte, int, byte, java.lang.Object[]):void");
    }

    public StockPositionOrderTableActivity() {
        final StockPositionOrderTableActivity stockPositionOrderTableActivity = this;
        this.IsEnabledMessage = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(StockPositionOrderTableViewModel.class), stockPositionOrderTableActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtils + 35;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    stockPositionOrderTableActivity.getVmFactory();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = stockPositionOrderTableActivity.getVmFactory();
                int i3 = FlutterError + 75;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 115;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    FlutterError();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryFlutterError = FlutterError();
                int i3 = FlutterError + 87;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    return daggerViewModelFactoryFlutterError;
                }
                throw null;
            }
        });
    }

    static {
        ToggleMessageCompanion = 0;
        ColorUtilsCompanion();
        IsEnabledMessageCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(StockPositionOrderTableActivity.class, "vm", "getVm()Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableViewModel;", 0))};
        int i = WakelockPlusApiCompanion + 47;
        ToggleMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private final StockPositionOrderTableViewModel ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockPositionOrderTableViewModel stockPositionOrderTableViewModel = (StockPositionOrderTableViewModel) this.IsEnabledMessage.FlutterError(this, IsEnabledMessageCompanion[0]);
        int i4 = WakelockPlusApi + 115;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return stockPositionOrderTableViewModel;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        this.FlutterError = (ActivityOrderpositionOrderatableBinding) DataBindingUtil.setContentView(this, R.layout.ColorUtilsCompanion);
        getLifecycle().addObserver(ColorUtils());
        ActivityOrderpositionOrderatableBinding activityOrderpositionOrderatableBinding = this.FlutterError;
        if (activityOrderpositionOrderatableBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityOrderpositionOrderatableBinding = null;
        }
        activityOrderpositionOrderatableBinding.setLifecycleOwner(this);
        FlutterError();
        FlutterError(1808111436, -1808111434, WLTreasuryConfirmationModule_ProvideFragment.IsEnabledMessage(), new Object[]{this}, WLTreasuryConfirmationModule_ProvideFragment.IsEnabledMessage(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils());
        IsEnabledMessage();
        int i4 = WakelockPlusApi + 7;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(item, "");
            item.getItemId();
            throw null;
        }
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            int i3 = Messages_gKt + 43;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                FlutterError(-653456766, 653456769, WLTreasuryConfirmationModule_ProvideFragment.IsEnabledMessage(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 786431850);
                obj.hashCode();
                throw null;
            }
            FlutterError(-653456766, 653456769, WLTreasuryConfirmationModule_ProvideFragment.IsEnabledMessage(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 786431850);
        }
        int i4 = WakelockPlusApi + 95;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return true;
        }
        throw null;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(-653456766, 653456769, WLTreasuryConfirmationModule_ProvideFragment.IsEnabledMessage(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 786431850);
        } else {
            FlutterError(-653456766, 653456769, WLTreasuryConfirmationModule_ProvideFragment.IsEnabledMessage(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 786431850);
            throw null;
        }
    }

    private static final Unit ColorUtils(StockPositionOrderTableActivity stockPositionOrderTableActivity, List list) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionOrderTableActivity, "");
        ActivityOrderpositionOrderatableBinding activityOrderpositionOrderatableBinding = stockPositionOrderTableActivity.FlutterError;
        if (activityOrderpositionOrderatableBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityOrderpositionOrderatableBinding = null;
        }
        RecyclerView.Adapter adapter = activityOrderpositionOrderatableBinding.ColorUtilsCompanion.getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        Intrinsics.checkNotNull(list);
        ((StockPositionOrderTableAdapter) adapter).FlutterError(list);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 91;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(StockPositionOrderTableActivity stockPositionOrderTableActivity, ActionSnack actionSnack) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionOrderTableActivity, "");
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        StockPositionOrderTableActivity stockPositionOrderTableActivity2 = stockPositionOrderTableActivity;
        SomaAlert.Companion.IsEnabledMessage(stockPositionOrderTableActivity2, null, actionSnack.ColorUtilsCompanion(), actionSnack.FlutterError(), SomaAlert.Gravity.Type.ColorUtils, 4000L, false, 66).show();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 79;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessageCompanion(StockPositionOrderTableActivity stockPositionOrderTableActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockPositionOrderTableActivity, "");
            stockPositionOrderTableActivity.setResult(-1);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockPositionOrderTableActivity, "");
        stockPositionOrderTableActivity.setResult(-1);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        StockPositionOrderTableActivity stockPositionOrderTableActivity = this;
        ((MutableLiveData) StockPositionOrderTableViewModel.ColorUtils(zzee.ColorUtils(), 977020581, zzee.ColorUtils(), -977020578, zzee.ColorUtils(), new Object[]{ColorUtils()}, zzee.ColorUtils())).observe(stockPositionOrderTableActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableActivity$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 73;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockPositionOrderTableActivity stockPositionOrderTableActivity2 = this.IsEnabledMessage;
                List list = (List) obj;
                if (i4 != 0) {
                    return StockPositionOrderTableActivity.IsEnabledMessage(stockPositionOrderTableActivity2, list);
                }
                StockPositionOrderTableActivity.IsEnabledMessage(stockPositionOrderTableActivity2, list);
                throw null;
            }
        }));
        ColorUtils().ColorUtils().observe(stockPositionOrderTableActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableActivity$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 91;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockPositionOrderTableActivity stockPositionOrderTableActivity2 = this.FlutterError;
                ActionSnack actionSnack = (ActionSnack) obj;
                if (i4 != 0) {
                    return StockPositionOrderTableActivity.IsEnabledMessage(stockPositionOrderTableActivity2, actionSnack);
                }
                StockPositionOrderTableActivity.IsEnabledMessage(stockPositionOrderTableActivity2, actionSnack);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        ColorUtils().IsEnabledMessage().observe(stockPositionOrderTableActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableActivity$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 31;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockPositionOrderTableActivity stockPositionOrderTableActivity2 = this.IsEnabledMessage;
                if (i4 == 0) {
                    return StockPositionOrderTableActivity.ColorUtilsCompanion(stockPositionOrderTableActivity2);
                }
                StockPositionOrderTableActivity.ColorUtilsCompanion(stockPositionOrderTableActivity2);
                throw null;
            }
        }));
        ActivityOrderpositionOrderatableBinding activityOrderpositionOrderatableBinding = this.FlutterError;
        if (activityOrderpositionOrderatableBinding == null) {
            int i2 = WakelockPlusApi + 65;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityOrderpositionOrderatableBinding = null;
        }
        activityOrderpositionOrderatableBinding.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableActivity$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 51;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                StockPositionOrderTableActivity.ColorUtils(this.ColorUtilsCompanion, view);
                if (i6 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i4 = WakelockPlusApi + 57;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 18 / 0;
        }
    }

    private static final void FlutterError(StockPositionOrderTableActivity stockPositionOrderTableActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionOrderTableActivity, "");
        StockPositionOrderTableViewModel stockPositionOrderTableViewModelColorUtils = stockPositionOrderTableActivity.ColorUtils();
        ActivityOrderpositionOrderatableBinding activityOrderpositionOrderatableBinding = stockPositionOrderTableActivity.FlutterError;
        if (activityOrderpositionOrderatableBinding == null) {
            int i2 = Messages_gKt + 1;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityOrderpositionOrderatableBinding = null;
        }
        stockPositionOrderTableViewModelColorUtils.ColorUtilsCompanion(activityOrderpositionOrderatableBinding.FlutterError.getText().toString());
        int i4 = Messages_gKt + 19;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockPositionOrderTableActivity stockPositionOrderTableActivity = (StockPositionOrderTableActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 != 0) {
            ActivityOrderpositionOrderatableBinding activityOrderpositionOrderatableBinding = stockPositionOrderTableActivity.FlutterError;
            throw null;
        }
        ActivityOrderpositionOrderatableBinding activityOrderpositionOrderatableBinding2 = stockPositionOrderTableActivity.FlutterError;
        if (activityOrderpositionOrderatableBinding2 == null) {
            int i4 = i3 + 101;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = Messages_gKt + 49;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 5 / 3;
            }
            activityOrderpositionOrderatableBinding2 = null;
        }
        SomaToolbar somaToolbar = activityOrderpositionOrderatableBinding2.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        StockPositionOrderTableActivity stockPositionOrderTableActivity2 = stockPositionOrderTableActivity;
        String string = stockPositionOrderTableActivity.getString(R.string.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaToolbarExtensionsKt.FlutterError(somaToolbar, stockPositionOrderTableActivity2, string, false, 4);
        return null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 51;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ActivityOrderpositionOrderatableBinding activityOrderpositionOrderatableBinding = this.FlutterError;
        ActivityOrderpositionOrderatableBinding activityOrderpositionOrderatableBinding2 = null;
        if (activityOrderpositionOrderatableBinding == null) {
            int i5 = i2 + 59;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityOrderpositionOrderatableBinding = null;
        }
        activityOrderpositionOrderatableBinding.ColorUtilsCompanion.setAdapter(new StockPositionOrderTableAdapter(ColorUtils().ColorUtilsCompanion(), this));
        ActivityOrderpositionOrderatableBinding activityOrderpositionOrderatableBinding3 = this.FlutterError;
        if (activityOrderpositionOrderatableBinding3 == null) {
            int i7 = Messages_gKt + 45;
            WakelockPlusApi = i7 % 128;
            if (i7 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i8 = 27 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activityOrderpositionOrderatableBinding3 = null;
        }
        RecyclerView.Adapter adapter = activityOrderpositionOrderatableBinding3.ColorUtilsCompanion.getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new SimpleItemTouchHelperCallback((StockPositionOrderTableAdapter) adapter));
        ActivityOrderpositionOrderatableBinding activityOrderpositionOrderatableBinding4 = this.FlutterError;
        if (activityOrderpositionOrderatableBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityOrderpositionOrderatableBinding2 = activityOrderpositionOrderatableBinding4;
        }
        itemTouchHelper.ColorUtilsCompanion(activityOrderpositionOrderatableBinding2.ColorUtilsCompanion);
    }

    private static final Unit WakelockPlusApi(StockPositionOrderTableActivity stockPositionOrderTableActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockPositionOrderTableActivity, "");
            StockPositionOrderTableViewModel stockPositionOrderTableViewModelColorUtils = stockPositionOrderTableActivity.ColorUtils();
            String string = stockPositionOrderTableActivity.getString(R.string.ITrustedWebActivityServiceDefault);
            Intrinsics.checkNotNullExpressionValue(string, "");
            StockPositionOrderTableViewModel.ColorUtils(zzee.ColorUtils(), -1483791231, zzee.ColorUtils(), 1483791233, zzee.ColorUtils(), new Object[]{stockPositionOrderTableViewModelColorUtils, string}, zzee.ColorUtils());
            stockPositionOrderTableActivity.finish();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockPositionOrderTableActivity, "");
        StockPositionOrderTableViewModel stockPositionOrderTableViewModelColorUtils2 = stockPositionOrderTableActivity.ColorUtils();
        String string2 = stockPositionOrderTableActivity.getString(R.string.ITrustedWebActivityServiceDefault);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        StockPositionOrderTableViewModel.ColorUtils(zzee.ColorUtils(), -1483791231, zzee.ColorUtils(), 1483791233, zzee.ColorUtils(), new Object[]{stockPositionOrderTableViewModelColorUtils2, string2}, zzee.ColorUtils());
        stockPositionOrderTableActivity.finish();
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockPositionOrderTableActivity stockPositionOrderTableActivity = (StockPositionOrderTableActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionOrderTableActivity, "");
        StockPositionOrderTableViewModel stockPositionOrderTableViewModelColorUtils = stockPositionOrderTableActivity.ColorUtils();
        String string = stockPositionOrderTableActivity.getString(R.string.FlutterError);
        Intrinsics.checkNotNullExpressionValue(string, "");
        stockPositionOrderTableViewModelColorUtils.IsEnabledMessageCompanion(string);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 55;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        ColorUtils().ToggleMessage();
        BottomSheetAlertDialog.Builder builder = new BottomSheetAlertDialog.Builder();
        String string = getString(R.string.ITrustedWebActivityServiceDefault);
        Intrinsics.checkNotNullExpressionValue(string, "");
        BottomSheetAlertDialog.Builder builderColorUtilsCompanion = builder.ColorUtilsCompanion(string);
        String string2 = getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        BottomSheetAlertDialog.Builder builderIsEnabledMessageCompanion = builderColorUtilsCompanion.ColorUtils(string2).IsEnabledMessageCompanion(false);
        String string3 = getString(R.string.ITrustedWebActivityServiceDefault);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        BottomSheetAlertDialog.Builder builderIsEnabledMessageCompanion2 = builderIsEnabledMessageCompanion.IsEnabledMessageCompanion(string3, false, new Function0() { // from class: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockPositionOrderTableActivity.FlutterError(-1501572989, 1501572993, BinarySearchSeeker.ColorUtils(), new Object[]{this.FlutterError}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils());
                int i5 = ColorUtils + 25;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        });
        String string4 = getString(R.string.FlutterError);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        BottomSheetAlertDialog bottomSheetAlertDialogColorUtils = builderIsEnabledMessageCompanion2.IsEnabledMessage(string4, new Function0() { // from class: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 29;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockPositionOrderTableActivity.IsEnabledMessage(this.FlutterError);
                int i5 = ColorUtilsCompanion + 3;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        }).ColorUtilsCompanion().ColorUtils();
        this.ColorUtilsCompanion = bottomSheetAlertDialogColorUtils;
        if (bottomSheetAlertDialogColorUtils == null) {
            int i2 = WakelockPlusApi + 23;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 != 0) {
                throw null;
            }
            bottomSheetAlertDialogColorUtils = null;
        }
        bottomSheetAlertDialogColorUtils.show(getSupportFragmentManager(), Reflection.getOrCreateKotlinClass(BottomSheetAlertDialog.class).getSimpleName());
        int i4 = WakelockPlusApi + 93;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderAction
    public final void IsEnabledMessage(boolean p0) {
        int i = 2 % 2;
        ActivityOrderpositionOrderatableBinding activityOrderpositionOrderatableBinding = this.FlutterError;
        if (activityOrderpositionOrderatableBinding == null) {
            int i2 = Messages_gKt + 21;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Object obj = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                obj.hashCode();
                throw null;
            }
            activityOrderpositionOrderatableBinding = null;
        }
        activityOrderpositionOrderatableBinding.FlutterError.setEnabled(p0);
        int i4 = Messages_gKt + 21;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static void b(boolean z, int[] iArr, byte[] bArr, Object[] objArr) throws Throwable {
        int i;
        int i2 = 2 % 2;
        _CREATION _creation = new _CREATION();
        int i3 = iArr[0];
        int i4 = 1;
        int i5 = iArr[1];
        int i6 = iArr[2];
        int i7 = iArr[3];
        char[] cArr = ToggleMessage;
        long j = 0;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i8 = 0;
            while (i8 < length) {
                int i9 = $11 + 27;
                $10 = i9 % 128;
                int i10 = i9 % 2;
                try {
                    Object[] objArr2 = new Object[i4];
                    objArr2[0] = Integer.valueOf(cArr[i8]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(515509154);
                    if (objColorUtils == null) {
                        char packedPositionGroup = (char) (ExpandableListView.getPackedPositionGroup(j) + 65428);
                        int packedPositionGroup2 = ExpandableListView.getPackedPositionGroup(j) + 3080;
                        int i11 = 40 - (ExpandableListView.getPackedPositionForGroup(0) > j ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j ? 0 : -1));
                        byte b = (byte) ($$d - 3);
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, packedPositionGroup2, i11, -452356506, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    cArr2[i8] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i8++;
                    i4 = 1;
                    j = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i3, cArr3, 0, i5);
        if (bArr != null) {
            char[] cArr4 = new char[i5];
            _creation.FlutterError = 0;
            char c = 0;
            while (_creation.FlutterError < i5) {
                if (bArr[_creation.FlutterError] == 1) {
                    int i12 = _creation.FlutterError;
                    Object[] objArr3 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-1316338894);
                    if (objColorUtils2 == null) {
                        char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
                        int iLastIndexOf = 980 - TextUtils.lastIndexOf("", '0');
                        int iResolveOpacity = 48 - Drawable.resolveOpacity(0, 0);
                        byte b3 = (byte) ($$d - 3);
                        byte b4 = (byte) (b3 + 1);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iLastIndexOf, iResolveOpacity, 1245306614, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i12] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                } else {
                    int i13 = _creation.FlutterError;
                    Object[] objArr4 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1757979146);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) View.resolveSizeAndState(0, 0, 0), 220 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (ViewConfiguration.getJumpTapTimeout() >> 16) + 27, -1820639282, false, "f", new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i13] = ((Character) ((Method) objColorUtils3).invoke(null, objArr4)).charValue();
                }
                c = cArr4[_creation.FlutterError];
                Object[] objArr5 = {_creation, _creation};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1513402235);
                if (objColorUtils4 == null) {
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 65429);
                    int i14 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 3079;
                    int capsMode = 40 - TextUtils.getCapsMode("", 0, 0);
                    byte b5 = (byte) ($$d - 3);
                    byte b6 = (byte) (b5 + 2);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i14, capsMode, 1584975169, false, $$e(b5, b6, (byte) (b6 - 2)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i7 > 0) {
            char[] cArr5 = new char[i5];
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i15 = i5 - i7;
            System.arraycopy(cArr5, 0, cArr3, i15, i7);
            System.arraycopy(cArr5, i7, cArr3, 0, i15);
        }
        int i16 = 1;
        if (!(!z)) {
            char[] cArr6 = new char[i5];
            _creation.FlutterError = 0;
            while (_creation.FlutterError < i5) {
                cArr6[_creation.FlutterError] = cArr3[(i5 - _creation.FlutterError) - i16];
                _creation.FlutterError += i16;
                i16 = 1;
            }
            cArr3 = cArr6;
        }
        if (i6 > 0) {
            int i17 = $11 + 41;
            $10 = i17 % 128;
            int i18 = i17 % 2;
            _creation.FlutterError = 0;
            while (_creation.FlutterError < i5) {
                int i19 = $10 + 11;
                $11 = i19 % 128;
                if (i19 % 2 == 0) {
                    cArr3[_creation.FlutterError] = (char) (cArr3[_creation.FlutterError] << iArr[2]);
                    i = _creation.FlutterError % 1;
                } else {
                    cArr3[_creation.FlutterError] = (char) (cArr3[_creation.FlutterError] - iArr[2]);
                    i = _creation.FlutterError + 1;
                }
                _creation.FlutterError = i;
            }
        }
        String str = new String(cArr3);
        int i20 = $10 + 65;
        $11 = i20 % 128;
        int i21 = i20 % 2;
        objArr[0] = str;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cGreen = (char) Color.green(0);
            int iAlpha = 872 - Color.alpha(0);
            int keyRepeatTimeout = 35 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[15], (byte) (-bArr[23]), (byte) (-bArr[34]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cGreen, iAlpha, keyRepeatTimeout, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(true, new int[]{0, 22, 111, 22}, null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(true, new int[]{22, 15, 0, 0}, new byte[]{1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0') + 1);
            int i4 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 871;
            int iGreen = 35 - Color.green(0);
            Object[] objArr5 = new Object[1];
            a((byte) (-$$a[18]), r17[15], r17[22], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i4, iGreen, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                int iMyTid = 872 - (Process.myTid() >> 22);
                int iMakeMeasureSpec = 35 - View.MeasureSpec.makeMeasureSpec(0, 0);
                Object[] objArr6 = new Object[1];
                a(r0[8], (byte) (-$$a[18]), r0[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c, iMyTid, iMakeMeasureSpec, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i7 = (-1346474732) + ((~(iIdentityHashCode | 472582909)) * 216);
            int i8 = ~iIdentityHashCode;
            int i9 = ((i7 + (((-546624515) | i8) * (-216))) + (((~(i8 | 472582909)) | 683007623) * 216)) - 849423208;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(true, new int[]{37, 16, 0, 0}, new byte[]{1, 0, 1, 1, 0, 0, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(false, new int[]{53, 16, 0, 5}, new byte[]{0, 1, 0, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-1397005765};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), TextUtils.lastIndexOf("", '0', 0, 0) + 1189, TextUtils.getOffsetBefore("", 0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -849423208, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
                    int i12 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 871;
                    int iRed = Color.red(0) + 35;
                    Object[] objArr12 = new Object[1];
                    a(r12[8], (byte) (-$$a[18]), r12[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(mirror, i12, iRed, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getTouchSlop() >> 8), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1090, 52 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char size = (char) View.MeasureSpec.getSize(0);
                    int i13 = 872 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    int iGreen2 = Color.green(0) + 35;
                    Object[] objArr14 = new Object[1];
                    a(r8[8], (byte) (-$$a[18]), r8[15], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(size, i13, iGreen2, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(true, new int[]{0, 22, 111, 22}, null, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(true, new int[]{22, 15, 0, 0}, new byte[]{1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
                        int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 872;
                        int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 35;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-$$a[18]), r10[15], r10[22], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, absoluteGravity, iResolveSizeAndState, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        int iIndexOf = 872 - TextUtils.indexOf("", "", 0, 0);
                        int packedPositionGroup = 35 - ExpandableListView.getPackedPositionGroup(0L);
                        byte[] bArr2 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr2[15], (byte) (-bArr2[23]), (byte) (-bArr2[34]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), iIndexOf, packedPositionGroup, 573025130, false, (String) objArr18[0], null);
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
        if (i15 == i14) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i16 = ((int[]) objArr[0])[0];
            int i17 = ((int[]) objArr[2])[0];
            int i18 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i19 = i16 + 610147616 + (((~((-189766307) | iIdentityHashCode2)) | 965824226) * (-366)) + (((~(iIdentityHashCode2 | (-38703105))) | 814761024) * 366);
            int i20 = (i19 << 13) ^ i19;
            int i21 = i20 ^ (i20 >>> 17);
            ((int[]) objArr19[0])[0] = i21 ^ (i21 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i22 = Messages_gKt + 15;
            WakelockPlusApi = i22 % 128;
            int i23 = i22 % 2;
            for (String str : strArr3) {
                arrayList.add(str);
            }
        }
        Toast.makeText((Context) null, i15 / (((i15 - 1) * i15) % 2), 0).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i24 = ((int[]) objArr[0])[0];
        int i25 = ((int[]) objArr[2])[0];
        int i26 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int i27 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenLayout;
        int i28 = ~i27;
        int i29 = i24 + (-1588592962) + (((~((-151126539) | i28)) | (~((-274498609) | i27)) | (~((-578838849) | i27))) * 765) + (((~((-425625147) | i28)) | 151126538) * 1530) + (((~(i27 | (-425625147))) | (~(i28 | (-578838849)))) * 765);
        int i30 = (i29 << 13) ^ i29;
        int i31 = i30 ^ (i30 >>> 17);
        ((int[]) objArr20[0])[0] = i31 ^ (i31 << 5);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockPositionOrderTableActivity stockPositionOrderTableActivity = (StockPositionOrderTableActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApi(stockPositionOrderTableActivity);
        }
        WakelockPlusApi(stockPositionOrderTableActivity);
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockPositionOrderTableActivity stockPositionOrderTableActivity = (StockPositionOrderTableActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            return null;
        }
        throw null;
    }

    static void ColorUtilsCompanion() {
        ToggleMessage = new char[]{7815, 7823, 7811, 7814, 7919, 7809, 7817, 7870, 7871, 7861, 7839, 7872, 7871, 7811, 7872, 7822, 7813, 7811, 7868, 7822, 7808, 7821, 7791, 7732, 7734, 7731, 7725, 7739, 7742, 7686, 7686, 7737, 7729, 7724, 7733, 7739, 7733, 7787, 7732, 7729, 7726, 7723, 7739, 7709, 7703, 7735, 7738, 7739, 7696, 7706, 7734, 7734, 7736, 7785, 7688, 7684, 7732, 7737, 7738, 7739, 7737, 7732, 7724, 7731, 7731, 7723, 7741, 7689, 7735};
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = Messages_gKt + 71;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        FlutterError(1565915285, -1565915285, BinarySearchSeeker.ColorUtils(), new Object[]{this}, WLTreasuryConfirmationModule_ProvideFragment.IsEnabledMessage(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils());
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            int i4 = 44 / 0;
        }
        int i5 = Messages_gKt + 43;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    private static final Unit Messages_gKt(StockPositionOrderTableActivity stockPositionOrderTableActivity) {
        return (Unit) FlutterError(571871596, -571871595, BinarySearchSeeker.ColorUtils(), new Object[]{stockPositionOrderTableActivity}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils());
    }

    private final void ToggleMessageCompanion() {
        FlutterError(1808111436, -1808111434, WLTreasuryConfirmationModule_ProvideFragment.IsEnabledMessage(), new Object[]{this}, WLTreasuryConfirmationModule_ProvideFragment.IsEnabledMessage(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils());
    }

    private final void IsEnabledMessageCompanion() {
        FlutterError(-653456766, 653456769, WLTreasuryConfirmationModule_ProvideFragment.IsEnabledMessage(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 786431850);
    }

    private static /* synthetic */ void ColorUtilsCompanion(StockPositionOrderTableActivity stockPositionOrderTableActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(stockPositionOrderTableActivity);
            Callback.onClick_exit();
            int i4 = Messages_gKt + 21;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockPositionOrderTableActivity stockPositionOrderTableActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(571871596, -571871595, BinarySearchSeeker.ColorUtils(), new Object[]{stockPositionOrderTableActivity}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils());
        int i4 = Messages_gKt + 53;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(StockPositionOrderTableActivity stockPositionOrderTableActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(stockPositionOrderTableActivity, view);
        int i4 = WakelockPlusApi + 49;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockPositionOrderTableActivity stockPositionOrderTableActivity, ActionSnack actionSnack) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(stockPositionOrderTableActivity, actionSnack);
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockPositionOrderTableActivity, actionSnack);
        int i3 = WakelockPlusApi + 19;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockPositionOrderTableActivity stockPositionOrderTableActivity, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(stockPositionOrderTableActivity, list);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(stockPositionOrderTableActivity, list);
        int i3 = WakelockPlusApi + 105;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockPositionOrderTableActivity stockPositionOrderTableActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockPositionOrderTableActivity);
        if (i3 == 0) {
            int i4 = 41 / 0;
        }
        int i5 = WakelockPlusApi + 69;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 60 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(StockPositionOrderTableActivity stockPositionOrderTableActivity) {
        return (Unit) FlutterError(-1501572989, 1501572993, BinarySearchSeeker.ColorUtils(), new Object[]{stockPositionOrderTableActivity}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils());
    }
}
