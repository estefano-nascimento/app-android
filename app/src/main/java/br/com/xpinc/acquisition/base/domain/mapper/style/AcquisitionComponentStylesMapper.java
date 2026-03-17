package br.com.xpinc.acquisition.base.domain.mapper.style;

import br.com.xpinc.acquisition.base.model.AcquisitionComponentStyleResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentThemeType;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentStyleResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "<init>", "()V", "p0", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentStyleResponse;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionComponentStylesMapper implements IMapper<AcquisitionComponentStyleResponse, AcquisitionComponentStylesVO> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Inject
    public AcquisitionComponentStylesMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionComponentStylesVO map(AcquisitionComponentStyleResponse acquisitionComponentStyleResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVOIsEnabledMessage = IsEnabledMessage(acquisitionComponentStyleResponse);
        int i4 = FlutterError + 113;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionComponentStylesVOIsEnabledMessage;
    }

    public static AcquisitionComponentStylesVO IsEnabledMessage(AcquisitionComponentStyleResponse p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (p0 != null) {
            AcquisitionComponentThemeType.Companion companion = AcquisitionComponentThemeType.INSTANCE;
            return new AcquisitionComponentStylesVO(AcquisitionComponentThemeType.Companion.ColorUtilsCompanion(p0.getTheme()));
        }
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = AcquisitionComponentStylesVO.INSTANCE.getDEFAULT();
        int i4 = FlutterError + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionComponentStylesVO;
    }
}
