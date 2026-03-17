package br.com.xpinc.stock.exchange.data;

import android.content.res.Resources;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.commons.exceptions.BadRequestException;
import br.com.xpinc.stock.commons.exceptions.UnauthorizedException;
import br.com.xpinc.stock.commons.extensions.ResponseBodyExtensionsKt;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.model.QuoteSnapshotResponse;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.model.StockPositionAveragePriceResponse;
import br.com.xpinc.stock.exchange.data.service.ExchangeAveragePriceService;
import br.com.xpinc.stock.exchange.data.service.ExchangeBffService;
import br.com.xpinc.stock.exchange.data.service.ExchangeQuoteService;
import br.com.xpinc.stock.exchange.data.service.ExchangeService;
import br.com.xpinc.stock.exchange.domain.ExchangeDataSource;
import br.com.xpinc.stock.exchange.domain.mapper.ExchangeModelMapperKt;
import br.com.xpinc.stock.exchange.domain.mapper.QuoteSnapshotMapperKt;
import br.com.xpinc.stock.exchange.domain.model.Custody;
import br.com.xpinc.stock.exchange.domain.model.CustodyResponse;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.SecurityList;
import br.com.xpinc.stock.exchange.domain.model.StockCustody;
import br.com.xpinc.stock.exchange.domain.model.StockCustodyResponse;
import br.com.xpinc.stock.exchange.domain.model.StockPosition;
import br.com.xpinc.stock.exchange.domain.model.StockPositionAveragePrice;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import io.ktor.client.request.BuildersKt$post$$inlined$request$5;
import io.reactivex.Completable;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeoutException;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0001IBm\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0014\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001dH\u0016J\"\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001eH\u0002J\"\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u001e0\u001d2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u001eH\u0016J\b\u0010'\u001a\u00020(H\u0016J\u0014\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u001e0*H\u0016JD\u0010,\u001a\"\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e0*\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u001e0-2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020+0\u001e2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u001eH\u0016J\u001e\u00101\u001a\b\u0012\u0004\u0012\u00020\u001f0*2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0016J\"\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f070\u001d2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u001f07H\u0016J'\u00109\u001a!\u0012\u001d\u0012\u001b\u0012\u0004\u0012\u00020: <*\n\u0012\u0004\u0012\u00020:\u0018\u00010\u001e0\u001e¢\u0006\u0002\b;0*H\u0002J'\u0010=\u001a!\u0012\u001d\u0012\u001b\u0012\u0004\u0012\u00020: <*\n\u0012\u0004\u0012\u00020:\u0018\u00010\u001e0\u001e¢\u0006\u0002\b;0*H\u0002J$\u0010>\u001a\u00020?2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u001f072\f\u0010@\u001a\b\u0012\u0004\u0012\u00020:0\u001eH\u0002J\b\u0010A\u001a\u00020?H\u0016J\b\u0010B\u001a\u00020?H\u0016J\u0016\u0010C\u001a\u00020(2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u001eH\u0016J\u0016\u0010D\u001a\b\u0012\u0004\u0012\u0002030*2\u0006\u0010E\u001a\u00020&H\u0016J\u0016\u0010F\u001a\b\u0012\u0004\u0012\u00020G0*2\u0006\u0010H\u001a\u00020&H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/ExchangePositionDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/domain/ExchangeDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangePositionDataSource;", "service", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;", "resources", "Landroid/content/res/Resources;", "mainScheduler", "Lio/reactivex/Scheduler;", "ioScheduler", "serviceRest", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeAveragePriceService;", "serviceBffRest", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeBffService;", "locale", "Ljava/util/Locale;", "report", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "remoteConfig", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "customerCode", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "exchangeQuoteService", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;", "environments", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "<init>", "(Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;Landroid/content/res/Resources;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/exchange/data/service/ExchangeAveragePriceService;Lbr/com/xpinc/stock/exchange/data/service/ExchangeBffService;Ljava/util/Locale;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;Lbr/com/xpinc/mobile/commons/environment/Environments;)V", "subscribePosition", "Lio/reactivex/Maybe;", "", "Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "buildStockPosition", "custodies", "Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "subscribeQuoteSignalR", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "listCustody", "", "unsubscribeQuoteAll", "Lio/reactivex/Completable;", "callPositionCustodyBff", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/StockCustodyResponse;", "buildStockPositionBff", "Lkotlin/Pair;", "custodyList", "securityListResponse", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "buildStockPositionFiltered", "stockCustody", "Lbr/com/xpinc/stock/exchange/domain/model/StockCustody;", "securityList", "Lbr/com/xpinc/stock/exchange/domain/model/SecurityList;", "buildStockPositionWithAverageCode", "", "positions", "getStockPositionAveragePriceResponse", "Lbr/com/xpinc/stock/exchange/data/model/StockPositionAveragePriceResponse;", "Lkotlin/jvm/internal/EnhancedNullability;", "kotlin.jvm.PlatformType", "getStockPositionAveragePriceResponseFromBff", "updatePosition", "", "averagePriceResponse", "ignorePublication", "listeningPublications", "unsubscribe", "getStockCustody", "quotename", "getAveragePriceFiltered", "Lbr/com/xpinc/stock/exchange/domain/model/StockPositionAveragePrice;", "symbol", "Companion", "exchange_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExchangePositionDataSourceImpl extends ExchangeDataSource implements ExchangePositionDataSource {
    private static int ArtificialStackFrames = 0;
    public static final Companion FlutterError;
    private static int ICustomTabsCallbackDefault = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private static int _BOUNDARY = 1;
    private final ExchangeQuoteService ColorUtils;
    private final Scheduler ColorUtilsCompanion;
    private final CustomerCache IsEnabledMessage;
    private final Environments IsEnabledMessageCompanion;
    private final RemoteConfigRepository Messages_gKt;
    private final Locale ToggleMessage;
    private final Resources ToggleMessageCompanion;
    private final CrashReporter WakelockPlusApi;
    private final ExchangeService WakelockPlusApiCodec;
    private final Scheduler WakelockPlusApiCompanion;
    private final ExchangeAveragePriceService WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final ExchangeBffService WakelockPlusApiCompanionExternalSyntheticLambda1;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i;
        int i9 = (~(i7 | i8)) | (~(i7 | i3)) | (~(i8 | i3));
        int i10 = ~i3;
        int i11 = (~(i10 | i2)) | (~(i8 | i2));
        int i12 = ~(i8 | i7 | i10);
        int i13 = i3 + i2 + i4 + ((-2109949842) * i5) + (2078889904 * i6);
        int i14 = i13 * i13;
        int i15 = ((-1963971821) * i3) + 932184064 + (61854959 * i2) + (1134570258 * i9) + (i11 * (-1134570258)) + ((-1134570258) * i12) + (1196425216 * i4) + (610271232 * i5) + (922746880 * i6) + (671350784 * i14);
        int i16 = (i3 * (-573803825)) + 196542130 + (i2 * (-573802789)) + (i9 * AppToAppConstants.ERROR_AUTH_CODE_EXPIRED) + (i11 * 518) + (i12 * 518) + (i4 * (-573803307)) + (i5 * (-843101306)) + (i6 * (-1524517520)) + (i14 * 458489856);
        switch (i15 + (i16 * i16 * 64749568)) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return WakelockPlusApiCompanion(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            case 7:
                return ToggleMessageCompanion(objArr);
            case 8:
                return ToggleMessage(objArr);
            case 9:
                return Messages_gKt(objArr);
            case 10:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 11:
                return ArtificialStackFrames(objArr);
            case 12:
                return WakelockPlusApiCodec(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    @Inject
    public ExchangePositionDataSourceImpl(ExchangeService exchangeService, Resources resources, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, ExchangeAveragePriceService exchangeAveragePriceService, ExchangeBffService exchangeBffService, Locale locale, CrashReporter crashReporter, RemoteConfigRepository remoteConfigRepository, CustomerCache customerCache, ExchangeQuoteService exchangeQuoteService, Environments environments) {
        Intrinsics.checkNotNullParameter(exchangeService, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(exchangeAveragePriceService, "");
        Intrinsics.checkNotNullParameter(exchangeBffService, "");
        Intrinsics.checkNotNullParameter(locale, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(exchangeQuoteService, "");
        Intrinsics.checkNotNullParameter(environments, "");
        this.WakelockPlusApiCodec = exchangeService;
        this.ToggleMessageCompanion = resources;
        this.WakelockPlusApiCompanion = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = exchangeAveragePriceService;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = exchangeBffService;
        this.ToggleMessage = locale;
        this.WakelockPlusApi = crashReporter;
        this.Messages_gKt = remoteConfigRepository;
        this.IsEnabledMessage = customerCache;
        this.ColorUtils = exchangeQuoteService;
        this.IsEnabledMessageCompanion = environments;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 41;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        MaybeSource maybeSource = (MaybeSource) function1.invoke(obj);
        int i3 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return maybeSource;
        }
        obj2.hashCode();
        throw null;
    }

    private static final MaybeSource FlutterError(ExchangePositionDataSourceImpl exchangePositionDataSourceImpl, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(exchangePositionDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        Maybe<List<StockPosition>> maybeMessages_gKt = exchangePositionDataSourceImpl.Messages_gKt((List<Custody>) list);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda25
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 97;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                List listColorUtilsCompanion = ExchangePositionDataSourceImpl.ColorUtilsCompanion((List) obj);
                int i5 = ColorUtilsCompanion + 1;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return listColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        MaybeSource map = maybeMessages_gKt.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda26
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 83;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    obj2.hashCode();
                    throw null;
                }
                List list2 = (List) ExchangePositionDataSourceImpl.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -2017937780, 2017937787, new Object[]{function1, obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
                int i4 = FlutterError + 49;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return list2;
                }
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = WakelockPlusApiCompanioncodec2 + 23;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final List ICustomTabsService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 71;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 51;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private static final List ToggleMessage(List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            CollectionsKt.toMutableList((Collection) list);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(list, "");
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        int i3 = WakelockPlusApiCompanioncodec2 + 101;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 0 / 0;
        }
        return mutableList;
    }

    private static final MaybeSource ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 3;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        MaybeSource maybeSource = (MaybeSource) function1.invoke(obj);
        int i4 = ArtificialStackFrames + 91;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return maybeSource;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    @Override // br.com.xpinc.stock.exchange.data.ExchangePositionDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Maybe<java.util.List<br.com.xpinc.stock.exchange.domain.model.StockPosition>> ColorUtils() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.stock.exchange.data.service.ExchangeService r1 = r5.WakelockPlusApiCodec
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r2 = r5.IsEnabledMessage
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r2 = r2.ColorUtils()
            if (r2 == 0) goto L21
            int r3 = br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl.WakelockPlusApiCompanioncodec2
            int r3 = r3 + 5
            int r4 = r3 % 128
            br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl.ArtificialStackFrames = r4
            int r3 = r3 % r0
            java.lang.String r2 = r2.getAccount()
            if (r2 == 0) goto L21
            long r2 = java.lang.Long.parseLong(r2)
            goto L2c
        L21:
            int r2 = br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl.WakelockPlusApiCompanioncodec2
            int r2 = r2 + 101
            int r3 = r2 % 128
            br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl.ArtificialStackFrames = r3
            int r2 = r2 % r0
            r2 = 0
        L2c:
            java.lang.String r0 = ""
            io.reactivex.Single r1 = br.com.xpinc.stock.exchange.data.service.ExchangeService.DefaultImpls.IsEnabledMessageCompanion(r1, r2, r0)
            br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda11 r2 = new br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda11
            br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda0 r3 = new br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda0
            r3.<init>()
            r2.<init>()
            io.reactivex.Maybe r1 = r1.flatMapMaybe(r2)
            br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda20 r2 = new br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda20
            br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda19 r3 = new br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda19
            r3.<init>()
            r2.<init>()
            io.reactivex.Maybe r1 = r1.flatMap(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl.ColorUtils():io.reactivex.Maybe");
    }

    private static final MaybeSource ColorUtilsCompanion(ExchangePositionDataSourceImpl exchangePositionDataSourceImpl, List list) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 53;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(exchangePositionDataSourceImpl, "");
            Intrinsics.checkNotNullParameter(list, "");
            return exchangePositionDataSourceImpl.IsEnabledMessage((List<StockPosition>) list);
        }
        Intrinsics.checkNotNullParameter(exchangePositionDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        exchangePositionDataSourceImpl.IsEnabledMessage((List<StockPosition>) list);
        throw null;
    }

    private final Maybe<List<StockPosition>> Messages_gKt(final List<Custody> list) {
        Maybe<List<StockPosition>> maybeJust;
        int i = 2 % 2;
        List<Custody> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Custody) it.next()).getStock());
        }
        List<String> listDistinct = CollectionsKt.distinct(arrayList);
        List<String> list3 = listDistinct;
        if (list3 == null || list3.isEmpty()) {
            maybeJust = Maybe.just(CollectionsKt.emptyList());
            Intrinsics.checkNotNull(maybeJust);
            int i2 = ArtificialStackFrames + 19;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
        } else {
            Maybe<List<Quote>> maybeFlutterError = this.WakelockPlusApiCodec.FlutterError(listDistinct, this.Messages_gKt.IsEnabledMessage("stocks_connection_signalr"));
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda8
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 49;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    List list4 = (List) ExchangePositionDataSourceImpl.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -107237368, 107237371, new Object[]{this.ColorUtilsCompanion, list, (List) obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
                    int i7 = FlutterError + 9;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                    return list4;
                }
            };
            maybeJust = maybeFlutterError.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda9
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 71;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    List listWakelockPlusApi = ExchangePositionDataSourceImpl.WakelockPlusApi(function1, obj);
                    int i7 = IsEnabledMessage + 83;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    return listWakelockPlusApi;
                }
            });
            Intrinsics.checkNotNull(maybeJust);
        }
        int i4 = ArtificialStackFrames + 45;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return maybeJust;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 59;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private static final List ColorUtils(ExchangePositionDataSourceImpl exchangePositionDataSourceImpl, List list, List list2) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 15;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(exchangePositionDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        List<StockPosition> listIsEnabledMessageCompanion = ExchangeModelMapperKt.IsEnabledMessageCompanion(list2, exchangePositionDataSourceImpl.ToggleMessageCompanion, exchangePositionDataSourceImpl.ToggleMessage, list, exchangePositionDataSourceImpl.Messages_gKt.IEngagementSignalsCallbackDefault());
        int i4 = WakelockPlusApiCompanioncodec2 + 43;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 0;
        }
        return listIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangePositionDataSource
    public final Maybe<List<Quote>> ColorUtils(List<String> list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 35;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(list, "");
            return this.WakelockPlusApiCodec.FlutterError(CollectionsKt.distinct(list), this.Messages_gKt.IsEnabledMessage("stocks_connection_signalr"));
        }
        Intrinsics.checkNotNullParameter(list, "");
        this.WakelockPlusApiCodec.FlutterError(CollectionsKt.distinct(list), this.Messages_gKt.IsEnabledMessage("stocks_connection_signalr"));
        throw null;
    }

    private static final List _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 45;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = ArtificialStackFrames + 87;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangePositionDataSource
    public final Single<List<StockCustodyResponse>> IsEnabledMessage() {
        int i = 2 % 2;
        Single<Response<List<StockCustodyResponse>>> singleColorUtils = this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(this.IsEnabledMessageCompanion.FlutterError());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 107;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                List listColorUtils = ExchangePositionDataSourceImpl.ColorUtils((Response) obj);
                int i5 = ColorUtils + 103;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return listColorUtils;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                List listFlutterError = ExchangePositionDataSourceImpl.FlutterError(function1, obj);
                int i5 = ColorUtils + 125;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return listFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ArtificialStackFrames + 39;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) throws TimeoutException, UnauthorizedException {
        Response response = (Response) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        if (!response.rawResponse.isSuccessful()) {
            if (response.rawResponse.code() == 401) {
                throw new UnauthorizedException(ResponseBodyExtensionsKt.FlutterError(response.errorBody), null, 2, null);
            }
            throw new TimeoutException();
        }
        List list = (List) response.body;
        int i4 = ArtificialStackFrames + 85;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 14 / 0;
        }
        return list;
    }

    private static final List CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 9;
        ArtificialStackFrames = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i3 = ArtificialStackFrames + 27;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return list;
        }
        obj2.hashCode();
        throw null;
    }

    private static final List WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 119;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = ArtificialStackFrames + 61;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    private static final List WakelockPlusApiCompanion(List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 25;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        List list2 = CollectionsKt.toList(list);
        int i4 = WakelockPlusApiCompanioncodec2 + 89;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return list2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) throws Throwable {
        Throwable th;
        ArrayList arrayList;
        Custody custody;
        Throwable th2;
        Custody custody2;
        List list = (List) objArr[0];
        boolean z = true;
        List list2 = (List) objArr[1];
        Ref.ObjectRef objectRef = (Ref.ObjectRef) objArr[2];
        ExchangePositionDataSourceImpl exchangePositionDataSourceImpl = (ExchangePositionDataSourceImpl) objArr[3];
        Response response = (Response) objArr[4];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(objectRef, "");
        Intrinsics.checkNotNullParameter(exchangePositionDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        List list3 = (List) response.body;
        Throwable th3 = null;
        if (list3 != null) {
            List<QuoteSnapshotResponse> list4 = list3;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            for (QuoteSnapshotResponse quoteSnapshotResponse : list4) {
                List list5 = list;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : list5) {
                    int i2 = ArtificialStackFrames + 91;
                    WakelockPlusApiCompanioncodec2 = i2 % 128;
                    int i3 = i2 % 2;
                    if (Intrinsics.areEqual(((StockCustodyResponse) obj).getSymbol(), quoteSnapshotResponse.getName()) == z) {
                        int i4 = WakelockPlusApiCompanioncodec2 + 41;
                        ArtificialStackFrames = i4 % 128;
                        if (i4 % 2 != 0) {
                            arrayList3.add(obj);
                            throw th3;
                        }
                        arrayList3.add(obj);
                    }
                }
                StockCustodyResponse stockCustodyResponse = (StockCustodyResponse) CollectionsKt.first((List) arrayList3);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : list2) {
                    if ((Intrinsics.areEqual(((SecurityListResponse) obj2).getStock(), quoteSnapshotResponse.getName()) ^ z) != z) {
                        arrayList4.add(obj2);
                        int i5 = WakelockPlusApiCompanioncodec2 + 49;
                        ArtificialStackFrames = i5 % 128;
                        int i6 = i5 % 2;
                    }
                }
                SecurityListResponse securityListResponse = (SecurityListResponse) CollectionsKt.first((List) arrayList4);
                ArrayList arrayList5 = new ArrayList();
                for (Object obj3 : list5) {
                    if (Intrinsics.areEqual(((StockCustodyResponse) obj3).getSymbol(), quoteSnapshotResponse.getName())) {
                        int i7 = ArtificialStackFrames + 23;
                        WakelockPlusApiCompanioncodec2 = i7 % 128;
                        int i8 = i7 % 2;
                        arrayList5.add(obj3);
                    }
                }
                CustodyResponse dayTradeCustody = ((StockCustodyResponse) CollectionsKt.first((List) arrayList5)).getDayTradeCustody();
                if (dayTradeCustody != null) {
                    custody = dayTradeCustody.toCustody(quoteSnapshotResponse.getName(), stockCustodyResponse.getAccount());
                    int i9 = WakelockPlusApiCompanioncodec2 + 81;
                    ArtificialStackFrames = i9 % 128;
                    if (i9 % 2 != 0) {
                        int i10 = 3 % 4;
                    }
                } else {
                    custody = null;
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj4 : list5) {
                    if (Intrinsics.areEqual(((StockCustodyResponse) obj4).getSymbol(), quoteSnapshotResponse.getName())) {
                        int i11 = ArtificialStackFrames + 59;
                        WakelockPlusApiCompanioncodec2 = i11 % 128;
                        if (i11 % 2 == 0) {
                            arrayList6.add(obj4);
                            throw null;
                        }
                        arrayList6.add(obj4);
                    }
                }
                CustodyResponse swingTradeCustody = ((StockCustodyResponse) CollectionsKt.first((List) arrayList6)).getSwingTradeCustody();
                if (swingTradeCustody != null) {
                    int i12 = ArtificialStackFrames + 15;
                    WakelockPlusApiCompanioncodec2 = i12 % 128;
                    if (i12 % 2 == 0) {
                        swingTradeCustody.toCustody(quoteSnapshotResponse.getName(), stockCustodyResponse.getAccount());
                        Object obj5 = null;
                        obj5.hashCode();
                        throw null;
                    }
                    custody2 = swingTradeCustody.toCustody(quoteSnapshotResponse.getName(), stockCustodyResponse.getAccount());
                    th2 = null;
                } else {
                    th2 = null;
                    custody2 = null;
                }
                Quote quoteIsEnabledMessage = QuoteSnapshotMapperKt.IsEnabledMessage(quoteSnapshotResponse, securityListResponse);
                ((List) objectRef.element).add(quoteIsEnabledMessage);
                arrayList2.add(ExchangeModelMapperKt.FlutterError(quoteIsEnabledMessage, custody2, custody, true));
                th3 = th2;
                z = true;
            }
            th = th3;
            arrayList = arrayList2;
        } else {
            th = null;
            arrayList = null;
        }
        if (arrayList == null) {
            return th;
        }
        Maybe<List<StockPosition>> maybeIsEnabledMessage = exchangePositionDataSourceImpl.IsEnabledMessage(CollectionsKt.toMutableList((Collection) arrayList));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj6) {
                int i13 = 2 % 2;
                int i14 = ColorUtilsCompanion + 45;
                IsEnabledMessage = i14 % 128;
                int i15 = i14 % 2;
                List listWakelockPlusApi = ExchangePositionDataSourceImpl.WakelockPlusApi((List) obj6);
                int i16 = ColorUtilsCompanion + 91;
                IsEnabledMessage = i16 % 128;
                if (i16 % 2 != 0) {
                    return listWakelockPlusApi;
                }
                throw null;
            }
        };
        return (List) maybeIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda14
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj6) {
                int i13 = 2 % 2;
                int i14 = IsEnabledMessageCompanion + 47;
                FlutterError = i14 % 128;
                int i15 = i14 % 2;
                List listIsEnabledMessage = ExchangePositionDataSourceImpl.IsEnabledMessage(function1, obj6);
                int i16 = FlutterError + 1;
                IsEnabledMessageCompanion = i16 % 128;
                if (i16 % 2 == 0) {
                    return listIsEnabledMessage;
                }
                Object obj7 = null;
                obj7.hashCode();
                throw null;
            }
        }).blockingGet();
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.util.List] */
    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        final ExchangePositionDataSourceImpl exchangePositionDataSourceImpl = (ExchangePositionDataSourceImpl) objArr[0];
        final List list = (List) objArr[1];
        final List list2 = (List) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        List list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            int i2 = ArtificialStackFrames + 53;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            if (i2 % 2 == 0) {
                ((StockCustodyResponse) it.next()).getSymbol();
                throw null;
            }
            String symbol = ((StockCustodyResponse) it.next()).getSymbol();
            if (symbol == null || symbol == null) {
                symbol = "";
            }
            arrayList.add(symbol);
            int i3 = ArtificialStackFrames + 33;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
        }
        List<String> listDistinct = CollectionsKt.distinct(arrayList);
        if (listDistinct.isEmpty()) {
            return new Pair(Single.just(CollectionsKt.emptyList()), CollectionsKt.emptyList());
        }
        Single<Response<List<QuoteSnapshotResponse>>> singleColorUtils = exchangePositionDataSourceImpl.ColorUtils.ColorUtils(listDistinct);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 0;
            private static int WakelockPlusApi = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = WakelockPlusApi + 67;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                List list4 = list;
                if (i7 == 0) {
                    return ExchangePositionDataSourceImpl.IsEnabledMessageCompanion(list4, list2, objectRef, exchangePositionDataSourceImpl, (Response) obj);
                }
                ExchangePositionDataSourceImpl.IsEnabledMessageCompanion(list4, list2, objectRef, exchangePositionDataSourceImpl, (Response) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        SingleSource map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda18
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 85;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                List listToggleMessageCompanion = ExchangePositionDataSourceImpl.ToggleMessageCompanion(function1, obj);
                int i8 = IsEnabledMessageCompanion + 87;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                return listToggleMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        return new Pair(map, CollectionsKt.toList((Iterable) objectRef.element));
    }

    private static final SingleSource ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 83;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ArtificialStackFrames + 41;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangePositionDataSource
    public final Single<StockPosition> ColorUtilsCompanion(final StockCustody stockCustody, final SecurityList securityList) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockCustody, "");
        Intrinsics.checkNotNullParameter(securityList, "");
        ExchangeQuoteService exchangeQuoteService = this.ColorUtils;
        String symbol = stockCustody.getSymbol();
        if (symbol == null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 31;
            ArtificialStackFrames = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 52 / 0;
            }
            symbol = "";
        }
        Single<Response<List<QuoteSnapshotResponse>>> singleColorUtils = exchangeQuoteService.ColorUtils(CollectionsKt.listOf(symbol));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda15
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 39;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                SecurityList securityList2 = securityList;
                if (i6 == 0) {
                    return ExchangePositionDataSourceImpl.ColorUtils(securityList2, stockCustody, (Response) obj);
                }
                SingleSource singleSourceColorUtils = ExchangePositionDataSourceImpl.ColorUtils(securityList2, stockCustody, (Response) obj);
                int i7 = 45 / 0;
                return singleSourceColorUtils;
            }
        };
        Single singleFlatMap = singleColorUtils.flatMap(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda16
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 35;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                SingleSource singleSourceArtificialStackFrames = ExchangePositionDataSourceImpl.ArtificialStackFrames(function1, obj);
                if (i6 != 0) {
                    int i7 = 92 / 0;
                }
                return singleSourceArtificialStackFrames;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i4 = WakelockPlusApiCompanioncodec2 + 101;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return singleFlatMap;
    }

    private static final SingleSource IsEnabledMessage(SecurityList securityList, StockCustody stockCustody, Response response) {
        Single singleError;
        int i;
        QuoteSnapshotResponse quoteSnapshotResponse;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(securityList, "");
        Intrinsics.checkNotNullParameter(stockCustody, "");
        Intrinsics.checkNotNullParameter(response, "");
        if (response.rawResponse.code() == 200) {
            List list = (List) response.body;
            Quote domain = (list == null || (quoteSnapshotResponse = (QuoteSnapshotResponse) list.get(0)) == null) ? null : quoteSnapshotResponse.toDomain(securityList);
            singleError = Single.just(domain != null ? ExchangeModelMapperKt.FlutterError(domain, stockCustody.getSwingTradeCustody(), stockCustody.getDayTradeCustody(), true) : null);
            Intrinsics.checkNotNull(singleError);
        } else {
            if (response.rawResponse.code() == 400) {
                singleError = Single.error(new BadRequestException(null, null, 3, null));
                Intrinsics.checkNotNull(singleError);
                i = ArtificialStackFrames + 45;
            } else {
                singleError = Single.error(new TimeoutException());
                Intrinsics.checkNotNull(singleError);
                i = ArtificialStackFrames + 3;
            }
            WakelockPlusApiCompanioncodec2 = i % 128;
            int i3 = i % 2;
        }
        return singleError;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        MaybeSource maybeSource = (MaybeSource) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 61;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return maybeSource;
    }

    private static final MaybeSource IsEnabledMessageCompanion(final ExchangePositionDataSourceImpl exchangePositionDataSourceImpl, final List list, final List list2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(exchangePositionDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Maybe maybeFromCallable = Maybe.fromCallable(new Callable() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 65;
                FlutterError = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    obj.hashCode();
                    throw null;
                }
                List list3 = (List) ExchangePositionDataSourceImpl.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -626121230, 626121232, new Object[]{this.IsEnabledMessageCompanion, list, list2}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
                int i4 = FlutterError + 61;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return list3;
                }
                obj.hashCode();
                throw null;
            }
        });
        int i2 = WakelockPlusApiCompanioncodec2 + 19;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return maybeFromCallable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final List WakelockPlusApiCompanion(ExchangePositionDataSourceImpl exchangePositionDataSourceImpl, List list, List list2) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 27;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(exchangePositionDataSourceImpl, "");
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(list2, "");
            exchangePositionDataSourceImpl.ColorUtilsCompanion((List<StockPosition>) list, (List<StockPositionAveragePriceResponse>) list2);
            return list;
        }
        Intrinsics.checkNotNullParameter(exchangePositionDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        exchangePositionDataSourceImpl.ColorUtilsCompanion((List<StockPosition>) list, (List<StockPositionAveragePriceResponse>) list2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final List ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 105;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = ArtificialStackFrames + 71;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangePositionDataSource
    public final Maybe<List<StockPosition>> IsEnabledMessage(final List<StockPosition> list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Single<List<StockPositionAveragePriceResponse>> singleFlutterError = FlutterError();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda21
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 87;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    return (MaybeSource) ExchangePositionDataSourceImpl.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1529595173, -1529595173, new Object[]{this.ColorUtilsCompanion, list, (List) obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
                }
                int i4 = 15 / 0;
                return (MaybeSource) ExchangePositionDataSourceImpl.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1529595173, -1529595173, new Object[]{this.ColorUtilsCompanion, list, (List) obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
            }
        };
        Maybe<R> maybeFlatMapMaybe = singleFlutterError.flatMapMaybe(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda22
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 113;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                MaybeSource maybeSourceToggleMessage = ExchangePositionDataSourceImpl.ToggleMessage(function1, obj);
                int i5 = IsEnabledMessage + 121;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return maybeSourceToggleMessage;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda23
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 99;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    ExchangePositionDataSourceImpl.ColorUtils(this.ColorUtilsCompanion, list, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                List listColorUtils = ExchangePositionDataSourceImpl.ColorUtils(this.ColorUtilsCompanion, list, (Throwable) obj);
                int i4 = ColorUtils + 63;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return listColorUtils;
            }
        };
        Maybe<List<StockPosition>> maybeOnErrorReturn = maybeFlatMapMaybe.onErrorReturn(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda24
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function13 = function12;
                if (i4 == 0) {
                    return ExchangePositionDataSourceImpl.IsEnabledMessageCompanion(function13, obj);
                }
                ExchangePositionDataSourceImpl.IsEnabledMessageCompanion(function13, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(maybeOnErrorReturn, "");
        int i2 = ArtificialStackFrames + 17;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return maybeOnErrorReturn;
    }

    private static final List IsEnabledMessage(ExchangePositionDataSourceImpl exchangePositionDataSourceImpl, List list, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 103;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(exchangePositionDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(th, "");
        exchangePositionDataSourceImpl.WakelockPlusApi.FlutterError(th);
        int i4 = WakelockPlusApiCompanioncodec2 + 81;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private final Single<List<StockPositionAveragePriceResponse>> FlutterError() {
        int i = 2 % 2;
        if (this.Messages_gKt.IsEnabledMessage("stocks_connection_signalr")) {
            return WakelockPlusApiCompanion();
        }
        if (!(!this.Messages_gKt.ICustomTabsCallbackStubProxy())) {
            int i2 = WakelockPlusApiCompanioncodec2 + 89;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError();
        }
        Single<List<StockPositionAveragePriceResponse>> singleIsEnabledMessageCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanioncodec2 + 55;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessageCompanion;
    }

    private static final List ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 31;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i3 = 9 / 0;
        return list;
    }

    private final Single<List<StockPositionAveragePriceResponse>> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        Single<List<StockPositionAveragePriceResponse>> singleSubscribeOn = this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError().observeOn(this.WakelockPlusApiCompanion).subscribeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                List list = (List) ExchangePositionDataSourceImpl.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 832340317, -832340311, new Object[]{(List) obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
                int i5 = IsEnabledMessage + 69;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return list;
            }
        };
        Single map = singleSubscribeOn.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    ExchangePositionDataSourceImpl.WakelockPlusApiCompanion(function1, obj);
                    throw null;
                }
                List listWakelockPlusApiCompanion = ExchangePositionDataSourceImpl.WakelockPlusApiCompanion(function1, obj);
                int i4 = IsEnabledMessage + 83;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return listWakelockPlusApiCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCompanioncodec2 + 119;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private final void ColorUtilsCompanion(List<StockPosition> list, List<StockPositionAveragePriceResponse> list2) {
        Object obj;
        Object next;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0 ? list.size() > 1 : list.size() > 1) {
            CollectionsKt.sortWith(list, new Comparator() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$updatePosition$$inlined$sortBy$1
                private static int $FlutterError = 1;
                private static int $IsEnabledMessage;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int i3 = 2 % 2;
                    int i4 = $IsEnabledMessage + 13;
                    $FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    int iCompareValues = ComparisonsKt.compareValues(((StockPosition) t).getStock(), ((StockPosition) t2).getStock());
                    int i6 = $IsEnabledMessage + 63;
                    $FlutterError = i6 % 128;
                    if (i6 % 2 == 0) {
                        int i7 = 8 / 0;
                    }
                    return iCompareValues;
                }
            });
        }
        List<StockPositionAveragePriceResponse> list3 = list2;
        CollectionsKt.sortedWith(list3, new Comparator() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$updatePosition$$inlined$sortedBy$1
            private static int $IsEnabledMessage = 1;
            private static int $IsEnabledMessageCompanion;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int i3 = 2 % 2;
                int i4 = $IsEnabledMessage + 15;
                $IsEnabledMessageCompanion = i4 % 128;
                StockPositionAveragePriceResponse stockPositionAveragePriceResponse = (StockPositionAveragePriceResponse) t;
                if (i4 % 2 == 0) {
                    return ComparisonsKt.compareValues(stockPositionAveragePriceResponse.getSymbol(), ((StockPositionAveragePriceResponse) t2).getSymbol());
                }
                ComparisonsKt.compareValues(stockPositionAveragePriceResponse.getSymbol(), ((StockPositionAveragePriceResponse) t2).getSymbol());
                throw null;
            }
        });
        int i3 = 0;
        for (Object obj2 : list) {
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            StockPosition stockPosition = (StockPosition) obj2;
            Iterator<T> it = list3.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                int i4 = WakelockPlusApiCompanioncodec2 + 39;
                ArtificialStackFrames = i4 % 128;
                int i5 = i4 % 2;
                next = it.next();
                if (Intrinsics.areEqual(stockPosition.getStock(), ((StockPositionAveragePriceResponse) next).getSymbol())) {
                    break;
                }
            }
            StockPositionAveragePriceResponse stockPositionAveragePriceResponse = (StockPositionAveragePriceResponse) next;
            if (stockPositionAveragePriceResponse != null) {
                int i6 = WakelockPlusApiCompanioncodec2 + 97;
                ArtificialStackFrames = i6 % 128;
                if (i6 % 2 != 0) {
                    list.set(i3, stockPosition.updateAveragePrice(stockPositionAveragePriceResponse));
                    obj.hashCode();
                    throw null;
                }
                list.set(i3, stockPosition.updateAveragePrice(stockPositionAveragePriceResponse));
            } else {
                list.set(i3, stockPosition.updateAveragePrice((StockPositionAveragePriceResponse) null));
            }
            i3++;
        }
        int i7 = WakelockPlusApiCompanioncodec2 + 121;
        ArtificialStackFrames = i7 % 128;
        int i8 = i7 % 2;
    }

    @Override // br.com.xpinc.stock.exchange.domain.ExchangeListeners
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 3;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        super.WakelockPlusApiCompanioncodec2();
        int i4 = ArtificialStackFrames + 83;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.stock.exchange.domain.ExchangeListeners
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        super.WakelockPlusApiCodec();
        int i4 = ArtificialStackFrames + 61;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangePositionDataSource
    public final Completable FlutterError(List<String> list) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 17;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Completable completableIsEnabledMessage = this.WakelockPlusApiCodec.IsEnabledMessage(list);
        int i4 = WakelockPlusApiCompanioncodec2 + 31;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return completableIsEnabledMessage;
    }

    private static final SingleSource ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 41;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangePositionDataSource
    public final Single<StockCustody> IsEnabledMessageCompanion(final String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Single<Response<List<StockCustodyResponse>>> singleColorUtils = this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(this.IsEnabledMessageCompanion.FlutterError());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 15;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                String str2 = str;
                Response response = (Response) obj;
                if (i4 == 0) {
                    return ExchangePositionDataSourceImpl.ColorUtilsCompanion(str2, response);
                }
                ExchangePositionDataSourceImpl.ColorUtilsCompanion(str2, response);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleFlatMap = singleColorUtils.flatMap(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 121;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                SingleSource singleSource = (SingleSource) ExchangePositionDataSourceImpl.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1047008768, -1047008759, new Object[]{function1, obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
                int i4 = ColorUtils + 99;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleSource;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = ArtificialStackFrames + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 8 / 0;
        }
        return singleFlatMap;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        Single singleError;
        Object next;
        String str = (String) objArr[0];
        Response response = (Response) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(response, "");
        StockCustody domain = null;
        if (response.rawResponse.code() == 200) {
            List list = (List) response.body;
            if (list != null) {
                int i2 = WakelockPlusApiCompanioncodec2 + 79;
                ArtificialStackFrames = i2 % 128;
                int i3 = i2 % 2;
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    int i4 = WakelockPlusApiCompanioncodec2 + 105;
                    ArtificialStackFrames = i4 % 128;
                    if (i4 % 2 != 0) {
                        Intrinsics.areEqual(((StockCustodyResponse) it.next()).getSymbol(), str);
                        domain.hashCode();
                        throw null;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(((StockCustodyResponse) next).getSymbol(), str)) {
                        break;
                    }
                }
                StockCustodyResponse stockCustodyResponse = (StockCustodyResponse) next;
                if (stockCustodyResponse != null) {
                    domain = stockCustodyResponse.toDomain();
                }
            }
            singleError = Single.just(domain);
            Intrinsics.checkNotNull(singleError);
            int i5 = WakelockPlusApiCompanioncodec2 + 105;
            ArtificialStackFrames = i5 % 128;
            int i6 = i5 % 2;
        } else if (response.rawResponse.code() == 400) {
            singleError = Single.error(new BadRequestException(null, null, 3, null));
            Intrinsics.checkNotNull(singleError);
        } else {
            singleError = Single.error(new TimeoutException());
            Intrinsics.checkNotNull(singleError);
        }
        return singleError;
    }

    private static final StockPositionAveragePrice ColorUtilsCompanion(StockPositionAveragePriceResponse stockPositionAveragePriceResponse) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 67;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionAveragePriceResponse, "");
        StockPositionAveragePrice domain = stockPositionAveragePriceResponse.toDomain();
        int i4 = WakelockPlusApiCompanioncodec2 + 23;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return domain;
        }
        throw null;
    }

    private static final StockPositionAveragePrice ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 31;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        StockPositionAveragePrice stockPositionAveragePrice = (StockPositionAveragePrice) function1.invoke(obj);
        int i4 = ArtificialStackFrames + 65;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return stockPositionAveragePrice;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangePositionDataSource
    public final Single<StockPositionAveragePrice> ColorUtils(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Single<StockPositionAveragePriceResponse> singleColorUtilsCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(str, this.IsEnabledMessageCompanion.FlutterError());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 25;
                ColorUtilsCompanion = i3 % 128;
                StockPositionAveragePriceResponse stockPositionAveragePriceResponse = (StockPositionAveragePriceResponse) obj;
                if (i3 % 2 != 0) {
                    ExchangePositionDataSourceImpl.IsEnabledMessageCompanion(stockPositionAveragePriceResponse);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                StockPositionAveragePrice stockPositionAveragePriceIsEnabledMessageCompanion = ExchangePositionDataSourceImpl.IsEnabledMessageCompanion(stockPositionAveragePriceResponse);
                int i4 = ColorUtilsCompanion + 61;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return stockPositionAveragePriceIsEnabledMessageCompanion;
            }
        };
        Single map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 59;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockPositionAveragePrice stockPositionAveragePriceMessages_gKt = ExchangePositionDataSourceImpl.Messages_gKt(function1, obj);
                int i5 = ColorUtilsCompanion + 109;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return stockPositionAveragePriceMessages_gKt;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/ExchangePositionDataSourceImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceICustomTabsServiceDefault = ICustomTabsServiceDefault(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 75;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceICustomTabsServiceDefault;
        }
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            ICustomTabsService(function1, obj);
            throw null;
        }
        List listICustomTabsService = ICustomTabsService(function1, obj);
        int i3 = ArtificialStackFrames + 53;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return listICustomTabsService;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        List list = (List) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 37;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        List listToggleMessageCompanion = ToggleMessageCompanion(list);
        int i4 = WakelockPlusApiCompanioncodec2 + 49;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return listToggleMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ExchangePositionDataSourceImpl exchangePositionDataSourceImpl = (ExchangePositionDataSourceImpl) objArr[0];
        List list = (List) objArr[1];
        List list2 = (List) objArr[2];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtils = ColorUtils(exchangePositionDataSourceImpl, list, list2);
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        return listColorUtils;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ExchangePositionDataSourceImpl exchangePositionDataSourceImpl = (ExchangePositionDataSourceImpl) objArr[0];
        List list = (List) objArr[1];
        List list2 = (List) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 31;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanion(exchangePositionDataSourceImpl, list, list2);
        }
        WakelockPlusApiCompanion(exchangePositionDataSourceImpl, list, list2);
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ExchangePositionDataSourceImpl exchangePositionDataSourceImpl = (ExchangePositionDataSourceImpl) objArr[0];
        List list = (List) objArr[1];
        List list2 = (List) objArr[2];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 61;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        MaybeSource maybeSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(exchangePositionDataSourceImpl, list, list2);
        int i4 = ArtificialStackFrames + 25;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return maybeSourceIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangePositionDataSource
    public final Pair<Single<List<StockPosition>>, List<Quote>> IsEnabledMessage(List<StockCustodyResponse> list, List<SecurityListResponse> list2) {
        return (Pair) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -1355778346, 1355778351, new Object[]{this, list, list2}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
    }

    private static final MaybeSource ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        return (MaybeSource) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 422008906, -422008898, new Object[]{function1, obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
    }

    private static final List ToggleMessageCompanion(List list) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 9;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        int i4 = ArtificialStackFrames + 123;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
        return list;
    }

    private static final SingleSource IsEnabledMessageCompanion(String str, Response response) {
        return (SingleSource) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1431085211, -1431085200, new Object[]{str, response}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
    }

    private static final List IsEnabledMessageCompanion(Response response) {
        return (List) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 585512684, -585512672, new Object[]{response}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
    }

    private static final MaybeSource _BOUNDARY(Function1 function1, Object obj) {
        return (MaybeSource) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1984999267, -1984999257, new Object[]{function1, obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
    }

    private static final List ColorUtilsCompanion(List list, List list2, Ref.ObjectRef objectRef, ExchangePositionDataSourceImpl exchangePositionDataSourceImpl, Response response) {
        return (List) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -44093744, 44093748, new Object[]{list, list2, objectRef, exchangePositionDataSourceImpl, response}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
    }

    private static final List WakelockPlusApiCodec(Function1 function1, Object obj) {
        return (List) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -1261152801, 1261152802, new Object[]{function1, obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        FlutterError = new Companion(defaultConstructorMarker);
        int i = ICustomTabsCallbackDefault + 9;
        _BOUNDARY = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ MaybeSource WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return (MaybeSource) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 422008906, -422008898, new Object[]{function1, obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 49;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceICustomTabsCallback = ICustomTabsCallback(function1, obj);
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 21;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return singleSourceICustomTabsCallback;
    }

    public static /* synthetic */ MaybeSource WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 123;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        MaybeSource maybeSourceICustomTabsServiceStubProxy = ICustomTabsServiceStubProxy(function1, obj);
        int i4 = ArtificialStackFrames + 23;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return maybeSourceICustomTabsServiceStubProxy;
    }

    public static /* synthetic */ MaybeSource ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 83;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return (MaybeSource) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1984999267, -1984999257, new Object[]{function1, obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
        }
        Object[] objArr = {function1, obj};
        int i3 = 91 / 0;
        return (MaybeSource) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1984999267, -1984999257, objArr, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
    }

    public static /* synthetic */ List WakelockPlusApi(List list) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 17;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        List listWakelockPlusApiCompanion = WakelockPlusApiCompanion(list);
        int i4 = ArtificialStackFrames + 87;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 90 / 0;
        }
        return listWakelockPlusApiCompanion;
    }

    public static /* synthetic */ StockPositionAveragePrice Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return ICustomTabsCallbackStub(function1, obj);
        }
        ICustomTabsCallbackStub(function1, obj);
        throw null;
    }

    public static /* synthetic */ List ColorUtilsCompanion(List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 55;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        List listToggleMessage = ToggleMessage(list);
        if (i3 != 0) {
            int i4 = 67 / 0;
        }
        int i5 = ArtificialStackFrames + 91;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            return listToggleMessage;
        }
        throw null;
    }

    public static /* synthetic */ List ColorUtilsCompanion(ExchangePositionDataSourceImpl exchangePositionDataSourceImpl, List list, List list2) {
        return (List) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -107237368, 107237371, new Object[]{exchangePositionDataSourceImpl, list, list2}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
    }

    public static /* synthetic */ List ColorUtils(Response response) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        List list = (List) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 585512684, -585512672, new Object[]{response}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
        int i3 = ArtificialStackFrames + 1;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public static /* synthetic */ List IsEnabledMessage(ExchangePositionDataSourceImpl exchangePositionDataSourceImpl, List list, List list2) {
        return (List) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -626121230, 626121232, new Object[]{exchangePositionDataSourceImpl, list, list2}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
    }

    public static /* synthetic */ MaybeSource IsEnabledMessage(ExchangePositionDataSourceImpl exchangePositionDataSourceImpl, List list) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 81;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        MaybeSource maybeSourceColorUtilsCompanion = ColorUtilsCompanion(exchangePositionDataSourceImpl, list);
        if (i3 == 0) {
            int i4 = 84 / 0;
        }
        return maybeSourceColorUtilsCompanion;
    }

    public static /* synthetic */ List WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 35;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        List listICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy(function1, obj);
        int i4 = ArtificialStackFrames + 113;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return listICustomTabsCallbackStubProxy;
    }

    public static /* synthetic */ StockPositionAveragePrice IsEnabledMessageCompanion(StockPositionAveragePriceResponse stockPositionAveragePriceResponse) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        StockPositionAveragePrice stockPositionAveragePriceColorUtilsCompanion = ColorUtilsCompanion(stockPositionAveragePriceResponse);
        int i4 = WakelockPlusApiCompanioncodec2 + 65;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return stockPositionAveragePriceColorUtilsCompanion;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(String str, Response response) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 15;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSource = (SingleSource) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1431085211, -1431085200, new Object[]{str, response}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
        int i4 = WakelockPlusApiCompanioncodec2 + 15;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    public static /* synthetic */ List WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 27;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        List list = (List) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -1261152801, 1261152802, new Object[]{function1, obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
        int i4 = WakelockPlusApiCompanioncodec2 + 101;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ List ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        List listCoroutineDebuggingKt = CoroutineDebuggingKt(function1, obj);
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
        return listCoroutineDebuggingKt;
    }

    public static /* synthetic */ List FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 13;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            _CREATION(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        List list_CREATION = _CREATION(function1, obj);
        int i3 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return list_CREATION;
    }

    public static /* synthetic */ SingleSource ColorUtils(SecurityList securityList, StockCustody stockCustody, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 21;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(securityList, stockCustody, response);
        int i4 = WakelockPlusApiCompanioncodec2 + 51;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessage;
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(List list) {
        return (List) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 832340317, -832340311, new Object[]{list}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 49;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return ICustomTabsCallbackDefault(function1, obj);
        }
        ICustomTabsCallbackDefault(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ List ColorUtils(ExchangePositionDataSourceImpl exchangePositionDataSourceImpl, List list, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 43;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        List listIsEnabledMessage = IsEnabledMessage(exchangePositionDataSourceImpl, list, th);
        if (i3 == 0) {
            int i4 = 25 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 61;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            return listIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        return (SingleSource) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1047008768, -1047008759, new Object[]{function1, obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
    }

    public static /* synthetic */ List IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 95;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        List listWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 25;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return listWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ MaybeSource ColorUtils(ExchangePositionDataSourceImpl exchangePositionDataSourceImpl, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 91;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(exchangePositionDataSourceImpl, list);
        }
        FlutterError(exchangePositionDataSourceImpl, list);
        throw null;
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(List list, List list2, Ref.ObjectRef objectRef, ExchangePositionDataSourceImpl exchangePositionDataSourceImpl, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 83;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[5];
        if (i2 % 2 != 0) {
            objArr[0] = list;
            objArr[1] = list2;
            objArr[2] = objectRef;
            objArr[3] = exchangePositionDataSourceImpl;
            objArr[4] = response;
            throw null;
        }
        objArr[0] = list;
        objArr[1] = list2;
        objArr[2] = objectRef;
        objArr[3] = exchangePositionDataSourceImpl;
        objArr[4] = response;
        List list3 = (List) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -44093744, 44093748, objArr, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
        int i3 = ArtificialStackFrames + 13;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return list3;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ MaybeSource FlutterError(ExchangePositionDataSourceImpl exchangePositionDataSourceImpl, List list, List list2) {
        return (MaybeSource) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1529595173, -1529595173, new Object[]{exchangePositionDataSourceImpl, list, list2}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
    }

    public static /* synthetic */ List ColorUtils(Function1 function1, Object obj) {
        return (List) IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -2017937780, 2017937787, new Object[]{function1, obj}, BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError(), BuildersKt$post$$inlined$request$5.FlutterError());
    }
}
