package br.com.xpinc.acquisition.base.domain.mapper.bottomsheet;

import br.com.xpinc.acquisition.base.model.AcquisitionComponentStyleResponse;
import br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionTitleDescriptionStyleVO;
import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionTitleDescriptionVO;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/bottomsheet/AcquisitionTitleDescriptionMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionTitleDescriptionResponse;", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionVO;", "<init>", "()V", "p0", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionTitleDescriptionResponse;)Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionTitleDescriptionMapper implements IMapper<AcquisitionTitleDescriptionResponse, AcquisitionTitleDescriptionVO> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    @Inject
    public AcquisitionTitleDescriptionMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionTitleDescriptionVO map(AcquisitionTitleDescriptionResponse acquisitionTitleDescriptionResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionTitleDescriptionVO acquisitionTitleDescriptionVOColorUtilsCompanion = ColorUtilsCompanion(acquisitionTitleDescriptionResponse);
        if (i3 == 0) {
            int i4 = 12 / 0;
        }
        return acquisitionTitleDescriptionVOColorUtilsCompanion;
    }

    private static AcquisitionTitleDescriptionVO ColorUtilsCompanion(AcquisitionTitleDescriptionResponse p0) {
        String title;
        AcquisitionComponentStyleResponse styles;
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String theme = null;
        if (p0 != null) {
            int i5 = i3 + 97;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            title = p0.getTitle();
        } else {
            int i7 = i3 + 71;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            title = null;
        }
        if (title == null) {
            title = "";
        }
        String description = p0 != null ? p0.getDescription() : null;
        String str = description != null ? description : "";
        AcquisitionTitleDescriptionStyleVO.Companion companion = AcquisitionTitleDescriptionStyleVO.INSTANCE;
        if (p0 != null && (styles = p0.getStyles()) != null) {
            int i9 = ColorUtils + 3;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            theme = styles.getTheme();
        }
        return new AcquisitionTitleDescriptionVO(title, str, AcquisitionTitleDescriptionStyleVO.Companion.IsEnabledMessageCompanion(theme));
    }
}
