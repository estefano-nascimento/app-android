package br.com.xpinc.acquisition.base.domain.mapper.input_value_rules;

import br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/input_value_rules/AcquisitionInputValueRulesMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;", "<init>", "()V", "p0", "FlutterError", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;)Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionInputValueRulesMapper implements IMapper<AcquisitionRulesResponse, AcquisitionInputValueRulesVO> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Inject
    public AcquisitionInputValueRulesMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionInputValueRulesVO map(AcquisitionRulesResponse acquisitionRulesResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        AcquisitionRulesResponse acquisitionRulesResponse2 = acquisitionRulesResponse;
        if (i2 % 2 == 0) {
            return FlutterError(acquisitionRulesResponse2);
        }
        FlutterError(acquisitionRulesResponse2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static AcquisitionInputValueRulesVO FlutterError(AcquisitionRulesResponse p0) {
        double dDoubleValue;
        double dDoubleValue2;
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (p0 == null) {
            return AcquisitionInputValueRulesVO.INSTANCE.getDEFAULT();
        }
        Double unitPrice = p0.getUnitPrice();
        double dDoubleValue3 = unitPrice != null ? unitPrice.doubleValue() : 1.0d;
        Double minimumValue = p0.getMinimumValue();
        double dDoubleValue4 = minimumValue != null ? minimumValue.doubleValue() : 0.0d;
        Double maximumValue = p0.getMaximumValue();
        if (maximumValue != null) {
            int i3 = FlutterError + 11;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                maximumValue.doubleValue();
                obj.hashCode();
                throw null;
            }
            dDoubleValue = maximumValue.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        Double minimumValueDiscounted = p0.getMinimumValueDiscounted();
        double dDoubleValue5 = minimumValueDiscounted != null ? minimumValueDiscounted.doubleValue() : 0.0d;
        Double minimumQuantity = p0.getMinimumQuantity();
        if (minimumQuantity != null) {
            int i4 = FlutterError + 125;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            dDoubleValue2 = minimumQuantity.doubleValue();
        } else {
            dDoubleValue2 = 0.0d;
        }
        Double maximumQuantity = p0.getMaximumQuantity();
        double dDoubleValue6 = maximumQuantity != null ? maximumQuantity.doubleValue() : 0.0d;
        Double balance = p0.getBalance();
        String maskFormatter = p0.getMaskFormatter();
        if (maskFormatter == null) {
            maskFormatter = "%.0f";
        }
        String str = maskFormatter;
        Double stepQuantity = p0.getStepQuantity();
        return new AcquisitionInputValueRulesVO(dDoubleValue3, dDoubleValue4, dDoubleValue, dDoubleValue5, dDoubleValue2, dDoubleValue6, balance, str, stepQuantity != null ? stepQuantity.doubleValue() : 1.0d);
    }
}
