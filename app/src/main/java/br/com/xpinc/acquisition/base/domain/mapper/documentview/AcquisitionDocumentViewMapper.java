package br.com.xpinc.acquisition.base.domain.mapper.documentview;

import br.com.xpinc.acquisition.base.model.AcquisitionDocumentViewResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.documentview.model.AcquisitionDocumentViewVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/documentview/AcquisitionDocumentViewMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionDocumentViewResponse;", "Lbr/com/xpinc/acquisition/components/documentview/model/AcquisitionDocumentViewVO;", "<init>", "()V", "p0", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionDocumentViewResponse;)Lbr/com/xpinc/acquisition/components/documentview/model/AcquisitionDocumentViewVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionDocumentViewMapper implements IMapper<AcquisitionDocumentViewResponse, AcquisitionDocumentViewVO> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Inject
    public AcquisitionDocumentViewMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionDocumentViewVO map(AcquisitionDocumentViewResponse acquisitionDocumentViewResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        AcquisitionDocumentViewResponse acquisitionDocumentViewResponse2 = acquisitionDocumentViewResponse;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(acquisitionDocumentViewResponse2);
            throw null;
        }
        AcquisitionDocumentViewVO acquisitionDocumentViewVOColorUtilsCompanion = ColorUtilsCompanion(acquisitionDocumentViewResponse2);
        int i3 = FlutterError + 87;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionDocumentViewVOColorUtilsCompanion;
    }

    private static AcquisitionDocumentViewVO ColorUtilsCompanion(AcquisitionDocumentViewResponse p0) {
        int i = 2 % 2;
        AcquisitionDocumentViewType.Companion companion = AcquisitionDocumentViewType.INSTANCE;
        String content = null;
        String type = p0 != null ? p0.getType() : null;
        if (type == null) {
            int i2 = FlutterError;
            int i3 = i2 + 59;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 73;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            type = "";
        }
        AcquisitionDocumentViewType acquisitionDocumentViewTypeColorUtilsCompanion = AcquisitionDocumentViewType.Companion.ColorUtilsCompanion(type);
        if (p0 != null) {
            int i7 = IsEnabledMessage + 107;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                content = p0.getContent();
                int i8 = 0 / 0;
            } else {
                content = p0.getContent();
            }
        }
        return new AcquisitionDocumentViewVO(acquisitionDocumentViewTypeColorUtilsCompanion, content != null ? content : "");
    }
}
