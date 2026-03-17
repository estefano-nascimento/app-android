package br.com.xpinc.acquisition.base.domain.mapper.error;

import br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionToolbarResponse;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionScreenAnalyticsResponse;
import br.com.xpinc.acquisition.base.model.error.AcquisitionErrorLinkTextResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.toolbar.model.AcquisitionToolbarVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001Bc\b\u0007\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\"\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R$\u0010\u0014\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/error/AcquisitionErrorMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "p0", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "p1", "Lbr/com/xpinc/acquisition/base/model/AcquisitionToolbarResponse;", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;", "p2", "Lbr/com/xpinc/acquisition/base/model/error/AcquisitionErrorLinkTextResponse;", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorLinkTextVO;", "p3", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "FlutterError", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;)Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "ColorUtils", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "IsEnabledMessage", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionErrorMapper implements IMapper<AcquisitionConfigResponse, AcquisitionErrorVO> {
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IMapper<AcquisitionComponentResponse, AcquisitionComponentVO> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IMapper<AcquisitionToolbarResponse, AcquisitionToolbarVO> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IMapper<AcquisitionScreenAnalyticsResponse, AcquisitionScreenAnalyticsVO> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IMapper<AcquisitionErrorLinkTextResponse, AcquisitionErrorLinkTextVO> ColorUtils;

    @Inject
    public AcquisitionErrorMapper(IMapper<AcquisitionComponentResponse, AcquisitionComponentVO> iMapper, IMapper<AcquisitionScreenAnalyticsResponse, AcquisitionScreenAnalyticsVO> iMapper2, IMapper<AcquisitionToolbarResponse, AcquisitionToolbarVO> iMapper3, IMapper<AcquisitionErrorLinkTextResponse, AcquisitionErrorLinkTextVO> iMapper4) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iMapper2, "");
        Intrinsics.checkNotNullParameter(iMapper3, "");
        Intrinsics.checkNotNullParameter(iMapper4, "");
        this.FlutterError = iMapper;
        this.ColorUtilsCompanion = iMapper2;
        this.IsEnabledMessageCompanion = iMapper3;
        this.ColorUtils = iMapper4;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionErrorVO map(AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        ColorUtilsCompanion = i2 % 128;
        AcquisitionConfigResponse acquisitionConfigResponse2 = acquisitionConfigResponse;
        if (i2 % 2 != 0) {
            FlutterError(acquisitionConfigResponse2);
            throw null;
        }
        AcquisitionErrorVO acquisitionErrorVOFlutterError = FlutterError(acquisitionConfigResponse2);
        int i3 = Messages_gKt + 123;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return acquisitionErrorVOFlutterError;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO FlutterError(br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse r15) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.error.AcquisitionErrorMapper.FlutterError(br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse):br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO");
    }
}
