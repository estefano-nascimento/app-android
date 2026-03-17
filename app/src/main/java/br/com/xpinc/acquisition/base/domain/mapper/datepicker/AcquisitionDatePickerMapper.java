package br.com.xpinc.acquisition.base.domain.mapper.datepicker;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.base.domain.mapper.action.AcquisitionActionMapper;
import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEcommerceResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.datepickerinput.model.AcquisitionDatePickerVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B7\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\"\u0010\u0014\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/datepicker/AcquisitionDatePickerMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "p0", "Lbr/com/xpinc/acquisition/base/domain/mapper/action/AcquisitionActionMapper;", "p1", "Lbr/com/xpinc/acquisition/base/domain/mapper/datepicker/AcquisitionDatePickerWarningsMapper;", "p2", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsEcommerceResponse;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "p3", "<init>", "(Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/action/AcquisitionActionMapper;Lbr/com/xpinc/acquisition/base/domain/mapper/datepicker/AcquisitionDatePickerWarningsMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerVO;", "IsEnabledMessage", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "ColorUtilsCompanion", "FlutterError", "Lbr/com/xpinc/acquisition/base/domain/mapper/action/AcquisitionActionMapper;", "Lbr/com/xpinc/acquisition/base/domain/mapper/datepicker/AcquisitionDatePickerWarningsMapper;", "ColorUtils", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionDatePickerMapper implements IMapper<AcquisitionComponentResponse, AcquisitionDatePickerVO> {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IMapper<AcquisitionAnalyticsEcommerceResponse, AcquisitionAnalyticsEventVO> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AcquisitionActionMapper IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AcquisitionComponentStylesMapper ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AcquisitionDatePickerWarningsMapper ColorUtils;

    @Inject
    public AcquisitionDatePickerMapper(AcquisitionComponentStylesMapper acquisitionComponentStylesMapper, AcquisitionActionMapper acquisitionActionMapper, AcquisitionDatePickerWarningsMapper acquisitionDatePickerWarningsMapper, IMapper<AcquisitionAnalyticsEcommerceResponse, AcquisitionAnalyticsEventVO> iMapper) {
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionActionMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionDatePickerWarningsMapper, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.ColorUtilsCompanion = acquisitionComponentStylesMapper;
        this.IsEnabledMessage = acquisitionActionMapper;
        this.ColorUtils = acquisitionDatePickerWarningsMapper;
        this.FlutterError = iMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionDatePickerVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionDatePickerVO acquisitionDatePickerVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionComponentResponse);
        int i4 = ColorUtilsCompanion + 77;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionDatePickerVOIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.acquisition.components.datepickerinput.model.AcquisitionDatePickerVO IsEnabledMessageCompanion(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse r15) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.datepicker.AcquisitionDatePickerMapper.IsEnabledMessageCompanion(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse):br.com.xpinc.acquisition.components.datepickerinput.model.AcquisitionDatePickerVO");
    }
}
