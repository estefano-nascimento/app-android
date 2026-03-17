package br.com.xpinc.acquisition.base.faq.domain;

import br.com.xpinc.acquisition.base.faq.data.model.AcquisitionFAQItemResponse;
import br.com.xpinc.acquisition.base.faq.presentation.model.AcquisitionFAQItemVO;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/faq/domain/AcquisitionFAQItemMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/faq/data/model/AcquisitionFAQItemResponse;", "Lbr/com/xpinc/acquisition/base/faq/presentation/model/AcquisitionFAQItemVO;", "<init>", "()V", "p0", "FlutterError", "(Lbr/com/xpinc/acquisition/base/faq/data/model/AcquisitionFAQItemResponse;)Lbr/com/xpinc/acquisition/base/faq/presentation/model/AcquisitionFAQItemVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionFAQItemMapper implements IMapper<AcquisitionFAQItemResponse, AcquisitionFAQItemVO> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    @Inject
    public AcquisitionFAQItemMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionFAQItemVO map(AcquisitionFAQItemResponse acquisitionFAQItemResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtils = i2 % 128;
        Object obj = null;
        AcquisitionFAQItemResponse acquisitionFAQItemResponse2 = acquisitionFAQItemResponse;
        if (i2 % 2 == 0) {
            FlutterError(acquisitionFAQItemResponse2);
            obj.hashCode();
            throw null;
        }
        AcquisitionFAQItemVO acquisitionFAQItemVOFlutterError = FlutterError(acquisitionFAQItemResponse2);
        int i3 = ColorUtils + 19;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return acquisitionFAQItemVOFlutterError;
        }
        throw null;
    }

    private static AcquisitionFAQItemVO FlutterError(AcquisitionFAQItemResponse p0) {
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(p0, "");
        String id = p0.getId();
        if (id == null) {
            id = "";
        }
        String title = p0.getTitle();
        if (title == null) {
            int i2 = FlutterError + 69;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            title = "";
        }
        String content = p0.getContent();
        if (content == null) {
            int i3 = FlutterError + 63;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        } else {
            str = content;
        }
        return new AcquisitionFAQItemVO(id, title, str);
    }
}
