package br.com.xpinc.pix.withdraw.search.domain.mapper;

import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.pix.pix_service.model.PixWithdrawCityResponse;
import br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawCity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/withdraw/search/domain/mapper/PixWithdrawCityMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawCityResponse;", "Lbr/com/xpinc/pix/withdraw/search/domain/model/PixWithdrawCity;", "<init>", "()V", "p0", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/pix/pix_service/model/PixWithdrawCityResponse;)Lbr/com/xpinc/pix/withdraw/search/domain/model/PixWithdrawCity;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawCityMapper implements IMapper<PixWithdrawCityResponse, PixWithdrawCity> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    @Inject
    public PixWithdrawCityMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* bridge */ /* synthetic */ PixWithdrawCity IsEnabledMessageCompanion(PixWithdrawCityResponse pixWithdrawCityResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        PixWithdrawCityResponse pixWithdrawCityResponse2 = pixWithdrawCityResponse;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion2(pixWithdrawCityResponse2);
            throw null;
        }
        PixWithdrawCity pixWithdrawCityIsEnabledMessageCompanion2 = IsEnabledMessageCompanion2(pixWithdrawCityResponse2);
        int i3 = ColorUtils + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return pixWithdrawCityIsEnabledMessageCompanion2;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: avoid collision after fix types in other method */
    private static PixWithdrawCity IsEnabledMessageCompanion2(PixWithdrawCityResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        PixWithdrawCity pixWithdrawCity = new PixWithdrawCity(p0.getId(), p0.getName());
        int i2 = FlutterError + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawCity;
    }
}
