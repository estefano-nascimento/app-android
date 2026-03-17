package br.com.xpinc.stock.analysis.assetlist.data;

import br.com.xpinc.stock.exchange.data.model.QuoteSnapshotResponse;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.service.ExchangeQuoteService;
import br.com.xpinc.stock.exchange.data.service.ExchangeSecurityListService;
import com.tencent.could.component.common.ai.log.AiLogConfig;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.List;
import java.util.concurrent.TimeoutException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ)\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\b0\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/data/StockAssetsListRepositoryImpl;", "Lbr/com/xpinc/stock/analysis/assetlist/data/StockAssetsListRepository;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;", "p0", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;", "p1", "<init>", "(Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;)V", "", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/data/model/QuoteSnapshotResponse;", "FlutterError", "(Ljava/util/List;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "IsEnabledMessage", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAssetsListRepositoryImpl implements StockAssetsListRepository {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final ExchangeQuoteService IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ExchangeSecurityListService FlutterError;

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~i;
        int i11 = ~(i10 | i8);
        int i12 = i9 | i11 | (~(i2 | i | i6));
        int i13 = i7 | i10;
        int i14 = i9 | (~i13) | i11;
        int i15 = (~(i6 | i)) | (~(i13 | i8)) | (~(i2 | i6));
        int i16 = i2 + i + i5 + ((-298151579) * i4) + ((-427515960) * i3);
        int i17 = i16 * i16;
        int i18 = (i2 * (-431502880)) + 875560960 + ((-431502880) * i) + ((-1881159201) * i12) + ((-532648894) * i14) + (1881159201 * i15) + (1449656320 * i5) + ((-16252928) * i4) + (423624704 * i3) + (1109590016 * i17);
        int i19 = ((i2 * (-2003555040)) - 1632655964) + (i * (-2003555040)) + (i12 * (-423)) + (i14 * 846) + (i15 * 423) + (i5 * (-2003554617)) + (i4 * 1812671363) + (i3 * (-1519508360)) + (i17 * (-1288372224));
        return i18 + ((i19 * i19) * (-1796407296)) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public StockAssetsListRepositoryImpl(ExchangeQuoteService exchangeQuoteService, ExchangeSecurityListService exchangeSecurityListService) {
        Intrinsics.checkNotNullParameter(exchangeQuoteService, "");
        Intrinsics.checkNotNullParameter(exchangeSecurityListService, "");
        this.IsEnabledMessage = exchangeQuoteService;
        this.FlutterError = exchangeSecurityListService;
    }

    private static final SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.assetlist.data.StockAssetsListRepository
    public final Single<List<QuoteSnapshotResponse>> FlutterError(List<String> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<List<QuoteSnapshotResponse>>> singleColorUtils = this.IsEnabledMessage.ColorUtils(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.assetlist.data.StockAssetsListRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 9;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                int iFlutterError = AiLogConfig.AiLogConfigBuilder.FlutterError();
                SingleSource singleSource = (SingleSource) StockAssetsListRepositoryImpl.IsEnabledMessage(-894724173, new Object[]{(Response) obj}, 894724174, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), iFlutterError);
                int i5 = ColorUtilsCompanion + 65;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return singleSource;
            }
        };
        Single singleFlatMap = singleColorUtils.flatMap(new Function() { // from class: br.com.xpinc.stock.analysis.assetlist.data.StockAssetsListRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 57;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    StockAssetsListRepositoryImpl.ColorUtils(function1, obj);
                    throw null;
                }
                SingleSource singleSourceColorUtils = StockAssetsListRepositoryImpl.ColorUtils(function1, obj);
                int i4 = ColorUtilsCompanion + 109;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleSourceColorUtils;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = ColorUtilsCompanion + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return singleFlatMap;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource IsEnabledMessageCompanion(Response response) {
        Single singleError;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        if (response.rawResponse.isSuccessful()) {
            singleError = Single.just(response.body);
            int i2 = ColorUtilsCompanion + 17;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        } else {
            singleError = Single.error(new TimeoutException());
        }
        Single single = singleError;
        int i4 = ColorUtilsCompanion + 39;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return single;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockAssetsListRepositoryImpl stockAssetsListRepositoryImpl = (StockAssetsListRepositoryImpl) objArr[0];
        List<String> list = (List) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Single<Response<List<SecurityListResponse>>> singleColorUtils = stockAssetsListRepositoryImpl.FlutterError.ColorUtils(list);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.assetlist.data.StockAssetsListRepositoryImpl$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 123;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessage = StockAssetsListRepositoryImpl.IsEnabledMessage((Response) obj);
                int i5 = IsEnabledMessageCompanion + 89;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return singleSourceIsEnabledMessage;
                }
                throw null;
            }
        };
        SingleSource singleSourceFlatMap = singleColorUtils.flatMap(new Function() { // from class: br.com.xpinc.stock.analysis.assetlist.data.StockAssetsListRepositoryImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 51;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    StockAssetsListRepositoryImpl.FlutterError(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSourceFlutterError = StockAssetsListRepositoryImpl.FlutterError(function1, obj);
                int i4 = ColorUtils + 47;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleSourceFlutterError;
                }
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleSourceFlatMap, "");
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return singleSourceFlatMap;
    }

    private static final SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ColorUtils + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        throw null;
    }

    private static final SingleSource ColorUtilsCompanion(Response response) {
        Single singleError;
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        if (response.rawResponse.isSuccessful()) {
            int i4 = ColorUtilsCompanion + 113;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                Single.just(response.body);
                throw null;
            }
            singleError = Single.just(response.body);
        } else {
            singleError = Single.error(new TimeoutException());
        }
        return singleError;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Response response = (Response) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(response);
        int i4 = ColorUtils + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.assetlist.data.StockAssetsListRepository
    public final Single<List<SecurityListResponse>> IsEnabledMessage(List<String> p0) {
        Object[] objArr = {this, p0};
        int iFlutterError = AiLogConfig.AiLogConfigBuilder.FlutterError();
        return (Single) IsEnabledMessage(-455272365, objArr, 455272365, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), iFlutterError);
    }

    public static /* synthetic */ SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = ColorUtilsCompanion + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessage;
    }

    public static /* synthetic */ SingleSource FlutterError(Response response) {
        Object[] objArr = {response};
        int iFlutterError = AiLogConfig.AiLogConfigBuilder.FlutterError();
        return (SingleSource) IsEnabledMessage(-894724173, objArr, 894724174, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), iFlutterError);
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(response);
        if (i3 != 0) {
            int i4 = 86 / 0;
        }
        return singleSourceColorUtilsCompanion;
    }

    public static /* synthetic */ SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(function1, obj);
        }
        ColorUtilsCompanion(function1, obj);
        throw null;
    }
}
