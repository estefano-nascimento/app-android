package br.com.xpinc.treasury.offer.data;

import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/treasury/offer/data/TreasuryOfferRepositoryImpl;", "Lbr/com/xpinc/treasury/offer/data/TreasuryOfferRepository;", "Lbr/com/xpinc/treasury/offer/data/TreasuryOfferService;", "p0", "<init>", "(Lbr/com/xpinc/treasury/offer/data/TreasuryOfferService;)V", "Lio/reactivex/Single;", "", "FlutterError", "()Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/treasury/offer/data/TreasuryOfferService;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryOfferRepositoryImpl implements TreasuryOfferRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TreasuryOfferService IsEnabledMessage;

    @Inject
    public TreasuryOfferRepositoryImpl(TreasuryOfferService treasuryOfferService) {
        Intrinsics.checkNotNullParameter(treasuryOfferService, "");
        this.IsEnabledMessage = treasuryOfferService;
    }

    private static final Boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Boolean) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.treasury.offer.data.TreasuryOfferRepository
    public final Single<Boolean> FlutterError() {
        int i = 2 % 2;
        Single<Response<ResponseBody>> singleColorUtils = this.IsEnabledMessage.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.treasury.offer.data.TreasuryOfferRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 107;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                Response response = (Response) obj;
                if (i3 % 2 != 0) {
                    TreasuryOfferRepositoryImpl.IsEnabledMessageCompanion(response);
                    obj2.hashCode();
                    throw null;
                }
                Boolean boolIsEnabledMessageCompanion = TreasuryOfferRepositoryImpl.IsEnabledMessageCompanion(response);
                int i4 = ColorUtilsCompanion + 25;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return boolIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.treasury.offer.data.TreasuryOfferRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolColorUtils = TreasuryOfferRepositoryImpl.ColorUtils(function1, obj);
                int i5 = ColorUtils + 27;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return boolColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    private static final Boolean ColorUtils(Response response) {
        Boolean boolValueOf;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(response, "");
            boolValueOf = Boolean.valueOf(response.rawResponse.isSuccessful());
            int i3 = 17 / 0;
        } else {
            Intrinsics.checkNotNullParameter(response, "");
            boolValueOf = Boolean.valueOf(response.rawResponse.isSuccessful());
        }
        int i4 = IsEnabledMessage + 59;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return boolValueOf;
    }

    public static /* synthetic */ Boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(function1, obj);
        }
        ColorUtilsCompanion(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtils = ColorUtils(response);
        if (i3 != 0) {
            int i4 = 40 / 0;
        }
        int i5 = IsEnabledMessage + 11;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return boolColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
