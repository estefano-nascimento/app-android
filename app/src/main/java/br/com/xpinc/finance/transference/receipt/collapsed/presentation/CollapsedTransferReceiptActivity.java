package br.com.xpinc.finance.transference.receipt.collapsed.presentation;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.databinding.DataBindingUtil;
import br.com.xpinc.finance.extensions.FinanceDeepLinkExtKt;
import br.com.xpinc.finance.transference.receipt.R;
import br.com.xpinc.finance.transference.receipt.databinding.ActivityCollapsedTransferReceiptBinding;
import br.com.xpinc.finance.transference.receipt.expanded.domain.model.TransferReceiptInformation;
import br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financecomponenents.extensions.ToolbarExtKt;
import br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptActivity;
import br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptViewModel;
import br.com.xpinc.financecomponenents.success.model.Navigate;
import br.com.xpinc.financecomponenents.success.model.Receipt;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOAction;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOStatus;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOText;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.soma.cells.SomaXpStatusCell;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import br.com.xpinc.mobile.soma.sheetaction.ActionViewData;
import com.appsamurai.storyly.exoplayer2.core.drm.DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.selects.SelectClause2Impl;
import o.ICustomTabsService;
import o.WakelockPlusApiCodec;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00152\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0019J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\t\u0010\u001bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\t\u0010\u001dJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u001d\u0010\u0013\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b\u0013\u0010 J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\"\u001a\u00020$8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0016\u0010\u0017\u001a\u00020'8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0017\u0010(R\u001b\u0010\t\u001a\u00020)8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010*\u001a\u0004\b\"\u0010+"}, d2 = {"Lbr/com/xpinc/finance/transference/receipt/collapsed/presentation/CollapsedTransferReceiptActivity;", "Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ColorUtils", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "", "p1", "IsEnabledMessage", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;I)V", "T", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;)V", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;Z)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText;", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction;", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction;)V", "", "Lbr/com/xpinc/financecomponenents/success/model/Receipt;", "(Ljava/util/List;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus;", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus;)V", "Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptViewModel;", "FlutterError", "()Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptViewModel;", "Lbr/com/xpinc/finance/transference/receipt/databinding/ActivityCollapsedTransferReceiptBinding;", "Lbr/com/xpinc/finance/transference/receipt/databinding/ActivityCollapsedTransferReceiptBinding;", "Lbr/com/xpinc/finance/transference/receipt/collapsed/presentation/CollapsedTransferReceiptViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/finance/transference/receipt/collapsed/presentation/CollapsedTransferReceiptViewModel;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CollapsedTransferReceiptActivity extends BaseCollapsedReceiptActivity {
    private static int ColorUtils;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError;
    private static byte[] ToggleMessage;
    private static short[] ToggleMessageCompanion;
    private static int WakelockPlusApiCodec;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtils;
    private ActivityCollapsedTransferReceiptBinding IsEnabledMessageCompanion;
    private static final byte[] $$c = {66, -19, -32, -78};
    private static final int $$f = 244;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {4, 32, -127, -11, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 181;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApi = 0;
    private static int Messages_gKt = 1;

    private static String $$i(short s, short s2, short s3) {
        int i = s + 4;
        byte[] bArr = $$c;
        int i2 = s3 * 2;
        int i3 = s2 + 114;
        byte[] bArr2 = new byte[i2 + 1];
        int i4 = -1;
        if (bArr == null) {
            i3 = (-i3) + i2;
            i4 = -1;
        }
        while (true) {
            int i5 = i4 + 1;
            bArr2[i5] = (byte) i3;
            i++;
            if (i5 == i2) {
                return new String(bArr2, 0);
            }
            i3 = (-bArr[i]) + i3;
            i4 = i5;
        }
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = i4 | i9;
        int i11 = (~(i7 | i4)) | i9 | (~(i8 | i4));
        int i12 = ~((~i4) | i3 | i);
        int i13 = i3 + i + i6 + ((-2027816600) * i2) + ((-1234684791) * i5);
        int i14 = i13 * i13;
        int i15 = (i3 * (-132237830)) + 1711013888 + ((-132237830) * i) + (i10 * 228444679) + (228444679 * i11) + ((-228444679) * i12) + (96206848 * i6) + (811597824 * i2) + (1100742656 * i5) + (1751056384 * i14);
        int i16 = ((i3 * 572746074) - 905264446) + (i * 572746074) + (i10 * (-489)) + (i11 * (-489)) + (i12 * 489) + (i6 * 572745585) + (i2 * 982511336) + (i5 * (-774025351)) + (i14 * 1257177088);
        int i17 = i15 + (i16 * i16 * 1874919424);
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? ColorUtils(objArr) : IsEnabledMessage(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.$$a
            int r6 = r6 * 3
            int r6 = r6 + 67
            int r8 = r8 + 4
            int r1 = 25 - r7
            byte[] r1 = new byte[r1]
            int r7 = 24 - r7
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L2c
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r8 = r8 + 1
            int r4 = r3 + 1
            if (r3 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L26:
            r3 = r0[r8]
            r5 = r8
            r8 = r6
            r6 = r3
            r3 = r5
        L2c:
            int r6 = r6 + r8
            r8 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.a(int, byte, byte, java.lang.Object[]):void");
    }

    public CollapsedTransferReceiptActivity() {
        final CollapsedTransferReceiptActivity collapsedTransferReceiptActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(CollapsedTransferReceiptViewModel.class), collapsedTransferReceiptActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 105;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return collapsedTransferReceiptActivity.getVmFactory();
                }
                collapsedTransferReceiptActivity.getVmFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 117;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = ColorUtils + 107;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 69 / 0;
                }
                return daggerViewModelFactoryColorUtilsCompanion;
            }
        });
    }

    /* JADX INFO: renamed from: br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/transference/receipt/collapsed/presentation/CollapsedTransferReceiptActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "p1", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static Intent ColorUtilsCompanion(Context p0, ReceiptVO p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) CollapsedTransferReceiptActivity.class).putExtra("billet_information", p1);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = FlutterError + 7;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return intentPutExtra;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptActivity
    public final BaseCollapsedReceiptViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        CollapsedTransferReceiptViewModel collapsedTransferReceiptViewModelColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 != 0) {
            return collapsedTransferReceiptViewModelColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        WakelockPlusApiCodec = 1;
        IsEnabledMessageCompanion();
        ColorUtilsCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(CollapsedTransferReceiptActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/finance/transference/receipt/collapsed/presentation/CollapsedTransferReceiptViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        WakelockPlusApiCodec = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private final CollapsedTransferReceiptViewModel ColorUtilsCompanion() {
        ViewModelDelegate viewModelDelegate;
        CollapsedTransferReceiptActivity collapsedTransferReceiptActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.ColorUtils;
            collapsedTransferReceiptActivity = this;
            kProperty = ColorUtilsCompanion[0];
        } else {
            viewModelDelegate = this.ColorUtils;
            collapsedTransferReceiptActivity = this;
            kProperty = ColorUtilsCompanion[0];
        }
        CollapsedTransferReceiptViewModel collapsedTransferReceiptViewModel = (CollapsedTransferReceiptViewModel) viewModelDelegate.FlutterError(collapsedTransferReceiptActivity, kProperty);
        int i3 = Messages_gKt + 55;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 0 / 0;
        }
        return collapsedTransferReceiptViewModel;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        CollapsedTransferReceiptActivity collapsedTransferReceiptActivity = (CollapsedTransferReceiptActivity) objArr[0];
        int i = 2 % 2;
        super.onCreate((Bundle) objArr[1]);
        ActivityCollapsedTransferReceiptBinding activityCollapsedTransferReceiptBinding = (ActivityCollapsedTransferReceiptBinding) DataBindingUtil.setContentView(collapsedTransferReceiptActivity, R.layout.FlutterError);
        collapsedTransferReceiptActivity.IsEnabledMessageCompanion = activityCollapsedTransferReceiptBinding;
        if (activityCollapsedTransferReceiptBinding == null) {
            int i2 = Messages_gKt + 91;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 23 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activityCollapsedTransferReceiptBinding = null;
        }
        activityCollapsedTransferReceiptBinding.FlutterError(collapsedTransferReceiptActivity.ColorUtilsCompanion());
        activityCollapsedTransferReceiptBinding.setLifecycleOwner(collapsedTransferReceiptActivity);
        FlutterError(-646532106, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1938464021, 646532108, SelectClause2Impl.IsEnabledMessageCompanion(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.days_text).substring(0, 1).codePointAt(0) + 637154841, new Object[]{collapsedTransferReceiptActivity});
        FlutterError(-1527738580, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), 1527738580, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_bottom_sheet_drag_handle_description).substring(4, 5).codePointAt(0) - 790538408, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), SelectClause2Impl.IsEnabledMessageCompanion(), new Object[]{collapsedTransferReceiptActivity});
        int i4 = Messages_gKt + 27;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        final CollapsedTransferReceiptActivity collapsedTransferReceiptActivity = (CollapsedTransferReceiptActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            ActivityCollapsedTransferReceiptBinding activityCollapsedTransferReceiptBinding = collapsedTransferReceiptActivity.IsEnabledMessageCompanion;
            throw null;
        }
        ActivityCollapsedTransferReceiptBinding activityCollapsedTransferReceiptBinding2 = collapsedTransferReceiptActivity.IsEnabledMessageCompanion;
        if (activityCollapsedTransferReceiptBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = Messages_gKt + 91;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 5 % 3;
            }
            activityCollapsedTransferReceiptBinding2 = null;
        }
        SomaToolbar somaToolbar = activityCollapsedTransferReceiptBinding2.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        ToolbarExtKt.FlutterError(somaToolbar, collapsedTransferReceiptActivity, null, true, Integer.valueOf(R.drawable.ColorUtilsCompanion), new Function0() { // from class: br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitColorUtils;
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 63;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    unitColorUtils = CollapsedTransferReceiptActivity.ColorUtils(this.IsEnabledMessage);
                    int i7 = 23 / 0;
                } else {
                    unitColorUtils = CollapsedTransferReceiptActivity.ColorUtils(this.IsEnabledMessage);
                }
                int i8 = ColorUtilsCompanion + 53;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                return unitColorUtils;
            }
        }, 2);
        return null;
    }

    private static final Unit IsEnabledMessageCompanion(CollapsedTransferReceiptActivity collapsedTransferReceiptActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(collapsedTransferReceiptActivity, "");
        collapsedTransferReceiptActivity.onBackPressed();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 95;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            onBackPressed();
        }
        boolean zOnOptionsItemSelected = super.onOptionsItemSelected(item);
        int i4 = Messages_gKt + 33;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return zOnOptionsItemSelected;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        finishAffinity();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005f A[PHI: r5
      0x005f: PHI (r5v4 br.com.xpinc.financecomponenents.success.model.ReceiptVOStatus) = 
      (r5v3 br.com.xpinc.financecomponenents.success.model.ReceiptVOStatus)
      (r5v11 br.com.xpinc.financecomponenents.success.model.ReceiptVOStatus)
     binds: [B:8:0x005d, B:5:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(br.com.xpinc.financecomponenents.success.model.ReceiptVO r4, int r5) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.WakelockPlusApi
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.Messages_gKt = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L3a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.financecomponenents.success.model.ReceiptVOText r1 = r4.getText()
            r3.ColorUtils(r1)
            br.com.xpinc.financecomponenents.success.model.ReceiptVOSections r1 = r4.getSections()
            java.util.List r1 = r1.getReceipts()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r5 = kotlin.collections.CollectionsKt.take(r1, r5)
            r3.IsEnabledMessage(r5)
            br.com.xpinc.financecomponenents.success.model.ReceiptVOSections r5 = r4.getSections()
            br.com.xpinc.financecomponenents.success.model.ReceiptVOStatus r5 = r5.getStatus()
            r1 = 56
            int r1 = r1 / 0
            if (r5 == 0) goto L6b
            goto L5f
        L3a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.financecomponenents.success.model.ReceiptVOText r1 = r4.getText()
            r3.ColorUtils(r1)
            br.com.xpinc.financecomponenents.success.model.ReceiptVOSections r1 = r4.getSections()
            java.util.List r1 = r1.getReceipts()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r5 = kotlin.collections.CollectionsKt.take(r1, r5)
            r3.IsEnabledMessage(r5)
            br.com.xpinc.financecomponenents.success.model.ReceiptVOSections r5 = r4.getSections()
            br.com.xpinc.financecomponenents.success.model.ReceiptVOStatus r5 = r5.getStatus()
            if (r5 == 0) goto L6b
        L5f:
            r3.ColorUtilsCompanion(r5)
            int r5 = br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.WakelockPlusApi
            int r5 = r5 + 69
            int r1 = r5 % 128
            br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.Messages_gKt = r1
            int r5 = r5 % r0
        L6b:
            br.com.xpinc.financecomponenents.success.model.ReceiptVOSections r4 = r4.getSections()
            br.com.xpinc.financecomponenents.success.model.ReceiptVOAction r4 = r4.getReceiptAction()
            r3.ColorUtils(r4)
            int r4 = br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.Messages_gKt
            int r4 = r4 + 47
            int r5 = r4 % 128
            br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.WakelockPlusApi = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L82
            return
        L82:
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.IsEnabledMessage(br.com.xpinc.financecomponenents.success.model.ReceiptVO, int):void");
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptActivity
    public final <T> void IsEnabledMessageCompanion(ActionViewData<T> p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            boolean z = p0 instanceof Navigate;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof Navigate) {
            FinanceDeepLinkExtKt.FlutterError(this, ((Navigate) p0).getEntity());
            finishAffinity();
        }
        int i3 = WakelockPlusApi + 87;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 55 / 0;
        }
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptActivity
    public final void IsEnabledMessageCompanion(ReceiptVO p0, boolean p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ExpandedTransferReceiptActivity.Companion companion = ExpandedTransferReceiptActivity.INSTANCE;
        Intent intentIsEnabledMessageCompanion = ExpandedTransferReceiptActivity.Companion.IsEnabledMessageCompanion(this, new TransferReceiptInformation(p0, p1));
        CollapsedTransferReceiptActivity collapsedTransferReceiptActivity = this;
        ActivityCollapsedTransferReceiptBinding activityCollapsedTransferReceiptBinding = this.IsEnabledMessageCompanion;
        if (activityCollapsedTransferReceiptBinding == null) {
            int i2 = WakelockPlusApi + 3;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApi + 27;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            activityCollapsedTransferReceiptBinding = null;
        }
        ActivityOptions activityOptionsMakeSceneTransitionAnimation = ActivityOptions.makeSceneTransitionAnimation(collapsedTransferReceiptActivity, activityCollapsedTransferReceiptBinding.FlutterError, "shared_element_end_root");
        Intrinsics.checkNotNullExpressionValue(activityOptionsMakeSceneTransitionAnimation, "");
        startActivity(intentIsEnabledMessageCompanion, activityOptionsMakeSceneTransitionAnimation.toBundle());
        int i6 = WakelockPlusApi + 5;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
    }

    private final void ColorUtils(ReceiptVOText p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        Messages_gKt = i2 % 128;
        ActivityCollapsedTransferReceiptBinding activityCollapsedTransferReceiptBinding = null;
        if (i2 % 2 == 0) {
            activityCollapsedTransferReceiptBinding.hashCode();
            throw null;
        }
        ActivityCollapsedTransferReceiptBinding activityCollapsedTransferReceiptBinding2 = this.IsEnabledMessageCompanion;
        if (activityCollapsedTransferReceiptBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityCollapsedTransferReceiptBinding = activityCollapsedTransferReceiptBinding2;
        }
        activityCollapsedTransferReceiptBinding.ToggleMessage.setText(p0.getTitle());
        int i3 = Messages_gKt + 81;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 43 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void ColorUtils(br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity r4, br.com.xpinc.financecomponenents.success.model.ReceiptVOAction r5) {
        /*
            java.lang.String r0 = ""
            r1 = 2
            int r2 = r1 % r1
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptViewModel r4 = r4.FlutterError()
            if (r5 == 0) goto L20
            int r2 = br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.Messages_gKt
            int r2 = r2 + 121
            int r3 = r2 % 128
            br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.WakelockPlusApi = r3
            int r2 = r2 % r1
            java.lang.String r5 = r5.getAction()
            if (r5 != 0) goto L1e
            goto L20
        L1e:
            r0 = r5
            goto L29
        L20:
            int r5 = br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.Messages_gKt
            int r5 = r5 + 101
            int r2 = r5 % 128
            br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.WakelockPlusApi = r2
            int r5 = r5 % r1
        L29:
            br.com.xpinc.financecomponenents.success.model.Navigate r5 = new br.com.xpinc.financecomponenents.success.model.Navigate
            r5.<init>(r0)
            br.com.xpinc.mobile.soma.sheetaction.ActionViewData r5 = (br.com.xpinc.mobile.soma.sheetaction.ActionViewData) r5
            r4.ColorUtils(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.ColorUtils(br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity, br.com.xpinc.financecomponenents.success.model.ReceiptVOAction):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils(final br.com.xpinc.financecomponenents.success.model.ReceiptVOAction r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.finance.transference.receipt.databinding.ActivityCollapsedTransferReceiptBinding r1 = r6.IsEnabledMessageCompanion
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L21
            int r1 = br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.Messages_gKt
            int r1 = r1 + 37
            int r4 = r1 % 128
            br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.WakelockPlusApi = r4
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = 77
            int r1 = r1 / 0
            goto L20
        L1d:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
        L20:
            r1 = r2
        L21:
            com.xpinc.soma.cells.SomaCellItemView r1 = r1.IsEnabledMessage
            if (r7 == 0) goto L33
            int r4 = br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.Messages_gKt
            int r4 = r4 + 25
            int r5 = r4 % 128
            br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.WakelockPlusApi = r5
            int r4 = r4 % r0
            int r4 = r7.getIcon()
            goto L35
        L33:
            int r4 = br.com.xpinc.finance.transference.receipt.R.drawable.IsEnabledMessage
        L35:
            r1.setIconResource(r4)
            if (r7 == 0) goto L50
            int r4 = br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.Messages_gKt
            int r4 = r4 + 35
            int r5 = r4 % 128
            br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.WakelockPlusApi = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L4c
            java.lang.String r0 = r7.getLabel()
            if (r0 != 0) goto L59
            goto L50
        L4c:
            r7.getLabel()
            throw r2
        L50:
            int r0 = br.com.xpinc.finance.transference.receipt.R.string.FlutterError
            java.lang.String r0 = r6.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
        L59:
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1.setDescription(r0)
            br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity$$ExternalSyntheticLambda3 r0 = new br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity$$ExternalSyntheticLambda3
            r0.<init>()
            r1.setOnClickListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.ColorUtils(br.com.xpinc.financecomponenents.success.model.ReceiptVOAction):void");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final CollapsedTransferReceiptActivity collapsedTransferReceiptActivity = (CollapsedTransferReceiptActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        ActivityCollapsedTransferReceiptBinding activityCollapsedTransferReceiptBinding = collapsedTransferReceiptActivity.IsEnabledMessageCompanion;
        if (activityCollapsedTransferReceiptBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApi + 97;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            activityCollapsedTransferReceiptBinding = null;
        }
        SomaButton somaButton = activityCollapsedTransferReceiptBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        DebounceClickListener.Companion.IsEnabledMessage(somaButton, new Function0() { // from class: br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 91;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                Unit unitFlutterError = CollapsedTransferReceiptActivity.FlutterError(this.FlutterError);
                int i9 = ColorUtilsCompanion + 125;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                return unitFlutterError;
            }
        });
        return null;
    }

    private static final Unit IsEnabledMessage(CollapsedTransferReceiptActivity collapsedTransferReceiptActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(collapsedTransferReceiptActivity, "");
        collapsedTransferReceiptActivity.ColorUtilsCompanion().ColorUtils();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 125;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void IsEnabledMessage(List<Receipt> p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        for (Receipt receipt : p0) {
            ActivityCollapsedTransferReceiptBinding activityCollapsedTransferReceiptBinding = this.IsEnabledMessageCompanion;
            if (activityCollapsedTransferReceiptBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = WakelockPlusApi + 77;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
                activityCollapsedTransferReceiptBinding = null;
            }
            LinearLayout linearLayout = activityCollapsedTransferReceiptBinding.FlutterError;
            SomaXpInfoSheetView somaXpInfoSheetView = new SomaXpInfoSheetView(this, null, 0, SomaXpInfoSheetView.InfoType.ToggleMessageCompanion, 6, null);
            somaXpInfoSheetView.setLabel(receipt.getLabel());
            somaXpInfoSheetView.setValue(receipt.getValue());
            linearLayout.addView(somaXpInfoSheetView);
        }
    }

    private final void ColorUtilsCompanion(ReceiptVOStatus p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 99;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ActivityCollapsedTransferReceiptBinding activityCollapsedTransferReceiptBinding = this.IsEnabledMessageCompanion;
        if (activityCollapsedTransferReceiptBinding == null) {
            int i5 = i2 + 39;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            activityCollapsedTransferReceiptBinding = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 == 0) {
                int i7 = 20 / 0;
            }
        }
        LinearLayout linearLayout = activityCollapsedTransferReceiptBinding.FlutterError;
        SomaXpStatusCell somaXpStatusCell = new SomaXpStatusCell(new ContextThemeWrapper(this, p0.getIcon().getThemeRes()), null, 0, 0, 14, null);
        somaXpStatusCell.setIcon(p0.getIcon().getIconRes());
        somaXpStatusCell.setDescription(p0.getDescription());
        somaXpStatusCell.setTitle(p0.getTitle());
        somaXpStatusCell.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = ColorUtilsCompanion + 23;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                CollapsedTransferReceiptActivity.FlutterError(-1417909505, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), 1417909509, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{this.ColorUtils, view});
                int i11 = IsEnabledMessage + 77;
                ColorUtilsCompanion = i11 % 128;
                if (i11 % 2 == 0) {
                    int i12 = 28 / 0;
                }
            }
        });
        linearLayout.addView(somaXpStatusCell);
        int i8 = Messages_gKt + 125;
        WakelockPlusApi = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 22 / 0;
        }
    }

    private static final void ColorUtilsCompanion(CollapsedTransferReceiptActivity collapsedTransferReceiptActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(collapsedTransferReceiptActivity, "");
            collapsedTransferReceiptActivity.FlutterError().FlutterError();
        } else {
            Intrinsics.checkNotNullParameter(collapsedTransferReceiptActivity, "");
            collapsedTransferReceiptActivity.FlutterError().FlutterError();
            int i3 = 44 / 0;
        }
    }

    private static void b(short s, int i, byte b, int i2, int i3, Object[] objArr) throws Throwable {
        int i4;
        int length;
        byte[] bArr;
        int i5 = 2 % 2;
        WakelockPlusApiCodec wakelockPlusApiCodec = new WakelockPlusApiCodec();
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr2 = {Integer.valueOf(i2), Integer.valueOf(ColorUtils)};
            Object objColorUtils = ICustomTabsService.ColorUtils(-61397787);
            int i6 = -1;
            char c = '0';
            if (objColorUtils == null) {
                byte b2 = (byte) (-1);
                byte b3 = (byte) (b2 + 3);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (35024 - TextUtils.getTrimmedLength("")), 943 - TextUtils.indexOf((CharSequence) "", '0'), 36 - TextUtils.lastIndexOf("", '0'), 132430113, false, $$i(b2, b3, (byte) (b3 - 2)), new Class[]{Integer.TYPE, Integer.TYPE});
            }
            int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
            boolean z = iIntValue == -1;
            if (z) {
                byte[] bArr2 = ToggleMessage;
                if (bArr2 != null) {
                    int length2 = bArr2.length;
                    byte[] bArr3 = new byte[length2];
                    int i7 = 0;
                    while (i7 < length2) {
                        Object[] objArr3 = {Integer.valueOf(bArr2[i7])};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(1960703134);
                        if (objColorUtils2 == null) {
                            char cArgb = (char) Color.argb(0, 0, 0, 0);
                            int offsetBefore = TextUtils.getOffsetBefore("", 0) + 3296;
                            int iIndexOf = TextUtils.indexOf("", c, 0) + 35;
                            byte b4 = (byte) i6;
                            byte b5 = (byte) (-b4);
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cArgb, offsetBefore, iIndexOf, -1888589478, false, $$i(b4, b5, (byte) (b5 - 1)), new Class[]{Integer.TYPE});
                        }
                        bArr3[i7] = ((Byte) ((Method) objColorUtils2).invoke(null, objArr3)).byteValue();
                        i7++;
                        i6 = -1;
                        c = '0';
                    }
                    bArr2 = bArr3;
                }
                if (bArr2 != null) {
                    byte[] bArr4 = ToggleMessage;
                    Object[] objArr4 = {Integer.valueOf(i3), Integer.valueOf(FlutterError)};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(-61397787);
                    if (objColorUtils3 == null) {
                        byte b6 = (byte) (-1);
                        byte b7 = (byte) (b6 + 3);
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getTouchSlop() >> 8) + 35024), Process.getGidForName("") + 945, (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 36, 132430113, false, $$i(b6, b7, (byte) (b7 - 2)), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr4[((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue()]) ^ (-5252869659652478536L))) + ((int) (((long) ColorUtils) ^ (-5252869659652478536L))));
                } else {
                    iIntValue = (short) (((short) (((long) ToggleMessageCompanion[i3 + ((int) (((long) FlutterError) ^ (-5252869659652478536L)))]) ^ (-5252869659652478536L))) + ((int) (((long) ColorUtils) ^ (-5252869659652478536L))));
                }
            }
            if (iIntValue > 0) {
                int i8 = ((i3 + iIntValue) - 2) + ((int) (((long) FlutterError) ^ (-5252869659652478536L)));
                if (z) {
                    int i9 = $10 + 9;
                    $11 = i9 % 128;
                    int i10 = i9 % 2;
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                wakelockPlusApiCodec.IsEnabledMessage = i8 + i4;
                Object[] objArr5 = {wakelockPlusApiCodec, Integer.valueOf(i), Integer.valueOf(WakelockPlusApiCompanion), sb};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(232379972);
                if (objColorUtils4 == null) {
                    byte b8 = (byte) (-1);
                    byte b9 = (byte) (b8 + 1);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ('0' - AndroidCharacter.getMirror('0')), View.MeasureSpec.getSize(0) + 907, 37 - (KeyEvent.getMaxKeyCode() >> 16), -160806016, false, $$i(b8, b9, b9), new Class[]{Object.class, Integer.TYPE, Integer.TYPE, Object.class});
                }
                ((StringBuilder) ((Method) objColorUtils4).invoke(null, objArr5)).append(wakelockPlusApiCodec.FlutterError);
                wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                byte[] bArr5 = ToggleMessage;
                if (bArr5 != null) {
                    int i11 = $10 + 1;
                    $11 = i11 % 128;
                    if (i11 % 2 == 0) {
                        length = bArr5.length;
                        bArr = new byte[length];
                    } else {
                        length = bArr5.length;
                        bArr = new byte[length];
                    }
                    for (int i12 = 0; i12 < length; i12++) {
                        bArr[i12] = (byte) (((long) bArr5[i12]) ^ (-5252869659652478536L));
                    }
                    bArr5 = bArr;
                }
                boolean z2 = bArr5 != null;
                wakelockPlusApiCodec.ColorUtils = 1;
                while (wakelockPlusApiCodec.ColorUtils < iIntValue) {
                    if (z2) {
                        int i13 = $11 + 99;
                        $10 = i13 % 128;
                        int i14 = i13 % 2;
                        byte[] bArr6 = ToggleMessage;
                        wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                        wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((byte) (((byte) (((long) bArr6[r8]) ^ (-5252869659652478536L))) + s)) ^ b));
                    } else {
                        short[] sArr = ToggleMessageCompanion;
                        wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                        wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((short) (((short) (((long) sArr[r8]) ^ (-5252869659652478536L))) + s)) ^ b));
                    }
                    sb.append(wakelockPlusApiCodec.FlutterError);
                    wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                    wakelockPlusApiCodec.ColorUtils++;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) throws Throwable {
        Object[] objArr2;
        CollapsedTransferReceiptActivity collapsedTransferReceiptActivity = (CollapsedTransferReceiptActivity) objArr[0];
        Context context = (Context) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
            int iBlue = Color.blue(0) + 872;
            int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 35;
            Object[] objArr3 = new Object[1];
            a((byte) (-$$a[18]), r3[15], r3[11], objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, iBlue, iKeyCodeFromString, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_hour_24h_suffix).substring(0, 7).length() - 7), View.combineMeasuredStates(0, 0) + 450050103, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_quiz_before).substring(0, 10).length() - 10), KeyEvent.keyCodeFromString("") - 96, (-469290354) - View.getDefaultSize(0, 0), objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_error_hw_not_available).substring(11, 12).codePointAt(0) + 450050075, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_prompt_message).substring(0, 4).codePointAt(3) - 32), (-103) - Drawable.resolveOpacity(0, 0), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 469290368, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 873;
            int iResolveSize = 35 - View.resolveSize(0, 0);
            byte[] bArr = $$a;
            Object[] objArr6 = new Object[1];
            a(bArr[15], (byte) (-bArr[23]), (byte) (-bArr[12]), objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cResolveOpacity, iIndexOf, iResolveSize, -1719256914, false, (String) objArr6[0], null);
        }
        if (j != ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object[] objArr7 = new Object[1];
            b((short) (Process.myTid() >> 22), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_minute_text_field).substring(1, 9).codePointAt(4) + 450050007, (byte) (ViewConfiguration.getMinimumFlingVelocity() >> 16), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 469290337, objArr7);
            Class<?> cls2 = Class.forName((String) objArr7[0]);
            Object[] objArr8 = new Object[1];
            b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_title).substring(0, 5).codePointAt(4) - 99), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.biometric_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 450050010, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.selected).substring(0, 5).codePointAt(3) - 101), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 137, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(9) - 469290403, objArr8);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr8[0], Object.class).invoke(null, collapsedTransferReceiptActivity)).intValue();
            try {
                Object[] objArr9 = {363813905};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), 1188 - Color.green(0), 33 - TextUtils.getOffsetAfter("", 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr10 = {Integer.valueOf(iIntValue), 0, 1760298213, ((Constructor) objColorUtils3).newInstance(objArr9), false};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils4 == null) {
                    char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    int deadChar = 872 - KeyEvent.getDeadChar(0, 0);
                    int absoluteGravity = 35 - Gravity.getAbsoluteGravity(0, 0);
                    byte[] bArr2 = $$a;
                    Object[] objArr11 = new Object[1];
                    a(bArr2[8], bArr2[24], bArr2[1], objArr11);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, deadChar, absoluteGravity, -905420359, false, (String) objArr11[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - TextUtils.lastIndexOf("", '0', 0)), Color.argb(0, 0, 0, 0) + 1090, 53 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), Boolean.TYPE});
                }
                Object[] objArr12 = (Object[]) ((Method) objColorUtils4).invoke(null, objArr10);
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils5 == null) {
                    char c = (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                    int maximumDrawingCacheSize2 = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 872;
                    int offsetBefore = 35 - TextUtils.getOffsetBefore("", 0);
                    byte[] bArr3 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr3[8], bArr3[24], bArr3[1], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c, maximumDrawingCacheSize2, offsetBefore, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils5).set(null, objArr12);
                try {
                    Object[] objArr14 = new Object[1];
                    b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_invalid_not_allowed).substring(0, 3).codePointAt(0) - 68), TextUtils.lastIndexOf("", '0', 0, 0) + 450050104, (byte) ((-1) - ExpandableListView.getPackedPositionChild(0L)), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_notification_channel_name).substring(0, 9).codePointAt(2) - 215, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_headline_description).substring(7, 8).length() - 469290355, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_bottom_sheet_expand_description).substring(16, 17).length() - 1), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 450050072, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.biometric_prompt_message).substring(0, 4).length() - 4), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 138, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 469290351, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils6 == null) {
                        char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                        int i4 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 871;
                        int keyRepeatTimeout = 35 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        byte[] bArr4 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr4[15], (byte) (-bArr4[23]), (byte) (-bArr4[12]), objArr16);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, i4, keyRepeatTimeout, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils6).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils7 == null) {
                        char mode = (char) View.MeasureSpec.getMode(0);
                        int i5 = 873 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                        int longPressTimeout = 35 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        Object[] objArr17 = new Object[1];
                        a((byte) (-$$a[18]), r6[15], r6[11], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(mode, i5, longPressTimeout, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf2);
                    objArr2 = objArr12;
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
        } else {
            int i6 = Messages_gKt + 57;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            Object objColorUtils8 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils8 == null) {
                char deadChar2 = (char) KeyEvent.getDeadChar(0, 0);
                int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 872;
                int packedPositionGroup = 35 - ExpandableListView.getPackedPositionGroup(0L);
                byte[] bArr5 = $$a;
                Object[] objArr18 = new Object[1];
                a(bArr5[8], bArr5[24], bArr5[1], objArr18);
                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(deadChar2, scrollBarFadeDuration, packedPositionGroup, 1224434860, false, (String) objArr18[0], null);
            }
            Object[] objArr19 = (Object[]) ((Field) objColorUtils8).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i8 = ((int[]) objArr19[2])[0];
            int i9 = ((int[]) objArr19[3])[0];
            String[] strArr = (String[]) objArr19[1];
            int i10 = ~Process.myTid();
            int i11 = (-1019669852) + (((~(i10 | (-420511745))) | (~((-571343221) | i10))) * (-184)) + ((81867784 | (~((-653211005) | i10)) | (~((-502379529) | i10))) * 184) + 1756788229;
            int i12 = (i11 << 13) ^ i11;
            int i13 = i12 ^ (i12 >>> 17);
            ((int[]) objArr2[0])[0] = i13 ^ (i13 << 5);
        }
        int i14 = ((int[]) objArr2[3])[0];
        int i15 = ((int[]) objArr2[2])[0];
        if (i15 == i14) {
            Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i16 = ((int[]) objArr2[0])[0];
            int i17 = ((int[]) objArr2[2])[0];
            int i18 = ((int[]) objArr2[3])[0];
            String[] strArr2 = (String[]) objArr2[1];
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            int i19 = i16 + (((1255374980 + (((~((-98678183) | iFreeMemory)) | 81867142) * 576)) + (((~((~iFreeMemory) | (-16811041))) | 975045208) * 576)) - 89166464);
            int i20 = (i19 << 13) ^ i19;
            int i21 = i20 ^ (i20 >>> 17);
            ((int[]) objArr20[0])[0] = i21 ^ (i21 << 5);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr2[1];
        if (strArr3 != null) {
            int i22 = Messages_gKt;
            int i23 = i22 + 117;
            WakelockPlusApi = i23 % 128;
            int i24 = i23 % 2;
            int i25 = i22 + 119;
            WakelockPlusApi = i25 % 128;
            int i26 = i25 % 2;
            for (String str : strArr3) {
                arrayList.add(str);
            }
        }
        int[] iArr = new int[i15];
        int i27 = i15 - 1;
        iArr[i27] = 1;
        Toast.makeText((Context) null, iArr[((i15 * i27) % 2) - 1], 1).show();
        Object[] objArr21 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i28 = ((int[]) objArr2[0])[0];
        int i29 = ((int[]) objArr2[2])[0];
        int i30 = ((int[]) objArr2[3])[0];
        String[] strArr4 = (String[]) objArr2[1];
        int i31 = (int) Runtime.getRuntime().totalMemory();
        int i32 = ~i31;
        int i33 = (-559052588) + (((~((-739676727) | i32)) | 134353414 | (~((-415913807) | i32)) | (~(1021237118 | i31))) * (-84));
        int i34 = (~(i31 | (-415913807))) | 739676726;
        int i35 = ~(i32 | 415913806);
        int i36 = i28 + i33 + ((i34 | i35) * (-84)) + (((-1021237119) | i35) * 84);
        int i37 = (i36 << 13) ^ i36;
        int i38 = i37 ^ (i37 >>> 17);
        ((int[]) objArr21[0])[0] = i38 ^ (i38 << 5);
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        CollapsedTransferReceiptActivity collapsedTransferReceiptActivity = (CollapsedTransferReceiptActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(collapsedTransferReceiptActivity, view);
        int i4 = WakelockPlusApi + 11;
        Messages_gKt = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    static void IsEnabledMessageCompanion() {
        FlutterError = 117728458;
        ColorUtils = 486320590;
        WakelockPlusApiCompanion = -103784046;
        ToggleMessage = new byte[]{-80, 76, ByteSourceJsonBootstrapper.UTF8_BOM_2, -111, 110, -80, 73, -71, 66, -98, -99, 3, PSSSigner.TRAILER_IMPLICIT, -7, 114, 67, 66, 69, -74, 78, -75, SignedBytes.MAX_POWER_OF_TWO, PSSSigner.TRAILER_IMPLICIT, 77, -80, -77, 68, -85, 86, 71, 74, ByteSourceJsonBootstrapper.UTF8_BOM_2, -73, 77, ByteSourceJsonBootstrapper.UTF8_BOM_3, -80, 73, -71, 66, -98, -99, 127, 65, -75, 77, -122, 117, 83, -83, 79, -71, 77, -108, 99, 77, -86, -95, 119, -67, -77, 77, -66, -79, -71, 67, -72, -72, -72, -72};
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptActivity, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        FlutterError(1715385479, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_paused_for_wifi).substring(0, 10).codePointAt(6) + 1200168355, -1715385478, SelectClause2Impl.IsEnabledMessageCompanion(), SelectClause2Impl.IsEnabledMessageCompanion(), SelectClause2Impl.IsEnabledMessageCompanion(), new Object[]{this, context});
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptActivity, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = WakelockPlusApi + 107;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptActivity, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = Messages_gKt + 25;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptActivity, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = Messages_gKt + 43;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtils() {
        FlutterError(-646532106, (-1938464021) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion, 646532108, SelectClause2Impl.IsEnabledMessageCompanion(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.days_text).substring(0, 1).codePointAt(0) + 637154841, new Object[]{this});
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptActivity, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        FlutterError(779504339, SelectClause2Impl.IsEnabledMessageCompanion(), -779504336, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(15) + 1774829488, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{this, p0});
    }

    private final void IsEnabledMessage() {
        FlutterError(-1527738580, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), 1527738580, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_bottom_sheet_drag_handle_description).substring(4, 5).codePointAt(0) - 790538408, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), SelectClause2Impl.IsEnabledMessageCompanion(), new Object[]{this});
    }

    private static /* synthetic */ void ColorUtilsCompanion(CollapsedTransferReceiptActivity collapsedTransferReceiptActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(collapsedTransferReceiptActivity);
                Callback.onClick_exit();
                int i4 = 48 / 0;
            } else {
                ColorUtilsCompanion(collapsedTransferReceiptActivity);
                Callback.onClick_exit();
            }
            int i5 = WakelockPlusApi + 51;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void FlutterError(CollapsedTransferReceiptActivity collapsedTransferReceiptActivity, ReceiptVOAction receiptVOAction, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtils(collapsedTransferReceiptActivity, receiptVOAction);
                Callback.onClick_exit();
                int i4 = 54 / 0;
            } else {
                ColorUtils(collapsedTransferReceiptActivity, receiptVOAction);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ Unit FlutterError(CollapsedTransferReceiptActivity collapsedTransferReceiptActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(collapsedTransferReceiptActivity);
        int i4 = Messages_gKt + 45;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 17 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit ColorUtils(CollapsedTransferReceiptActivity collapsedTransferReceiptActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(collapsedTransferReceiptActivity);
        if (i3 != 0) {
            int i4 = 86 / 0;
        }
        int i5 = Messages_gKt + 91;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(CollapsedTransferReceiptActivity collapsedTransferReceiptActivity, ReceiptVOAction receiptVOAction, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(collapsedTransferReceiptActivity, receiptVOAction, view);
        if (i3 != 0) {
            throw null;
        }
    }
}
