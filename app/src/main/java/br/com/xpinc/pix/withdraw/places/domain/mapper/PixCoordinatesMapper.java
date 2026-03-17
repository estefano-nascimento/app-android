package br.com.xpinc.pix.withdraw.places.domain.mapper;

import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.pix.pix_service.model.PixCoordinatesResponse;
import br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/domain/mapper/PixCoordinatesMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/pix/pix_service/model/PixCoordinatesResponse;", "Lbr/com/xpinc/pix/withdraw/places/domain/model/PixCoordinates;", "<init>", "()V", "p0", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/pix/pix_service/model/PixCoordinatesResponse;)Lbr/com/xpinc/pix/withdraw/places/domain/model/PixCoordinates;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixCoordinatesMapper implements IMapper<PixCoordinatesResponse, PixCoordinates> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    @Inject
    public PixCoordinatesMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* bridge */ /* synthetic */ PixCoordinates IsEnabledMessageCompanion(PixCoordinatesResponse pixCoordinatesResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        PixCoordinatesResponse pixCoordinatesResponse2 = pixCoordinatesResponse;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion2(pixCoordinatesResponse2);
        }
        IsEnabledMessageCompanion2(pixCoordinatesResponse2);
        throw null;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: avoid collision after fix types in other method */
    private static PixCoordinates IsEnabledMessageCompanion2(PixCoordinatesResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        PixCoordinates pixCoordinates = new PixCoordinates(p0.getLat(), p0.getLng());
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixCoordinates;
    }
}
