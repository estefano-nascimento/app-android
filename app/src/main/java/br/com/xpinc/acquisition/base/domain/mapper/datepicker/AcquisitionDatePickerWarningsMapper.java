package br.com.xpinc.acquisition.base.domain.mapper.datepicker;

import br.com.xpinc.acquisition.base.model.datepicker.AcquisitionDatePickerDataWarningResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.datepickerinput.model.AcquisitionDatePickerWarningVO;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/datepicker/AcquisitionDatePickerWarningsMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataWarningResponse;", "Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerWarningVO;", "<init>", "()V", "p0", "FlutterError", "(Lbr/com/xpinc/acquisition/base/model/datepicker/AcquisitionDatePickerDataWarningResponse;)Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerWarningVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionDatePickerWarningsMapper implements IMapper<AcquisitionDatePickerDataWarningResponse, AcquisitionDatePickerWarningVO> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    @Inject
    public AcquisitionDatePickerWarningsMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionDatePickerWarningVO map(AcquisitionDatePickerDataWarningResponse acquisitionDatePickerDataWarningResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionDatePickerWarningVO acquisitionDatePickerWarningVOFlutterError = FlutterError(acquisitionDatePickerDataWarningResponse);
        int i4 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionDatePickerWarningVOFlutterError;
    }

    public static AcquisitionDatePickerWarningVO FlutterError(AcquisitionDatePickerDataWarningResponse p0) {
        AcquisitionDatePickerWarningVO acquisitionDatePickerWarningVO;
        int i = 2 % 2;
        if (p0 != null) {
            int i2 = ColorUtilsCompanion + 95;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String title = p0.getTitle();
            String str = "";
            if (title == null) {
                int i4 = ColorUtilsCompanion + 125;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
                title = "";
            }
            String type = p0.getType();
            if (type == null) {
                int i5 = IsEnabledMessageCompanion + 1;
                int i6 = i5 % 128;
                ColorUtilsCompanion = i6;
                int i7 = i5 % 2;
                int i8 = i6 + 15;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
            } else {
                str = type;
            }
            acquisitionDatePickerWarningVO = new AcquisitionDatePickerWarningVO(str, title);
        } else {
            acquisitionDatePickerWarningVO = AcquisitionDatePickerWarningVO.INSTANCE.getDEFAULT();
        }
        int i10 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i10 % 128;
        int i11 = i10 % 2;
        return acquisitionDatePickerWarningVO;
    }
}
