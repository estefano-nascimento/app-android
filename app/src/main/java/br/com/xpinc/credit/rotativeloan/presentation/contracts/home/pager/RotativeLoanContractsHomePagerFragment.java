package br.com.xpinc.credit.rotativeloan.presentation.contracts.home.pager;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.network.ext.ErrorViewExtKt;
import br.com.xpinc.credit.rotativeloan.R;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomePagerFragmentBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsTabVO;
import br.com.xpinc.credit.rotativeloan.presentation.contracts.home.adapter.RotativeLoanContractsHomeAdapter;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.feedback.SomaFeedback;
import com.xpinc.soma.feedback.model.SomaFeedbackVO;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0003\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\r2\b\u0010\t\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR\u0016\u0010\u0018\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u001b\u0010\u0014\u001a\u00020\u001f8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010 \u001a\u0004\b\u001a\u0010!"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/pager/RotativeLoanContractsHomePagerFragment;", "Landroidx/fragment/app/Fragment;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO;", "p0", "Lkotlin/Function0;", "", "p1", "Lkotlin/Function1;", "", "p2", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "Landroid/os/Bundle;", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "IsEnabledMessageCompanion", "()V", "ColorUtilsCompanion", "ColorUtils", "FlutterError", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanContractsHomePagerFragmentBinding;", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanContractsHomePagerFragmentBinding;", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/adapter/RotativeLoanContractsHomeAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/adapter/RotativeLoanContractsHomeAdapter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanContractsHomePagerFragment extends Fragment {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;
    private final RotativeLoanContractsTabVO ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function1<String, Unit> ColorUtils;
    private final Function0<Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private RotativeLoanContractsHomePagerFragmentBinding FlutterError;

    /* JADX WARN: Multi-variable type inference failed */
    public RotativeLoanContractsHomePagerFragment(RotativeLoanContractsTabVO rotativeLoanContractsTabVO, Function0<Unit> function0, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(rotativeLoanContractsTabVO, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtilsCompanion = rotativeLoanContractsTabVO;
        this.IsEnabledMessage = function0;
        this.ColorUtils = function1;
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.pager.RotativeLoanContractsHomePagerFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                RotativeLoanContractsHomeAdapter rotativeLoanContractsHomeAdapterFlutterError;
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 115;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    rotativeLoanContractsHomeAdapterFlutterError = RotativeLoanContractsHomePagerFragment.FlutterError(this.FlutterError);
                    int i3 = 10 / 0;
                } else {
                    rotativeLoanContractsHomeAdapterFlutterError = RotativeLoanContractsHomePagerFragment.FlutterError(this.FlutterError);
                }
                int i4 = ColorUtils + 71;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return rotativeLoanContractsHomeAdapterFlutterError;
                }
                throw null;
            }
        });
    }

    private final RotativeLoanContractsHomeAdapter IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanContractsHomeAdapter rotativeLoanContractsHomeAdapter = (RotativeLoanContractsHomeAdapter) this.IsEnabledMessageCompanion.getValue();
        int i4 = WakelockPlusApi + 33;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return rotativeLoanContractsHomeAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final RotativeLoanContractsHomeAdapter IsEnabledMessage(RotativeLoanContractsHomePagerFragment rotativeLoanContractsHomePagerFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanContractsHomePagerFragment, "");
        RotativeLoanContractsHomeAdapter rotativeLoanContractsHomeAdapter = new RotativeLoanContractsHomeAdapter(rotativeLoanContractsHomePagerFragment.ColorUtils);
        int i2 = ToggleMessageCompanion + 71;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 55 / 0;
        }
        return rotativeLoanContractsHomeAdapter;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x002b  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
        /*
            r2 = this;
            r5 = 2
            int r0 = r5 % r5
            int r0 = br.com.xpinc.credit.rotativeloan.presentation.contracts.home.pager.RotativeLoanContractsHomePagerFragment.ToggleMessageCompanion
            int r0 = r0 + 101
            int r1 = r0 % 128
            br.com.xpinc.credit.rotativeloan.presentation.contracts.home.pager.RotativeLoanContractsHomePagerFragment.WakelockPlusApi = r1
            int r0 = r0 % r5
            java.lang.String r1 = ""
            if (r0 == 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomePagerFragmentBinding r3 = br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomePagerFragmentBinding.IsEnabledMessageCompanion(r3, r4)
            r2.FlutterError = r3
            r4 = 25
            int r4 = r4 / 0
            if (r3 != 0) goto L3d
            goto L2b
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomePagerFragmentBinding r3 = br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomePagerFragmentBinding.IsEnabledMessageCompanion(r3, r4)
            r2.FlutterError = r3
            if (r3 != 0) goto L3d
        L2b:
            int r3 = br.com.xpinc.credit.rotativeloan.presentation.contracts.home.pager.RotativeLoanContractsHomePagerFragment.WakelockPlusApi
            r4 = 27
            int r3 = r3 + r4
            int r0 = r3 % 128
            br.com.xpinc.credit.rotativeloan.presentation.contracts.home.pager.RotativeLoanContractsHomePagerFragment.ToggleMessageCompanion = r0
            int r3 = r3 % r5
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            if (r3 != 0) goto L3c
            int r4 = r4 / 0
        L3c:
            r3 = 0
        L3d:
            androidx.constraintlayout.widget.ConstraintLayout r3 = r3.ColorUtilsCompanion()
            android.view.View r3 = (android.view.View) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.pager.RotativeLoanContractsHomePagerFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            IsEnabledMessageCompanion();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        IsEnabledMessageCompanion();
        int i3 = WakelockPlusApi + 93;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.ColorUtilsCompanion.getState().ordinal()];
        if (i2 == 1) {
            ColorUtilsCompanion();
            return;
        }
        if (i2 == 2) {
            ColorUtils();
            return;
        }
        int i3 = ToggleMessageCompanion + 61;
        int i4 = i3 % 128;
        WakelockPlusApi = i4;
        int i5 = i3 % 2;
        if (i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        int i6 = i4 + 71;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            FlutterError();
        } else {
            FlutterError();
            throw null;
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        RotativeLoanContractsHomePagerFragmentBinding rotativeLoanContractsHomePagerFragmentBinding = this.FlutterError;
        if (rotativeLoanContractsHomePagerFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = WakelockPlusApi + 117;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            rotativeLoanContractsHomePagerFragmentBinding = null;
        }
        ShimmerFrameLayout shimmerFrameLayoutFlutterError = rotativeLoanContractsHomePagerFragmentBinding.ColorUtils.FlutterError();
        Intrinsics.checkNotNullExpressionValue(shimmerFrameLayoutFlutterError, "");
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{shimmerFrameLayoutFlutterError}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        ConstraintLayout constraintLayout = rotativeLoanContractsHomePagerFragmentBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(constraintLayout);
        ConstraintLayout constraintLayoutColorUtilsCompanion = rotativeLoanContractsHomePagerFragmentBinding.FlutterError.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(constraintLayoutColorUtilsCompanion);
        SomaFeedback somaFeedback = rotativeLoanContractsHomePagerFragmentBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaFeedback, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(somaFeedback);
        int i4 = ToggleMessageCompanion + 53;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanContractsHomePagerFragmentBinding rotativeLoanContractsHomePagerFragmentBinding = this.FlutterError;
        if (rotativeLoanContractsHomePagerFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApi + 57;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            rotativeLoanContractsHomePagerFragmentBinding = null;
        }
        ShimmerFrameLayout shimmerFrameLayoutFlutterError = rotativeLoanContractsHomePagerFragmentBinding.ColorUtils.FlutterError();
        Intrinsics.checkNotNullExpressionValue(shimmerFrameLayoutFlutterError, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(shimmerFrameLayoutFlutterError);
        if (this.ColorUtilsCompanion.getList().isEmpty()) {
            SomaFeedback somaFeedback = rotativeLoanContractsHomePagerFragmentBinding.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(somaFeedback);
            int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
            ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaFeedback}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
            somaFeedback.setViewObject(new SomaFeedbackVO(getString(this.ColorUtilsCompanion.getEmptyTitle()), getString(this.ColorUtilsCompanion.getEmptyMessage()), Integer.valueOf(R.drawable.ColorUtils), null, 8, null));
            Intrinsics.checkNotNull(somaFeedback);
            return;
        }
        ConstraintLayout constraintLayout = rotativeLoanContractsHomePagerFragmentBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        int iColorUtils2 = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{constraintLayout}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils2);
        rotativeLoanContractsHomePagerFragmentBinding.ColorUtilsCompanion.setAdapter(IsEnabledMessage());
        IsEnabledMessage().ColorUtils.IsEnabledMessage((List<T>) this.ColorUtilsCompanion.getList());
        int i6 = ToggleMessageCompanion + 59;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 36 / 0;
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        RotativeLoanContractsHomePagerFragmentBinding rotativeLoanContractsHomePagerFragmentBinding = this.FlutterError;
        if (rotativeLoanContractsHomePagerFragmentBinding == null) {
            int i2 = WakelockPlusApi + 41;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApi + 75;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            rotativeLoanContractsHomePagerFragmentBinding = null;
        }
        CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding = rotativeLoanContractsHomePagerFragmentBinding.FlutterError;
        Intrinsics.checkNotNull(creditNetworkCommonErrorViewBinding);
        ErrorViewExtKt.ColorUtilsCompanion(creditNetworkCommonErrorViewBinding, this.ColorUtilsCompanion.getError(), this.IsEnabledMessage);
        ConstraintLayout constraintLayoutColorUtilsCompanion = creditNetworkCommonErrorViewBinding.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{constraintLayoutColorUtilsCompanion}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
        ShimmerFrameLayout shimmerFrameLayoutFlutterError = rotativeLoanContractsHomePagerFragmentBinding.ColorUtils.FlutterError();
        Intrinsics.checkNotNullExpressionValue(shimmerFrameLayoutFlutterError, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(shimmerFrameLayoutFlutterError);
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[RotativeLoanContractsTabVO.State.values().length];
            try {
                iArr[RotativeLoanContractsTabVO.State.LOADING.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RotativeLoanContractsTabVO.State.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RotativeLoanContractsTabVO.State.ERROR.ordinal()] = 3;
                int i = IsEnabledMessageCompanion + 103;
                ColorUtilsCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = IsEnabledMessageCompanion + 3;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static /* synthetic */ RotativeLoanContractsHomeAdapter FlutterError(RotativeLoanContractsHomePagerFragment rotativeLoanContractsHomePagerFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanContractsHomeAdapter rotativeLoanContractsHomeAdapterIsEnabledMessage = IsEnabledMessage(rotativeLoanContractsHomePagerFragment);
        int i4 = WakelockPlusApi + 115;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanContractsHomeAdapterIsEnabledMessage;
    }
}
