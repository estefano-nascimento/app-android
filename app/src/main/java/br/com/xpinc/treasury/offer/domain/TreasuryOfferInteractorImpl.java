package br.com.xpinc.treasury.offer.domain;

import br.com.xpinc.treasury.offer.data.TreasuryOfferRepository;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/treasury/offer/domain/TreasuryOfferInteractorImpl;", "Lbr/com/xpinc/treasury/offer/domain/TreasuryOfferInteractor;", "Lbr/com/xpinc/treasury/offer/data/TreasuryOfferRepository;", "p0", "<init>", "(Lbr/com/xpinc/treasury/offer/data/TreasuryOfferRepository;)V", "Lio/reactivex/Single;", "", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/treasury/offer/data/TreasuryOfferRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryOfferInteractorImpl implements TreasuryOfferInteractor {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final TreasuryOfferRepository ColorUtils;

    @Inject
    public TreasuryOfferInteractorImpl(TreasuryOfferRepository treasuryOfferRepository) {
        Intrinsics.checkNotNullParameter(treasuryOfferRepository, "");
        this.ColorUtils = treasuryOfferRepository;
    }

    @Override // br.com.xpinc.treasury.offer.domain.TreasuryOfferInteractor
    public final Single<Boolean> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils.FlutterError();
        }
        this.ColorUtils.FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
