package br.com.xpinc.stock.exchange.data;

import android.content.res.Resources;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.model.StockConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockConnectionStateResult;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import br.com.xpinc.stock.exchange.data.model.StockTypeChannel;
import br.com.xpinc.stock.exchange.data.model.SymbolsSearch;
import br.com.xpinc.stock.exchange.data.service.ExchangeBffService;
import br.com.xpinc.stock.exchange.data.service.ExchangeService;
import br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSource;
import br.com.xpinc.stock.exchange.domain.ExchangeDataSource;
import br.com.xpinc.stock.exchange.domain.extension.QuoteExtensionsKt;
import br.com.xpinc.stock.exchange.domain.mapper.ConnectStateMapperKt;
import br.com.xpinc.stock.exchange.domain.mapper.ExchangeModelMapperKt;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.StockConnectionResult;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.reactivestreams.Publisher;
import rico.com.br.library.bull.socketsdk.data.model.SymbolSearch;
import rico.com.br.library.bull.socketsdk.data.model.Trade;
import rico.com.br.library.bull.socketsdk.data.model.TypeChannel;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B9\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0018H\u0016¢\u0006\u0004\b \u0010\u001bJ\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010#J\u001f\u0010'\u001a\u00020\u00152\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0015H\u0016¢\u0006\u0004\b)\u0010\u0017J9\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0%0+2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020&0%2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010%H\u0016¢\u0006\u0004\b-\u0010.J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020,0/H\u0016¢\u0006\u0004\b-\u00100J\u0017\u0010\u001d\u001a\u00020,2\u0006\u0010\u0004\u001a\u00020,H\u0002¢\u0006\u0004\b\u001d\u00101J)\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0%0+2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b\"\u00102J1\u0010\"\u001a\b\u0012\u0004\u0012\u00020,0%2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020,032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020,0%H\u0002¢\u0006\u0004\b\"\u00104J\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010\u0004\u001a\u00020&H\u0016¢\u0006\u0004\b$\u00105J+\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070%0+2\u0006\u0010\u0004\u001a\u00020&2\u0006\u0010\u0006\u001a\u000206H\u0016¢\u0006\u0004\b\"\u00108J#\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090%0+2\u0006\u0010\u0004\u001a\u00020&H\u0016¢\u0006\u0004\b\"\u00105R\u0014\u0010-\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010:R\u0014\u0010\"\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010;R\u0014\u0010'\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010<R\u0014\u0010\u001d\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010=R\u0014\u0010$\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010>R\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010?R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020,038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010@\u001a\u0004\b'\u0010A"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/domain/ExchangeDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;", "p0", "Landroid/content/res/Resources;", "p1", "Ljava/util/Locale;", "p2", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeBffService;", "p3", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p4", "Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeQuoteSignalRDataSource;", "p5", "<init>", "(Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;Landroid/content/res/Resources;Ljava/util/Locale;Lbr/com/xpinc/stock/exchange/data/service/ExchangeBffService;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeQuoteSignalRDataSource;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "Messages_gKt", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "ToggleMessage", "()Lio/reactivex/Completable;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "ToggleMessageCompanion", "()Lio/reactivex/Observable;", "", "IsEnabledMessage", "()Z", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionStateResult;", "WakelockPlusApiCompanion", "", "IsEnabledMessageCompanion", "()V", "ColorUtilsCompanion", "", "", "FlutterError", "(Ljava/util/List;)Lio/reactivex/Completable;", "WakelockPlusApi", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "Lio/reactivex/Maybe;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "ColorUtils", "(Ljava/util/List;Ljava/util/List;)Lio/reactivex/Maybe;", "Lio/reactivex/Flowable;", "()Lio/reactivex/Flowable;", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;)Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "(Ljava/util/List;)Lio/reactivex/Maybe;", "", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "(Ljava/lang/String;)Lio/reactivex/Maybe;", "", "Lrico/com/br/library/bull/socketsdk/data/model/SymbolSearch;", "(Ljava/lang/String;I)Lio/reactivex/Maybe;", "Lbr/com/xpinc/stock/exchange/data/model/SymbolsSearch;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;", "Landroid/content/res/Resources;", "Ljava/util/Locale;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeBffService;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeQuoteSignalRDataSource;", "Ljava/util/List;", "()Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExchangeQuoteDataSourceImpl extends ExchangeDataSource implements ExchangeQuoteDataSource {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Locale FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final List<Quote> ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ExchangeQuoteSignalRDataSource Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Resources IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RemoteConfigRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final ExchangeService ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final ExchangeBffService IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~(i7 | i2);
        int i9 = (~(i7 | i)) | i8 | (~(i2 | i));
        int i10 = (~((~i2) | i6)) | (~(i6 | i));
        int i11 = (~((~i) | i7)) | i8;
        int i12 = i6 + i2 + i3 + (1821889583 * i5) + ((-349070011) * i4);
        int i13 = i12 * i12;
        int i14 = (575745661 * i6) + 325058560 + (1920428227 * i2) + (i9 * 448227522) + ((-448227522) * i10) + (448227522 * i11) + (1472200704 * i3) + (473956352 * i5) + (1723858944 * i4) + ((-1436549120) * i13);
        int i15 = (i6 * 921699331) + 387174459 + (i2 * 921699517) + (i9 * 62) + (i10 * (-62)) + (i11 * 62) + (i3 * 921699455) + (i5 * 347275089) + (i4 * 1925323067) + (i13 * 94371840);
        switch (i14 + (i15 * i15 * (-174063616))) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return FlutterError(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl = (ExchangeQuoteDataSourceImpl) objArr[0];
                Quote quote = (Quote) objArr[1];
                int i16 = 2 % 2;
                int i17 = WakelockPlusApiCompanion + 33;
                WakelockPlusApi = i17 % 128;
                int i18 = i17 % 2;
                boolean zBooleanValue = ((Boolean) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1301595989, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1301595980, new Object[]{exchangeQuoteDataSourceImpl, quote})).booleanValue();
                int i19 = WakelockPlusApi + 41;
                WakelockPlusApiCompanion = i19 % 128;
                int i20 = i19 % 2;
                return Boolean.valueOf(zBooleanValue);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            case 7:
                return ToggleMessageCompanion(objArr);
            case 8:
                return WakelockPlusApi(objArr);
            case 9:
                ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl2 = (ExchangeQuoteDataSourceImpl) objArr[0];
                Quote quote2 = (Quote) objArr[1];
                int i21 = 2 % 2;
                int i22 = WakelockPlusApi + 113;
                WakelockPlusApiCompanion = i22 % 128;
                if (i22 % 2 != 0) {
                    Intrinsics.checkNotNullParameter(exchangeQuoteDataSourceImpl2, "");
                    Intrinsics.checkNotNullParameter(quote2, "");
                } else {
                    Intrinsics.checkNotNullParameter(exchangeQuoteDataSourceImpl2, "");
                    Intrinsics.checkNotNullParameter(quote2, "");
                }
                return Boolean.valueOf(!exchangeQuoteDataSourceImpl2.WakelockPlusApiCompanionExternalSyntheticLambda0());
            case 10:
                return Messages_gKt(objArr);
            case 11:
                return ToggleMessage(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    @Inject
    public ExchangeQuoteDataSourceImpl(ExchangeService exchangeService, Resources resources, Locale locale, ExchangeBffService exchangeBffService, RemoteConfigRepository remoteConfigRepository, ExchangeQuoteSignalRDataSource exchangeQuoteSignalRDataSource) {
        Intrinsics.checkNotNullParameter(exchangeService, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(locale, "");
        Intrinsics.checkNotNullParameter(exchangeBffService, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(exchangeQuoteSignalRDataSource, "");
        this.ColorUtils = exchangeService;
        this.IsEnabledMessageCompanion = resources;
        this.FlutterError = locale;
        this.IsEnabledMessage = exchangeBffService;
        this.ColorUtilsCompanion = remoteConfigRepository;
        this.Messages_gKt = exchangeQuoteSignalRDataSource;
        this.ToggleMessageCompanion = new ArrayList();
    }

    private static final ConnectionResult WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (ConnectionResult) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.domain.Exchange
    public final Single<ConnectionResult> Messages_gKt() {
        int i = 2 % 2;
        Single<StockConnectionResult> singleFlutterError = this.ColorUtils.FlutterError();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 15;
                FlutterError = i3 % 128;
                StockConnectionResult stockConnectionResult = (StockConnectionResult) obj;
                if (i3 % 2 != 0) {
                    return ExchangeQuoteDataSourceImpl.ColorUtils(stockConnectionResult);
                }
                ExchangeQuoteDataSourceImpl.ColorUtils(stockConnectionResult);
                throw null;
            }
        };
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 27;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ConnectionResult connectionResultMessages_gKt = ExchangeQuoteDataSourceImpl.Messages_gKt(function1, obj);
                int i5 = FlutterError + 119;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 56 / 0;
                }
                return connectionResultMessages_gKt;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApi + 33;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        throw null;
    }

    private static final ConnectionResult IsEnabledMessage(StockConnectionResult stockConnectionResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockConnectionResult, "");
        ConnectionResult connectionResult = new ConnectionResult(stockConnectionResult.getConnected(), stockConnectionResult.getServerName(), null, 4, null);
        int i2 = WakelockPlusApiCompanion + 41;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 84 / 0;
        }
        return connectionResult;
    }

    @Override // br.com.xpinc.stock.exchange.domain.Exchange
    public final Completable ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Completable completableColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
        int i4 = WakelockPlusApi + 83;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableColorUtilsCompanion;
    }

    private static final StockExchangeConnectionState WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        StockExchangeConnectionState stockExchangeConnectionState = (StockExchangeConnectionState) function1.invoke(obj);
        int i3 = WakelockPlusApiCompanion + 13;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return stockExchangeConnectionState;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.domain.Exchange
    public final Observable<StockExchangeConnectionState> ToggleMessageCompanion() {
        int i = 2 % 2;
        Observable<StockConnectionState> observableColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(StockTypeChannel.QUOTE);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 1;
                FlutterError = i3 % 128;
                StockConnectionState stockConnectionState = (StockConnectionState) obj;
                if (i3 % 2 == 0) {
                    ExchangeQuoteDataSourceImpl.IsEnabledMessage(stockConnectionState);
                    throw null;
                }
                StockExchangeConnectionState stockExchangeConnectionStateIsEnabledMessage = ExchangeQuoteDataSourceImpl.IsEnabledMessage(stockConnectionState);
                int i4 = ColorUtilsCompanion + 57;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 98 / 0;
                }
                return stockExchangeConnectionStateIsEnabledMessage;
            }
        };
        Observable map = observableColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda13
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 23;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockExchangeConnectionState stockExchangeConnectionStateArtificialStackFrames = ExchangeQuoteDataSourceImpl.ArtificialStackFrames(function1, obj);
                if (i4 == 0) {
                    int i5 = 91 / 0;
                }
                return stockExchangeConnectionStateArtificialStackFrames;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApi + 13;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final StockExchangeConnectionState IsEnabledMessageCompanion(StockConnectionState stockConnectionState) {
        StockExchangeConnectionState stockExchangeConnectionStateColorUtils;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockConnectionState, "");
            stockExchangeConnectionStateColorUtils = ConnectStateMapperKt.ColorUtils(stockConnectionState);
            int i3 = 55 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockConnectionState, "");
            stockExchangeConnectionStateColorUtils = ConnectStateMapperKt.ColorUtils(stockConnectionState);
        }
        int i4 = WakelockPlusApiCompanion + 49;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return stockExchangeConnectionStateColorUtils;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource
    public final boolean IsEnabledMessage() {
        boolean zColorUtils;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            zColorUtils = this.ColorUtils.ColorUtils(TypeChannel.QUOTE);
            int i3 = 43 / 0;
        } else {
            zColorUtils = this.ColorUtils.ColorUtils(TypeChannel.QUOTE);
        }
        int i4 = WakelockPlusApi + 71;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
        return zColorUtils;
    }

    private static final StockExchangeConnectionStateResult CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        StockExchangeConnectionStateResult stockExchangeConnectionStateResult = (StockExchangeConnectionStateResult) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 39;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return stockExchangeConnectionStateResult;
    }

    @Override // br.com.xpinc.stock.exchange.domain.Exchange
    public final Observable<StockExchangeConnectionStateResult> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        Observable<StockConnectionStateResult> observableIsEnabledMessage = this.ColorUtils.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda16
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 79;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockExchangeConnectionStateResult stockExchangeConnectionStateResultColorUtilsCompanion = ExchangeQuoteDataSourceImpl.ColorUtilsCompanion((StockConnectionStateResult) obj);
                if (i4 == 0) {
                    int i5 = 10 / 0;
                }
                return stockExchangeConnectionStateResultColorUtilsCompanion;
            }
        };
        Observable map = observableIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 33;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockExchangeConnectionStateResult stockExchangeConnectionStateResultToggleMessageCompanion = ExchangeQuoteDataSourceImpl.ToggleMessageCompanion(function1, obj);
                if (i4 != 0) {
                    int i5 = 78 / 0;
                }
                return stockExchangeConnectionStateResultToggleMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCompanion + 47;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final StockExchangeConnectionStateResult ColorUtils(StockConnectionStateResult stockConnectionStateResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockConnectionStateResult, "");
        StockExchangeConnectionStateResult stockExchangeConnectionStateResultIsEnabledMessage = ConnectStateMapperKt.IsEnabledMessage(stockConnectionStateResult);
        int i4 = WakelockPlusApiCompanion + 59;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return stockExchangeConnectionStateResultIsEnabledMessage;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.domain.ExchangeListeners
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.WakelockPlusApiCompanioncodec2();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.domain.ExchangeListeners
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.WakelockPlusApiCodec();
        if (i3 == 0) {
            int i4 = 45 / 0;
        }
        int i5 = WakelockPlusApi + 75;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource
    public final Completable FlutterError(List<String> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Completable completableIsEnabledMessage = this.ColorUtils.IsEnabledMessage(p0);
        int i4 = WakelockPlusApiCompanion + 41;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return completableIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl = (ExchangeQuoteDataSourceImpl) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 81;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Completable completableWakelockPlusApi = exchangeQuoteDataSourceImpl.ColorUtils.WakelockPlusApi();
        int i4 = WakelockPlusApi + 5;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return completableWakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl = (ExchangeQuoteDataSourceImpl) objArr[0];
        List<String> list = (List) objArr[1];
        List<SecurityListResponse> list2 = (List) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Maybe<List<Quote>> maybeColorUtilsCompanion = exchangeQuoteDataSourceImpl.ColorUtils.ColorUtilsCompanion(list, list2);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda14
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 77;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl2 = this.IsEnabledMessageCompanion;
                List list3 = (List) obj;
                if (i4 != 0) {
                    return ExchangeQuoteDataSourceImpl.FlutterError(exchangeQuoteDataSourceImpl2, list3);
                }
                ExchangeQuoteDataSourceImpl.FlutterError(exchangeQuoteDataSourceImpl2, list3);
                throw null;
            }
        };
        Object map = maybeColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda15
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 23;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                List listWakelockPlusApiCompanion = ExchangeQuoteDataSourceImpl.WakelockPlusApiCompanion(function1, obj);
                int i5 = ColorUtils + 59;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return listWakelockPlusApiCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCompanion + 43;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 21 / 0;
        }
        return map;
    }

    private static final List ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = WakelockPlusApi + 27;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private static final List ColorUtils(ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(exchangeQuoteDataSourceImpl, "");
            Intrinsics.checkNotNullParameter(list, "");
            return IsEnabledMessageCompanion(exchangeQuoteDataSourceImpl.FlutterError(), (List<Quote>) list);
        }
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        List<Quote> listIsEnabledMessageCompanion = IsEnabledMessageCompanion(exchangeQuoteDataSourceImpl.FlutterError(), (List<Quote>) list);
        int i3 = 51 / 0;
        return listIsEnabledMessageCompanion;
    }

    private static final boolean ColorUtilsCompanion(ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl, Trade trade) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(exchangeQuoteDataSourceImpl, "");
            Intrinsics.checkNotNullParameter(trade, "");
            return exchangeQuoteDataSourceImpl.WakelockPlusApiCompanionExternalSyntheticLambda0();
        }
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(trade, "");
        return !exchangeQuoteDataSourceImpl.WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    private static final boolean _CREATION(Function1 function1, Object obj) {
        boolean zBooleanValue;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
            int i3 = 2 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        }
        int i4 = WakelockPlusApi + 67;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final boolean ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = WakelockPlusApi + 21;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
        return zBooleanValue;
    }

    private static final Quote _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Quote quote = (Quote) function1.invoke(obj);
        int i4 = WakelockPlusApi + 113;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return quote;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource
    public final Flowable<Quote> ColorUtils() {
        int i = 2 % 2;
        Flowable<Quote> flowableToggleMessageCompanion = this.ColorUtils.ToggleMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 23;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    return Boolean.valueOf(((Boolean) ExchangeQuoteDataSourceImpl.IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 453557804, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -453557799, new Object[]{this.IsEnabledMessageCompanion, (Quote) obj})).booleanValue());
                }
                Boolean.valueOf(((Boolean) ExchangeQuoteDataSourceImpl.IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 453557804, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -453557799, new Object[]{this.IsEnabledMessageCompanion, (Quote) obj})).booleanValue());
                throw null;
            }
        };
        Flowable<Quote> flowableFilter = flowableToggleMessageCompanion.filter(new Predicate() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    ExchangeQuoteDataSourceImpl.WakelockPlusApi(function1, obj);
                    throw null;
                }
                boolean zWakelockPlusApi = ExchangeQuoteDataSourceImpl.WakelockPlusApi(function1, obj);
                int i4 = ColorUtilsCompanion + 31;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return zWakelockPlusApi;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 31;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    obj2.hashCode();
                    throw null;
                }
                Quote quote = (Quote) ExchangeQuoteDataSourceImpl.IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1105209245, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1105209253, new Object[]{this.ColorUtilsCompanion, (Quote) obj});
                int i4 = IsEnabledMessageCompanion + 119;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return quote;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Flowable map = flowableFilter.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 115;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Quote quote = (Quote) ExchangeQuoteDataSourceImpl.IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 248481216, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -248481213, new Object[]{function12, obj});
                int i5 = ColorUtils + 67;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return quote;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCompanion + 27;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    private static final Quote ColorUtilsCompanion(ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl, Quote quote) {
        Object obj;
        Object next;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(quote, "");
        Quote quoteColorUtilsCompanion = ExchangeModelMapperKt.ColorUtilsCompanion(quote, exchangeQuoteDataSourceImpl.FlutterError, exchangeQuoteDataSourceImpl.IsEnabledMessageCompanion);
        Iterator<T> it = exchangeQuoteDataSourceImpl.FlutterError().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(quoteColorUtilsCompanion.getName(), ((Quote) next).getName())) {
                break;
            }
        }
        Quote quote2 = (Quote) next;
        if (quote2 != null) {
            quote2.merge(quoteColorUtilsCompanion);
            Quote quoteIsEnabledMessage = exchangeQuoteDataSourceImpl.IsEnabledMessage(quote2);
            if (quoteIsEnabledMessage == null) {
                int i4 = WakelockPlusApiCompanion + 25;
                int i5 = i4 % 128;
                WakelockPlusApi = i5;
                if (i4 % 2 == 0) {
                    obj.hashCode();
                    throw null;
                }
                int i6 = i5 + 19;
                WakelockPlusApiCompanion = i6 % 128;
                int i7 = i6 % 2;
            } else {
                quoteColorUtilsCompanion = quoteIsEnabledMessage;
            }
        }
        int i8 = WakelockPlusApiCompanion + 59;
        WakelockPlusApi = i8 % 128;
        if (i8 % 2 != 0) {
            return quoteColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private final Quote IsEnabledMessage(Quote p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double value = p0.getValue();
        if (value != null) {
            int i4 = WakelockPlusApi + 53;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                p0.setValueString(QuoteExtensionsKt.IsEnabledMessage(p0, value.doubleValue(), this.FlutterError));
                int i5 = 31 / 0;
            } else {
                p0.setValueString(QuoteExtensionsKt.IsEnabledMessage(p0, value.doubleValue(), this.FlutterError));
            }
            int i6 = WakelockPlusApiCompanion + 89;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
        }
        Double lowValue = p0.getLowValue();
        if (lowValue != null) {
            p0.setLowValueString(QuoteExtensionsKt.IsEnabledMessage(p0, lowValue.doubleValue(), this.FlutterError));
        }
        Double highValue = p0.getHighValue();
        if (highValue != null) {
            p0.setHighValueString(QuoteExtensionsKt.IsEnabledMessage(p0, highValue.doubleValue(), this.FlutterError));
        }
        Double opening = p0.getOpening();
        if (opening != null) {
            int i8 = WakelockPlusApiCompanion + 21;
            WakelockPlusApi = i8 % 128;
            int i9 = i8 % 2;
            p0.setOpeningString(QuoteExtensionsKt.IsEnabledMessage(p0, opening.doubleValue(), this.FlutterError));
            int i10 = WakelockPlusApi + 115;
            WakelockPlusApiCompanion = i10 % 128;
            int i11 = i10 % 2;
        }
        Double previousClosing = p0.getPreviousClosing();
        if (previousClosing != null) {
            p0.setPreviousClosingString(QuoteExtensionsKt.IsEnabledMessage(p0, previousClosing.doubleValue(), this.FlutterError));
        }
        Double vWap = p0.getVWap();
        if (vWap != null) {
            p0.setVWapString(QuoteExtensionsKt.IsEnabledMessage(p0, vWap.doubleValue(), this.FlutterError));
        }
        Double bestBuyValue = p0.getBestBuyValue();
        if (bestBuyValue != null) {
            p0.setBestBuyValueString(QuoteExtensionsKt.IsEnabledMessage(p0, bestBuyValue.doubleValue(), this.FlutterError));
        }
        Double bestSellValue = p0.getBestSellValue();
        if (bestSellValue != null) {
            p0.setBestSellValueString(QuoteExtensionsKt.IsEnabledMessage(p0, bestSellValue.doubleValue(), this.FlutterError));
        }
        return p0;
    }

    private static final List ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        List list;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            list = (List) function1.invoke(obj);
            int i3 = 60 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            list = (List) function1.invoke(obj);
        }
        int i4 = WakelockPlusApi + 27;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource
    public final Maybe<List<Quote>> IsEnabledMessageCompanion(List<String> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ExchangeService exchangeService = this.ColorUtils;
        List<String> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int i2 = WakelockPlusApi + 29;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        Maybe<List<Quote>> maybeFlutterError = exchangeService.FlutterError((List<String>) arrayList, false);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 95;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                List listColorUtilsCompanion = ExchangeQuoteDataSourceImpl.ColorUtilsCompanion(this.ColorUtils, (List) obj);
                int i7 = IsEnabledMessage + 113;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                return listColorUtilsCompanion;
            }
        };
        Maybe map = maybeFlutterError.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 55;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return (List) ExchangeQuoteDataSourceImpl.IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -878872104, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 878872111, new Object[]{function1, obj});
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i4 = WakelockPlusApi + 77;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return map;
    }

    private static final List IsEnabledMessage(ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            int i2 = WakelockPlusApi + 21;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            arrayList.add(exchangeQuoteDataSourceImpl.IsEnabledMessage(ExchangeModelMapperKt.ColorUtilsCompanion((Quote) it.next(), exchangeQuoteDataSourceImpl.FlutterError, exchangeQuoteDataSourceImpl.IsEnabledMessageCompanion)));
        }
        List<Quote> listIsEnabledMessageCompanion = IsEnabledMessageCompanion(exchangeQuoteDataSourceImpl.FlutterError(), arrayList);
        int i4 = WakelockPlusApiCompanion + 13;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return listIsEnabledMessageCompanion;
    }

    private static List<Quote> IsEnabledMessageCompanion(List<Quote> p0, List<Quote> p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        p0.clear();
        p0.addAll(p1);
        int i4 = WakelockPlusApiCompanion + 83;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return p1;
    }

    private static final Quote WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Quote quote = (Quote) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 67;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return quote;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Quote Messages_gKt(List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Quote quote = (Quote) CollectionsKt.first(list);
        int i4 = WakelockPlusApiCompanion + 39;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return quote;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Quote WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Quote) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl = (ExchangeQuoteDataSourceImpl) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Maybe<List<Quote>> maybeIsEnabledMessageCompanion = exchangeQuoteDataSourceImpl.IsEnabledMessageCompanion(CollectionsKt.listOf(str));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 19;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Quote quoteColorUtilsCompanion = ExchangeQuoteDataSourceImpl.ColorUtilsCompanion((List) obj);
                int i5 = ColorUtils + 91;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return quoteColorUtilsCompanion;
                }
                throw null;
            }
        };
        Object map = maybeIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 51;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Quote quoteFlutterError = ExchangeQuoteDataSourceImpl.FlutterError(function1, obj);
                int i5 = FlutterError + 19;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return quoteFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApi + 17;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        List list = (List) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            return (Quote) CollectionsKt.first(list);
        }
        Intrinsics.checkNotNullParameter(list, "");
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl = (ExchangeQuoteDataSourceImpl) objArr[0];
        String str = (String) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Maybe<List<SymbolSearch>> maybeFlutterError = exchangeQuoteDataSourceImpl.ColorUtils.FlutterError(str, iIntValue);
        int i4 = WakelockPlusApi + 53;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return maybeFlutterError;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource
    public final Maybe<List<SymbolsSearch>> IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Maybe<List<SymbolsSearch>> maybeFlutterError = this.IsEnabledMessage.FlutterError(p0);
        int i4 = WakelockPlusApiCompanion + 87;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return maybeFlutterError;
    }

    private static final Publisher ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i3 = WakelockPlusApiCompanion + 35;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return publisher;
    }

    private static final Publisher WakelockPlusApi(List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Flowable flowableFromIterable = Flowable.fromIterable(list);
        int i4 = WakelockPlusApiCompanion + 1;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return flowableFromIterable;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl = (ExchangeQuoteDataSourceImpl) objArr[0];
        Trade trade = (Trade) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return Boolean.valueOf(ColorUtilsCompanion(exchangeQuoteDataSourceImpl, trade));
        }
        ColorUtilsCompanion(exchangeQuoteDataSourceImpl, trade);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl = (ExchangeQuoteDataSourceImpl) objArr[0];
        Quote quote = (Quote) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Quote quoteColorUtilsCompanion = ColorUtilsCompanion(exchangeQuoteDataSourceImpl, quote);
        int i4 = WakelockPlusApi + 3;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return quoteColorUtilsCompanion;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        List listICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel(function1, obj);
        int i4 = WakelockPlusApiCompanion + 103;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 40 / 0;
        }
        return listICustomTabsCallback_Parcel;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Quote quote_BOUNDARY = _BOUNDARY(function1, obj);
        if (i3 == 0) {
            int i4 = 30 / 0;
        }
        return quote_BOUNDARY;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        List list = (List) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Quote quoteMessages_gKt = Messages_gKt(list);
        int i4 = WakelockPlusApi + 117;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return quoteMessages_gKt;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource
    public final Completable WakelockPlusApi() {
        return (Completable) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 366077433, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -366077431, new Object[]{this});
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource
    public final Maybe<List<Quote>> ColorUtils(List<String> p0, List<SecurityListResponse> p1) {
        return (Maybe) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1682849184, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1682849184, new Object[]{this, p0, p1});
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource
    public final Maybe<List<SymbolSearch>> IsEnabledMessageCompanion(String p0, int p1) {
        return (Maybe) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1630024719, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1630024709, new Object[]{this, p0, Integer.valueOf(p1)});
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource
    public final List<Quote> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        List<Quote> list = this.ToggleMessageCompanion;
        int i5 = i3 + 19;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource
    public final Maybe<Quote> ColorUtilsCompanion(String p0) {
        return (Maybe) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -198566924, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 198566930, new Object[]{this, p0});
    }

    private static final boolean ColorUtils(ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl, Quote quote) {
        return ((Boolean) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1301595989, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1301595980, new Object[]{exchangeQuoteDataSourceImpl, quote})).booleanValue();
    }

    private static final Quote ToggleMessageCompanion(List list) {
        return (Quote) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1459234036, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1459234032, new Object[]{list});
    }

    public static /* synthetic */ StockExchangeConnectionState ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockExchangeConnectionState stockExchangeConnectionStateWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        int i4 = WakelockPlusApi + 101;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockExchangeConnectionStateWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ List FlutterError(ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtils = ColorUtils(exchangeQuoteDataSourceImpl, list);
        int i4 = WakelockPlusApiCompanion + 29;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
        return listColorUtils;
    }

    public static /* synthetic */ Quote FlutterError(ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl, Quote quote) {
        return (Quote) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1105209245, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1105209253, new Object[]{exchangeQuoteDataSourceImpl, quote});
    }

    public static /* synthetic */ Quote ToggleMessage(Function1 function1, Object obj) {
        return (Quote) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 248481216, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -248481213, new Object[]{function1, obj});
    }

    public static /* synthetic */ Quote ColorUtilsCompanion(List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Quote quote = (Quote) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1459234036, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1459234032, new Object[]{list});
        int i4 = WakelockPlusApi + 29;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return quote;
    }

    public static /* synthetic */ boolean WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        boolean zICustomTabsCallbackDefault = ICustomTabsCallbackDefault(function1, obj);
        int i4 = WakelockPlusApiCompanion + 37;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return zICustomTabsCallbackDefault;
    }

    public static /* synthetic */ List ColorUtilsCompanion(ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(exchangeQuoteDataSourceImpl, list);
        }
        IsEnabledMessage(exchangeQuoteDataSourceImpl, list);
        throw null;
    }

    public static /* synthetic */ List WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        List listICustomTabsCallbackStub = ICustomTabsCallbackStub(function1, obj);
        if (i3 != 0) {
            int i4 = 3 / 0;
        }
        return listICustomTabsCallbackStub;
    }

    public static /* synthetic */ StockExchangeConnectionStateResult ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            CoroutineDebuggingKt(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        StockExchangeConnectionStateResult stockExchangeConnectionStateResultCoroutineDebuggingKt = CoroutineDebuggingKt(function1, obj);
        int i3 = WakelockPlusApi + 7;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 22 / 0;
        }
        return stockExchangeConnectionStateResultCoroutineDebuggingKt;
    }

    public static /* synthetic */ ConnectionResult Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConnectionResult connectionResultWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        int i4 = WakelockPlusApiCompanion + 61;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return connectionResultWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z_CREATION = _CREATION(function1, obj);
        if (i3 != 0) {
            int i4 = 45 / 0;
        }
        return z_CREATION;
    }

    public static /* synthetic */ List ColorUtilsCompanion(Function1 function1, Object obj) {
        return (List) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -878872104, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 878872111, new Object[]{function1, obj});
    }

    public static /* synthetic */ StockExchangeConnectionStateResult ColorUtilsCompanion(StockConnectionStateResult stockConnectionStateResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(stockConnectionStateResult);
            throw null;
        }
        StockExchangeConnectionStateResult stockExchangeConnectionStateResultColorUtils = ColorUtils(stockConnectionStateResult);
        int i3 = WakelockPlusApiCompanion + 57;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return stockExchangeConnectionStateResultColorUtils;
    }

    public static /* synthetic */ Publisher IsEnabledMessage(List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherWakelockPlusApi = WakelockPlusApi(list);
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        int i5 = WakelockPlusApi + 17;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return publisherWakelockPlusApi;
    }

    public static /* synthetic */ ConnectionResult ColorUtils(StockConnectionResult stockConnectionResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConnectionResult connectionResultIsEnabledMessage = IsEnabledMessage(stockConnectionResult);
        if (i3 == 0) {
            int i4 = 46 / 0;
        }
        return connectionResultIsEnabledMessage;
    }

    public static /* synthetic */ Quote ColorUtils(List list) {
        return (Quote) IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1057548154, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1057548153, new Object[]{list});
    }

    public static /* synthetic */ Quote FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApiCodec(function1, obj);
        }
        WakelockPlusApiCodec(function1, obj);
        throw null;
    }

    public static /* synthetic */ Publisher IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherICustomTabsCallback = ICustomTabsCallback(function1, obj);
        if (i3 != 0) {
            int i4 = 15 / 0;
        }
        int i5 = WakelockPlusApi + 35;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return publisherICustomTabsCallback;
    }

    public static /* synthetic */ Quote IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Quote quoteWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(function1, obj);
        int i4 = WakelockPlusApiCompanion + 113;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return quoteWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ StockExchangeConnectionState IsEnabledMessage(StockConnectionState stockConnectionState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 3;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockExchangeConnectionState stockExchangeConnectionStateIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockConnectionState);
        int i4 = WakelockPlusApiCompanion + 121;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return stockExchangeConnectionStateIsEnabledMessageCompanion;
        }
        throw null;
    }
}
