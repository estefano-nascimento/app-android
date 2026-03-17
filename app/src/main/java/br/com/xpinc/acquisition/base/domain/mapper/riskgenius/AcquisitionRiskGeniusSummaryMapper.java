package br.com.xpinc.acquisition.base.domain.mapper.riskgenius;

import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/riskgenius/AcquisitionRiskGeniusSummaryMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;", "<init>", "()V", "p0", "FlutterError", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionRiskGeniusSummaryMapper implements IMapper<AcquisitionComponentResponse, AcquisitionRiskGeniusWidgetVO> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    @Inject
    public AcquisitionRiskGeniusSummaryMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionRiskGeniusWidgetVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionRiskGeniusWidgetVO acquisitionRiskGeniusWidgetVOFlutterError = FlutterError(acquisitionComponentResponse);
        if (i3 == 0) {
            int i4 = 30 / 0;
        }
        int i5 = ColorUtils + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionRiskGeniusWidgetVOFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO FlutterError(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            br.com.xpinc.acquisition.base.model.AcquisitionDataResponse r2 = r11.getData()
            if (r2 == 0) goto L35
            int r3 = br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusSummaryMapper.ColorUtils
            int r3 = r3 + 57
            int r4 = r3 % 128
            br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusSummaryMapper.IsEnabledMessage = r4
            int r3 = r3 % r0
            br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse r2 = r2.getRiskGeniusSummary()
            if (r2 == 0) goto L35
            int r3 = br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusSummaryMapper.IsEnabledMessage
            r4 = 13
            int r3 = r3 + r4
            int r5 = r3 % 128
            br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusSummaryMapper.ColorUtils = r5
            int r3 = r3 % r0
            if (r3 != 0) goto L30
            java.lang.String r2 = r2.getTicker()
            int r4 = r4 / 0
            goto L36
        L30:
            java.lang.String r2 = r2.getTicker()
            goto L36
        L35:
            r2 = 0
        L36:
            if (r2 != 0) goto L3a
            r4 = r1
            goto L3b
        L3a:
            r4 = r2
        L3b:
            br.com.xpinc.acquisition.base.model.AcquisitionDataResponse r1 = r11.getData()
            if (r1 == 0) goto L5b
            int r2 = br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusSummaryMapper.ColorUtils
            int r2 = r2 + 11
            int r3 = r2 % 128
            br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusSummaryMapper.IsEnabledMessage = r3
            int r2 = r2 % r0
            br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse r1 = r1.getRiskGeniusSummary()
            if (r1 == 0) goto L5b
            java.lang.Double r1 = r1.getRecommendationAmount()
            if (r1 == 0) goto L5b
            double r1 = r1.doubleValue()
            goto L6b
        L5b:
            int r1 = br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusSummaryMapper.IsEnabledMessage
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusSummaryMapper.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L69
            r1 = 3
            int r1 = r1 % 5
        L69:
            r1 = 0
        L6b:
            r5 = r1
            br.com.xpinc.acquisition.base.model.AcquisitionDataResponse r11 = r11.getData()
            if (r11 == 0) goto L8c
            br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse r11 = r11.getRiskGeniusSummary()
            if (r11 == 0) goto L8c
            int r1 = br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusSummaryMapper.IsEnabledMessage
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusSummaryMapper.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.Boolean r11 = r11.getShouldDisplayRetryOnError()
            if (r11 == 0) goto L8c
            boolean r11 = r11.booleanValue()
            goto L8d
        L8c:
            r11 = 1
        L8d:
            r7 = r11
            br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO r11 = new br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO
            r8 = 0
            r9 = 8
            r10 = 0
            r3 = r11
            r3.<init>(r4, r5, r7, r8, r9, r10)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusSummaryMapper.FlutterError(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse):br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO");
    }
}
