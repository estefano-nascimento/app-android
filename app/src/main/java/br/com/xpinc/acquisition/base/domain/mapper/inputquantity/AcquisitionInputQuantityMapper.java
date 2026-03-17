package br.com.xpinc.acquisition.base.domain.mapper.inputquantity;

import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.inputquantity.model.AcquisitionInputQuantityRulesVO;
import br.com.xpinc.acquisition.components.inputquantity.model.AcquisitionInputQuantityVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0001¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\"\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/inputquantity/AcquisitionInputQuantityMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "p0", "Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO;", "p1", "<init>", "(Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "FlutterError", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityVO;", "ColorUtils", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionInputQuantityMapper implements IMapper<AcquisitionComponentResponse, AcquisitionInputQuantityVO> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AcquisitionComponentStylesMapper ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IMapper<AcquisitionRulesResponse, AcquisitionInputQuantityRulesVO> FlutterError;

    @Inject
    public AcquisitionInputQuantityMapper(AcquisitionComponentStylesMapper acquisitionComponentStylesMapper, IMapper<AcquisitionRulesResponse, AcquisitionInputQuantityRulesVO> iMapper) {
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesMapper, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.ColorUtilsCompanion = acquisitionComponentStylesMapper;
        this.FlutterError = iMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionInputQuantityVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i2 % 128;
        AcquisitionComponentResponse acquisitionComponentResponse2 = acquisitionComponentResponse;
        if (i2 % 2 == 0) {
            FlutterError(acquisitionComponentResponse2);
            throw null;
        }
        AcquisitionInputQuantityVO acquisitionInputQuantityVOFlutterError = FlutterError(acquisitionComponentResponse2);
        int i3 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionInputQuantityVOFlutterError;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.acquisition.components.inputquantity.model.AcquisitionInputQuantityVO FlutterError(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse r13) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.inputquantity.AcquisitionInputQuantityMapper.FlutterError(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse):br.com.xpinc.acquisition.components.inputquantity.model.AcquisitionInputQuantityVO");
    }
}
