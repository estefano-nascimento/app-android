package br.com.xpinc.acquisition.base.domain.mapper.inputvalue;

import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse;
import br.com.xpinc.acquisition.base.model.inputvalue.AcquisitionActionsOptionsResponse;
import br.com.xpinc.acquisition.base.model.inputvalue.AcquisitionCarouselOptionsResponse;
import br.com.xpinc.acquisition.base.model.inputvalue.AcquisitionInformativeNotificationResponse;
import br.com.xpinc.acquisition.commons.mapper.IListMapper;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputActionsOptionsVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputCarouselOptionsVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputFeedbackVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001Bi\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0001\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u0001\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\u0001\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\"\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\"\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\"\u0010\u001c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001d"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/inputvalue/AcquisitionInputValueMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "p0", "Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;", "p1", "Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInformativeNotificationResponse;", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;", "p2", "Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionCarouselOptionsResponse;", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputCarouselOptionsVO;", "p3", "Lbr/com/xpinc/acquisition/commons/mapper/IListMapper;", "Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionActionsOptionsResponse;", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputActionsOptionsVO;", "p4", "<init>", "(Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;Lbr/com/xpinc/acquisition/commons/mapper/IListMapper;)V", "FlutterError", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueVO;", "IsEnabledMessage", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "ColorUtils", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/commons/mapper/IListMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionInputValueMapper implements IMapper<AcquisitionComponentResponse, AcquisitionInputValueVO> {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IMapper<AcquisitionInformativeNotificationResponse, AcquisitionInputFeedbackVO> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IMapper<AcquisitionCarouselOptionsResponse, AcquisitionInputCarouselOptionsVO> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IListMapper<AcquisitionActionsOptionsResponse, AcquisitionInputActionsOptionsVO> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AcquisitionComponentStylesMapper FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IMapper<AcquisitionRulesResponse, AcquisitionInputValueRulesVO> ColorUtils;

    @Inject
    public AcquisitionInputValueMapper(AcquisitionComponentStylesMapper acquisitionComponentStylesMapper, IMapper<AcquisitionRulesResponse, AcquisitionInputValueRulesVO> iMapper, IMapper<AcquisitionInformativeNotificationResponse, AcquisitionInputFeedbackVO> iMapper2, IMapper<AcquisitionCarouselOptionsResponse, AcquisitionInputCarouselOptionsVO> iMapper3, IListMapper<AcquisitionActionsOptionsResponse, AcquisitionInputActionsOptionsVO> iListMapper) {
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesMapper, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iMapper2, "");
        Intrinsics.checkNotNullParameter(iMapper3, "");
        Intrinsics.checkNotNullParameter(iListMapper, "");
        this.FlutterError = acquisitionComponentStylesMapper;
        this.ColorUtils = iMapper;
        this.IsEnabledMessageCompanion = iMapper2;
        this.IsEnabledMessage = iMapper3;
        this.ColorUtilsCompanion = iListMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionInputValueVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        WakelockPlusApi = i2 % 128;
        AcquisitionComponentResponse acquisitionComponentResponse2 = acquisitionComponentResponse;
        if (i2 % 2 == 0) {
            return FlutterError(acquisitionComponentResponse2);
        }
        FlutterError(acquisitionComponentResponse2);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueVO FlutterError(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse r26) {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.inputvalue.AcquisitionInputValueMapper.FlutterError(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse):br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueVO");
    }
}
