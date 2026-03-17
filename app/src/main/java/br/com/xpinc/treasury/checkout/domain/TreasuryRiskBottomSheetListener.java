package br.com.xpinc.treasury.checkout.domain;

import br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskBottomSheetListener;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusBottomSheetVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001BU\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R%\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u0014"}, d2 = {"Lbr/com/xpinc/treasury/checkout/domain/TreasuryRiskBottomSheetListener;", "Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/AcquisitionRiskBottomSheetListener;", "Lkotlin/Function2;", "", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;", "", "p0", "Lkotlin/Function1;", "", "p1", "p2", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "ColorUtils", "(DLbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;)V", "ColorUtilsCompanion", "(Z)V", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function2;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryRiskBottomSheetListener implements AcquisitionRiskBottomSheetListener {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<Boolean, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function1<Boolean, Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function2<Double, AcquisitionRiskGeniusBottomSheetVO, Unit> ColorUtils;

    /* JADX WARN: Multi-variable type inference failed */
    public TreasuryRiskBottomSheetListener(Function2<? super Double, ? super AcquisitionRiskGeniusBottomSheetVO, Unit> function2, Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function12) {
        this.ColorUtils = function2;
        this.ColorUtilsCompanion = function1;
        this.IsEnabledMessage = function12;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TreasuryRiskBottomSheetListener(Function2 function2, Function1 function1, Function1 function12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 87;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
            function2 = null;
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError + 43;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            function1 = null;
        }
        if ((i & 4) != 0) {
            int i5 = FlutterError + 81;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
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
        Intrinsics.checkNotNullParameter(p1, "");
        Function2<Double, AcquisitionRiskGeniusBottomSheetVO, Unit> function2 = this.ColorUtils;
        if (function2 != null) {
            int i2 = FlutterError + 29;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            function2.invoke(Double.valueOf(p0), p1);
            if (i3 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        int i4 = FlutterError + 115;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskBottomSheetListener
    public final void ColorUtilsCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Function1<Boolean, Unit> function1 = this.ColorUtilsCompanion;
        if (function1 != null) {
            int i4 = i3 + 5;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(Boolean.valueOf(p0));
        }
    }

    @Override // br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskBottomSheetListener
    public final void IsEnabledMessageCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Function1<Boolean, Unit> function1 = this.IsEnabledMessage;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(p0));
            int i4 = ColorUtilsCompanion + 113;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 % 3;
            }
        }
    }

    public TreasuryRiskBottomSheetListener() {
        this(null, null, null, 7, null);
    }
}
