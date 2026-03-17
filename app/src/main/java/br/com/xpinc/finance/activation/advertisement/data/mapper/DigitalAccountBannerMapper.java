package br.com.xpinc.finance.activation.advertisement.data.mapper;

import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountBanner;
import br.com.xpinc.finance.activation.service.model.BannerResponse;
import br.com.xpinc.finance.activation.service.model.BannerTypeResponse;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/data/mapper/DigitalAccountBannerMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/activation/service/model/BannerResponse;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner;", "<init>", "()V", "p0", "IsEnabledMessage", "(Lbr/com/xpinc/finance/activation/service/model/BannerResponse;)Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountBannerMapper implements IMapper<BannerResponse, DigitalAccountBanner> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    @Inject
    public DigitalAccountBannerMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ DigitalAccountBanner IsEnabledMessageCompanion(BannerResponse bannerResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountBanner digitalAccountBannerIsEnabledMessage = IsEnabledMessage(bannerResponse);
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountBannerIsEnabledMessage;
    }

    private static DigitalAccountBanner IsEnabledMessage(BannerResponse p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        switch (WhenMappings.$EnumSwitchMapping$0[p0.getBannerType().ordinal()]) {
            case 1:
                return DigitalAccountBanner.Feedback.Gone.INSTANCE;
            case 2:
                return DigitalAccountBanner.Feedback.AlreadyInAwaitingList.INSTANCE;
            case 3:
                return DigitalAccountBanner.Feedback.AlreadyActive.INSTANCE;
            case 4:
                DigitalAccountBanner.Feedback.Pending pending = DigitalAccountBanner.Feedback.Pending.INSTANCE;
                int i4 = ColorUtilsCompanion + 83;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return pending;
            case 5:
                return DigitalAccountBanner.Offer.Activation.INSTANCE;
            case 6:
                return DigitalAccountBanner.Offer.AwaitingList.INSTANCE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[BannerTypeResponse.values().length];
            try {
                iArr[BannerTypeResponse.Gone.ordinal()] = 1;
                int i = FlutterError + 59;
                IsEnabledMessage = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BannerTypeResponse.AlreadyInAwaitingList.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BannerTypeResponse.AlreadyActive.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BannerTypeResponse.Pending.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BannerTypeResponse.Activation.ordinal()] = 5;
                int i3 = IsEnabledMessage + 97;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BannerTypeResponse.OfferAwaitingList.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
