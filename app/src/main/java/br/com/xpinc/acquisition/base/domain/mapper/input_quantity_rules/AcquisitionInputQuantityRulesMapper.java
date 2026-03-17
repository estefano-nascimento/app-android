package br.com.xpinc.acquisition.base.domain.mapper.input_quantity_rules;

import br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.inputquantity.model.AcquisitionInputQuantityRulesVO;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/input_quantity_rules/AcquisitionInputQuantityRulesMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO;", "<init>", "()V", "p0", "ColorUtils", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;)Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionInputQuantityRulesMapper implements IMapper<AcquisitionRulesResponse, AcquisitionInputQuantityRulesVO> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @Inject
    public AcquisitionInputQuantityRulesMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionInputQuantityRulesVO map(AcquisitionRulesResponse acquisitionRulesResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionInputQuantityRulesVO acquisitionInputQuantityRulesVOColorUtils = ColorUtils(acquisitionRulesResponse);
        if (i3 != 0) {
            int i4 = 27 / 0;
        }
        int i5 = ColorUtils + 65;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionInputQuantityRulesVOColorUtils;
        }
        throw null;
    }

    private static AcquisitionInputQuantityRulesVO ColorUtils(AcquisitionRulesResponse p0) {
        AcquisitionInputQuantityRulesVO acquisitionInputQuantityRulesVO;
        double d;
        double dDoubleValue;
        double dDoubleValue2;
        int i = 2 % 2;
        if (p0 != null) {
            Double unitPrice = p0.getUnitPrice();
            double dDoubleValue3 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            if (unitPrice != null) {
                int i2 = ColorUtils + 67;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    dDoubleValue2 = unitPrice.doubleValue();
                    int i3 = 44 / 0;
                } else {
                    dDoubleValue2 = unitPrice.doubleValue();
                }
                d = dDoubleValue2;
            } else {
                d = 0.0d;
            }
            Double minimumQuantity = p0.getMinimumQuantity();
            if (minimumQuantity != null) {
                int i4 = FlutterError + 115;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                dDoubleValue = minimumQuantity.doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
            Double maximumQuantity = p0.getMaximumQuantity();
            if (maximumQuantity != null) {
                int i6 = FlutterError + 55;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    maximumQuantity.doubleValue();
                    throw null;
                }
                dDoubleValue3 = maximumQuantity.doubleValue();
            }
            double d2 = dDoubleValue3;
            String maskFormatter = p0.getMaskFormatter();
            if (maskFormatter == null) {
                maskFormatter = "%.0f";
            }
            String str = maskFormatter;
            Double stepQuantity = p0.getStepQuantity();
            acquisitionInputQuantityRulesVO = new AcquisitionInputQuantityRulesVO(d, dDoubleValue, d2, str, stepQuantity != null ? stepQuantity.doubleValue() : 1.0d);
        } else {
            acquisitionInputQuantityRulesVO = AcquisitionInputQuantityRulesVO.INSTANCE.getDEFAULT();
        }
        int i7 = FlutterError + 97;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return acquisitionInputQuantityRulesVO;
    }
}
