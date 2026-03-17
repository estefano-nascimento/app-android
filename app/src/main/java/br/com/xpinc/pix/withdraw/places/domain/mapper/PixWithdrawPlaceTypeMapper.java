package br.com.xpinc.pix.withdraw.places.domain.mapper;

import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.pix.pix_service.model.PixPlaceTypeResponse;
import br.com.xpinc.pix.withdraw.places.domain.model.PixPlaceType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/domain/mapper/PixWithdrawPlaceTypeMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/pix/pix_service/model/PixPlaceTypeResponse;", "Lbr/com/xpinc/pix/withdraw/places/domain/model/PixPlaceType;", "<init>", "()V", "p0", "ColorUtilsCompanion", "(Lbr/com/xpinc/pix/pix_service/model/PixPlaceTypeResponse;)Lbr/com/xpinc/pix/withdraw/places/domain/model/PixPlaceType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawPlaceTypeMapper implements IMapper<PixPlaceTypeResponse, PixPlaceType> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Inject
    public PixWithdrawPlaceTypeMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ PixPlaceType IsEnabledMessageCompanion(PixPlaceTypeResponse pixPlaceTypeResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixPlaceType pixPlaceTypeColorUtilsCompanion = ColorUtilsCompanion(pixPlaceTypeResponse);
        int i4 = IsEnabledMessage + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return pixPlaceTypeColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PixPlaceType ColorUtilsCompanion(PixPlaceTypeResponse p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        if (i4 == 1) {
            PixPlaceType pixPlaceType = PixPlaceType.Change;
            int i5 = FlutterError + 85;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return pixPlaceType;
        }
        int i7 = FlutterError + 99;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        if (i4 == 2) {
            return PixPlaceType.Withdraw;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[PixPlaceTypeResponse.values().length];
            try {
                iArr[PixPlaceTypeResponse.Change.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PixPlaceTypeResponse.Withdraw.ordinal()] = 2;
                int i = FlutterError + 113;
                ColorUtilsCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = FlutterError + 3;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 95 / 0;
            }
        }
    }
}
