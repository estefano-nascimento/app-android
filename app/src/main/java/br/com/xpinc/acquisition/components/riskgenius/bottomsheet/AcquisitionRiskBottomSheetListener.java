package br.com.xpinc.acquisition.components.riskgenius.bottomsheet;

import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusBottomSheetVO;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/AcquisitionRiskBottomSheetListener;", "", "valueReceived", "", "value", "", "riskVO", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;", "riskEvaluated", "canOperate", "", "geniusStatus", "isStatusOk", "components_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AcquisitionRiskBottomSheetListener {
    void ColorUtils(double d, AcquisitionRiskGeniusBottomSheetVO acquisitionRiskGeniusBottomSheetVO);

    void ColorUtilsCompanion(boolean z);

    void IsEnabledMessageCompanion(boolean z);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        public static void IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 7;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
    }
}
