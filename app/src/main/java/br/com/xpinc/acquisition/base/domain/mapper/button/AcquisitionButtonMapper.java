package br.com.xpinc.acquisition.base.domain.mapper.button;

import br.com.xpinc.acquisition.base.domain.mapper.action.AcquisitionActionMapper;
import br.com.xpinc.acquisition.base.domain.mapper.analytics.AcquisitionAnalyticsEcommerceMapper;
import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/button/AcquisitionButtonMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "p0", "Lbr/com/xpinc/acquisition/base/domain/mapper/action/AcquisitionActionMapper;", "p1", "Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/AcquisitionAnalyticsEcommerceMapper;", "p2", "<init>", "(Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/action/AcquisitionActionMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/AcquisitionAnalyticsEcommerceMapper;)V", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/base/domain/mapper/action/AcquisitionActionMapper;", "Lbr/com/xpinc/acquisition/base/domain/mapper/analytics/AcquisitionAnalyticsEcommerceMapper;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionButtonMapper implements IMapper<AcquisitionComponentResponse, AcquisitionButtonVO> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final AcquisitionActionMapper ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AcquisitionAnalyticsEcommerceMapper FlutterError;
    private final AcquisitionComponentStylesMapper IsEnabledMessageCompanion;

    @Inject
    public AcquisitionButtonMapper(AcquisitionComponentStylesMapper acquisitionComponentStylesMapper, AcquisitionActionMapper acquisitionActionMapper, AcquisitionAnalyticsEcommerceMapper acquisitionAnalyticsEcommerceMapper) {
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionActionMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEcommerceMapper, "");
        this.IsEnabledMessageCompanion = acquisitionComponentStylesMapper;
        this.ColorUtilsCompanion = acquisitionActionMapper;
        this.FlutterError = acquisitionAnalyticsEcommerceMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionButtonVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        AcquisitionComponentResponse acquisitionComponentResponse2 = acquisitionComponentResponse;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(acquisitionComponentResponse2);
        }
        IsEnabledMessage(acquisitionComponentResponse2);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO IsEnabledMessage(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse r13) {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.button.AcquisitionButtonMapper.IsEnabledMessage(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse):br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO");
    }
}
