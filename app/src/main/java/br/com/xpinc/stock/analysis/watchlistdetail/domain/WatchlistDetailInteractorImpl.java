package br.com.xpinc.stock.analysis.watchlistdetail.domain;

import br.com.xpinc.mobile.commons.dynamiclink.data.DynamicLinkRepository;
import br.com.xpinc.mobile.commons.dynamiclink.models.DynamicLinkModel;
import br.com.xpinc.mobile.commons.dynamiclink.models.GoogleAnalyticsModel;
import br.com.xpinc.mobile.commons.dynamiclink.models.SocialMetaTag;
import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.platform.PlatformProvider;
import br.com.xpinc.stock.analysis.insight.data.InsightsRepository;
import br.com.xpinc.stock.analysis.insight.data.model.InsightContentResponse;
import br.com.xpinc.stock.analysis.watchlistdetail.data.WatchlistDetailRepository;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.CandleHistoryRequest;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.CandleHistoryResponse;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.ChartItem;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.WatchlistDetailPeriodicityResponse;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.CandleHistoryMapperKt;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailMapperKt;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailPeriodicityMapperKt;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.model.WatchlistDetail;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.model.WatchlistDetailGraphTime;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.model.WatchlistDetailPeriodicity;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.model.WatchlistDetailPeriodicityInterval;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commons.remoteConfig.model.SharingAnalytics;
import br.com.xpinc.stock.commons.remoteConfig.model.SharingData;
import br.com.xpinc.stock.commons.remoteConfig.model.SharingSocialMedia;
import br.com.xpinc.stock.dynamic.data.model.SelectableTextVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import com.appsamurai.storyly.j;
import com.dynatrace.android.agent.Global;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 C2\u00020\u0001:\u0001CBI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\u001c2\b\u0010\u0003\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016¢\u0006\u0004\b#\u0010$J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\"0\u00142\u0006\u0010\u0003\u001a\u00020\"H\u0016¢\u0006\u0004\b\u001a\u0010%J-\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020&0\u00142\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010'J1\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\"0\u00142\u001a\u0010\u0003\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010)0(0\u0014H\u0016¢\u0006\u0004\b\u0016\u0010*J#\u0010+\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010)0(0\u0014H\u0016¢\u0006\u0004\b+\u0010\u0017J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010/J\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u00100J\u001b\u0010\u001f\u001a\u0006*\u00020\u00060\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u00100J!\u0010+\u001a\u0004\u0018\u0001022\u0006\u0010\u0003\u001a\u0002012\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u00103J\u0019\u0010\u001f\u001a\u0004\u0018\u0001042\u0006\u0010\u0003\u001a\u000201H\u0002¢\u0006\u0004\b\u001f\u00105J\u000f\u0010\u001f\u001a\u000206H\u0016¢\u0006\u0004\b\u001f\u00107J\u000f\u00108\u001a\u000206H\u0016¢\u0006\u0004\b8\u00107R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00109R\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010+\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010<R\u0014\u0010\u0016\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010=R\u0014\u0010\u001d\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010>R\u0014\u0010:\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010?R\u0014\u0010#\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010@R\u0014\u00108\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010-\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010<"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/WatchlistDetailInteractorImpl;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/WatchlistDetailInteractor;", "Lbr/com/xpinc/stock/analysis/insight/data/InsightsRepository;", "p0", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WatchlistDetailRepository;", "p1", "", "p2", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "p3", "Ljava/util/Locale;", "p4", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p5", "Lbr/com/xpinc/mobile/commons/dynamiclink/data/DynamicLinkRepository;", "p6", "Lbr/com/xpinc/platform/PlatformProvider;", "p7", "<init>", "(Lbr/com/xpinc/stock/analysis/insight/data/InsightsRepository;Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WatchlistDetailRepository;Ljava/lang/String;Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;Ljava/util/Locale;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;Lbr/com/xpinc/mobile/commons/dynamiclink/data/DynamicLinkRepository;Lbr/com/xpinc/platform/PlatformProvider;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "FlutterError", "()Lio/reactivex/Single;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "IsEnabledMessageCompanion", "()Lio/reactivex/Observable;", "", "ColorUtils", "()Z", "ColorUtilsCompanion", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Z", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetail;", "Messages_gKt", "()Lio/reactivex/Flowable;", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetail;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/ChartItem;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lkotlin/Pair;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightContent;", "(Lio/reactivex/Single;)Lio/reactivex/Single;", "IsEnabledMessage", "Lio/reactivex/Completable;", "ToggleMessage", "()Lio/reactivex/Completable;", "(Ljava/lang/String;)Lio/reactivex/Single;", "(Ljava/lang/String;)Ljava/lang/String;", "Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingData;", "Lbr/com/xpinc/mobile/commons/dynamiclink/models/SocialMetaTag;", "(Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingData;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/dynamiclink/models/SocialMetaTag;", "Lbr/com/xpinc/mobile/commons/dynamiclink/models/GoogleAnalyticsModel;", "(Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingData;)Lbr/com/xpinc/mobile/commons/dynamiclink/models/GoogleAnalyticsModel;", "", "()V", "ToggleMessageCompanion", "Lbr/com/xpinc/stock/analysis/insight/data/InsightsRepository;", "WakelockPlusApi", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WatchlistDetailRepository;", "Ljava/lang/String;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "Ljava/util/Locale;", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "Lbr/com/xpinc/mobile/commons/dynamiclink/data/DynamicLinkRepository;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/platform/PlatformProvider;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistDetailInteractorImpl implements WatchlistDetailInteractor {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final DynamicLinkRepository Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Locale ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final InsightsRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ExchangeQuoteDataSource FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final SelectedFlavor WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final WatchlistDetailRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final PlatformProvider ToggleMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i2;
        int i8 = ~((~i6) | i7);
        int i9 = ~i;
        int i10 = ~(i9 | i2);
        int i11 = ~(i7 | i);
        int i12 = i8 | i10 | i11;
        int i13 = ~(i9 | i7 | i6);
        int i14 = (~(i6 | i7)) | i10 | i11;
        int i15 = i + i2 + i5 + (2052055731 * i3) + (1687666023 * i4);
        int i16 = i15 * i15;
        int i17 = (i * (-1966771951)) + 1000013824 + ((-1966771951) * i2) + ((-617538080) * i12) + ((-926307120) * i13) + (308769040 * i14) + (2019426304 * i5) + (632946688 * i3) + ((-741212160) * i4) + (2121465856 * i16);
        int i18 = (i * 1533266457) + 1248777597 + (i2 * 1533266457) + (i12 * (-800)) + (i13 * (-1200)) + (i14 * 400) + (i5 * 1533266057) + (i3 * 706030027) + (i4 * 1023530015) + (i16 * (-2088042496));
        switch (i17 + (i18 * i18 * 1434255360)) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return WakelockPlusApi(objArr);
            case 6:
                return ToggleMessageCompanion(objArr);
            case 7:
                return Messages_gKt(objArr);
            case 8:
                return ToggleMessage(objArr);
            case 9:
                return WakelockPlusApiCompanion(objArr);
            case 10:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 11:
                return WakelockPlusApiCodec(objArr);
            case 12:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 13:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 14:
                Pair pair = (Pair) objArr[0];
                int i19 = 2 % 2;
                Intrinsics.checkNotNullParameter(pair, "");
                Pair pair2 = new Pair(pair.getFirst(), WatchlistDetailPeriodicityMapperKt.FlutterError((List<WatchlistDetailPeriodicityResponse>) pair.getSecond()));
                int i20 = ArtificialStackFrames + 45;
                ToggleMessageCompanion = i20 % 128;
                int i21 = i20 % 2;
                return pair2;
            case 15:
                return ArtificialStackFrames(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    @Inject
    public WatchlistDetailInteractorImpl(InsightsRepository insightsRepository, WatchlistDetailRepository watchlistDetailRepository, String str, ExchangeQuoteDataSource exchangeQuoteDataSource, Locale locale, SelectedFlavor selectedFlavor, DynamicLinkRepository dynamicLinkRepository, PlatformProvider platformProvider) {
        Intrinsics.checkNotNullParameter(insightsRepository, "");
        Intrinsics.checkNotNullParameter(watchlistDetailRepository, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSource, "");
        Intrinsics.checkNotNullParameter(locale, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        Intrinsics.checkNotNullParameter(dynamicLinkRepository, "");
        Intrinsics.checkNotNullParameter(platformProvider, "");
        this.IsEnabledMessageCompanion = insightsRepository;
        this.ColorUtilsCompanion = watchlistDetailRepository;
        this.IsEnabledMessage = str;
        this.FlutterError = exchangeQuoteDataSource;
        this.ColorUtils = locale;
        this.WakelockPlusApi = selectedFlavor;
        this.Messages_gKt = dynamicLinkRepository;
        this.ToggleMessageCompanion = platformProvider;
        String scheme = platformProvider.getScheme();
        StringBuilder sb = new StringBuilder();
        sb.append(scheme);
        sb.append("watchlist-detail?productName=%s");
        this.ToggleMessage = sb.toString();
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor
    public final Single<ConnectionResult> FlutterError() {
        Single<ConnectionResult> singleMessages_gKt;
        int i = 2 % 2;
        if (this.FlutterError.IsEnabledMessage()) {
            singleMessages_gKt = Single.just(new ConnectionResult(true, null, null, 6, null));
            Intrinsics.checkNotNull(singleMessages_gKt);
            int i2 = ToggleMessageCompanion + 107;
            ArtificialStackFrames = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 5 / 4;
            }
        } else {
            singleMessages_gKt = this.FlutterError.Messages_gKt();
            int i4 = ArtificialStackFrames + 99;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 5 % 4;
            }
        }
        return singleMessages_gKt;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor
    public final Observable<StockExchangeConnectionState> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError.ToggleMessageCompanion();
        }
        int i3 = 44 / 0;
        return this.FlutterError.ToggleMessageCompanion();
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor
    public final boolean ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        try {
            SharingData sharingDataColorUtils = this.ColorUtilsCompanion.ColorUtils();
            if (sharingDataColorUtils == null) {
                return false;
            }
            int i4 = ArtificialStackFrames + 121;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return ColorUtilsCompanion(sharingDataColorUtils.getEnabled(), sharingDataColorUtils.getFixedIncomeEnabled());
            }
            ColorUtilsCompanion(sharingDataColorUtils.getEnabled(), sharingDataColorUtils.getFixedIncomeEnabled());
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean ColorUtilsCompanion(Boolean p0, Boolean p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        if (p0 != null) {
            if (!p0.booleanValue()) {
                if (!(!Intrinsics.areEqual(p1, Boolean.TRUE))) {
                    int i4 = ToggleMessageCompanion + 107;
                    ArtificialStackFrames = i4 % 128;
                    int i5 = i4 % 2;
                } else {
                    p0 = null;
                }
            }
            if (p0 != null) {
                return true;
            }
        }
        return false;
    }

    private static final boolean ColorUtilsCompanion(WatchlistDetailInteractorImpl watchlistDetailInteractorImpl, Quote quote) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailInteractorImpl, "");
        Intrinsics.checkNotNullParameter(quote, "");
        boolean zAreEqual = Intrinsics.areEqual(quote.getName(), watchlistDetailInteractorImpl.IsEnabledMessage);
        int i4 = ArtificialStackFrames + 79;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zAreEqual;
    }

    private static final boolean IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i3 = 89 / 0;
        return zBooleanValue;
    }

    private static final WatchlistDetail IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 75;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (WatchlistDetail) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor
    public final Flowable<WatchlistDetail> Messages_gKt() {
        int i = 2 % 2;
        Completable completableWakelockPlusApi = this.FlutterError.WakelockPlusApi();
        Flowable<Quote> flowableColorUtils = this.FlutterError.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 23;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(WatchlistDetailInteractorImpl.ColorUtils(this.IsEnabledMessage, (Quote) obj));
                int i5 = ColorUtilsCompanion + 101;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return boolValueOf;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable<Quote> flowableFilter = flowableColorUtils.filter(new Predicate() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    WatchlistDetailInteractorImpl.WakelockPlusApiCompanioncodec2(function1, obj);
                    throw null;
                }
                boolean zWakelockPlusApiCompanioncodec2 = WatchlistDetailInteractorImpl.WakelockPlusApiCompanioncodec2(function1, obj);
                int i4 = ColorUtils + 117;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return zWakelockPlusApiCompanioncodec2;
                }
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 57;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetail watchlistDetailIsEnabledMessage = WatchlistDetailInteractorImpl.IsEnabledMessage((Quote) obj);
                int i5 = IsEnabledMessageCompanion + 1;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return watchlistDetailIsEnabledMessage;
            }
        };
        Flowable<WatchlistDetail> flowableAndThen = completableWakelockPlusApi.andThen(flowableFilter.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                WatchlistDetail watchlistDetailIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 3;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    watchlistDetailIsEnabledMessage = WatchlistDetailInteractorImpl.IsEnabledMessage(function12, obj);
                    int i4 = 8 / 0;
                } else {
                    watchlistDetailIsEnabledMessage = WatchlistDetailInteractorImpl.IsEnabledMessage(function12, obj);
                }
                int i5 = FlutterError + 13;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return watchlistDetailIsEnabledMessage;
            }
        }));
        Intrinsics.checkNotNullExpressionValue(flowableAndThen, "");
        int i2 = ToggleMessageCompanion + 61;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return flowableAndThen;
    }

    private static final WatchlistDetail IsEnabledMessageCompanion(Quote quote) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quote, "");
        WatchlistDetail watchlistDetail = new WatchlistDetail(quote, null, null, null, null, null, null, 126, null);
        int i2 = ArtificialStackFrames + 11;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return watchlistDetail;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        ArtificialStackFrames = i2 % 128;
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

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor
    public final Single<WatchlistDetail> IsEnabledMessageCompanion(final WatchlistDetail p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableWakelockPlusApi = this.FlutterError.WakelockPlusApi();
        Maybe<Quote> maybeColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda17
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 101;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {p0, (Quote) obj};
                    return (SingleSource) WatchlistDetailInteractorImpl.IsEnabledMessage(-957143381, 957143385, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr);
                }
                Object[] objArr2 = {p0, (Quote) obj};
                int i4 = 86 / 0;
                return (SingleSource) WatchlistDetailInteractorImpl.IsEnabledMessage(-957143381, 957143385, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr2);
            }
        };
        Single<WatchlistDetail> singleAndThen = completableWakelockPlusApi.andThen(maybeColorUtilsCompanion.flatMapSingle(new Function() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda18
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 31;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessageCompanion = WatchlistDetailInteractorImpl.IsEnabledMessageCompanion(function1, obj);
                int i5 = FlutterError + 121;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceIsEnabledMessageCompanion;
            }
        }));
        Intrinsics.checkNotNullExpressionValue(singleAndThen, "");
        int i2 = ToggleMessageCompanion + 97;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return singleAndThen;
        }
        throw null;
    }

    private static final SingleSource IsEnabledMessageCompanion(final WatchlistDetail watchlistDetail, final Quote quote) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetail, "");
        Intrinsics.checkNotNullParameter(quote, "");
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    WatchlistDetailInteractorImpl.ColorUtilsCompanion(watchlistDetail, quote);
                    throw null;
                }
                WatchlistDetail watchlistDetailColorUtilsCompanion = WatchlistDetailInteractorImpl.ColorUtilsCompanion(watchlistDetail, quote);
                int i4 = IsEnabledMessage + 25;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 86 / 0;
                }
                return watchlistDetailColorUtilsCompanion;
            }
        });
        int i2 = ToggleMessageCompanion + 23;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return singleFromCallable;
    }

    private static final WatchlistDetail ColorUtils(WatchlistDetail watchlistDetail, Quote quote) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetail, "");
        Intrinsics.checkNotNullParameter(quote, "");
        watchlistDetail.setQuote(quote);
        int i4 = ArtificialStackFrames + 27;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return watchlistDetail;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final CandleHistoryResponse ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 59;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CandleHistoryResponse candleHistoryResponse = (CandleHistoryResponse) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 123;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return candleHistoryResponse;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final CandleHistoryResponse ColorUtilsCompanion(Response response) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        CandleHistoryResponse candleHistoryResponse = (CandleHistoryResponse) response.body;
        int i4 = ToggleMessageCompanion + 83;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return candleHistoryResponse;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ChartItem chartItem = (ChartItem) function1.invoke(obj);
        int i4 = ArtificialStackFrames + 65;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return chartItem;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor
    public final Single<ChartItem> IsEnabledMessageCompanion(String p0, String p1, String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Single<Response<CandleHistoryResponse>> singleIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(new CandleHistoryRequest(this.IsEnabledMessage, p0, p2));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda19
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 125;
                ColorUtilsCompanion = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 == 0) {
                    return WatchlistDetailInteractorImpl.ColorUtils(response);
                }
                WatchlistDetailInteractorImpl.ColorUtils(response);
                throw null;
            }
        };
        Single<R> map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda20
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 49;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                CandleHistoryResponse candleHistoryResponseArtificialStackFrames = WatchlistDetailInteractorImpl.ArtificialStackFrames(function1, obj);
                int i5 = ColorUtilsCompanion + 17;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return candleHistoryResponseArtificialStackFrames;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda21
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 49;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ChartItem chartItemColorUtils = WatchlistDetailInteractorImpl.ColorUtils(this.IsEnabledMessageCompanion, (CandleHistoryResponse) obj);
                int i5 = ColorUtils + 63;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return chartItemColorUtils;
            }
        };
        Single<ChartItem> map2 = map.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda23
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 5;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ChartItem chartItemToggleMessage = WatchlistDetailInteractorImpl.ToggleMessage(function12, obj);
                int i5 = ColorUtilsCompanion + 83;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return chartItemToggleMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "");
        int i2 = ToggleMessageCompanion + 107;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return map2;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Object next;
        WatchlistDetailInteractorImpl watchlistDetailInteractorImpl = (WatchlistDetailInteractorImpl) objArr[0];
        CandleHistoryResponse candleHistoryResponse = (CandleHistoryResponse) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailInteractorImpl, "");
        Intrinsics.checkNotNullParameter(candleHistoryResponse, "");
        Iterator<T> it = watchlistDetailInteractorImpl.FlutterError.FlutterError().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((Quote) next).getName(), watchlistDetailInteractorImpl.IsEnabledMessage)) {
                break;
            }
        }
        Quote quote = (Quote) next;
        Float fMaxOrNull = ArraysKt.maxOrNull(CandleHistoryMapperKt.IsEnabledMessageCompanion(candleHistoryResponse));
        float fFloatValue = 0.0f;
        float fFloatValue2 = fMaxOrNull != null ? fMaxOrNull.floatValue() : 0.0f;
        Float fMinOrNull = ArraysKt.minOrNull(CandleHistoryMapperKt.ColorUtils(candleHistoryResponse));
        if (fMinOrNull != null) {
            int i2 = ToggleMessageCompanion + 21;
            ArtificialStackFrames = i2 % 128;
            if (i2 % 2 == 0) {
                fFloatValue = fMinOrNull.floatValue();
                int i3 = 22 / 0;
            } else {
                fFloatValue = fMinOrNull.floatValue();
            }
        }
        float f = (fFloatValue2 - fFloatValue) / 3.0f;
        double d = fFloatValue2;
        ChartItem chartItem = new ChartItem(CandleHistoryMapperKt.FlutterError(candleHistoryResponse), CandleHistoryMapperKt.ColorUtilsCompanion(candleHistoryResponse), CandleHistoryMapperKt.IsEnabledMessage(candleHistoryResponse), CandleHistoryMapperKt.ColorUtilsCompanion(candleHistoryResponse, quote, watchlistDetailInteractorImpl.ColorUtils), CollectionsKt.listOf((Object[]) new String[]{String.valueOf(KotlinExtensionsKt.IsEnabledMessage(fFloatValue)), String.valueOf(KotlinExtensionsKt.IsEnabledMessage(fFloatValue + f)), String.valueOf(KotlinExtensionsKt.IsEnabledMessage(fFloatValue + (f * 2.0f))), String.valueOf(KotlinExtensionsKt.IsEnabledMessage(d))}), String.valueOf(KotlinExtensionsKt.IsEnabledMessage(d)));
        int i4 = ArtificialStackFrames + 93;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return chartItem;
    }

    private static final Pair ColorUtilsCompanion(List list, Quote quote) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(quote, "");
        Pair pair = new Pair(quote, list);
        int i2 = ToggleMessageCompanion + 109;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return pair;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 63;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 9;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return pair;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 109;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        throw null;
    }

    private static final SingleSource FlutterError(Single single, final Pair pair) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(single, "");
        Intrinsics.checkNotNullParameter(pair, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 41;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Pair pairIsEnabledMessage = WatchlistDetailInteractorImpl.IsEnabledMessage(pair, (Pair) obj);
                int i5 = ColorUtilsCompanion + 73;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return pairIsEnabledMessage;
            }
        };
        Single map = single.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                Pair pairWakelockPlusApi;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 17;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    pairWakelockPlusApi = WatchlistDetailInteractorImpl.WakelockPlusApi(function1, obj);
                    int i4 = 96 / 0;
                } else {
                    pairWakelockPlusApi = WatchlistDetailInteractorImpl.WakelockPlusApi(function1, obj);
                }
                int i5 = ColorUtilsCompanion + 123;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return pairWakelockPlusApi;
            }
        });
        int i2 = ArtificialStackFrames + 25;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 41 / 0;
        }
        return map;
    }

    private static final Pair ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 55;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return pair;
    }

    private static final Pair ColorUtils(Pair pair, Pair pair2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        Intrinsics.checkNotNullParameter(pair2, "");
        Pair pair3 = new Pair(pair2.getFirst(), new Pair(pair2.getSecond(), pair));
        int i2 = ArtificialStackFrames + 39;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pair3;
    }

    private static final SingleSource ICustomTabsService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = 4 / 0;
        return singleSource;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor
    public final Single<WatchlistDetail> FlutterError(final Single<Pair<Boolean, InsightContent>> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableWakelockPlusApi = this.FlutterError.WakelockPlusApi();
        Single singleZip = Single.zip(this.ColorUtilsCompanion.IsEnabledMessage(), this.FlutterError.ColorUtilsCompanion(this.IsEnabledMessage).toSingle(), new BiFunction() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 11;
                IsEnabledMessage = i3 % 128;
                List list = (List) obj;
                Quote quote = (Quote) obj2;
                if (i3 % 2 != 0) {
                    return WatchlistDetailInteractorImpl.ColorUtils(list, quote);
                }
                WatchlistDetailInteractorImpl.ColorUtils(list, quote);
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 23;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Pair pairColorUtils = WatchlistDetailInteractorImpl.ColorUtils((Pair) obj);
                int i5 = FlutterError + 123;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return pairColorUtils;
            }
        };
        Single map = singleZip.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda22
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 37;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    WatchlistDetailInteractorImpl.WakelockPlusApiCompanion(function1, obj);
                    throw null;
                }
                Pair pairWakelockPlusApiCompanion = WatchlistDetailInteractorImpl.WakelockPlusApiCompanion(function1, obj);
                int i4 = FlutterError + 5;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return pairWakelockPlusApiCompanion;
                }
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda26
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 5;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtilsCompanion = WatchlistDetailInteractorImpl.ColorUtilsCompanion(p0, (Pair) obj);
                int i5 = IsEnabledMessageCompanion + 123;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return singleSourceColorUtilsCompanion;
                }
                throw null;
            }
        };
        Single singleFlatMap = map.flatMap(new Function() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda27
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 75;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtilsCompanion = WatchlistDetailInteractorImpl.ColorUtilsCompanion(function12, obj);
                int i5 = ColorUtils + 35;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return singleSourceColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda28
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 37;
                FlutterError = i3 % 128;
                Pair pair = (Pair) obj;
                if (i3 % 2 != 0) {
                    return WatchlistDetailInteractorImpl.IsEnabledMessage(pair);
                }
                WatchlistDetailInteractorImpl.IsEnabledMessage(pair);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<WatchlistDetail> singleAndThen = completableWakelockPlusApi.andThen(singleFlatMap.flatMap(new Function() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda29
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 95;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {function13, obj};
                    return (SingleSource) WatchlistDetailInteractorImpl.IsEnabledMessage(-1822311058, 1822311065, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr);
                }
                Object[] objArr2 = {function13, obj};
                throw null;
            }
        }));
        Intrinsics.checkNotNullExpressionValue(singleAndThen, "");
        int i2 = ToggleMessageCompanion + 65;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return singleAndThen;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final boolean FlutterError(Integer num) {
        boolean z;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(num, "");
        if (num.intValue() >= 0) {
            int i2 = ArtificialStackFrames + 27;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        } else {
            z = false;
        }
        int i4 = ToggleMessageCompanion + 45;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    private static final boolean ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 61;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ((Boolean) function1.invoke(obj)).booleanValue();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 73;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ArtificialStackFrames + 67;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final SingleSource ColorUtils(WatchlistDetailInteractorImpl watchlistDetailInteractorImpl, final Pair pair, Integer num) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailInteractorImpl, "");
        Intrinsics.checkNotNullParameter(pair, "");
        Intrinsics.checkNotNullParameter(num, "");
        Single<InsightContentResponse> singleColorUtilsCompanion = watchlistDetailInteractorImpl.IsEnabledMessageCompanion.ColorUtilsCompanion(num.intValue());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda15
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 17;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Pair pairIsEnabledMessage = WatchlistDetailInteractorImpl.IsEnabledMessage(pair, (InsightContentResponse) obj);
                int i5 = ColorUtilsCompanion + 23;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return pairIsEnabledMessage;
            }
        };
        SingleSource map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda16
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 45;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Pair pairWakelockPlusApiCodec = WatchlistDetailInteractorImpl.WakelockPlusApiCodec(function1, obj);
                int i5 = ColorUtils + 33;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return pairWakelockPlusApiCodec;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ArtificialStackFrames + 53;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        throw null;
    }

    private static final Pair _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 9;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
        return pair;
    }

    private static final Pair FlutterError(Pair pair, InsightContentResponse insightContentResponse) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 67;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        Intrinsics.checkNotNullParameter(insightContentResponse, "");
        if (insightContentResponse.getInfoXp() != null) {
            pair = new Pair(Boolean.TRUE, WatchlistDetailMapperKt.ColorUtils(insightContentResponse));
            int i4 = ToggleMessageCompanion + 47;
            ArtificialStackFrames = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = ToggleMessageCompanion + 101;
        ArtificialStackFrames = i6 % 128;
        if (i6 % 2 != 0) {
            return pair;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor
    public final Single<Pair<Boolean, InsightContent>> IsEnabledMessage() {
        int i = 2 % 2;
        final Pair pair = new Pair(Boolean.FALSE, null);
        if (this.WakelockPlusApi.IsEnabledMessage() == Flavor.WakelockPlusApiCompanioncodec2) {
            Single<Integer> singleColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.IsEnabledMessage);
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda9
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 101;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    int iColorUtils = j.ColorUtils();
                    Boolean boolValueOf = Boolean.valueOf(((Boolean) WatchlistDetailInteractorImpl.IsEnabledMessage(-49246963, 49246978, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), iColorUtils, new Object[]{(Integer) obj})).booleanValue());
                    int i5 = IsEnabledMessage + 53;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return boolValueOf;
                }
            };
            Maybe<Integer> maybeFilter = singleColorUtilsCompanion.filter(new Predicate() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda10
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 121;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    Object[] objArr = {function1, obj};
                    boolean zBooleanValue = ((Boolean) WatchlistDetailInteractorImpl.IsEnabledMessage(1392390589, -1392390581, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr)).booleanValue();
                    int i5 = IsEnabledMessage + 29;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 != 0) {
                        return zBooleanValue;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda12
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 41;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    SingleSource singleSourceColorUtilsCompanion = WatchlistDetailInteractorImpl.ColorUtilsCompanion(this.ColorUtilsCompanion, pair, (Integer) obj);
                    int i5 = ColorUtils + 25;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 18 / 0;
                    }
                    return singleSourceColorUtilsCompanion;
                }
            };
            Single<Pair<Boolean, InsightContent>> singleOnErrorReturn = maybeFilter.flatMapSingle(new Function() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda13
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 31;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Function1 function13 = function12;
                    if (i4 == 0) {
                        return WatchlistDetailInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda1(function13, obj);
                    }
                    WatchlistDetailInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda1(function13, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            }).onErrorReturn(new Function() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda14
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 27;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    Pair pairColorUtilsCompanion = WatchlistDetailInteractorImpl.ColorUtilsCompanion(pair, (Throwable) obj);
                    if (i4 == 0) {
                        int i5 = 31 / 0;
                    }
                    return pairColorUtilsCompanion;
                }
            });
            Intrinsics.checkNotNull(singleOnErrorReturn);
            return singleOnErrorReturn;
        }
        Single<Pair<Boolean, InsightContent>> singleJust = Single.just(pair);
        Intrinsics.checkNotNull(singleJust);
        int i2 = ToggleMessageCompanion + 43;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 4 / 3;
        }
        return singleJust;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r6) {
        /*
            r0 = 0
            r1 = r6[r0]
            br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl r1 = (br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl) r1
            r2 = 1
            r6 = r6[r2]
            java.lang.Integer r6 = (java.lang.Integer) r6
            r3 = 2
            int r4 = r3 % r3
            int r4 = br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl.ArtificialStackFrames
            int r4 = r4 + 77
            int r5 = r4 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl.ToggleMessageCompanion = r5
            int r4 = r4 % r3
            java.lang.String r5 = ""
            if (r4 == 0) goto L30
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r5)
            int r6 = r6.intValue()
            br.com.xpinc.stock.analysis.watchlistdetail.data.WatchlistDetailRepository r1 = r1.ColorUtilsCompanion
            int r1 = r1.IsEnabledMessageCompanion()
            r4 = 51
            int r4 = r4 / r0
            if (r6 >= r1) goto L50
            goto L42
        L30:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r5)
            int r6 = r6.intValue()
            br.com.xpinc.stock.analysis.watchlistdetail.data.WatchlistDetailRepository r1 = r1.ColorUtilsCompanion
            int r1 = r1.IsEnabledMessageCompanion()
            if (r6 >= r1) goto L50
        L42:
            int r6 = br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl.ToggleMessageCompanion
            int r6 = r6 + 39
            int r0 = r6 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl.ArtificialStackFrames = r0
            int r6 = r6 % r3
            if (r6 != 0) goto L4f
            int r3 = r3 % 3
        L4f:
            r0 = r2
        L50:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    private static final Boolean _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        ArtificialStackFrames = i2 % 128;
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

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        WatchlistDetailInteractorImpl watchlistDetailInteractorImpl = (WatchlistDetailInteractorImpl) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 43;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return watchlistDetailInteractorImpl.ColorUtilsCompanion.ToggleMessage();
        }
        int i3 = 5 / 0;
        return watchlistDetailInteractorImpl.ColorUtilsCompanion.ToggleMessage();
    }

    private static final Pair ICustomTabsService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Pair) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Pair ColorUtilsCompanion(SharingData sharingData, String str) {
        Pair pair;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(sharingData, "");
            Intrinsics.checkNotNullParameter(str, "");
            pair = TuplesKt.to(sharingData.getSharingTextPrefix(), str);
            int i3 = 65 / 0;
        } else {
            Intrinsics.checkNotNullParameter(sharingData, "");
            Intrinsics.checkNotNullParameter(str, "");
            pair = TuplesKt.to(sharingData.getSharingTextPrefix(), str);
        }
        int i4 = ArtificialStackFrames + 55;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return pair;
        }
        throw null;
    }

    private static final String ICustomTabsServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        String str = (String) function1.invoke(obj);
        int i4 = ArtificialStackFrames + 113;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        String strReplace$default;
        String string = "";
        String str = (String) objArr[0];
        Pair pair = (Pair) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(pair, "");
        String str2 = (String) pair.getFirst();
        if (str2 == null || (strReplace$default = StringsKt.replace$default(str2, "{productName}", str, false, 4, (Object) null)) == null) {
            int i2 = ArtificialStackFrames + 49;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        } else {
            string = strReplace$default;
        }
        if (string.length() > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(Global.NEWLINE);
            string = sb.toString();
            int i4 = ArtificialStackFrames + 25;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        Object second = pair.getSecond();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append(second);
        return sb2.toString();
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        WatchlistDetailInteractorImpl watchlistDetailInteractorImpl = (WatchlistDetailInteractorImpl) objArr[0];
        final String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        try {
            final SharingData sharingDataColorUtils = watchlistDetailInteractorImpl.ColorUtilsCompanion.ColorUtils();
            if (sharingDataColorUtils != null) {
                Single<String> singleIsEnabledMessage = watchlistDetailInteractorImpl.Messages_gKt.IsEnabledMessage(new DynamicLinkModel(watchlistDetailInteractorImpl.ColorUtils(str), null, watchlistDetailInteractorImpl.ColorUtilsCompanion.FlutterError(), IsEnabledMessage(sharingDataColorUtils, str), ColorUtilsCompanion(sharingDataColorUtils), 2, null));
                final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda30
                    private static int FlutterError = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i4 = 2 % 2;
                        int i5 = FlutterError + 109;
                        IsEnabledMessageCompanion = i5 % 128;
                        int i6 = i5 % 2;
                        SharingData sharingData = sharingDataColorUtils;
                        String str2 = (String) obj;
                        if (i6 != 0) {
                            return WatchlistDetailInteractorImpl.FlutterError(sharingData, str2);
                        }
                        WatchlistDetailInteractorImpl.FlutterError(sharingData, str2);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                };
                Single<R> map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda31
                    private static int FlutterError = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj) {
                        int i4 = 2 % 2;
                        int i5 = IsEnabledMessageCompanion + 101;
                        FlutterError = i5 % 128;
                        int i6 = i5 % 2;
                        Pair pairMessages_gKt = WatchlistDetailInteractorImpl.Messages_gKt(function1, obj);
                        int i7 = FlutterError + 33;
                        IsEnabledMessageCompanion = i7 % 128;
                        int i8 = i7 % 2;
                        return pairMessages_gKt;
                    }
                });
                final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda32
                    private static int ColorUtils = 1;
                    private static int IsEnabledMessage;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i4 = 2 % 2;
                        int i5 = IsEnabledMessage + 37;
                        ColorUtils = i5 % 128;
                        int i6 = i5 % 2;
                        String strIsEnabledMessage = WatchlistDetailInteractorImpl.IsEnabledMessage(str, (Pair) obj);
                        int i7 = ColorUtils + 75;
                        IsEnabledMessage = i7 % 128;
                        int i8 = i7 % 2;
                        return strIsEnabledMessage;
                    }
                };
                Single map2 = map.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl$$ExternalSyntheticLambda1
                    private static int ColorUtilsCompanion = 1;
                    private static int IsEnabledMessage;

                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj) {
                        int i4 = 2 % 2;
                        int i5 = ColorUtilsCompanion + 105;
                        IsEnabledMessage = i5 % 128;
                        int i6 = i5 % 2;
                        Function1 function13 = function12;
                        if (i6 == 0) {
                            return WatchlistDetailInteractorImpl.FlutterError(function13, obj);
                        }
                        WatchlistDetailInteractorImpl.FlutterError(function13, obj);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(map2, "");
                return map2;
            }
            Single singleError = Single.error(new RuntimeException("There isn't a dynamic link to be shown"));
            Intrinsics.checkNotNullExpressionValue(singleError, "");
            int i4 = ArtificialStackFrames + 95;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return singleError;
            }
            throw null;
        } catch (Exception e) {
            Single singleError2 = Single.error(e);
            Intrinsics.checkNotNullExpressionValue(singleError2, "");
            return singleError2;
        }
    }

    private final String ColorUtils(String p0) throws UnsupportedEncodingException {
        int i = 2 % 2;
        String strColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
        String strColorUtilsCompanion2 = ColorUtilsCompanion(p0);
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtilsCompanion);
        sb.append(strColorUtilsCompanion2);
        String string = sb.toString();
        int i2 = ToggleMessageCompanion + 47;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 89 / 0;
        }
        return string;
    }

    private final String ColorUtilsCompanion(String p0) throws UnsupportedEncodingException {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        ArtificialStackFrames = i2 % 128;
        String str = i2 % 2 == 0 ? String.format(this.ToggleMessage, Arrays.copyOf(new Object[]{p0}, 1)) : String.format(this.ToggleMessage, Arrays.copyOf(new Object[]{p0}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        String strEncode = URLEncoder.encode(str, "utf-8");
        int i3 = ToggleMessageCompanion + 85;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 47 / 0;
        }
        return strEncode;
    }

    private static SocialMetaTag IsEnabledMessage(SharingData p0, String p1) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 57;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SharingSocialMedia socialMedia = p0.getSocialMedia();
        if (socialMedia == null) {
            return null;
        }
        int i4 = ArtificialStackFrames + 99;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        String title = socialMedia.getTitle();
        return new SocialMetaTag(title != null ? StringsKt.replace$default(title, "{productName}", p1, false, 4, (Object) null) : null, socialMedia.getDescription(), socialMedia.getImageUrl());
    }

    private static GoogleAnalyticsModel ColorUtilsCompanion(SharingData p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        SharingAnalytics analytics = p0.getAnalytics();
        if (analytics != null) {
            return new GoogleAnalyticsModel(analytics.getSource(), analytics.getMedium(), analytics.getCampaign());
        }
        int i4 = ToggleMessageCompanion + 65;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.IsEnabledMessageCompanion();
        int i4 = ArtificialStackFrames + 65;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 43 / 0;
        }
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor
    public final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.ColorUtilsCompanion();
        } else {
            this.FlutterError.ColorUtilsCompanion();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/WatchlistDetailInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final SingleSource ColorUtilsCompanion(Pair pair) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        Quote quote = (Quote) ((Pair) ((Pair) pair.getSecond()).getSecond()).getFirst();
        List list = (List) ((Pair) ((Pair) pair.getSecond()).getSecond()).getSecond();
        Iterator<T> it = ((WatchlistDetailPeriodicity) CollectionsKt.first(list)).getIntervals().iterator();
        while (it.hasNext()) {
            int i2 = ArtificialStackFrames + 47;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                ((WatchlistDetailPeriodicityInterval) it.next()).isDefault();
                throw null;
            }
            WatchlistDetailPeriodicityInterval watchlistDetailPeriodicityInterval = (WatchlistDetailPeriodicityInterval) it.next();
            if (watchlistDetailPeriodicityInterval.isDefault()) {
                InsightContent insightContent = (InsightContent) ((Pair) pair.getSecond()).getFirst();
                List<SimpleVO> listColorUtils = WatchlistDetailPeriodicityMapperKt.ColorUtils(list);
                String title = ((WatchlistDetailPeriodicity) CollectionsKt.first(list)).getTitle();
                Object value = ((SimpleVO) CollectionsKt.first((List) WatchlistDetailPeriodicityMapperKt.ColorUtils(list))).getValue();
                Intrinsics.checkNotNull(value, "");
                Object filter = ((SelectableTextVO) value).getFilter();
                Intrinsics.checkNotNull(filter, "");
                Single singleJust = Single.just(new WatchlistDetail(quote, insightContent, null, null, null, new WatchlistDetailGraphTime(listColorUtils, title, watchlistDetailPeriodicityInterval.getTitle(), (List) filter, String.valueOf(watchlistDetailPeriodicityInterval.getQuantity()), String.valueOf(watchlistDetailPeriodicityInterval.getPeriodicity())), null, 92, null));
                int i3 = ArtificialStackFrames + 51;
                ToggleMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 85 / 0;
                }
                return singleJust;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        Integer num = (Integer) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zFlutterError = FlutterError(num);
        if (i3 != 0) {
            int i4 = 75 / 0;
        }
        int i5 = ArtificialStackFrames + 107;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return Boolean.valueOf(zFlutterError);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        Pair pair = (Pair) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        Intrinsics.checkNotNullParameter(th, "");
        int i4 = ArtificialStackFrames + 9;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return pair;
        }
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        boolean zICustomTabsCallbackDefault = ICustomTabsCallbackDefault(function1, obj);
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
        return Boolean.valueOf(zICustomTabsCallbackDefault);
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 45;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ICustomTabsService(function1, obj);
        }
        ICustomTabsService(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        WatchlistDetail watchlistDetail = (WatchlistDetail) objArr[0];
        Quote quote = (Quote) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(watchlistDetail, quote);
        int i4 = ArtificialStackFrames + 33;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 89 / 0;
        }
        return singleSourceIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor
    public final Completable ToggleMessage() {
        Object[] objArr = {this};
        return (Completable) IsEnabledMessage(850535660, -850535651, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr);
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor
    public final Single<String> IsEnabledMessage(String p0) {
        Object[] objArr = {this, p0};
        return (Single) IsEnabledMessage(622910960, -622910955, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr);
    }

    private static final SingleSource ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (SingleSource) IsEnabledMessage(-1168718692, 1168718703, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr);
    }

    private static final String ColorUtils(String str, Pair pair) {
        Object[] objArr = {str, pair};
        return (String) IsEnabledMessage(-1045629370, 1045629382, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr);
    }

    private static final ChartItem ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (ChartItem) IsEnabledMessage(1083517643, -1083517637, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr);
    }

    private static final ChartItem IsEnabledMessageCompanion(WatchlistDetailInteractorImpl watchlistDetailInteractorImpl, CandleHistoryResponse candleHistoryResponse) {
        Object[] objArr = {watchlistDetailInteractorImpl, candleHistoryResponse};
        return (ChartItem) IsEnabledMessage(-230411047, 230411050, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr);
    }

    private static final SingleSource ICustomTabsCallbackStub(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (SingleSource) IsEnabledMessage(1184867559, -1184867558, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr);
    }

    private static final Pair CoroutineDebuggingKt(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (Pair) IsEnabledMessage(-845159305, 845159315, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr);
    }

    private static final Pair IsEnabledMessageCompanion(Pair pair) {
        Object[] objArr = {pair};
        return (Pair) IsEnabledMessage(-223047897, 223047911, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr);
    }

    private static final Boolean ColorUtils(WatchlistDetailInteractorImpl watchlistDetailInteractorImpl, Integer num) {
        Object[] objArr = {watchlistDetailInteractorImpl, num};
        return (Boolean) IsEnabledMessage(-475566258, 475566258, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr);
    }

    private static final Pair ColorUtils(Pair pair, Throwable th) {
        Object[] objArr = {pair, th};
        return (Pair) IsEnabledMessage(-1755479906, 1755479919, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr);
    }

    private static final SingleSource ICustomTabsCallback(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (SingleSource) IsEnabledMessage(-1321483040, 1321483042, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr);
    }

    static {
        int i = WakelockPlusApiCompanioncodec2 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 != 0) {
            int i2 = 29 / 0;
        }
    }

    public static /* synthetic */ CandleHistoryResponse ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        CandleHistoryResponse candleHistoryResponseICustomTabsServiceDefault = ICustomTabsServiceDefault(function1, obj);
        int i4 = ToggleMessageCompanion + 57;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return candleHistoryResponseICustomTabsServiceDefault;
    }

    public static /* synthetic */ WatchlistDetail ColorUtilsCompanion(WatchlistDetail watchlistDetail, Quote quote) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 7;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(watchlistDetail, quote);
            throw null;
        }
        WatchlistDetail watchlistDetailColorUtils = ColorUtils(watchlistDetail, quote);
        int i3 = ArtificialStackFrames + 47;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return watchlistDetailColorUtils;
    }

    public static /* synthetic */ Pair FlutterError(SharingData sharingData, String str) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairColorUtilsCompanion = ColorUtilsCompanion(sharingData, str);
        int i4 = ArtificialStackFrames + 117;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pairColorUtilsCompanion;
    }

    public static /* synthetic */ SingleSource WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 105;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = j.ColorUtils();
        SingleSource singleSource = (SingleSource) IsEnabledMessage(-1321483040, 1321483042, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), iColorUtils, new Object[]{function1, obj});
        int i4 = ArtificialStackFrames + 35;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault(function1, obj);
        int i4 = ToggleMessageCompanion + 51;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return zIEngagementSignalsCallbackDefault;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Pair pair) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 71;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(pair);
        }
        ColorUtilsCompanion(pair);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean ColorUtils(WatchlistDetailInteractorImpl watchlistDetailInteractorImpl, Quote quote) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = ColorUtilsCompanion(watchlistDetailInteractorImpl, quote);
        int i4 = ToggleMessageCompanion + 123;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return zColorUtilsCompanion;
    }

    public static /* synthetic */ WatchlistDetail IsEnabledMessage(Quote quote) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(quote);
        }
        IsEnabledMessageCompanion(quote);
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Single single, Pair pair) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(single, pair);
        int i4 = ToggleMessageCompanion + 29;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }

    public static /* synthetic */ CandleHistoryResponse ColorUtils(Response response) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        CandleHistoryResponse candleHistoryResponseColorUtilsCompanion = ColorUtilsCompanion(response);
        int i4 = ArtificialStackFrames + 3;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return candleHistoryResponseColorUtilsCompanion;
    }

    public static /* synthetic */ Pair WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return _CREATION(function1, obj);
        }
        _CREATION(function1, obj);
        throw null;
    }

    public static /* synthetic */ Pair ColorUtilsCompanion(Pair pair, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 113;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtils = j.ColorUtils();
            throw null;
        }
        int iColorUtils2 = j.ColorUtils();
        Pair pair2 = (Pair) IsEnabledMessage(-1755479906, 1755479919, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), iColorUtils2, new Object[]{pair, th});
        int i3 = ArtificialStackFrames + 3;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return pair2;
        }
        throw null;
    }

    public static /* synthetic */ boolean WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return ((Boolean) IsEnabledMessage(1392390589, -1392390581, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr)).booleanValue();
    }

    public static /* synthetic */ ChartItem ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = j.ColorUtils();
        ChartItem chartItem = (ChartItem) IsEnabledMessage(1083517643, -1083517637, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), iColorUtils, new Object[]{function1, obj});
        int i4 = ArtificialStackFrames + 105;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return chartItem;
    }

    public static /* synthetic */ Pair WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 51;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ICustomTabsCallback_Parcel(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Pair pairICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel(function1, obj);
        int i3 = ToggleMessageCompanion + 77;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return pairICustomTabsCallback_Parcel;
    }

    public static /* synthetic */ Pair Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 55;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairICustomTabsService_Parcel = ICustomTabsService_Parcel(function1, obj);
        int i4 = ArtificialStackFrames + 25;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pairICustomTabsService_Parcel;
    }

    public static /* synthetic */ Pair WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtils = j.ColorUtils();
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int iColorUtils2 = j.ColorUtils();
        Pair pair = (Pair) IsEnabledMessage(-845159305, 845159315, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), iColorUtils2, new Object[]{function1, obj});
        int i3 = ArtificialStackFrames + 75;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return pair;
    }

    public static /* synthetic */ SingleSource ToggleMessageCompanion(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (SingleSource) IsEnabledMessage(-1822311058, 1822311065, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr);
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(Integer num) {
        Object[] objArr = {num};
        return ((Boolean) IsEnabledMessage(-49246963, 49246978, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr)).booleanValue();
    }

    public static /* synthetic */ WatchlistDetail IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 103;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WatchlistDetail watchlistDetailIEngagementSignalsCallback = IEngagementSignalsCallback(function1, obj);
        if (i3 != 0) {
            int i4 = 73 / 0;
        }
        int i5 = ArtificialStackFrames + 109;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return watchlistDetailIEngagementSignalsCallback;
    }

    public static /* synthetic */ Pair ColorUtils(List list, Quote quote) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairColorUtilsCompanion = ColorUtilsCompanion(list, quote);
        if (i3 != 0) {
            int i4 = 23 / 0;
        }
        return pairColorUtilsCompanion;
    }

    public static /* synthetic */ SingleSource FlutterError(WatchlistDetail watchlistDetail, Quote quote) {
        Object[] objArr = {watchlistDetail, quote};
        return (SingleSource) IsEnabledMessage(-957143381, 957143385, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr);
    }

    public static /* synthetic */ Boolean IsEnabledMessage(WatchlistDetailInteractorImpl watchlistDetailInteractorImpl, Integer num) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 89;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = j.ColorUtils();
        Boolean bool = (Boolean) IsEnabledMessage(-475566258, 475566258, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), iColorUtils, new Object[]{watchlistDetailInteractorImpl, num});
        int i4 = ArtificialStackFrames + 57;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = {function1, obj};
            return (SingleSource) IsEnabledMessage(-1168718692, 1168718703, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr);
        }
        int iColorUtils = j.ColorUtils();
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(WatchlistDetailInteractorImpl watchlistDetailInteractorImpl, Pair pair, Integer num) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtils = ColorUtils(watchlistDetailInteractorImpl, pair, num);
        int i4 = ArtificialStackFrames + 93;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceColorUtils;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = j.ColorUtils();
        SingleSource singleSource = (SingleSource) IsEnabledMessage(1184867559, -1184867558, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), iColorUtils, new Object[]{function1, obj});
        int i4 = ToggleMessageCompanion + 69;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Pair IsEnabledMessage(Pair pair, Pair pair2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(pair, pair2);
            throw null;
        }
        Pair pairColorUtils = ColorUtils(pair, pair2);
        int i3 = ToggleMessageCompanion + 85;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            return pairColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ String IsEnabledMessage(String str, Pair pair) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = j.ColorUtils();
        String str2 = (String) IsEnabledMessage(-1045629370, 1045629382, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), iColorUtils, new Object[]{str, pair});
        int i4 = ToggleMessageCompanion + 103;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return str2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ChartItem ColorUtils(WatchlistDetailInteractorImpl watchlistDetailInteractorImpl, CandleHistoryResponse candleHistoryResponse) {
        ChartItem chartItem;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtils = j.ColorUtils();
            chartItem = (ChartItem) IsEnabledMessage(-230411047, 230411050, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), iColorUtils, new Object[]{watchlistDetailInteractorImpl, candleHistoryResponse});
            int i3 = 3 / 0;
        } else {
            int iColorUtils2 = j.ColorUtils();
            chartItem = (ChartItem) IsEnabledMessage(-230411047, 230411050, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), iColorUtils2, new Object[]{watchlistDetailInteractorImpl, candleHistoryResponse});
        }
        int i4 = ToggleMessageCompanion + 57;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return chartItem;
    }

    public static /* synthetic */ Pair ColorUtils(Pair pair) {
        Pair pair2;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 79;
        ToggleMessageCompanion = i2 % 128;
        Object[] objArr = new Object[1];
        if (i2 % 2 != 0) {
            objArr[0] = pair;
            int iColorUtils = j.ColorUtils();
            pair2 = (Pair) IsEnabledMessage(-223047897, 223047911, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), iColorUtils, objArr);
            int i3 = 42 / 0;
        } else {
            objArr[0] = pair;
            int iColorUtils2 = j.ColorUtils();
            pair2 = (Pair) IsEnabledMessage(-223047897, 223047911, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), iColorUtils2, objArr);
        }
        int i4 = ToggleMessageCompanion + 59;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
        return pair2;
    }

    public static /* synthetic */ Boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 31;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            _BOUNDARY(function1, obj);
            throw null;
        }
        Boolean bool_BOUNDARY = _BOUNDARY(function1, obj);
        int i3 = ArtificialStackFrames + 101;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return bool_BOUNDARY;
    }

    public static /* synthetic */ Pair IsEnabledMessage(Pair pair, InsightContentResponse insightContentResponse) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 17;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairFlutterError = FlutterError(pair, insightContentResponse);
        int i4 = ToggleMessageCompanion + 117;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return pairFlutterError;
    }

    public static /* synthetic */ String FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        String strICustomTabsServiceStub = ICustomTabsServiceStub(function1, obj);
        int i4 = ArtificialStackFrames + 79;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strICustomTabsServiceStub;
    }
}
