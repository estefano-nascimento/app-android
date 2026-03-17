package br.com.xpinc.mobile.commons.session.balanceprovider.data.repository;

import br.com.xpinc.mobile.commons.session.balanceprovider.data.service.BalanceProviderAPIService;
import br.com.xpinc.mobile.commons.session.balanceprovider.data.service.model.DigitalAccountBalanceResponse;
import br.com.xpinc.mobile.commons.session.balanceprovider.data.service.model.FutureEntriesBalanceResponse;
import io.ktor.client.request.BuildersKt;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/repository/BalanceRepository;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/repository/IBalanceRepository;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/service/BalanceProviderAPIService;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/service/BalanceProviderAPIService;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/service/model/DigitalAccountBalanceResponse;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/service/model/FutureEntriesBalanceResponse;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/service/BalanceProviderAPIService;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BalanceRepository implements IBalanceRepository {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final BalanceProviderAPIService ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~((~i4) | i5 | i3);
        int i8 = i4 | i5 | i3;
        int i9 = (~((~i5) | (~i3))) | i7;
        int i10 = i5 + i3 + i2 + (1512347918 * i) + (2033855975 * i6);
        int i11 = i10 * i10;
        int i12 = ((i5 * 1295388527) - 26148864) + (1295388527 * i3) + (2139102940 * i7) + (i8 * 1077932178) + (1077932178 * i9) + ((-1921646592) * i2) + (1114898432 * i) + (1668939776 * i6) + (346619904 * i11);
        int i13 = ((i5 * 1848112433) - 751391395) + (i3 * 1848112433) + (i7 * (-92)) + (i8 * 46) + (i9 * 46) + (i2 * 1848112479) + (i * (-818859470)) + (i6 * (-357164103)) + (i11 * 1740046336);
        return i12 + ((i13 * i13) * 1721171968) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public BalanceRepository(BalanceProviderAPIService balanceProviderAPIService) {
        Intrinsics.checkNotNullParameter(balanceProviderAPIService, "");
        this.ColorUtilsCompanion = balanceProviderAPIService;
    }

    private static final DigitalAccountBalanceResponse FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        DigitalAccountBalanceResponse digitalAccountBalanceResponse = (DigitalAccountBalanceResponse) function1.invoke(obj);
        int i4 = ColorUtils + 115;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountBalanceResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final DigitalAccountBalanceResponse IsEnabledMessageCompanion(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(response, "");
            return (DigitalAccountBalanceResponse) response.body;
        }
        Intrinsics.checkNotNullParameter(response, "");
        int i3 = 29 / 0;
        return (DigitalAccountBalanceResponse) response.body;
    }

    @Override // br.com.xpinc.mobile.commons.session.balanceprovider.data.repository.IBalanceRepository
    public final Single<DigitalAccountBalanceResponse> IsEnabledMessage() {
        int i = 2 % 2;
        Single<Response<DigitalAccountBalanceResponse>> singleIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.data.repository.BalanceRepository$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountBalanceResponse digitalAccountBalanceResponseIsEnabledMessage = BalanceRepository.IsEnabledMessage((Response) obj);
                int i5 = IsEnabledMessage + 101;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return digitalAccountBalanceResponseIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.data.repository.BalanceRepository$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 19;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountBalanceResponse digitalAccountBalanceResponseIsEnabledMessageCompanion = BalanceRepository.IsEnabledMessageCompanion(function1, obj);
                if (i4 != 0) {
                    int i5 = 38 / 0;
                }
                return digitalAccountBalanceResponseIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        Single<Response<FutureEntriesBalanceResponse>> singleFlutterError = ((BalanceRepository) objArr[0]).ColorUtilsCompanion.FlutterError();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.data.repository.BalanceRepository$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 105;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FutureEntriesBalanceResponse futureEntriesBalanceResponseFlutterError = BalanceRepository.FlutterError((Response) obj);
                if (i4 == 0) {
                    int i5 = 74 / 0;
                }
                int i6 = FlutterError + 13;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return futureEntriesBalanceResponseFlutterError;
            }
        };
        SingleSource map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.data.repository.BalanceRepository$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 31;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FutureEntriesBalanceResponse futureEntriesBalanceResponseColorUtilsCompanion = BalanceRepository.ColorUtilsCompanion(function1, obj);
                int i5 = IsEnabledMessage + 43;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return futureEntriesBalanceResponseColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 21 / 0;
        }
        return map;
    }

    private static final FutureEntriesBalanceResponse IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (FutureEntriesBalanceResponse) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Response response = (Response) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(response, "");
            return (FutureEntriesBalanceResponse) response.body;
        }
        Intrinsics.checkNotNullParameter(response, "");
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.session.balanceprovider.data.repository.IBalanceRepository
    public final Single<FutureEntriesBalanceResponse> IsEnabledMessageCompanion() {
        Object[] objArr = {this};
        return (Single) ColorUtils(BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), -653309143, BuildersKt.IsEnabledMessage(), 653309143, objArr, BuildersKt.IsEnabledMessage());
    }

    private static final FutureEntriesBalanceResponse ColorUtils(Response response) {
        Object[] objArr = {response};
        return (FutureEntriesBalanceResponse) ColorUtils(BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), -1948689923, BuildersKt.IsEnabledMessage(), 1948689924, objArr, BuildersKt.IsEnabledMessage());
    }

    public static /* synthetic */ FutureEntriesBalanceResponse FlutterError(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = {response};
            return (FutureEntriesBalanceResponse) ColorUtils(BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), -1948689923, BuildersKt.IsEnabledMessage(), 1948689924, objArr, BuildersKt.IsEnabledMessage());
        }
        int iIsEnabledMessage = BuildersKt.IsEnabledMessage();
        throw null;
    }

    public static /* synthetic */ FutureEntriesBalanceResponse ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FutureEntriesBalanceResponse futureEntriesBalanceResponseIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = ColorUtilsCompanion + 107;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return futureEntriesBalanceResponseIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ DigitalAccountBalanceResponse IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountBalanceResponse digitalAccountBalanceResponseFlutterError = FlutterError(function1, obj);
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        int i5 = ColorUtils + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return digitalAccountBalanceResponseFlutterError;
    }

    public static /* synthetic */ DigitalAccountBalanceResponse IsEnabledMessage(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountBalanceResponse digitalAccountBalanceResponseIsEnabledMessageCompanion = IsEnabledMessageCompanion(response);
        int i4 = ColorUtilsCompanion + 85;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountBalanceResponseIsEnabledMessageCompanion;
    }
}
