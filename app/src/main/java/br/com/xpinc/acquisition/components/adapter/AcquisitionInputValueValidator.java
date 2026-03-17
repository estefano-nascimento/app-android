package br.com.xpinc.acquisition.components.adapter;

import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputFeedbackVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ!\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/components/adapter/AcquisitionInputValueValidator;", "", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;", "p0", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;", "p1", "", "p2", "Lbr/com/xpinc/acquisition/components/adapter/ValueStateMessage;", "FlutterError", "(Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;D)Lbr/com/xpinc/acquisition/components/adapter/ValueStateMessage;", "(DD)Ljava/lang/Double;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AcquisitionInputValueValidator {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    ValueStateMessage FlutterError(AcquisitionInputValueRulesVO p0, AcquisitionInputFeedbackVO p1, double p2);

    Double FlutterError(double p0, double p1);
}
