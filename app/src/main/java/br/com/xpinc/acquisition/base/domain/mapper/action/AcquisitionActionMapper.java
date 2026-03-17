package br.com.xpinc.acquisition.base.domain.mapper.action;

import br.com.xpinc.acquisition.base.domain.mapper.requestbody.AcquisitionRequestBodyMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionActionResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentActionType;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/action/AcquisitionActionMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/requestbody/AcquisitionRequestBodyMapper;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/base/domain/mapper/requestbody/AcquisitionRequestBodyMapper;)V", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/base/domain/mapper/requestbody/AcquisitionRequestBodyMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionActionMapper implements IMapper<AcquisitionActionResponse, AcquisitionActionVO> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final AcquisitionRequestBodyMapper IsEnabledMessageCompanion;

    @Inject
    public AcquisitionActionMapper(AcquisitionRequestBodyMapper acquisitionRequestBodyMapper) {
        Intrinsics.checkNotNullParameter(acquisitionRequestBodyMapper, "");
        this.IsEnabledMessageCompanion = acquisitionRequestBodyMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionActionVO map(AcquisitionActionResponse acquisitionActionResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        AcquisitionActionResponse acquisitionActionResponse2 = acquisitionActionResponse;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(acquisitionActionResponse2);
        }
        IsEnabledMessage(acquisitionActionResponse2);
        throw null;
    }

    public final AcquisitionActionVO IsEnabledMessage(AcquisitionActionResponse p0) {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 != null) {
            AcquisitionComponentActionType.Companion companion = AcquisitionComponentActionType.INSTANCE;
            AcquisitionComponentActionType acquisitionComponentActionTypeColorUtilsCompanion = AcquisitionComponentActionType.Companion.ColorUtilsCompanion(p0.getType());
            String path = p0.getPath();
            if (path == null) {
                int i3 = FlutterError + 123;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                str = "";
            } else {
                str = path;
            }
            String nextScreenType = p0.getNextScreenType();
            return new AcquisitionActionVO(acquisitionComponentActionTypeColorUtilsCompanion, str, nextScreenType == null ? "" : nextScreenType, p0.getNextScreenTitle(), AcquisitionRequestBodyMapper.ColorUtils(p0.getBody()), p0.getClearStack(), "");
        }
        return AcquisitionActionVO.INSTANCE.getDEFAULT();
    }
}
