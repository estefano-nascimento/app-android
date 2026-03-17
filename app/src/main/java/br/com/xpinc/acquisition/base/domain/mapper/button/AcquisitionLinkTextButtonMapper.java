package br.com.xpinc.acquisition.base.domain.mapper.button;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsVO;
import br.com.xpinc.acquisition.base.model.button.AcquisitionLinkTextButtonDataResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO;
import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentActionType;
import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentButtonType;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/button/AcquisitionLinkTextButtonMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/button/AcquisitionLinkTextButtonDataResponse;", "Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;", "<init>", "()V", "p0", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/base/model/button/AcquisitionLinkTextButtonDataResponse;)Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionLinkTextButtonMapper implements IMapper<AcquisitionLinkTextButtonDataResponse, AcquisitionButtonVO> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Inject
    public AcquisitionLinkTextButtonMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionButtonVO map(AcquisitionLinkTextButtonDataResponse acquisitionLinkTextButtonDataResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionButtonVO acquisitionButtonVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionLinkTextButtonDataResponse);
        if (i3 != 0) {
            int i4 = 8 / 0;
        }
        return acquisitionButtonVOIsEnabledMessageCompanion;
    }

    private static AcquisitionButtonVO IsEnabledMessageCompanion(AcquisitionLinkTextButtonDataResponse p0) {
        String title;
        String str;
        String str2;
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String action = null;
        if (p0 != null) {
            int i5 = i3 + 27;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                title = p0.getTitle();
                int i6 = 79 / 0;
            } else {
                title = p0.getTitle();
            }
        } else {
            title = null;
        }
        if (title == null) {
            int i7 = FlutterError + 13;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str = "";
        } else {
            str = title;
        }
        AcquisitionComponentButtonType acquisitionComponentButtonType = AcquisitionComponentButtonType.LINK_TEXT;
        AcquisitionComponentActionType acquisitionComponentActionType = AcquisitionComponentActionType.DEEPLINK;
        if (p0 != null) {
            int i9 = IsEnabledMessage + 111;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            action = p0.getAction();
        }
        if (action == null) {
            int i11 = FlutterError + 33;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            str2 = "";
        } else {
            str2 = action;
        }
        return new AcquisitionButtonVO("", AcquisitionComponentStylesVO.INSTANCE.getDEFAULT(), acquisitionComponentButtonType, new AcquisitionActionVO(acquisitionComponentActionType, str2, "", null, null, false, "", 8, null), str, true, false, AcquisitionAnalyticsVO.INSTANCE.getDEFAULT());
    }
}
