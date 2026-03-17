package br.com.xpinc.acquisition.base.domain.mapper.feedback;

import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentStyleResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionDataResponse;
import br.com.xpinc.acquisition.base.model.feedback.AcquisitionFeedbackDataResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.feedback.model.AcquisitionFeedbackStyleVO;
import br.com.xpinc.acquisition.components.feedback.model.AcquisitionFeedbackVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/feedback/AcquisitionFeedbackMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackVO;", "<init>", "()V", "p0", "FlutterError", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionFeedbackMapper implements IMapper<AcquisitionComponentResponse, AcquisitionFeedbackVO> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @Inject
    public AcquisitionFeedbackMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionFeedbackVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFeedbackVO acquisitionFeedbackVOFlutterError = FlutterError(acquisitionComponentResponse);
        int i4 = ColorUtils + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionFeedbackVOFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AcquisitionFeedbackVO FlutterError(AcquisitionComponentResponse p0) {
        String str;
        String str2;
        String androidFormId;
        String str3;
        AcquisitionFeedbackDataResponse feedback;
        AcquisitionFeedbackDataResponse feedback2;
        AcquisitionFeedbackDataResponse feedback3;
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        String category = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.getUniqueId();
            category.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        String uniqueId = p0.getUniqueId();
        if (uniqueId == null) {
            int i3 = FlutterError + 93;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            str = "";
        } else {
            str = uniqueId;
        }
        AcquisitionFeedbackStyleVO.Companion companion = AcquisitionFeedbackStyleVO.INSTANCE;
        AcquisitionComponentStyleResponse style = p0.getStyle();
        AcquisitionFeedbackStyleVO acquisitionFeedbackStyleVOFlutterError = AcquisitionFeedbackStyleVO.Companion.FlutterError(style != null ? style.getTheme() : null);
        AcquisitionDataResponse data = p0.getData();
        String title = (data == null || (feedback3 = data.getFeedback()) == null) ? null : feedback3.getTitle();
        if (title == null) {
            int i5 = FlutterError + 101;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str2 = "";
        } else {
            str2 = title;
        }
        AcquisitionDataResponse data2 = p0.getData();
        if (data2 == null || (feedback2 = data2.getFeedback()) == null) {
            androidFormId = null;
        } else {
            int i7 = FlutterError + 111;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            androidFormId = feedback2.getAndroidFormId();
        }
        if (androidFormId == null) {
            int i9 = ColorUtils + 99;
            FlutterError = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 54 / 0;
            }
            str3 = "";
        } else {
            str3 = androidFormId;
        }
        AcquisitionDataResponse data3 = p0.getData();
        if (data3 != null && (feedback = data3.getFeedback()) != null) {
            int i11 = FlutterError + 103;
            ColorUtils = i11 % 128;
            if (i11 % 2 != 0) {
                feedback.getCategory();
                category.hashCode();
                throw null;
            }
            category = feedback.getCategory();
        }
        return new AcquisitionFeedbackVO(str, acquisitionFeedbackStyleVOFlutterError, str2, str3, category == null ? "" : category);
    }
}
