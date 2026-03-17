package br.com.xpinc.credit.rotativeloan.presentation.payment.partial;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.view.LiveData;
import br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.network.ext.ErrorViewExtKt;
import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.R;
import br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanPaymentPartialBinding;
import br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewAction;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1;
import br.com.xpinc.stock.R;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.buttons.model.Action;
import com.xpinc.soma.inputs.SomaTransactionActionsVO;
import com.xpinc.soma.inputs.SomaTransactionMessage;
import com.xpinc.soma.inputs.SomaTransactionMessageType;
import com.xpinc.soma.inputs.SomaTransactionType;
import com.xpinc.soma.inputs.SomaTransactions;
import com.xpinc.soma.inputs.SomaTransactionsVO;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.ToggleMessage;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\r\u0010\u0010J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u000b\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u000b\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0016\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u001b\u0010\u0011\u001a\u00020\u001a8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\r\u0010\u001c"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "", "onResume", "Landroid/os/Bundle;", "p0", "onCreate", "(Landroid/os/Bundle;)V", "ToggleMessageCompanion", "ColorUtils", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialViewAction;", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialViewAction;)V", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialViewState;", "(Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialViewState;)V", "FlutterError", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "IsEnabledMessageCompanion", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanPaymentPartialBinding;", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanPaymentPartialBinding;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanPaymentPartialActivity extends BaseMvvmActivity {
    private static long IsEnabledMessage;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ActivityRotativeLoanPaymentPartialBinding IsEnabledMessage;
    private final ViewModelDelegate FlutterError;
    private static final byte[] $$c = {52, 123, Ascii.CR, 40};
    private static final int $$d = 120;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {83, -15, 105, -44, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 31;
    private static int Messages_gKt = 1;
    private static int ColorUtils = 0;
    private static int ToggleMessage = 1;

    private static String $$e(byte b, int i, int i2) {
        int i3 = (i * 4) + 109;
        int i4 = i2 * 2;
        int i5 = (b * 4) + 4;
        byte[] bArr = $$c;
        byte[] bArr2 = new byte[1 - i4];
        int i6 = 0 - i4;
        int i7 = -1;
        if (bArr == null) {
            i7 = -1;
            i3 = (-i5) + i3;
            i5++;
        }
        while (true) {
            int i8 = i7 + 1;
            bArr2[i8] = (byte) i3;
            if (i8 == i6) {
                return new String(bArr2, 0);
            }
            int i9 = i3;
            i7 = i8;
            i3 = (-bArr[i5]) + i9;
            i5++;
        }
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i3;
        int i9 = ~(i7 | i8);
        int i10 = ~(i | i3);
        int i11 = i9 | i10 | (~(i | i5));
        int i12 = i8 | i;
        int i13 = (~((~i5) | i)) | i10;
        int i14 = i + i3 + i2 + (111814883 * i4) + (1975835455 * i6);
        int i15 = i14 * i14;
        int i16 = (((-1960851331) * i) - 1583611904) + (47848387 * i3) + (i11 * (-2101222338)) + ((-92522620) * i12) + ((-2101222338) * i13) + ((-2053373952) * i2) + ((-648806400) * i4) + (1432616960 * i6) + (442957824 * i15);
        int i17 = ((i * 961080817) - 60187382) + (i3 * 961079119) + (i11 * 566) + (i12 * (-1132)) + (i13 * 566) + (i2 * 961079685) + (i4 * 1618335983) + (i6 * 193609403) + (i15 * 1988296704);
        int i18 = i16 + (i17 * i17 * 176226304);
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? i18 != 4 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr) : FlutterError(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r5, int r6, short r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialActivity.$$a
            int r1 = 25 - r6
            int r5 = r5 * 3
            int r5 = r5 + 67
            int r7 = r7 * 3
            int r7 = 36 - r7
            byte[] r1 = new byte[r1]
            int r6 = 24 - r6
            r2 = 0
            if (r0 != 0) goto L16
            r4 = r6
            r3 = r2
            goto L2a
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r5
            r1[r3] = r4
            int r7 = r7 + 1
            if (r3 != r6) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L26:
            int r3 = r3 + 1
            r4 = r0[r7]
        L2a:
            int r4 = -r4
            int r5 = r5 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialActivity.a(byte, int, short, java.lang.Object[]):void");
    }

    public RotativeLoanPaymentPartialActivity() {
        final RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity = this;
        this.FlutterError = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(RotativeLoanPaymentPartialViewModel.class), rotativeLoanPaymentPartialActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialActivity$special$$inlined$appViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = FlutterError + 85;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = rotativeLoanPaymentPartialActivity.getVmFactory();
                int i4 = IsEnabledMessage + 105;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 105;
                IsEnabledMessage = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    ColorUtilsCompanion();
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i3 = FlutterError + 45;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                throw null;
            }
        });
    }

    public static final /* synthetic */ ActivityRotativeLoanPaymentPartialBinding ColorUtilsCompanion(RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBinding = rotativeLoanPaymentPartialActivity.IsEnabledMessage;
        if (i3 != 0) {
            return activityRotativeLoanPaymentPartialBinding;
        }
        throw null;
    }

    public static final /* synthetic */ void FlutterError(RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        rotativeLoanPaymentPartialActivity.IsEnabledMessageCompanion();
        int i4 = ColorUtils + 35;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    static {
        WakelockPlusApi = 0;
        IsEnabledMessage();
        IsEnabledMessageCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RotativeLoanPaymentPartialActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialViewModel;", 0))};
        int i = Messages_gKt + 97;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    private final RotativeLoanPaymentPartialViewModel ColorUtilsCompanion() {
        ViewModelDelegate viewModelDelegate;
        RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            viewModelDelegate = this.FlutterError;
            rotativeLoanPaymentPartialActivity = this;
            kProperty = IsEnabledMessageCompanion[1];
        } else {
            viewModelDelegate = this.FlutterError;
            rotativeLoanPaymentPartialActivity = this;
            kProperty = IsEnabledMessageCompanion[0];
        }
        RotativeLoanPaymentPartialViewModel rotativeLoanPaymentPartialViewModel = (RotativeLoanPaymentPartialViewModel) viewModelDelegate.FlutterError(rotativeLoanPaymentPartialActivity, kProperty);
        int i3 = ToggleMessage + 31;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanPaymentPartialViewModel;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            super.onResume();
            RotativeLoanPaymentPartialViewModel rotativeLoanPaymentPartialViewModelColorUtilsCompanion = ColorUtilsCompanion();
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "");
            rotativeLoanPaymentPartialViewModelColorUtilsCompanion.FlutterError(simpleName);
            int i3 = ColorUtils + 45;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            return;
        }
        super.onResume();
        RotativeLoanPaymentPartialViewModel rotativeLoanPaymentPartialViewModelColorUtilsCompanion2 = ColorUtilsCompanion();
        String simpleName2 = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName2, "");
        rotativeLoanPaymentPartialViewModelColorUtilsCompanion2.FlutterError(simpleName2);
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity = (RotativeLoanPaymentPartialActivity) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(bundle);
        ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBindingColorUtils = ActivityRotativeLoanPaymentPartialBinding.ColorUtils(rotativeLoanPaymentPartialActivity.getLayoutInflater());
        rotativeLoanPaymentPartialActivity.IsEnabledMessage = activityRotativeLoanPaymentPartialBindingColorUtils;
        Object obj = null;
        if (activityRotativeLoanPaymentPartialBindingColorUtils == null) {
            int i4 = ToggleMessage + 21;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentPartialBindingColorUtils = null;
        }
        rotativeLoanPaymentPartialActivity.setContentView(activityRotativeLoanPaymentPartialBindingColorUtils.IsEnabledMessageCompanion());
        rotativeLoanPaymentPartialActivity.ToggleMessageCompanion();
        rotativeLoanPaymentPartialActivity.ColorUtils();
        rotativeLoanPaymentPartialActivity.FlutterError();
        return null;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBinding = this.IsEnabledMessage;
        if (activityRotativeLoanPaymentPartialBinding == null) {
            int i2 = ToggleMessage + 19;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessage + 89;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            activityRotativeLoanPaymentPartialBinding = null;
        }
        SomaToolbar somaToolbar = activityRotativeLoanPaymentPartialBinding.WakelockPlusApi;
        somaToolbar.setTitle("");
        setSupportActionBar(somaToolbar);
        somaToolbar.setBackEnabled(this, true, ContextCompat.getDrawable(this, R.drawable.IsEnabledMessage));
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialActivity$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 39;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    RotativeLoanPaymentPartialActivity.IsEnabledMessageCompanion(new Object[]{this.IsEnabledMessage, view}, 814670111, R.drawable.ColorUtils(), -814670110, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils());
                } else {
                    RotativeLoanPaymentPartialActivity.IsEnabledMessageCompanion(new Object[]{this.IsEnabledMessage, view}, 814670111, R.drawable.ColorUtils(), -814670110, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils());
                    int i8 = 50 / 0;
                }
            }
        });
    }

    private static final void IsEnabledMessageCompanion(RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanPaymentPartialActivity, "");
            rotativeLoanPaymentPartialActivity.onBackPressed();
        } else {
            Intrinsics.checkNotNullParameter(rotativeLoanPaymentPartialActivity, "");
            rotativeLoanPaymentPartialActivity.onBackPressed();
            throw null;
        }
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        ToggleMessage toggleMessage = new ToggleMessage();
        toggleMessage.IsEnabledMessage = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        int i3 = $11 + 43;
        $10 = i3 % 128;
        int i4 = i3 % 2;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            int i5 = toggleMessage.IsEnabledMessageCompanion;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                Object objColorUtils = ICustomTabsService.ColorUtils(1141310207);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (56295 - View.combineMeasuredStates(0, 0)), (ViewConfiguration.getFadingEdgeLength() >> 16) + 1480, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 36, -1078681797, false, $$e(b, b2, b2), new Class[]{Integer.TYPE, Object.class, Object.class});
                }
                jArr[i5] = ((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue() ^ (IsEnabledMessage ^ (-6171705376137800136L));
                Object[] objArr3 = {toggleMessage, toggleMessage};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(-77753429);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 + 1);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getOffsetBefore("", 0), Color.argb(0, 0, 0, 0) + 703, 35 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 15601263, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils2).invoke(null, objArr3);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr2 = new char[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            int i6 = $11 + 69;
            $10 = i6 % 128;
            if (i6 % 2 != 0) {
                cArr2[toggleMessage.IsEnabledMessageCompanion] = (char) jArr[toggleMessage.IsEnabledMessageCompanion];
                Object[] objArr4 = {toggleMessage, toggleMessage};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-77753429);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = (byte) (b5 + 1);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getOffsetAfter("", 0), Color.green(0) + 703, 35 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 15601263, false, $$e(b5, b6, (byte) (b6 - 1)), new Class[]{Object.class, Object.class});
                }
                Object obj = null;
                ((Method) objColorUtils3).invoke(null, objArr4);
                obj.hashCode();
                throw null;
            }
            cArr2[toggleMessage.IsEnabledMessageCompanion] = (char) jArr[toggleMessage.IsEnabledMessageCompanion];
            try {
                Object[] objArr5 = {toggleMessage, toggleMessage};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-77753429);
                if (objColorUtils4 == null) {
                    byte b7 = (byte) 0;
                    byte b8 = (byte) (b7 + 1);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.red(0), 703 - KeyEvent.keyCodeFromString(""), 34 - ExpandableListView.getPackedPositionChild(0L), 15601263, false, $$e(b7, b8, (byte) (b8 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
                int i7 = $10 + 115;
                $11 = i7 % 128;
                int i8 = i7 % 2;
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 == null) {
                    throw th2;
                }
                throw cause2;
            }
        }
        String str = new String(cArr2);
        int i9 = $10 + 101;
        $11 = i9 % 128;
        if (i9 % 2 != 0) {
            objArr[0] = str;
        } else {
            int i10 = 12 / 0;
            objArr[0] = str;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity = (RotativeLoanPaymentPartialActivity) objArr[0];
        RotativeLoanPaymentPartialViewAction rotativeLoanPaymentPartialViewAction = (RotativeLoanPaymentPartialViewAction) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanPaymentPartialActivity, "");
            Intrinsics.checkNotNull(rotativeLoanPaymentPartialViewAction);
            rotativeLoanPaymentPartialActivity.ColorUtilsCompanion(rotativeLoanPaymentPartialViewAction);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentPartialActivity, "");
        Intrinsics.checkNotNull(rotativeLoanPaymentPartialViewAction);
        rotativeLoanPaymentPartialActivity.ColorUtilsCompanion(rotativeLoanPaymentPartialViewAction);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        RotativeLoanPaymentPartialViewModel rotativeLoanPaymentPartialViewModelColorUtilsCompanion = ColorUtilsCompanion();
        RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity = this;
        ((LiveData) RotativeLoanPaymentPartialViewModel.ColorUtilsCompanion(new Object[]{rotativeLoanPaymentPartialViewModelColorUtilsCompanion}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1236329588, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1236329589)).observe(rotativeLoanPaymentPartialActivity, new RotativeLoanPaymentPartialActivityKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 113;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = RotativeLoanPaymentPartialActivity.IsEnabledMessage(this.ColorUtils, (RotativeLoanPaymentPartialViewAction) obj);
                int i5 = ColorUtilsCompanion + 123;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 93 / 0;
                }
                return unitIsEnabledMessage;
            }
        }));
        rotativeLoanPaymentPartialViewModelColorUtilsCompanion.FlutterError().observe(rotativeLoanPaymentPartialActivity, new RotativeLoanPaymentPartialActivityKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialActivity$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 27;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = RotativeLoanPaymentPartialActivity.ColorUtils(this.FlutterError, (RotativeLoanPaymentPartialViewState) obj);
                int i5 = IsEnabledMessage + 65;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ToggleMessage + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity, RotativeLoanPaymentPartialViewState rotativeLoanPaymentPartialViewState) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentPartialActivity, "");
        Intrinsics.checkNotNull(rotativeLoanPaymentPartialViewState);
        rotativeLoanPaymentPartialActivity.ColorUtilsCompanion(rotativeLoanPaymentPartialViewState);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ColorUtilsCompanion(RotativeLoanPaymentPartialViewAction p0) {
        int i = 2 % 2;
        if (!(p0 instanceof RotativeLoanPaymentPartialViewAction.NavigateDeeplink)) {
            throw new NoWhenBranchMatchedException();
        }
        int i2 = ToggleMessage + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentPartialViewAction.NavigateDeeplink navigateDeeplink = (RotativeLoanPaymentPartialViewAction.NavigateDeeplink) p0;
        String string = getString(br.com.xpinc.credit.rotativeloan.R.string.CoroutineDebuggingKt, navigateDeeplink.ColorUtils(), navigateDeeplink.IsEnabledMessageCompanion());
        Intrinsics.checkNotNullExpressionValue(string, "");
        IsEnabledMessage(string);
        int i4 = ToggleMessage + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils(final RotativeLoanPaymentPartialViewState p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        ColorUtils = i2 % 128;
        ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBinding = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBinding2 = this.IsEnabledMessage;
        if (activityRotativeLoanPaymentPartialBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = ColorUtils + 67;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        } else {
            activityRotativeLoanPaymentPartialBinding = activityRotativeLoanPaymentPartialBinding2;
        }
        activityRotativeLoanPaymentPartialBinding.WakelockPlusApi.setTitle(StyleTextExtensionKt.IsEnabledMessage(p0.Messages_gKt(), new Style[0]));
        activityRotativeLoanPaymentPartialBinding.ToggleMessageCompanion.setText(StyleTextExtensionKt.IsEnabledMessage(p0.ColorUtils(), new Style[0]));
        activityRotativeLoanPaymentPartialBinding.Messages_gKt.setText(StyleTextExtensionKt.IsEnabledMessage(p0.WakelockPlusApi(), new Style[0]));
        final SomaTransactions somaTransactions = activityRotativeLoanPaymentPartialBinding.WakelockPlusApiCompanion;
        String string = getString(br.com.xpinc.credit.rotativeloan.R.string.WakelockPlusApi);
        Intrinsics.checkNotNullExpressionValue(string, "");
        somaTransactions.setViewObject(new SomaTransactionsVO(string, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, SomaTransactionType.Value.INSTANCE, null, false, new SomaTransactionActionsVO(new Action("+500", 500.0d, Action.Operation.PLUS, false, null, 24, null), new Action("+1.000", 1000.0d, Action.Operation.PLUS, false, null, 24, null), new Action("+10.000", 10000.0d, Action.Operation.PLUS, false, null, 24, null)), null, false, 438, null));
        somaTransactions.IsEnabledMessage(new WatcherHandler() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialActivity$handleSuccess$1$1$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            public final void ColorUtilsCompanion() {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 59;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                WatcherHandler.DefaultImpls.IsEnabledMessage();
                if (i7 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            public final /* synthetic */ WatcherHandler.Priority IsEnabledMessage() {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 27;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                WatcherHandler.Priority.NORMAL normalColorUtils = ColorUtils();
                if (i7 != 0) {
                    return normalColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            /* JADX INFO: renamed from: IsEnabledMessageCompanion */
            public final long getWakelockPlusApiCodec() {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 61;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                long jIsEnabledMessageCompanion = WatcherHandler.DefaultImpls.IsEnabledMessageCompanion();
                int i8 = IsEnabledMessageCompanion + 123;
                ColorUtils = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 53 / 0;
                }
                return jIsEnabledMessageCompanion;
            }

            private static WatcherHandler.Priority.NORMAL ColorUtils() {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 57;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                WatcherHandler.Priority.NORMAL normal = WatcherHandler.Priority.NORMAL.INSTANCE;
                int i8 = ColorUtils + 25;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                return normal;
            }

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            public final void IsEnabledMessageCompanion(SomaCurrencyEditText p02) {
                int i5 = 2 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBinding3 = null;
                if (somaTransactions.getValue() >= p0.IsEnabledMessage()) {
                    somaTransactions.setMessage(new SomaTransactionMessage(p0.FlutterError(), SomaTransactionMessageType.ColorUtils, 0L, 4, null));
                    ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBindingColorUtilsCompanion = RotativeLoanPaymentPartialActivity.ColorUtilsCompanion(this);
                    if (activityRotativeLoanPaymentPartialBindingColorUtilsCompanion == null) {
                        int i6 = ColorUtils + 119;
                        IsEnabledMessageCompanion = i6 % 128;
                        if (i6 % 2 != 0) {
                            Intrinsics.throwUninitializedPropertyAccessException("");
                            activityRotativeLoanPaymentPartialBinding3.hashCode();
                            throw null;
                        }
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        activityRotativeLoanPaymentPartialBindingColorUtilsCompanion = null;
                    }
                    activityRotativeLoanPaymentPartialBindingColorUtilsCompanion.ColorUtils.setEnabled(false);
                } else if (somaTransactions.getValue() >= p0.ColorUtilsCompanion()) {
                    somaTransactions.setMessage(new SomaTransactionMessage(p0.IsEnabledMessageCompanion(), SomaTransactionMessageType.ColorUtils, 0L, 4, null));
                    ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBindingColorUtilsCompanion2 = RotativeLoanPaymentPartialActivity.ColorUtilsCompanion(this);
                    if (activityRotativeLoanPaymentPartialBindingColorUtilsCompanion2 == null) {
                        int i7 = IsEnabledMessageCompanion + 77;
                        ColorUtils = i7 % 128;
                        int i8 = i7 % 2;
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        int i9 = IsEnabledMessageCompanion + 115;
                        ColorUtils = i9 % 128;
                        int i10 = i9 % 2;
                        activityRotativeLoanPaymentPartialBindingColorUtilsCompanion2 = null;
                    }
                    activityRotativeLoanPaymentPartialBindingColorUtilsCompanion2.ColorUtils.setEnabled(false);
                } else {
                    somaTransactions.setMessage(new SomaTransactionMessage("", null, 0L, 6, null));
                    ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBindingColorUtilsCompanion3 = RotativeLoanPaymentPartialActivity.ColorUtilsCompanion(this);
                    if (activityRotativeLoanPaymentPartialBindingColorUtilsCompanion3 == null) {
                        int i11 = ColorUtils + 15;
                        IsEnabledMessageCompanion = i11 % 128;
                        int i12 = i11 % 2;
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        activityRotativeLoanPaymentPartialBindingColorUtilsCompanion3 = null;
                    }
                    activityRotativeLoanPaymentPartialBindingColorUtilsCompanion3.ColorUtils.setEnabled(true);
                }
                if (somaTransactions.getValue() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBindingColorUtilsCompanion4 = RotativeLoanPaymentPartialActivity.ColorUtilsCompanion(this);
                    if (activityRotativeLoanPaymentPartialBindingColorUtilsCompanion4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        int i13 = ColorUtils + 27;
                        IsEnabledMessageCompanion = i13 % 128;
                        int i14 = i13 % 2;
                    } else {
                        activityRotativeLoanPaymentPartialBinding3 = activityRotativeLoanPaymentPartialBindingColorUtilsCompanion4;
                    }
                    activityRotativeLoanPaymentPartialBinding3.ColorUtils.setEnabled(false);
                    int i15 = IsEnabledMessageCompanion + 103;
                    ColorUtils = i15 % 128;
                    int i16 = i15 % 2;
                }
            }

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            public final void ColorUtils(String p02, SomaCurrencyEditText p1) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 61;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                Intrinsics.checkNotNullParameter(p1, "");
                if (i7 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            public final void FlutterError(SomaCurrencyEditText p02) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 119;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                int i8 = IsEnabledMessageCompanion + 29;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
            }
        });
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        final ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBinding = this.IsEnabledMessage;
        if (activityRotativeLoanPaymentPartialBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentPartialBinding = null;
        }
        activityRotativeLoanPaymentPartialBinding.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialActivity$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 23;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                RotativeLoanPaymentPartialActivity.IsEnabledMessageCompanion(this.ColorUtils, activityRotativeLoanPaymentPartialBinding, view);
                int i7 = FlutterError + 87;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        int i4 = ToggleMessage + 35;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 57 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity = (RotativeLoanPaymentPartialActivity) objArr[0];
        ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBinding = (ActivityRotativeLoanPaymentPartialBinding) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentPartialActivity, "");
        Intrinsics.checkNotNullParameter(activityRotativeLoanPaymentPartialBinding, "");
        rotativeLoanPaymentPartialActivity.ColorUtilsCompanion().ColorUtilsCompanion(activityRotativeLoanPaymentPartialBinding.WakelockPlusApiCompanion.getValue(), activityRotativeLoanPaymentPartialBinding.ColorUtils.getText().toString());
        int i4 = ToggleMessage + 17;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private final void ColorUtils(NetworkErrorType p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 81;
        ColorUtils = i3 % 128;
        ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBinding = null;
        if (i3 % 2 != 0) {
            activityRotativeLoanPaymentPartialBinding.hashCode();
            throw null;
        }
        ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBinding2 = this.IsEnabledMessage;
        if (activityRotativeLoanPaymentPartialBinding2 == null) {
            int i4 = i2 + 49;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = ToggleMessage + 55;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        } else {
            activityRotativeLoanPaymentPartialBinding = activityRotativeLoanPaymentPartialBinding2;
        }
        CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding = activityRotativeLoanPaymentPartialBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(creditNetworkCommonErrorViewBinding, "");
        ErrorViewExtKt.ColorUtilsCompanion(creditNetworkCommonErrorViewBinding, p0, new RotativeLoanPaymentPartialActivity$handleError$1(this));
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion().ColorUtilsCompanion();
        int i4 = ToggleMessage + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p0)), this);
        int i4 = ToggleMessage + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void ColorUtilsCompanion(RotativeLoanPaymentPartialViewState p0) {
        int i;
        int i2;
        int i3;
        int i4 = 2 % 2;
        if (!(!((Boolean) RotativeLoanPaymentPartialViewState.IsEnabledMessageCompanion(SuitabilityChangePresenter.ColorUtilsCompanion(), -1379501585, 1379501585, SuitabilityChangePresenter.ColorUtilsCompanion(), SuitabilityChangePresenter.ColorUtilsCompanion(), new Object[]{p0}, SuitabilityChangePresenter.ColorUtilsCompanion())).booleanValue())) {
            ColorUtils(p0);
        } else if (!(!p0.WakelockPlusApiCompanion())) {
            ColorUtils(p0.ToggleMessageCompanion());
        }
        ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBinding = this.IsEnabledMessage;
        ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBinding2 = null;
        if (activityRotativeLoanPaymentPartialBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentPartialBinding = null;
        }
        ConstraintLayout constraintLayout = activityRotativeLoanPaymentPartialBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        ConstraintLayout constraintLayout2 = constraintLayout;
        if (!((Boolean) RotativeLoanPaymentPartialViewState.IsEnabledMessageCompanion(SuitabilityChangePresenter.ColorUtilsCompanion(), -1379501585, 1379501585, SuitabilityChangePresenter.ColorUtilsCompanion(), SuitabilityChangePresenter.ColorUtilsCompanion(), new Object[]{p0}, SuitabilityChangePresenter.ColorUtilsCompanion())).booleanValue()) {
            i = 8;
        } else {
            int i5 = ToggleMessage + 27;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        }
        constraintLayout2.setVisibility(i);
        ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBinding3 = this.IsEnabledMessage;
        if (activityRotativeLoanPaymentPartialBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentPartialBinding3 = null;
        }
        SomaButton somaButton = activityRotativeLoanPaymentPartialBinding3.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        SomaButton somaButton2 = somaButton;
        if (((Boolean) RotativeLoanPaymentPartialViewState.IsEnabledMessageCompanion(SuitabilityChangePresenter.ColorUtilsCompanion(), -1379501585, 1379501585, SuitabilityChangePresenter.ColorUtilsCompanion(), SuitabilityChangePresenter.ColorUtilsCompanion(), new Object[]{p0}, SuitabilityChangePresenter.ColorUtilsCompanion())).booleanValue()) {
            i2 = 0;
        } else {
            int i7 = ColorUtils + 97;
            ToggleMessage = i7 % 128;
            int i8 = i7 % 2;
            i2 = 8;
        }
        somaButton2.setVisibility(i2);
        ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBinding4 = this.IsEnabledMessage;
        if (activityRotativeLoanPaymentPartialBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i9 = ToggleMessage + 65;
            ColorUtils = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 3 % 5;
            }
            activityRotativeLoanPaymentPartialBinding4 = null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = activityRotativeLoanPaymentPartialBinding4.IsEnabledMessage.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        ConstraintLayout constraintLayout3 = constraintLayoutColorUtilsCompanion;
        if (p0.WakelockPlusApiCompanion()) {
            int i11 = ColorUtils + 73;
            ToggleMessage = i11 % 128;
            int i12 = i11 % 2;
            i3 = 0;
        } else {
            i3 = 8;
        }
        constraintLayout3.setVisibility(i3);
        ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBinding5 = this.IsEnabledMessage;
        if (activityRotativeLoanPaymentPartialBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i13 = ColorUtils + 31;
            ToggleMessage = i13 % 128;
            int i14 = i13 % 2;
        } else {
            activityRotativeLoanPaymentPartialBinding2 = activityRotativeLoanPaymentPartialBinding5;
        }
        SomaProgressView somaProgressView = activityRotativeLoanPaymentPartialBinding2.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        somaProgressView.setVisibility(((Boolean) RotativeLoanPaymentPartialViewState.IsEnabledMessageCompanion(SuitabilityChangePresenter.ColorUtilsCompanion(), -886383522, 886383524, SuitabilityChangePresenter.ColorUtilsCompanion(), SuitabilityChangePresenter.ColorUtilsCompanion(), new Object[]{p0}, SuitabilityChangePresenter.ColorUtilsCompanion())).booleanValue() ? 0 : 8);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            int iIndexOf = TextUtils.indexOf("", "") + 872;
            int fadingEdgeLength = 35 - (ViewConfiguration.getFadingEdgeLength() >> 16);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[18], bArr[15], bArr[34], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, iIndexOf, fadingEdgeLength, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_error_lockout).substring(16, 19).codePointAt(2) + 6245, new char[]{40845, 34567, 44674, 54801, 64919, 58652, 3222, 13409, 23467, 17202, 27376, 37384, 47529, 41310, 51422, 61506, 6097, 16250, 9946, 20060, 30187, 40302}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(12390 - MotionEvent.axisFromString(""), new char[]{40841, 45031, 65347, 3753, 24067, 28042, 48610, 52591, 7345, 11282, 31622, 35829, 56145, 60090, 14891}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0));
            int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0', 0, 0);
            int iArgb = Color.argb(0, 0, 0, 0) + 35;
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[15], bArr2[23], bArr2[29], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iLastIndexOf, iArgb, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i2 = ColorUtils + 117;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cAlpha = (char) Color.alpha(0);
                int trimmedLength = 872 - TextUtils.getTrimmedLength("");
                int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0', 0) + 36;
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[11], bArr3[7], bArr3[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, trimmedLength, iIndexOf2, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i6 = ~iIdentityHashCode;
            int i7 = 1775194196 + (((~(1054859260 | i6)) | 100731272) * 220) + (((~(i6 | 1054690252)) | 100900280) * (-440)) + ((iIdentityHashCode | 1054859260) * 220) + 1589014939;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.face_or_screen_lock_prompt_message).substring(0, 4).codePointAt(1) + 10338, new char[]{40838, 46936, 52784, 58866, 15510, 21417, 27507, 33361, 55587, 61631, 2029, 24242, 30307, 36169, 42031, 64506}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(38261 - TextUtils.getCapsMode("", 0, 0), new char[]{40837, 2813, 46435, 24541, 51788, 29900, 7974, 35238, 13324, 56976, 18701, 62339, 40659, 2418, 46062, 24146}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-131383865};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), (Process.myTid() >> 22) + 1188, 32 - TextUtils.lastIndexOf("", '0', 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1589014939, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cMyPid = (char) (Process.myPid() >> 22);
                    int doubleTapTimeout = 872 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    int iResolveSize = 35 - View.resolveSize(0, 0);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[11], bArr4[7], bArr4[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cMyPid, doubleTapTimeout, iResolveSize, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) View.resolveSize(0, 0), 1091 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 52 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    int iIndexOf3 = 871 - TextUtils.indexOf((CharSequence) "", '0');
                    int iLastIndexOf2 = TextUtils.lastIndexOf("", '0', 0) + 36;
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[11], bArr5[7], bArr5[15], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, iIndexOf3, iLastIndexOf2, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 6276, new char[]{40845, 34567, 44674, 54801, 64919, 58652, 3222, 13409, 23467, 17202, 27376, 37384, 47529, 41310, 51422, 61506, 6097, 16250, 9946, 20060, 30187, 40302}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 12392, new char[]{40841, 45031, 65347, 3753, 24067, 28042, 48610, 52591, 7345, 11282, 31622, 35829, 56145, 60090, 14891}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
                        int iMakeMeasureSpec = 872 - View.MeasureSpec.makeMeasureSpec(0, 0);
                        int iIndexOf4 = 34 - TextUtils.indexOf((CharSequence) "", '0', 0);
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr6[15], bArr6[23], bArr6[29], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(capsMode, iMakeMeasureSpec, iIndexOf4, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 872;
                        int iKeyCodeFromString = 35 - KeyEvent.keyCodeFromString("");
                        byte[] bArr7 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr7[18], bArr7[15], bArr7[34], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, scrollBarSize, iKeyCodeFromString, 573025130, false, (String) objArr17[0], null);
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
        int i10 = ((int[]) objArr[3])[0];
        int i11 = ((int[]) objArr[2])[0];
        if (i11 == i10) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i12 = ((int[]) objArr[0])[0];
            int i13 = ((int[]) objArr[2])[0];
            int i14 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i15 = i12 + 196368752 + (((~((-697592473) | iIdentityHashCode2)) | (-457998061)) * (-964)) + (((~((~iIdentityHashCode2) | (-697592473))) | 546308112) * (-964));
            int i16 = (i15 << 13) ^ i15;
            int i17 = i16 ^ (i16 >>> 17);
            ((int[]) objArr18[0])[0] = i17 ^ (i17 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i18 = ToggleMessage + 9;
            ColorUtils = i18 % 128;
            int i19 = 2;
            int i20 = i18 % 2;
            int i21 = 0;
            while (i21 < strArr3.length) {
                int i22 = ColorUtils + 83;
                ToggleMessage = i22 % 128;
                int i23 = i22 % i19;
                arrayList.add(strArr3[i21]);
                i21++;
                i19 = 2;
            }
        }
        int[] iArr = new int[i11];
        int i24 = i11 - 1;
        iArr[i24] = 1;
        Toast.makeText((Context) null, iArr[((i11 * i24) % 2) - 1], 1).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i25 = ((int[]) objArr[0])[0];
        int i26 = ((int[]) objArr[2])[0];
        int i27 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iIdentityHashCode3 = System.identityHashCode(this);
        int i28 = i25 + 1184123892 + (((~((-1146697869) | iIdentityHashCode3)) | 8892664) * (-366)) + (((~(iIdentityHashCode3 | (-1146619909))) | 8814704) * 366);
        int i29 = (i28 << 13) ^ i28;
        int i30 = i29 ^ (i29 >>> 17);
        ((int[]) objArr19[0])[0] = i30 ^ (i30 << 5);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity = (RotativeLoanPaymentPartialActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtils + 39;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity = (RotativeLoanPaymentPartialActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(rotativeLoanPaymentPartialActivity, view);
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
        int i5 = ToggleMessage + 83;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    static void IsEnabledMessage() {
        IsEnabledMessage = -3683765382739949100L;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        IsEnabledMessageCompanion(new Object[]{this}, -2028968900, PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), 2028968903, R.drawable.ColorUtils(), PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onStart();
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 109;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        IsEnabledMessageCompanion(new Object[]{this, p0}, -855546021, PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), 855546023, PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion(), PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1.IsEnabledMessageCompanion());
    }

    private static final Unit IsEnabledMessageCompanion(RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity, RotativeLoanPaymentPartialViewAction rotativeLoanPaymentPartialViewAction) {
        return (Unit) IsEnabledMessageCompanion(new Object[]{rotativeLoanPaymentPartialActivity, rotativeLoanPaymentPartialViewAction}, 2095257093, R.drawable.ColorUtils(), -2095257089, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    private static final void FlutterError(RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity, ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBinding) {
        IsEnabledMessageCompanion(new Object[]{rotativeLoanPaymentPartialActivity, activityRotativeLoanPaymentPartialBinding}, -1218403521, R.drawable.ColorUtils(), 1218403521, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    private static /* synthetic */ void IsEnabledMessage(RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(rotativeLoanPaymentPartialActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 117;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity, ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBinding, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(new Object[]{rotativeLoanPaymentPartialActivity, activityRotativeLoanPaymentPartialBinding}, -1218403521, R.drawable.ColorUtils(), 1218403521, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils());
                Callback.onClick_exit();
                int i4 = 63 / 0;
            } else {
                IsEnabledMessageCompanion(new Object[]{rotativeLoanPaymentPartialActivity, activityRotativeLoanPaymentPartialBinding}, -1218403521, R.drawable.ColorUtils(), 1218403521, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils());
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity, ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBinding, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(rotativeLoanPaymentPartialActivity, activityRotativeLoanPaymentPartialBinding, view);
        int i4 = ColorUtils + 57;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity, RotativeLoanPaymentPartialViewState rotativeLoanPaymentPartialViewState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(rotativeLoanPaymentPartialActivity, rotativeLoanPaymentPartialViewState);
        int i4 = ColorUtils + 55;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity, RotativeLoanPaymentPartialViewAction rotativeLoanPaymentPartialViewAction) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) IsEnabledMessageCompanion(new Object[]{rotativeLoanPaymentPartialActivity, rotativeLoanPaymentPartialViewAction}, 2095257093, R.drawable.ColorUtils(), -2095257089, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils());
        }
        Object[] objArr = {rotativeLoanPaymentPartialActivity, rotativeLoanPaymentPartialViewAction};
        int i3 = 76 / 0;
        return (Unit) IsEnabledMessageCompanion(objArr, 2095257093, R.drawable.ColorUtils(), -2095257089, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }
}
