package br.com.xpinc.acquisition.components.riskgenius.bottomsheet;

import br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskBottomSheetListener;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusBottomSheetVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B=\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR%\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013"}, d2 = {"Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/DefaultAcquisitionRiskBottomSheetListener;", "Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/AcquisitionRiskBottomSheetListener;", "Lkotlin/Function2;", "", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;", "", "p0", "Lkotlin/Function1;", "", "p1", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "ColorUtils", "(DLbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;)V", "ColorUtilsCompanion", "(Z)V", "FlutterError", "Lkotlin/jvm/functions/Function2;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DefaultAcquisitionRiskBottomSheetListener implements AcquisitionRiskBottomSheetListener {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<Boolean, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function2<Double, AcquisitionRiskGeniusBottomSheetVO, Unit> IsEnabledMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    private DefaultAcquisitionRiskBottomSheetListener(Function2<? super Double, ? super AcquisitionRiskGeniusBottomSheetVO, Unit> function2, Function1<? super Boolean, Unit> function1) {
        this.IsEnabledMessageCompanion = function2;
        this.IsEnabledMessage = function1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DefaultAcquisitionRiskBottomSheetListener(Function2 function2, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 47;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            function2 = null;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage + 53;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
            function1 = null;
        }
        this(function2, function1);
    }

    @Override // br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskBottomSheetListener
    public final void IsEnabledMessageCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionRiskBottomSheetListener.DefaultImpls.IsEnabledMessage();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskBottomSheetListener
    public final void ColorUtils(double p0, AcquisitionRiskGeniusBottomSheetVO p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Function2<Double, AcquisitionRiskGeniusBottomSheetVO, Unit> function2 = this.IsEnabledMessageCompanion;
        if (function2 != null) {
            function2.invoke(Double.valueOf(p0), p1);
        }
        int i4 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskBottomSheetListener
    public final void ColorUtilsCompanion(boolean p0) {
        int i = 2 % 2;
        Function1<Boolean, Unit> function1 = this.IsEnabledMessage;
        if (function1 != null) {
            int i2 = IsEnabledMessage + 7;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            function1.invoke(Boolean.valueOf(p0));
        }
        int i4 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public DefaultAcquisitionRiskBottomSheetListener() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
