package br.com.xpinc.finance.financecomponents.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import br.com.xpinc.finance.financecomponents.otp.databinding.BottomSheetOtpWarningBinding;
import br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment;
import br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics$$ExternalSyntheticLambda0;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 22\u00020\u00012\u00020\u0002:\u00012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\tJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u0014\u0010\"\u001a\u00020\u001f8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\"\u0010)\u001a\u00020$8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b\u001d\u0010'\"\u0004\b\u001d\u0010(R\u0016\u0010%\u001a\u00020*8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b!\u0010+R\u0016\u0010\u001d\u001a\u00020,8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b)\u0010-R\u0014\u00101\u001a\u00020.8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/view/OtpBottomSheetFragment;", "Lbr/com/xpinc/financecomponenents/bottomsheet/roundedbottomsheet/RoundedBottomSheetDialogFragment;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Landroid/content/DialogInterface;", "onDismiss", "(Landroid/content/DialogInterface;)V", "onCancel", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onActivityCreated", "", "IsEnabledMessage", "(I)V", "Lbr/com/xpinc/finance/financecomponents/otp/databinding/BottomSheetOtpWarningBinding;", "Lbr/com/xpinc/finance/financecomponents/otp/databinding/BottomSheetOtpWarningBinding;", "FlutterError", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/finance/financecomponents/otp/databinding/BottomSheetOtpWarningBinding;", "Lbr/com/xpinc/finance/financecomponents/view/OtpBottomSheetDismissListener;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/financecomponents/view/OtpBottomSheetDismissListener;", "()Lbr/com/xpinc/finance/financecomponents/view/OtpBottomSheetDismissListener;", "(Lbr/com/xpinc/finance/financecomponents/view/OtpBottomSheetDismissListener;)V", "ColorUtils", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "", "Z", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "WakelockPlusApi", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OtpBottomSheetFragment extends RoundedBottomSheetDialogFragment implements CoroutineScope {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public OtpBottomSheetDismissListener ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Job ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private BottomSheetOtpWarningBinding FlutterError;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i4 | i5;
        int i8 = ~i;
        int i9 = i7 | i8;
        int i10 = ~(i8 | i4);
        int i11 = (~i7) | i10;
        int i12 = i10 | (~((~i4) | (~i5)));
        int i13 = i4 + i5 + i3 + (1699743442 * i2) + (2071835342 * i6);
        int i14 = i13 * i13;
        int i15 = ((i4 * (-557635572)) - 1375207424) + ((-557635572) * i5) + (i9 * (-2106796043)) + (2106796043 * i11) + ((-2106796043) * i12) + (1630535680 * i3) + ((-648019968) * i2) + ((-1801453568) * i6) + (1296564224 * i14);
        int i16 = ((i4 * (-355764420)) - 259725689) + (i5 * (-355764420)) + (i9 * 521) + (i11 * AppToAppConstants.ERROR_CARD_IDV_NOT_SUPPORTED) + (i12 * 521) + (i3 * (-355763899)) + (i2 * 2119243930) + (i6 * (-943812730)) + (i14 * (-597164032));
        int i17 = i15 + (i16 * i16 * 58195968);
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    public static final /* synthetic */ void ColorUtils(OtpBottomSheetFragment otpBottomSheetFragment, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 117;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        otpBottomSheetFragment.IsEnabledMessage(i);
        if (i4 != 0) {
            throw null;
        }
        int i5 = WakelockPlusApi + 23;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public static final /* synthetic */ BottomSheetOtpWarningBinding IsEnabledMessageCompanion(OtpBottomSheetFragment otpBottomSheetFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (BottomSheetOtpWarningBinding) ColorUtilsCompanion(new Object[]{otpBottomSheetFragment}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 264338899, -264338899, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/view/OtpBottomSheetFragment$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/financecomponents/view/OtpBottomSheetFragment;", "IsEnabledMessageCompanion", "(J)Lbr/com/xpinc/finance/financecomponents/view/OtpBottomSheetFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static OtpBottomSheetFragment IsEnabledMessageCompanion(long p0) {
            int i = 2 % 2;
            OtpBottomSheetFragment otpBottomSheetFragment = new OtpBottomSheetFragment();
            Bundle bundle = new Bundle();
            bundle.putLong("expiration_time", p0);
            otpBottomSheetFragment.setArguments(bundle);
            int i2 = IsEnabledMessageCompanion + 101;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return otpBottomSheetFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        OtpBottomSheetFragment otpBottomSheetFragment = (OtpBottomSheetFragment) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetOtpWarningBinding bottomSheetOtpWarningBinding = otpBottomSheetFragment.FlutterError;
        Intrinsics.checkNotNull(bottomSheetOtpWarningBinding);
        int i4 = WakelockPlusApi + 39;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 16 / 0;
        }
        return bottomSheetOtpWarningBinding;
    }

    private OtpBottomSheetDismissListener IsEnabledMessage() {
        int i = 2 % 2;
        OtpBottomSheetDismissListener otpBottomSheetDismissListener = this.ColorUtils;
        if (otpBottomSheetDismissListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 121;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return otpBottomSheetDismissListener;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        OtpBottomSheetFragment otpBottomSheetFragment = (OtpBottomSheetFragment) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        MainCoroutineDispatcher mainCoroutineDispatcherFlutterError = Dispatchers.FlutterError();
        Job job = otpBottomSheetFragment.ColorUtilsCompanion;
        if (job == null) {
            int i4 = IsEnabledMessageCompanion + 1;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = IsEnabledMessageCompanion + 33;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            job = null;
        }
        return mainCoroutineDispatcherFlutterError.plus(job);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        CompletableJob completableJobIsEnabledMessage$default;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate(p0);
            completableJobIsEnabledMessage$default = JobKt__JobKt.IsEnabledMessage$default(null, 1, null);
        } else {
            super.onCreate(p0);
            completableJobIsEnabledMessage$default = JobKt__JobKt.IsEnabledMessage$default(null, 1, null);
        }
        this.ColorUtilsCompanion = completableJobIsEnabledMessage$default;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        OtpBottomSheetFragment otpBottomSheetFragment = (OtpBottomSheetFragment) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(otpBottomSheetFragment, "");
        } else {
            Intrinsics.checkNotNullParameter(otpBottomSheetFragment, "");
        }
        otpBottomSheetFragment.IsEnabledMessage = true;
        otpBottomSheetFragment.dismiss();
        int i3 = WakelockPlusApi + 105;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = BottomSheetOtpWarningBinding.IsEnabledMessageCompanion(p0, p1);
        ((BottomSheetOtpWarningBinding) ColorUtilsCompanion(new Object[]{this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 264338899, -264338899, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError())).ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                OtpBottomSheetFragment.ColorUtilsCompanion(this.ColorUtilsCompanion, view);
                if (i4 == 0) {
                    int i5 = 9 / 0;
                }
            }
        });
        View root = ((BottomSheetOtpWarningBinding) ColorUtilsCompanion(new Object[]{this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 264338899, -264338899, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError())).getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i2 = IsEnabledMessageCompanion + 45;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return root;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        int i2 = (int) requireArguments().getLong("expiration_time");
        ((BottomSheetOtpWarningBinding) ColorUtilsCompanion(new Object[]{this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 264338899, -264338899, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError())).IsEnabledMessageCompanion.setMax(i2);
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this, (CoroutineContext) ColorUtilsCompanion(new Object[]{this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -101453810, 101453812, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError()), null, new AnonymousClass1(i2, this, null), 2, null);
        int i3 = IsEnabledMessageCompanion + 73;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment$onViewCreated$1 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "OtpBottomSheetFragment.kt", FlutterError = "br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment$onViewCreated$1", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {80}, ToggleMessage = {"I$0", "I$1"}, ToggleMessageCompanion = {"tickSeconds", "second"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private static int ToggleMessageCompanion = 1;
        private static int WakelockPlusApiCompanion;
        final /* synthetic */ int ColorUtils;
        int ColorUtilsCompanion;
        int FlutterError;
        int IsEnabledMessage;
        final /* synthetic */ OtpBottomSheetFragment IsEnabledMessageCompanion;

        /* JADX WARN: Removed duplicated region for block: B:41:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0098  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00a4  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0096 -> B:50:0x00a2). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                r0 = 2
                int r1 = r0 % r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r11.ColorUtilsCompanion
                r3 = 1
                if (r2 == 0) goto L28
                int r4 = br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.AnonymousClass1.ToggleMessageCompanion
                int r4 = r4 + 89
                int r5 = r4 % 128
                br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.AnonymousClass1.WakelockPlusApiCompanion = r5
                int r4 = r4 % r0
                if (r2 != r3) goto L20
                int r2 = r11.IsEnabledMessage
                int r4 = r11.FlutterError
                kotlin.ResultKt.throwOnFailure(r12)
                goto La2
            L20:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L28:
                kotlin.ResultKt.throwOnFailure(r12)
                int r12 = r11.ColorUtils
                if (r12 <= 0) goto La7
                r2 = r12
                r4 = r3
            L31:
                br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment r12 = r11.IsEnabledMessageCompanion
                br.com.xpinc.finance.financecomponents.otp.databinding.BottomSheetOtpWarningBinding r12 = br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.IsEnabledMessageCompanion(r12)
                com.xpinc.soma.typography.SomaTextView r12 = r12.WakelockPlusApiCompanion
                br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment r5 = r11.IsEnabledMessageCompanion
                android.content.res.Resources r5 = r5.getResources()
                int r6 = br.com.xpinc.financecomponenents.R.string.ColorUtilsCompanion
                java.lang.Object[] r7 = new java.lang.Object[r3]
                r8 = 10
                r9 = 0
                if (r2 < r8) goto L60
                int r8 = br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.AnonymousClass1.WakelockPlusApiCompanion
                int r8 = r8 + 103
                int r10 = r8 % 128
                br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.AnonymousClass1.ToggleMessageCompanion = r10
                int r8 = r8 % r0
                if (r8 != 0) goto L5b
                java.lang.String r8 = java.lang.String.valueOf(r2)
                r10 = 88
                int r10 = r10 / r9
                goto L6e
            L5b:
                java.lang.String r8 = java.lang.String.valueOf(r2)
                goto L6e
            L60:
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                java.lang.String r10 = "0"
                r8.<init>(r10)
                r8.append(r2)
                java.lang.String r8 = r8.toString()
            L6e:
                r7[r9] = r8
                java.lang.String r5 = r5.getString(r6, r7)
                java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                r12.setText(r5)
                br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment r12 = r11.IsEnabledMessageCompanion
                br.com.xpinc.finance.financecomponents.otp.databinding.BottomSheetOtpWarningBinding r12 = br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.IsEnabledMessageCompanion(r12)
                android.widget.ProgressBar r12 = r12.IsEnabledMessageCompanion
                int r5 = r11.ColorUtils
                int r5 = r5 - r2
                r12.setProgress(r5)
                r12 = r11
                kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12
                r11.FlutterError = r4
                r11.IsEnabledMessage = r2
                r11.ColorUtilsCompanion = r3
                r5 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r12 = kotlinx.coroutines.DelayKt.ColorUtilsCompanion(r5, r12)
                if (r12 != r1) goto La2
                int r12 = br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.AnonymousClass1.ToggleMessageCompanion
                int r12 = r12 + 61
                int r2 = r12 % 128
                br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.AnonymousClass1.WakelockPlusApiCompanion = r2
                int r12 = r12 % r0
                return r1
            La2:
                if (r2 == r4) goto La7
                int r2 = r2 + (-1)
                goto L31
            La7:
                br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment r12 = r11.IsEnabledMessageCompanion
                int r0 = r11.ColorUtils
                br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.ColorUtils(r12, r0)
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        private Object IsEnabledMessage(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 109;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object objInvokeSuspend = ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            if (i3 == 0) {
                int i4 = 62 / 0;
            }
            return objInvokeSuspend;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 23;
            WakelockPlusApiCompanion = i2 % 128;
            CoroutineScope coroutineScope2 = coroutineScope;
            Continuation<? super Unit> continuation2 = continuation;
            if (i2 % 2 == 0) {
                return IsEnabledMessage(coroutineScope2, continuation2);
            }
            IsEnabledMessage(coroutineScope2, continuation2);
            throw null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int i = 2 % 2;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.ColorUtils, this.IsEnabledMessageCompanion, continuation);
            int i2 = WakelockPlusApiCompanion + 91;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return anonymousClass1;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, OtpBottomSheetFragment otpBottomSheetFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.ColorUtils = i;
            this.IsEnabledMessageCompanion = otpBottomSheetFragment;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0022  */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onDestroyView() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.WakelockPlusApi
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L1b
            super.onDestroyView()
            kotlinx.coroutines.Job r1 = r4.ColorUtilsCompanion
            r3 = 31
            int r3 = r3 / 0
            if (r1 != 0) goto L37
            goto L22
        L1b:
            super.onDestroyView()
            kotlinx.coroutines.Job r1 = r4.ColorUtilsCompanion
            if (r1 != 0) goto L37
        L22:
            int r1 = br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.WakelockPlusApi
            int r1 = r1 + 3
            int r3 = r1 % 128
            br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.IsEnabledMessageCompanion = r3
            int r1 = r1 % r0
            java.lang.String r3 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            if (r1 == 0) goto L36
            r1 = 68
            int r1 = r1 / 0
        L36:
            r1 = r2
        L37:
            kotlinx.coroutines.Job.DefaultImpls.FlutterError(r1)
            r4.FlutterError = r2
            int r1 = br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.WakelockPlusApi
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.onDestroyView():void");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        OtpBottomSheetFragment otpBottomSheetFragment = (OtpBottomSheetFragment) objArr[0];
        DialogInterface dialogInterface = (DialogInterface) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dialogInterface, "");
        super.onDismiss(dialogInterface);
        Job job = otpBottomSheetFragment.ColorUtilsCompanion;
        Object obj = null;
        if (job == null) {
            int i4 = WakelockPlusApi + 5;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            job = null;
        }
        job.cancel((CancellationException) null);
        otpBottomSheetFragment.FlutterError = null;
        otpBottomSheetFragment.IsEnabledMessage().ColorUtilsCompanion(otpBottomSheetFragment.IsEnabledMessage);
        int i5 = IsEnabledMessageCompanion + 81;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onCancel(p0);
        Job job = this.ColorUtilsCompanion;
        if (job == null) {
            int i2 = IsEnabledMessageCompanion + 39;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            job = null;
        }
        job.cancel((CancellationException) null);
        this.FlutterError = null;
        int i4 = WakelockPlusApi + 7;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void FlutterError(DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNull(dialogInterface, "");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(R.id.design_bottom_sheet);
        if (viewFindViewById != null) {
            int i4 = WakelockPlusApi + 89;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "");
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
        }
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        Dialog dialogOnCreateDialog = super.onCreateDialog(p0);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 81;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                OtpBottomSheetFragment.IsEnabledMessageCompanion(dialogInterface);
                if (i4 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i5 = IsEnabledMessage + 51;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 17 / 0;
                }
            }
        });
        BottomSheetDialog bottomSheetDialog2 = bottomSheetDialog;
        int i2 = IsEnabledMessageCompanion + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return bottomSheetDialog2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0025 A[PHI: r4
      0x0025: PHI (r4v2 android.app.Dialog) = (r4v1 android.app.Dialog), (r4v8 android.app.Dialog) binds: [B:24:0x0023, B:21:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onActivityCreated(android.os.Bundle r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.IsEnabledMessageCompanion
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1c
            super.onActivityCreated(r4)
            android.app.Dialog r4 = r3.getDialog()
            r1 = 46
            int r1 = r1 / 0
            if (r4 == 0) goto L47
            goto L25
        L1c:
            super.onActivityCreated(r4)
            android.app.Dialog r4 = r3.getDialog()
            if (r4 == 0) goto L47
        L25:
            android.view.Window r4 = r4.getWindow()
            if (r4 == 0) goto L47
            int r1 = br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.IsEnabledMessageCompanion
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.WakelockPlusApi = r2
            int r1 = r1 % r0
            android.view.WindowManager$LayoutParams r4 = r4.getAttributes()
            if (r4 == 0) goto L47
            int r1 = br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.IsEnabledMessageCompanion
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.WakelockPlusApi = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.financecomponenents.R.style.FlutterError
            r4.windowAnimations = r1
        L47:
            int r4 = br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.IsEnabledMessageCompanion
            int r4 = r4 + 65
            int r1 = r4 % 128
            br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.WakelockPlusApi = r1
            int r4 = r4 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment.onActivityCreated(android.os.Bundle):void");
    }

    private final void IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            BottomSheetOtpWarningBinding bottomSheetOtpWarningBinding = (BottomSheetOtpWarningBinding) ColorUtilsCompanion(new Object[]{this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 264338899, -264338899, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
            bottomSheetOtpWarningBinding.WakelockPlusApiCompanion.setVisibility(52);
            bottomSheetOtpWarningBinding.IsEnabledMessage.setVisibility(1);
            bottomSheetOtpWarningBinding.IsEnabledMessageCompanion.setProgress(p0);
            bottomSheetOtpWarningBinding.ColorUtils.setEnabled(false);
            return;
        }
        BottomSheetOtpWarningBinding bottomSheetOtpWarningBinding2 = (BottomSheetOtpWarningBinding) ColorUtilsCompanion(new Object[]{this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 264338899, -264338899, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
        bottomSheetOtpWarningBinding2.WakelockPlusApiCompanion.setVisibility(8);
        bottomSheetOtpWarningBinding2.IsEnabledMessage.setVisibility(0);
        bottomSheetOtpWarningBinding2.IsEnabledMessageCompanion.setProgress(p0);
        bottomSheetOtpWarningBinding2.ColorUtils.setEnabled(true);
    }

    public final void IsEnabledMessage(OtpBottomSheetDismissListener otpBottomSheetDismissListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(otpBottomSheetDismissListener, "");
        this.ColorUtils = otpBottomSheetDismissListener;
        int i4 = IsEnabledMessageCompanion + 79;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface p0) {
        ColorUtilsCompanion(new Object[]{this, p0}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1147403845, 1147403848, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return (CoroutineContext) ColorUtilsCompanion(new Object[]{this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -101453810, 101453812, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
    }

    private static final void ColorUtilsCompanion(OtpBottomSheetFragment otpBottomSheetFragment) {
        ColorUtilsCompanion(new Object[]{otpBottomSheetFragment}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 2036150420, -2036150419, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
    }

    private static /* synthetic */ void FlutterError(OtpBottomSheetFragment otpBottomSheetFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtilsCompanion(new Object[]{otpBottomSheetFragment}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 2036150420, -2036150419, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
                Callback.onClick_exit();
            } else {
                ColorUtilsCompanion(new Object[]{otpBottomSheetFragment}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 2036150420, -2036150419, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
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

    private final BottomSheetOtpWarningBinding IsEnabledMessageCompanion() {
        return (BottomSheetOtpWarningBinding) ColorUtilsCompanion(new Object[]{this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 264338899, -264338899, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
    }

    static {
        int i = ToggleMessageCompanion + 75;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 92 / 0;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(OtpBottomSheetFragment otpBottomSheetFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(otpBottomSheetFragment, view);
        int i4 = WakelockPlusApi + 117;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(dialogInterface);
        int i4 = IsEnabledMessageCompanion + 105;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }
}
