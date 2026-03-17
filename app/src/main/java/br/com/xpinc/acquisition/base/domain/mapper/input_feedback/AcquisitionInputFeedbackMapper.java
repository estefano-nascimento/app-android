package br.com.xpinc.acquisition.base.domain.mapper.input_feedback;

import br.com.xpinc.acquisition.base.model.inputvalue.AcquisitionInformativeNotificationResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputFeedbackVO;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/input_feedback/AcquisitionInputFeedbackMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInformativeNotificationResponse;", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;", "<init>", "()V", "p0", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInformativeNotificationResponse;)Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionInputFeedbackMapper implements IMapper<AcquisitionInformativeNotificationResponse, AcquisitionInputFeedbackVO> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    @Inject
    public AcquisitionInputFeedbackMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionInputFeedbackVO map(AcquisitionInformativeNotificationResponse acquisitionInformativeNotificationResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionInputFeedbackVO acquisitionInputFeedbackVOIsEnabledMessage = IsEnabledMessage(acquisitionInformativeNotificationResponse);
        int i4 = ColorUtilsCompanion + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return acquisitionInputFeedbackVOIsEnabledMessage;
    }

    private static AcquisitionInputFeedbackVO IsEnabledMessage(AcquisitionInformativeNotificationResponse p0) {
        String str;
        String str2;
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (p0 != null) {
            String onWarning = p0.getOnWarning();
            String str3 = onWarning == null ? "" : onWarning;
            String onMinimum = p0.getOnMinimum();
            if (onMinimum == null) {
                int i4 = ColorUtilsCompanion + 55;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 57 / 0;
                }
                str = "";
            } else {
                str = onMinimum;
            }
            String onMinimumDiscounted = p0.getOnMinimumDiscounted();
            if (onMinimumDiscounted == null) {
                int i6 = ColorUtilsCompanion + 99;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                str2 = "";
            } else {
                str2 = onMinimumDiscounted;
            }
            String onMaximum = p0.getOnMaximum();
            String str4 = onMaximum == null ? "" : onMaximum;
            String onInformative = p0.getOnInformative();
            String str5 = onInformative == null ? "" : onInformative;
            String onOverBalance = p0.getOnOverBalance();
            return new AcquisitionInputFeedbackVO(str3, str, str2, str4, str5, onOverBalance == null ? "" : onOverBalance);
        }
        return AcquisitionInputFeedbackVO.INSTANCE.getDEFAULT();
    }
}
