package br.com.xpinc.acquisition.base.domain.mapper.error;

import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO;
import br.com.xpinc.acquisition.base.model.AcquisitionActionResponse;
import br.com.xpinc.acquisition.base.model.error.AcquisitionErrorLinkTextResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u001f\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/error/AcquisitionErrorLinkTextButtonMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/error/AcquisitionErrorLinkTextResponse;", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorLinkTextVO;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/base/model/error/AcquisitionErrorLinkTextResponse;)Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorLinkTextVO;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionErrorLinkTextButtonMapper implements IMapper<AcquisitionErrorLinkTextResponse, AcquisitionErrorLinkTextVO> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IMapper<AcquisitionActionResponse, AcquisitionActionVO> FlutterError;

    @Inject
    public AcquisitionErrorLinkTextButtonMapper(IMapper<AcquisitionActionResponse, AcquisitionActionVO> iMapper) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.FlutterError = iMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionErrorLinkTextVO map(AcquisitionErrorLinkTextResponse acquisitionErrorLinkTextResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionErrorLinkTextVO acquisitionErrorLinkTextVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionErrorLinkTextResponse);
        int i4 = IsEnabledMessage + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionErrorLinkTextVOIsEnabledMessageCompanion;
    }

    private AcquisitionErrorLinkTextVO IsEnabledMessageCompanion(AcquisitionErrorLinkTextResponse p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (p0 == null) {
            return null;
        }
        AcquisitionErrorLinkTextVO acquisitionErrorLinkTextVO = new AcquisitionErrorLinkTextVO(p0.getLabel(), this.FlutterError.map(p0.getAndroidAction()));
        int i4 = FlutterError + 33;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionErrorLinkTextVO;
    }
}
