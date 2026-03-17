package br.com.xpinc.acquisition.base.domain.mapper.step;

import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.step.model.AcquisitionStepVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/step/AcquisitionStepMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "Lbr/com/xpinc/acquisition/components/step/model/AcquisitionStepVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;)V", "ColorUtils", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/components/step/model/AcquisitionStepVO;", "Lbr/com/xpinc/acquisition/base/domain/mapper/style/AcquisitionComponentStylesMapper;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionStepMapper implements IMapper<AcquisitionComponentResponse, AcquisitionStepVO> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AcquisitionComponentStylesMapper FlutterError;

    @Inject
    public AcquisitionStepMapper(AcquisitionComponentStylesMapper acquisitionComponentStylesMapper) {
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesMapper, "");
        this.FlutterError = acquisitionComponentStylesMapper;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ AcquisitionStepVO map(AcquisitionComponentResponse acquisitionComponentResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        AcquisitionComponentResponse acquisitionComponentResponse2 = acquisitionComponentResponse;
        if (i2 % 2 == 0) {
            return ColorUtils(acquisitionComponentResponse2);
        }
        ColorUtils(acquisitionComponentResponse2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072 A[PHI: r7
      0x0072: PHI (r7v45 br.com.xpinc.acquisition.base.model.step.CheckoutStepDataResponse) = 
      (r7v44 br.com.xpinc.acquisition.base.model.step.CheckoutStepDataResponse)
      (r7v47 br.com.xpinc.acquisition.base.model.step.CheckoutStepDataResponse)
     binds: [B:27:0x0070, B:24:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.acquisition.components.step.model.AcquisitionStepVO ColorUtils(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse r22) {
        /*
            Method dump skipped, instruction units count: 425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.step.AcquisitionStepMapper.ColorUtils(br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse):br.com.xpinc.acquisition.components.step.model.AcquisitionStepVO");
    }

    private static final Unit ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 45;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils();
        if (i3 != 0) {
            int i4 = 85 / 0;
        }
        return unitColorUtils;
    }
}
