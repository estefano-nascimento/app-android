package br.com.xpinc.acquisition.base.domain.mapper.screen;

import br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionDocumentViewResponse;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionScreenAnalyticsResponse;
import br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse;
import br.com.xpinc.acquisition.base.model.terms.TermsDataResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.documentview.model.AcquisitionDocumentViewVO;
import br.com.xpinc.acquisition.components.header.model.AcquisitionHeaderVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u008b\u0001\b\u0007\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0001\u0012\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0001\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u0001\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\u0001\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00100\u0001\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00130\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\"\u0010\u001d\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\"\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\"\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00100\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001aR\"\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00130\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001a"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/screen/AcquisitionScreenMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/acquisition/components/header/model/AcquisitionHeaderVO;", "p0", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "p1", "Lbr/com/xpinc/acquisition/base/model/AcquisitionDocumentViewResponse;", "Lbr/com/xpinc/acquisition/components/documentview/model/AcquisitionDocumentViewVO;", "p2", "Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusWidgetResponse;", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;", "p3", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "p4", "Lbr/com/xpinc/acquisition/base/model/terms/TermsDataResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO;", "p5", "<init>", "(Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "ColorUtils", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "ColorUtilsCompanion", "IsEnabledMessage", "FlutterError", "ToggleMessage", "ToggleMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionScreenMapper implements IMapper<AcquisitionConfigResponse, AcquisitionScreenVO> {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    private final IMapper<AcquisitionScreenAnalyticsResponse, AcquisitionScreenAnalyticsVO> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IMapper<AcquisitionComponentResponse, AcquisitionComponentVO> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IMapper<AcquisitionRiskGeniusWidgetResponse, AcquisitionRiskGeniusWidgetVO> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IMapper<AcquisitionDocumentViewResponse, AcquisitionDocumentViewVO> FlutterError;
    private final IMapper<AcquisitionConfigResponse, AcquisitionHeaderVO> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final IMapper<TermsDataResponse, AcquisitionTermsVO> ToggleMessageCompanion;

    @Inject
    public AcquisitionScreenMapper(IMapper<AcquisitionConfigResponse, AcquisitionHeaderVO> iMapper, IMapper<AcquisitionComponentResponse, AcquisitionComponentVO> iMapper2, IMapper<AcquisitionDocumentViewResponse, AcquisitionDocumentViewVO> iMapper3, IMapper<AcquisitionRiskGeniusWidgetResponse, AcquisitionRiskGeniusWidgetVO> iMapper4, IMapper<AcquisitionScreenAnalyticsResponse, AcquisitionScreenAnalyticsVO> iMapper5, IMapper<TermsDataResponse, AcquisitionTermsVO> iMapper6) {
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iMapper2, "");
        Intrinsics.checkNotNullParameter(iMapper3, "");
        Intrinsics.checkNotNullParameter(iMapper4, "");
        Intrinsics.checkNotNullParameter(iMapper5, "");
        Intrinsics.checkNotNullParameter(iMapper6, "");
        this.IsEnabledMessageCompanion = iMapper;
        this.IsEnabledMessage = iMapper2;
        this.FlutterError = iMapper3;
        this.ColorUtilsCompanion = iMapper4;
        this.ColorUtils = iMapper5;
        this.ToggleMessageCompanion = iMapper6;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionScreenVO map(AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        Messages_gKt = i2 % 128;
        AcquisitionConfigResponse acquisitionConfigResponse2 = acquisitionConfigResponse;
        if (i2 % 2 != 0) {
            return ColorUtils(acquisitionConfigResponse2);
        }
        ColorUtils(acquisitionConfigResponse2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO ColorUtils(br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse r13) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.screen.AcquisitionScreenMapper.ColorUtils(br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse):br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO");
    }
}
