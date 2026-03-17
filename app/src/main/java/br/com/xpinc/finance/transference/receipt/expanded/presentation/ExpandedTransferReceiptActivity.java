package br.com.xpinc.finance.transference.receipt.expanded.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.databinding.DataBindingUtil;
import br.com.topaz.heartbeat.sensors.a;
import br.com.xpinc.finance.transference.receipt.R;
import br.com.xpinc.finance.transference.receipt.databinding.ActivityExpandedTransferReceiptBinding;
import br.com.xpinc.finance.transference.receipt.expanded.domain.model.TransferReceiptInformation;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financecomponenents.extensions.ToolbarExtKt;
import br.com.xpinc.financecomponenents.headerView.HeaderView;
import br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity;
import br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptViewModel;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOSections;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4;
import com.google.android.gms.measurement.internal.zzhm;
import com.google.common.base.Ascii;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0018\u001a\u00020\u001a8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u001bR\u0014\u0010\u0015\u001a\u00020\u001c8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0016\u0010\u0011\u001a\u00020\"8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b#\u0010$R\u001b\u0010#\u001a\u00020%8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b \u0010&\u001a\u0004\b'\u0010("}, d2 = {"Lbr/com/xpinc/finance/transference/receipt/expanded/presentation/ExpandedTransferReceiptActivity;", "Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "FlutterError", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;", "IsEnabledMessage", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;)V", "Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptViewModel;", "()Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptViewModel;", "Lbr/com/xpinc/financecomponenents/headerView/HeaderView;", "WakelockPlusApiCompanioncodec2", "()Lbr/com/xpinc/financecomponenents/headerView/HeaderView;", "Landroid/widget/ListView;", "ColorUtils", "()Landroid/widget/ListView;", "Lbr/com/xpinc/finance/transference/receipt/databinding/ActivityExpandedTransferReceiptBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/transference/receipt/databinding/ActivityExpandedTransferReceiptBinding;", "Lbr/com/xpinc/finance/transference/receipt/expanded/presentation/ExpandedTransferReceiptViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "ToggleMessageCompanion", "()Lbr/com/xpinc/finance/transference/receipt/expanded/presentation/ExpandedTransferReceiptViewModel;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExpandedTransferReceiptActivity extends BaseExpandedReceiptActivity {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char[] FlutterError;
    private static char IsEnabledMessage;
    private static int Messages_gKt;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ViewModelDelegate IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ActivityExpandedTransferReceiptBinding FlutterError;
    private static final byte[] $$c = {111, -96, -2, 115};
    private static final int $$f = 152;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {71, 51, 44, -119, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 171;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0023 -> B:23:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$i(short r6, byte r7, short r8) {
        /*
            int r7 = r7 * 2
            int r7 = 3 - r7
            byte[] r0 = br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity.$$c
            int r8 = 120 - r8
            int r6 = r6 * 4
            int r6 = r6 + 1
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r8
            r4 = r2
            r8 = r7
            goto L2c
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            int r7 = r7 + 1
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r7 = -r7
            int r7 = r7 + r3
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity.$$i(short, byte, short):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = (~((~i2) | i8)) | i9;
        int i11 = i3 | i5;
        int i12 = (~(i2 | i8)) | i9;
        int i13 = i3 + i5 + i4 + (1258674323 * i) + ((-126594725) * i6);
        int i14 = i13 * i13;
        int i15 = ((-1449289074) * i3) + 1954676736 + ((-212912869) * i5) + (i10 * (-1236376205)) + (i11 * (-1236376205)) + ((-1236376205) * i12) + (1609302016 * i4) + (881065984 * i) + ((-991690752) * i6) + ((-541982720) * i14);
        int i16 = ((i3 * (-1656160718)) - 817430035) + (i5 * (-1656161339)) + (i10 * 621) + (i11 * 621) + (i12 * 621) + (i4 * (-1656160097)) + (i * (-2121497779)) + (i6 * 1378977669) + (i14 * (-275906560));
        int i17 = i15 + (i16 * i16 * (-372375552));
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0027 -> B:23:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r5, short r6, short r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 3
            int r7 = 73 - r7
            byte[] r0 = br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity.$$a
            int r6 = r6 * 3
            int r6 = r6 + 4
            int r1 = 25 - r5
            byte[] r1 = new byte[r1]
            int r5 = 24 - r5
            r2 = 0
            if (r0 != 0) goto L17
            r7 = r5
            r3 = r6
            r4 = r2
            goto L29
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L27
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L27:
            r3 = r0[r6]
        L29:
            int r6 = r6 + 1
            int r7 = r7 + r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity.a(short, short, short, java.lang.Object[]):void");
    }

    public ExpandedTransferReceiptActivity() {
        final ExpandedTransferReceiptActivity expandedTransferReceiptActivity = this;
        this.IsEnabledMessageCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(ExpandedTransferReceiptViewModel.class), expandedTransferReceiptActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity$special$$inlined$appViewModel$1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 109;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = expandedTransferReceiptActivity.getVmFactory();
                int i4 = IsEnabledMessage + 117;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return vmFactory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 55;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = IsEnabledMessageCompanion + 97;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryIsEnabledMessageCompanion;
            }
        });
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity
    public final /* synthetic */ LinearLayout ColorUtilsCompanion() {
        HeaderView headerViewWakelockPlusApiCompanioncodec2;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            headerViewWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
            int i3 = 2 / 0;
        } else {
            headerViewWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        }
        int i4 = ToggleMessageCompanion + 55;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 10 / 0;
        }
        return headerViewWakelockPlusApiCompanioncodec2;
    }

    /* JADX INFO: renamed from: br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/transference/receipt/expanded/presentation/ExpandedTransferReceiptActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/finance/transference/receipt/expanded/domain/model/TransferReceiptInformation;", "p1", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Lbr/com/xpinc/finance/transference/receipt/expanded/domain/model/TransferReceiptInformation;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static Intent IsEnabledMessageCompanion(Context p0, TransferReceiptInformation p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) ExpandedTransferReceiptActivity.class).putExtra("billet_information", p1);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = ColorUtils + 83;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 39 / 0;
            }
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity
    public final BaseExpandedReceiptViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ExpandedTransferReceiptViewModel expandedTransferReceiptViewModelToggleMessageCompanion = ToggleMessageCompanion();
        int i4 = WakelockPlusApi + 83;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return expandedTransferReceiptViewModelToggleMessageCompanion;
    }

    private HeaderView WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityExpandedTransferReceiptBinding activityExpandedTransferReceiptBinding = this.FlutterError;
        Object obj = null;
        if (activityExpandedTransferReceiptBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityExpandedTransferReceiptBinding = null;
        }
        HeaderView headerView = activityExpandedTransferReceiptBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(headerView, "");
        int i4 = WakelockPlusApi + 5;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return headerView;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity
    public final ListView ColorUtils() {
        int i = 2 % 2;
        ActivityExpandedTransferReceiptBinding activityExpandedTransferReceiptBinding = this.FlutterError;
        if (activityExpandedTransferReceiptBinding == null) {
            int i2 = ToggleMessageCompanion + 23;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Object obj = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 != 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = ToggleMessageCompanion + 91;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 5 % 2;
            }
            activityExpandedTransferReceiptBinding = null;
        }
        ListView listView = activityExpandedTransferReceiptBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(listView, "");
        return listView;
    }

    static {
        Messages_gKt = 0;
        IsEnabledMessage();
        ColorUtilsCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ExpandedTransferReceiptActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/finance/transference/receipt/expanded/presentation/ExpandedTransferReceiptViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 39;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    private final ExpandedTransferReceiptViewModel ToggleMessageCompanion() {
        ViewModelDelegate viewModelDelegate;
        ExpandedTransferReceiptActivity expandedTransferReceiptActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            viewModelDelegate = this.IsEnabledMessageCompanion;
            expandedTransferReceiptActivity = this;
            kProperty = ColorUtilsCompanion[1];
        } else {
            viewModelDelegate = this.IsEnabledMessageCompanion;
            expandedTransferReceiptActivity = this;
            kProperty = ColorUtilsCompanion[0];
        }
        ExpandedTransferReceiptViewModel expandedTransferReceiptViewModel = (ExpandedTransferReceiptViewModel) viewModelDelegate.FlutterError(expandedTransferReceiptActivity, kProperty);
        int i3 = WakelockPlusApi + 89;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 83 / 0;
        }
        return expandedTransferReceiptViewModel;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ExpandedTransferReceiptActivity expandedTransferReceiptActivity = (ExpandedTransferReceiptActivity) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(bundle);
        ActivityExpandedTransferReceiptBinding activityExpandedTransferReceiptBinding = (ActivityExpandedTransferReceiptBinding) DataBindingUtil.setContentView(expandedTransferReceiptActivity, R.layout.ColorUtilsCompanion);
        activityExpandedTransferReceiptBinding.FlutterError(expandedTransferReceiptActivity.ToggleMessageCompanion());
        activityExpandedTransferReceiptBinding.setLifecycleOwner(expandedTransferReceiptActivity);
        activityExpandedTransferReceiptBinding.IsEnabledMessageCompanion.setAdapter((ListAdapter) expandedTransferReceiptActivity.WakelockPlusApi());
        expandedTransferReceiptActivity.FlutterError = activityExpandedTransferReceiptBinding;
        expandedTransferReceiptActivity.WakelockPlusApiCompanionExternalSyntheticLambda0();
        expandedTransferReceiptActivity.WakelockPlusApiCompanionExternalSyntheticLambda1();
        expandedTransferReceiptActivity.Messages_gKt();
        int i4 = ToggleMessageCompanion + 71;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 37;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        ActivityExpandedTransferReceiptBinding activityExpandedTransferReceiptBinding = this.FlutterError;
        if (activityExpandedTransferReceiptBinding == null) {
            int i4 = i2 + 125;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityExpandedTransferReceiptBinding = null;
        }
        SomaToolbar somaToolbar = activityExpandedTransferReceiptBinding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        ToolbarExtKt.ColorUtilsCompanion(somaToolbar, this, getString(R.string.ColorUtilsCompanion), true, Integer.valueOf(R.drawable.ColorUtilsCompanion), new Function0() { // from class: br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 39;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                Unit unit = (Unit) ExpandedTransferReceiptActivity.IsEnabledMessage(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this.IsEnabledMessageCompanion}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1824510154, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1824510155, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
                int i9 = ColorUtilsCompanion + 63;
                FlutterError = i9 % 128;
                if (i9 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        });
        int i6 = ToggleMessageCompanion + 45;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit FlutterError(ExpandedTransferReceiptActivity expandedTransferReceiptActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(expandedTransferReceiptActivity, "");
            expandedTransferReceiptActivity.onBackPressed();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(expandedTransferReceiptActivity, "");
        expandedTransferReceiptActivity.onBackPressed();
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            int i2 = WakelockPlusApi + 9;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            onBackPressed();
        }
        boolean zOnOptionsItemSelected = super.onOptionsItemSelected(item);
        int i4 = ToggleMessageCompanion + 15;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return zOnOptionsItemSelected;
        }
        throw null;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        finishAffinity();
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApi + 35;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 51 / 0;
        }
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity
    public final void FlutterError(ReceiptVO p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtilsCompanion(p0.getText().getHeader());
        IsEnabledMessage(zzhm.ColorUtilsCompanion(), new Object[]{this, p0.getSections()}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -755254926, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 755254929, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(1) + 1235516906);
        int i4 = WakelockPlusApi + 77;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(ExpandedTransferReceiptActivity expandedTransferReceiptActivity) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 77;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(expandedTransferReceiptActivity, "");
            ExpandedTransferReceiptViewModel.IsEnabledMessage(-1051501906, a.IsEnabledMessageCompanion(), 1051501906, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{expandedTransferReceiptActivity.ToggleMessageCompanion()});
            unit = Unit.INSTANCE;
            int i3 = 82 / 0;
        } else {
            Intrinsics.checkNotNullParameter(expandedTransferReceiptActivity, "");
            ExpandedTransferReceiptViewModel.IsEnabledMessage(-1051501906, a.IsEnabledMessageCompanion(), 1051501906, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{expandedTransferReceiptActivity.ToggleMessageCompanion()});
            unit = Unit.INSTANCE;
        }
        int i4 = ToggleMessageCompanion + 97;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        ActivityExpandedTransferReceiptBinding activityExpandedTransferReceiptBinding = this.FlutterError;
        if (activityExpandedTransferReceiptBinding == null) {
            int i4 = WakelockPlusApi + 91;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityExpandedTransferReceiptBinding = null;
        }
        SomaLoadingButton somaLoadingButton = activityExpandedTransferReceiptBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton, "");
        DebounceClickListener.Companion.IsEnabledMessage(somaLoadingButton, new Function0() { // from class: br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 73;
                FlutterError = i7 % 128;
                Object obj = null;
                if (i7 % 2 == 0) {
                    ExpandedTransferReceiptActivity.IsEnabledMessageCompanion(this.IsEnabledMessage);
                    obj.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = ExpandedTransferReceiptActivity.IsEnabledMessageCompanion(this.IsEnabledMessage);
                int i8 = ColorUtils + 89;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                obj.hashCode();
                throw null;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity.WakelockPlusApi
            int r1 = r1 + 13
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            br.com.xpinc.finance.transference.receipt.databinding.ActivityExpandedTransferReceiptBinding r1 = r3.FlutterError
            r2 = 43
            int r2 = r2 / 0
            if (r1 != 0) goto L21
            goto L1b
        L17:
            br.com.xpinc.finance.transference.receipt.databinding.ActivityExpandedTransferReceiptBinding r1 = r3.FlutterError
            if (r1 != 0) goto L21
        L1b:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        L21:
            br.com.xpinc.financecomponenents.headerView.HeaderView r1 = r1.ColorUtilsCompanion
            r1.setHeaderViewText(r4)
            int r4 = br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity.ToggleMessageCompanion
            int r4 = r4 + 125
            int r1 = r4 % 128
            br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity.WakelockPlusApi = r1
            int r4 = r4 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity.ColorUtilsCompanion(java.lang.String):void");
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ExpandedTransferReceiptActivity expandedTransferReceiptActivity = (ExpandedTransferReceiptActivity) objArr[0];
        ReceiptVOSections receiptVOSections = (ReceiptVOSections) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        expandedTransferReceiptActivity.WakelockPlusApi().IsEnabledMessage(receiptVOSections);
        if (i3 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(byte r34, char[] r35, int r36, java.lang.Object[] r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 851
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity.b(byte, char[], int, java.lang.Object[]):void");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) throws Throwable {
        Object[] objArr2;
        int i = 0;
        ExpandedTransferReceiptActivity expandedTransferReceiptActivity = (ExpandedTransferReceiptActivity) objArr[0];
        Context context = (Context) objArr[1];
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 35;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cRgb = (char) (Color.rgb(0, 0, 0) + 16777216);
            int i5 = 873 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
            int i6 = 36 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
            byte b = $$a[15];
            byte b2 = b;
            Object[] objArr3 = new Object[1];
            a(b, b2, b2, objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cRgb, i5, i6, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b((byte) (99 - TextUtils.getTrimmedLength("")), new char[]{19, 18, 17, 7, 11, 14, 11, 17, 11, '\n', 17, 6, 4, '\n', 18, 20, 16, 6, 5, '\r', 21, '\t'}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(8) - 49), new char[]{3, '\r', 19, 3, '\r', 24, 14, 17, 3, 23, 5, 18, 14, '\f', 13879}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(7) - 99, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
            int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0) + 873;
            int mode = View.MeasureSpec.getMode(0) + 35;
            byte[] bArr = $$a;
            byte b3 = (byte) (-bArr[23]);
            Object[] objArr6 = new Object[1];
            a(b3, (byte) (b3 & 56), (byte) (-bArr[18]), objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, iLastIndexOf, mode, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i7 = ToggleMessageCompanion + 85;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
                int iGreen = Color.green(0) + 872;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 35;
                Object[] objArr7 = new Object[1];
                a(r1[24], (byte) (-$$a[34]), r1[8], objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(mirror, iGreen, iMakeMeasureSpec, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i9 = ((int[]) objArr8[2])[0];
            int i10 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int i11 = (int) Runtime.getRuntime().totalMemory();
            int i12 = ((((~(i11 | 721388352)) * 420) + 1055690536) + (((~((~i11) | 721388352)) | 148963904) * 420)) - 622040005;
            int i13 = (i12 << 13) ^ i12;
            int i14 = i13 ^ (i13 >>> 17);
            ((int[]) objArr2[0])[0] = i14 ^ (i14 << 5);
        } else {
            Object[] objArr9 = new Object[1];
            b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 27), new char[]{'\b', 19, '\b', 15, 18, 6, 19, 18, 1, 18, 5, 2, '\n', 19, 21, '\r'}, 16 - Color.argb(0, 0, 0, 0), objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b((byte) (83 - View.resolveSize(0, 0)), new char[]{14, '\r', 22, 18, 18, '\n', 20, 5, 23, 16, '\f', 24, 0, 11, '\r', 22}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(7) - 98, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, expandedTransferReceiptActivity)).intValue();
            try {
                Object[] objArr11 = {113687295};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getOffsetBefore("", 0), 1189 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 34 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, -622040005, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                    int iLastIndexOf2 = 871 - TextUtils.lastIndexOf("", '0');
                    int trimmedLength = TextUtils.getTrimmedLength("") + 35;
                    Object[] objArr13 = new Object[1];
                    a(r11[24], (byte) (-$$a[34]), r11[8], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(maximumFlingVelocity, iLastIndexOf2, trimmedLength, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1), KeyEvent.keyCodeFromString("") + 1090, 52 - Color.alpha(0)), Boolean.TYPE});
                }
                Object[] objArr14 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                    int gidForName = 871 - Process.getGidForName("");
                    int doubleTapTimeout = 35 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    Object[] objArr15 = new Object[1];
                    a(r9[24], (byte) (-$$a[34]), r9[8], objArr15);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, gidForName, doubleTapTimeout, 1224434860, false, (String) objArr15[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr14);
                try {
                    Object[] objArr16 = new Object[1];
                    b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_hour_suffix).substring(0, 4).length() + 95), new char[]{19, 18, 17, 7, 11, 14, 11, 17, 11, '\n', 17, 6, 4, '\n', 18, 20, 16, 6, 5, '\r', 21, '\t'}, 22 - Color.alpha(0), objArr16);
                    Class<?> cls3 = Class.forName((String) objArr16[0]);
                    Object[] objArr17 = new Object[1];
                    b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(7) - 58), new char[]{3, '\r', 19, 3, '\r', 24, 14, 17, 3, 23, 5, 18, 14, '\f', 13879}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, objArr17);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr17[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int iLastIndexOf3 = 871 - TextUtils.lastIndexOf("", '0', 0);
                        int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 35;
                        byte[] bArr2 = $$a;
                        byte b4 = (byte) (-bArr2[23]);
                        Object[] objArr18 = new Object[1];
                        a(b4, (byte) (b4 & 56), (byte) (-bArr2[18]), objArr18);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c, iLastIndexOf3, tapTimeout, -1719256914, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                        int packedPositionChild = 871 - ExpandableListView.getPackedPositionChild(0L);
                        int iNormalizeMetaState = 35 - KeyEvent.normalizeMetaState(0);
                        byte b5 = $$a[15];
                        byte b6 = b5;
                        Object[] objArr19 = new Object[1];
                        a(b5, b6, b6, objArr19);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(jumpTapTimeout, packedPositionChild, iNormalizeMetaState, 573025130, false, (String) objArr19[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr2 = objArr14;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        int i15 = ((int[]) objArr2[3])[0];
        int i16 = ((int[]) objArr2[2])[0];
        if (i16 != i15) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr2[1];
            if (strArr2 != null) {
                while (i < strArr2.length) {
                    arrayList.add(strArr2[i]);
                    i++;
                    int i17 = WakelockPlusApi + 71;
                    ToggleMessageCompanion = i17 % 128;
                    int i18 = i17 % 2;
                }
            }
            throw new RuntimeException(String.valueOf(i16));
        }
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i19 = ((int[]) objArr2[0])[0];
        int i20 = ((int[]) objArr2[2])[0];
        int i21 = ((int[]) objArr2[3])[0];
        String[] strArr3 = (String[]) objArr2[1];
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        int i22 = ~iMaxMemory;
        int i23 = i19 + 1988129372 + ((iMaxMemory | 741128550) * 140) + (((~(741128550 | i22)) | 277872664) * (-280)) + (((~(iMaxMemory | (-277872665))) | (~(414461982 | i22)) | 604539232) * 140);
        int i24 = (i23 << 13) ^ i23;
        int i25 = i24 ^ (i24 >>> 17);
        ((int[]) objArr20[0])[0] = i25 ^ (i25 << 5);
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ExpandedTransferReceiptActivity expandedTransferReceiptActivity = (ExpandedTransferReceiptActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(expandedTransferReceiptActivity);
        int i4 = WakelockPlusApi + 55;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static void IsEnabledMessage() {
        FlutterError = new char[]{20825, 20835, 20818, 20807, 20816, 20822, 20811, 20851, 20812, 20810, 20815, 20813, 20804, 20809, 20819, 20820, 20750, 20814, 20801, 20850, 20830, 20840, 20808, 20805, 20803};
        IsEnabledMessage = (char) 25791;
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        IsEnabledMessage(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this, context}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -895380694, zzhm.ColorUtilsCompanion(), 895380696, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            int i4 = 61 / 0;
        }
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 == 0) {
            int i4 = 38 / 0;
        }
        int i5 = ToggleMessageCompanion + 121;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = WakelockPlusApi + 111;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptActivity, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        IsEnabledMessage(zzhm.ColorUtilsCompanion(), new Object[]{this, p0}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -214259884, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_story_index).substring(0, 11).codePointAt(1) + 404618143, 214259884, zzhm.ColorUtilsCompanion());
    }

    private final void IsEnabledMessage(ReceiptVOSections p0) {
        IsEnabledMessage(zzhm.ColorUtilsCompanion(), new Object[]{this, p0}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -755254926, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 755254929, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(1) + 1235516906);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ExpandedTransferReceiptActivity expandedTransferReceiptActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(expandedTransferReceiptActivity);
        int i4 = ToggleMessageCompanion + 65;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(ExpandedTransferReceiptActivity expandedTransferReceiptActivity) {
        return (Unit) IsEnabledMessage(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{expandedTransferReceiptActivity}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1824510154, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1824510155, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }
}
