package br.com.xpinc.finance.activation.advertisement.data.repository;

import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountBanner;
import br.com.xpinc.finance.activation.service.model.BannerResponse;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountBannerRepository$shared$2$1 extends FunctionReferenceImpl implements Function1<BannerResponse, DigitalAccountBanner> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final DigitalAccountBanner ColorUtilsCompanion(BannerResponse bannerResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bannerResponse, "");
            return (DigitalAccountBanner) ((IMapper) this.receiver).IsEnabledMessageCompanion(bannerResponse);
        }
        Intrinsics.checkNotNullParameter(bannerResponse, "");
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ DigitalAccountBanner invoke(BannerResponse bannerResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        BannerResponse bannerResponse2 = bannerResponse;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(bannerResponse2);
        }
        ColorUtilsCompanion(bannerResponse2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    DigitalAccountBannerRepository$shared$2$1(Object obj) {
        super(1, obj, IMapper.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }
}
