package br.com.xpinc.treasury.checkout.presentation;

import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusBottomSheetVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TreasuryCheckoutFragment$onSuccessState$1$1 extends FunctionReferenceImpl implements Function2<Double, AcquisitionRiskGeniusBottomSheetVO, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public final void ColorUtilsCompanion(double d, AcquisitionRiskGeniusBottomSheetVO acquisitionRiskGeniusBottomSheetVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(acquisitionRiskGeniusBottomSheetVO, "");
            TreasuryCheckoutFragment.ColorUtilsCompanion((TreasuryCheckoutFragment) this.receiver, d, acquisitionRiskGeniusBottomSheetVO);
        } else {
            Intrinsics.checkNotNullParameter(acquisitionRiskGeniusBottomSheetVO, "");
            TreasuryCheckoutFragment.ColorUtilsCompanion((TreasuryCheckoutFragment) this.receiver, d, acquisitionRiskGeniusBottomSheetVO);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Unit invoke(Double d, AcquisitionRiskGeniusBottomSheetVO acquisitionRiskGeniusBottomSheetVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(d.doubleValue(), acquisitionRiskGeniusBottomSheetVO);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    TreasuryCheckoutFragment$onSuccessState$1$1(Object obj) {
        super(2, obj, TreasuryCheckoutFragment.class, "evaluateRisk", "evaluateRisk(DLbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;)V", 0);
    }
}
