package br.com.xpinc.acquisition.base.domain.mapper.riskgenius;

import br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/riskgenius/AcquisitionRiskGeniusWidgetMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusWidgetResponse;", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;", "<init>", "()V", "p0", "FlutterError", "(Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusWidgetResponse;)Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionRiskGeniusWidgetMapper implements IMapper<AcquisitionRiskGeniusWidgetResponse, AcquisitionRiskGeniusWidgetVO> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    @Inject
    public AcquisitionRiskGeniusWidgetMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionRiskGeniusWidgetVO map(AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse2 = acquisitionRiskGeniusWidgetResponse;
        if (i2 % 2 == 0) {
            return FlutterError(acquisitionRiskGeniusWidgetResponse2);
        }
        FlutterError(acquisitionRiskGeniusWidgetResponse2);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO FlutterError(br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusWidgetMapper.ColorUtils
            int r2 = r1 + 35
            int r3 = r2 % 128
            br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusWidgetMapper.IsEnabledMessage = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L15
            r2 = 12
            int r2 = r2 / 0
            if (r10 == 0) goto L2e
            goto L17
        L15:
            if (r10 == 0) goto L2e
        L17:
            int r3 = r3 + 89
            int r1 = r3 % 128
            br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusWidgetMapper.ColorUtils = r1
            int r3 = r3 % r0
            if (r3 != 0) goto L29
            java.lang.String r1 = r10.getTicker()
            r2 = 22
            int r2 = r2 / 0
            goto L36
        L29:
            java.lang.String r1 = r10.getTicker()
            goto L36
        L2e:
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusWidgetMapper.IsEnabledMessage = r2
            int r1 = r1 % r0
            r1 = 0
        L36:
            if (r1 != 0) goto L3a
            java.lang.String r1 = ""
        L3a:
            r3 = r1
            if (r10 == 0) goto L48
            java.lang.Double r1 = r10.getRecommendationAmount()
            if (r1 == 0) goto L48
            double r1 = r1.doubleValue()
            goto L4a
        L48:
            r1 = 0
        L4a:
            r4 = r1
            if (r10 == 0) goto L61
            int r1 = br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusWidgetMapper.ColorUtils
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusWidgetMapper.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.Boolean r10 = r10.getShouldDisplayRetryOnError()
            if (r10 == 0) goto L61
            boolean r10 = r10.booleanValue()
            goto L62
        L61:
            r10 = 1
        L62:
            r6 = r10
            br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO r10 = new br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO
            r7 = 0
            r8 = 8
            r9 = 0
            r2 = r10
            r2.<init>(r3, r4, r6, r7, r8, r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.riskgenius.AcquisitionRiskGeniusWidgetMapper.FlutterError(br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse):br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO");
    }
}
