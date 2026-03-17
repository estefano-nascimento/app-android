package br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain;

import br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskBottomSheetListener;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusBottomSheetVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001BU\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R%\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u0015"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/domain/FixedIncomeRiskBottomSheetListener;", "Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/AcquisitionRiskBottomSheetListener;", "Lkotlin/Function2;", "", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;", "", "p0", "Lkotlin/Function1;", "", "p1", "p2", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "ColorUtils", "(DLbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;)V", "ColorUtilsCompanion", "(Z)V", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function2;", "FlutterError", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeRiskBottomSheetListener implements AcquisitionRiskBottomSheetListener {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<Boolean, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function1<Boolean, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function2<Double, AcquisitionRiskGeniusBottomSheetVO, Unit> FlutterError;

    /* JADX WARN: Multi-variable type inference failed */
    public FixedIncomeRiskBottomSheetListener(Function2<? super Double, ? super AcquisitionRiskGeniusBottomSheetVO, Unit> function2, Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function12) {
        this.FlutterError = function2;
        this.IsEnabledMessageCompanion = function1;
        this.IsEnabledMessage = function12;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FixedIncomeRiskBottomSheetListener(Function2 function2, Function1 function1, Function1 function12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        function2 = (i & 1) != 0 ? null : function2;
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion + 89;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            function1 = null;
        }
        if ((i & 4) != 0) {
            int i5 = FlutterError + 79;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
            int i6 = 2 % 2;
            function12 = null;
        }
        this(function2, function1, function12);
    }

    @Override // br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskBottomSheetListener
    public final void ColorUtils(double p0, AcquisitionRiskGeniusBottomSheetVO p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Function2<Double, AcquisitionRiskGeniusBottomSheetVO, Unit> function2 = this.FlutterError;
        if (function2 != null) {
            int i4 = FlutterError + 27;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            function2.invoke(Double.valueOf(p0), p1);
            if (i5 == 0) {
                throw null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c A[PHI: r1
      0x001c: PHI (r1v5 kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit>) = 
      (r1v4 kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit>)
      (r1v7 kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit>)
     binds: [B:8:0x001a, B:5:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskBottomSheetListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(boolean r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeRiskBottomSheetListener.ColorUtilsCompanion
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeRiskBottomSheetListener.FlutterError = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 == 0) goto L18
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r5.IsEnabledMessageCompanion
            r4 = 25
            int r4 = r4 / 0
            if (r1 == 0) goto L31
            goto L1c
        L18:
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r5.IsEnabledMessageCompanion
            if (r1 == 0) goto L31
        L1c:
            int r2 = r2 + 119
            int r4 = r2 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeRiskBottomSheetListener.ColorUtilsCompanion = r4
            int r2 = r2 % r0
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r1.invoke(r6)
            if (r2 == 0) goto L2d
            goto L31
        L2d:
            r3.hashCode()
            throw r3
        L31:
            int r6 = br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeRiskBottomSheetListener.ColorUtilsCompanion
            int r6 = r6 + 105
            int r1 = r6 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeRiskBottomSheetListener.FlutterError = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L3d
            return
        L3d:
            r3.hashCode()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeRiskBottomSheetListener.ColorUtilsCompanion(boolean):void");
    }

    @Override // br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskBottomSheetListener
    public final void IsEnabledMessageCompanion(boolean p0) {
        int i = 2 % 2;
        Function1<Boolean, Unit> function1 = this.IsEnabledMessage;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(p0));
            int i2 = FlutterError + 107;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = FlutterError + 69;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 38 / 0;
        }
    }

    public FixedIncomeRiskBottomSheetListener() {
        this(null, null, null, 7, null);
    }
}
