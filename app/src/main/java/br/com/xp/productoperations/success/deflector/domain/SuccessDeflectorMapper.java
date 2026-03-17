package br.com.xp.productoperations.success.deflector.domain;

import br.com.xp.productoperations.success.deflector.domain.model.SuccessDeflectorVO;
import br.com.xp.productoperations.success.domain.model.SuccessViewInfo;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/domain/SuccessDeflectorMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;", "Lbr/com/xp/productoperations/success/deflector/domain/model/SuccessDeflectorVO;", "<init>", "()V", "p0", "ColorUtilsCompanion", "(Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;)Lbr/com/xp/productoperations/success/deflector/domain/model/SuccessDeflectorVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuccessDeflectorMapper implements IMapper<SuccessViewInfo, SuccessDeflectorVO> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    @Inject
    public SuccessDeflectorMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ SuccessDeflectorVO map(SuccessViewInfo successViewInfo) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SuccessDeflectorVO successDeflectorVOColorUtilsCompanion = ColorUtilsCompanion(successViewInfo);
        int i4 = FlutterError + 55;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return successDeflectorVOColorUtilsCompanion;
    }

    public static SuccessDeflectorVO ColorUtilsCompanion(SuccessViewInfo p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SuccessDeflectorVO successDeflectorVO = new SuccessDeflectorVO(p0.getAssetName(), p0.getMiddleValues());
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return successDeflectorVO;
    }
}
