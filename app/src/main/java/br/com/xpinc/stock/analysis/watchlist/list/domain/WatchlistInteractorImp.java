package br.com.xpinc.stock.analysis.watchlist.list.domain;

import android.content.res.Resources;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.commons.shared.repositories.auth.AuthRepository;
import br.com.xpinc.commons.shared.util.exceptions.StockWatchlistException;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManager;
import br.com.xpinc.stock.analysis.watchlist.list.data.WatchlistRepository;
import br.com.xpinc.stock.analysis.watchlist.list.domain.exception.WatchlistEmptyException;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.GraphVO;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistModel;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistModelFull;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO;
import br.com.xpinc.stock.commons.extensions.StringExtensionsKt;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.commonsui.onboarding.presentation.model.StockOnboardingItems;
import br.com.xpinc.stock.commonsui.onboarding.presentation.model.StockOnboardingUIModel;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeWatchlistRepository;
import br.com.xpinc.stock.exchange.data.model.QuoteSnapshotResponse;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.domain.mapper.QuoteSnapshotMapperKt;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Publisher;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00192\b\u0010\u0003\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0016\u0010\u001dJ\u001f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001f\u0010 J#\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001c2\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010#J)\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0!0\u001c2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016¢\u0006\u0004\b\u001a\u0010%J/\u0010\u001a\u001a\u001a\u0012\b\u0012\u0006*\u00020\u00150\u0015*\f\u0012\b\u0012\u0006*\u00020\u00150\u00150\u00190\u00192\u0006\u0010\u0003\u001a\u00020&H\u0002¢\u0006\u0004\b\u001a\u0010'J!\u0010\u001f\u001a\f\u0012\b\u0012\u0006*\u00020\u00150\u00150\u00192\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010(J%\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00142\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020$0!H\u0016¢\u0006\u0004\b\u001a\u0010)J1\u0010+\u001a\b\u0012\u0004\u0012\u00020$0*2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020&0!2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020$0!H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020/0\u0019H\u0016¢\u0006\u0004\b2\u00103J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020504H\u0016¢\u0006\u0004\b-\u00106J\u000f\u0010\u001a\u001a\u000207H\u0016¢\u0006\u0004\b\u001a\u00108J\u000f\u0010+\u001a\u000207H\u0016¢\u0006\u0004\b+\u00108J\u000f\u00109\u001a\u000207H\u0016¢\u0006\u0004\b9\u00108J\u000f\u0010\u0016\u001a\u00020:H\u0016¢\u0006\u0004\b\u0016\u0010;J\u001d\u0010+\u001a\u00020\u00142\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00140!H\u0002¢\u0006\u0004\b+\u0010<J#\u0010>\u001a\u0002072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140!0=H\u0002¢\u0006\u0004\b>\u0010?J#\u0010-\u001a\u0002072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140!0=H\u0002¢\u0006\u0004\b-\u0010?J)\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0!0\u00192\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020$0!H\u0016¢\u0006\u0004\b\u0016\u0010@J)\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0!0\u00192\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020$0!H\u0016¢\u0006\u0004\b\u001f\u0010@J+\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0!0\u00192\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0016¢\u0006\u0004\b-\u0010@J#\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0!0\u00192\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b+\u0010(J\u000f\u0010>\u001a\u000207H\u0016¢\u0006\u0004\b>\u00108J\u000f\u0010A\u001a\u000207H\u0016¢\u0006\u0004\bA\u00108J\u001f\u0010-\u001a\b\u0012\u0004\u0012\u0002070\u001c2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b-\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020BH\u0016¢\u0006\u0004\b\u001f\u0010CJ\u0015\u0010E\u001a\b\u0012\u0004\u0012\u00020D0\u0019H\u0000¢\u0006\u0004\bE\u00103R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010HR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010IR\u0014\u0010+\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010JR\u0014\u0010\u0016\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010KR\u0014\u00100\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010LR\u0014\u00102\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010MR\u0014\u0010A\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010NR\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020&0*8\u0006¢\u0006\u0006\n\u0004\b2\u0010OR\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020$0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010OR0\u0010T\u001a\u001e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020Q0Pj\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020Q`R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010S"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistInteractorImp;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistInteractor;", "Lbr/com/xpinc/stock/analysis/watchlist/list/data/WatchlistRepository;", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/list/data/StockMarketManager;", "p1", "Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;", "p2", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p3", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "p4", "Ljava/util/Locale;", "p5", "Lbr/com/xpinc/stock/exchange/data/ExchangeWatchlistRepository;", "p6", "Landroid/content/res/Resources;", "p7", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/list/data/WatchlistRepository;Lbr/com/xpinc/stock/analysis/watchlist/list/data/StockMarketManager;Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;Ljava/util/Locale;Lbr/com/xpinc/stock/exchange/data/ExchangeWatchlistRepository;Landroid/content/res/Resources;)V", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;)Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistModel;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "Lio/reactivex/Flowable;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;)Lio/reactivex/Flowable;", "Lio/reactivex/Single;", "(Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;)Lio/reactivex/Single;", "Lio/reactivex/Maybe;", "ColorUtils", "(Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;)Lio/reactivex/Maybe;", "", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "(Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "(Ljava/util/List;)Lio/reactivex/Single;", "", "(Ljava/lang/String;)Lio/reactivex/Flowable;", "(Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;)Lio/reactivex/Flowable;", "(Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;Ljava/util/List;)Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistModel;", "", "IsEnabledMessage", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "FlutterError", "(Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;)Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "Lio/reactivex/Completable;", "Messages_gKt", "()Lio/reactivex/Completable;", "ToggleMessageCompanion", "()Lio/reactivex/Flowable;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "()Lio/reactivex/Observable;", "", "()Z", "WakelockPlusApi", "", "()V", "(Ljava/util/List;)Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "Lretrofit2/Response;", "WakelockPlusApiCompanion", "(Lretrofit2/Response;)Z", "(Ljava/util/List;)Lio/reactivex/Flowable;", "ToggleMessage", "Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;", "()Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "WakelockPlusApiCodec", "ArtificialStackFrames", "Lbr/com/xpinc/stock/analysis/watchlist/list/data/WatchlistRepository;", "Lbr/com/xpinc/stock/analysis/watchlist/list/data/StockMarketManager;", "Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "Ljava/util/Locale;", "Lbr/com/xpinc/stock/exchange/data/ExchangeWatchlistRepository;", "Landroid/content/res/Resources;", "Ljava/util/List;", "Ljava/util/HashMap;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/GraphVO;", "Lkotlin/collections/IsEnabledMessage;", "Ljava/util/HashMap;", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistInteractorImp implements WatchlistInteractor {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final WatchlistRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ExchangeWatchlistRepository ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final HashMap<String, GraphVO> WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ExchangeQuoteDataSource ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AuthRepository ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<Quote> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Resources ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final RemoteConfigRepository IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final List<String> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Locale Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final StockMarketManager FlutterError;

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = (~(i7 | i)) | i2;
        int i9 = i | i2 | i7;
        int i10 = i2 + i4 + i3 + (1159740906 * i5) + ((-617157175) * i6);
        int i11 = i10 * i10;
        int i12 = ((i2 * 934236018) - 2089811968) + (934236018 * i4) + (i8 * (-953110385)) + ((-953110385) * i9) + (953110385 * i7) + ((-18874368) * i3) + (1488977920 * i5) + (2111832064 * i6) + (2070937600 * i11);
        int i13 = (i2 * (-824977050)) + 1921657099 + (i4 * (-824977050)) + (i8 * (-923)) + (i9 * (-923)) + (i7 * 923) + (i3 * (-824977973)) + (i5 * (-135083378)) + (i6 * 1125239651) + (i11 * 298844160);
        switch (i12 + (i13 * i13 * 2098200576)) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return ToggleMessageCompanion(objArr);
            case 6:
                return ToggleMessage(objArr);
            case 7:
                return WakelockPlusApi(objArr);
            case 8:
                return Messages_gKt(objArr);
            case 9:
                return WakelockPlusApiCompanion(objArr);
            case 10:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 11:
                return ArtificialStackFrames(objArr);
            case 12:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 13:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 14:
                return WakelockPlusApiCodec(objArr);
            case 15:
                return ICustomTabsCallbackDefault(objArr);
            case 16:
                return CoroutineDebuggingKt(objArr);
            case 17:
                return ICustomTabsCallback(objArr);
            case 18:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i14 = 2 % 2;
                int i15 = WakelockPlusApiCompanioncodec2 + 123;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i15 % 128;
                int i16 = i15 % 2;
                boolean zITrustedWebActivityService_Parcel = ITrustedWebActivityService_Parcel(function1, obj);
                int i17 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
                WakelockPlusApiCompanioncodec2 = i17 % 128;
                int i18 = i17 % 2;
                return Boolean.valueOf(zITrustedWebActivityService_Parcel);
            case 19:
                return _BOUNDARY(objArr);
            case 20:
                return _CREATION(objArr);
            case 21:
                return ICustomTabsService(objArr);
            case 22:
                return ICustomTabsServiceDefault(objArr);
            case 23:
                return ICustomTabsCallback_Parcel(objArr);
            case 24:
                return ICustomTabsCallbackStub(objArr);
            case 25:
                return ICustomTabsCallbackStubProxy(objArr);
            case 26:
                return ICustomTabsService_Parcel(objArr);
            case 27:
                return IEngagementSignalsCallback(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    @Inject
    public WatchlistInteractorImp(WatchlistRepository watchlistRepository, StockMarketManager stockMarketManager, AuthRepository authRepository, RemoteConfigRepository remoteConfigRepository, ExchangeQuoteDataSource exchangeQuoteDataSource, Locale locale, ExchangeWatchlistRepository exchangeWatchlistRepository, Resources resources) {
        Intrinsics.checkNotNullParameter(watchlistRepository, "");
        Intrinsics.checkNotNullParameter(stockMarketManager, "");
        Intrinsics.checkNotNullParameter(authRepository, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSource, "");
        Intrinsics.checkNotNullParameter(locale, "");
        Intrinsics.checkNotNullParameter(exchangeWatchlistRepository, "");
        Intrinsics.checkNotNullParameter(resources, "");
        this.IsEnabledMessageCompanion = watchlistRepository;
        this.FlutterError = stockMarketManager;
        this.ColorUtils = authRepository;
        this.IsEnabledMessage = remoteConfigRepository;
        this.ColorUtilsCompanion = exchangeQuoteDataSource;
        this.Messages_gKt = locale;
        this.ToggleMessageCompanion = exchangeWatchlistRepository;
        this.ToggleMessage = resources;
        this.WakelockPlusApi = new ArrayList();
        this.WakelockPlusApiCompanion = new ArrayList();
        this.WakelockPlusApiCompanioncodec2 = new HashMap<>();
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final WatchlistModel ColorUtilsCompanion(Watchlist p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList arrayList = new ArrayList();
        for (String str : p0.getSymbols()) {
            arrayList.add(new Quote(null, null, StringExtensionsKt.FlutterError(str), null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, null, null, null, null, -69, 524287, null));
        }
        WatchlistMapper watchlistMapper = WatchlistMapper.INSTANCE;
        ArrayList<Quote> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (Quote quote : arrayList2) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            WatchlistMapper watchlistMapper2 = WatchlistMapper.INSTANCE;
            arrayList3.add(WatchlistMapper.FlutterError(quote, this.WakelockPlusApiCompanioncodec2.get(quote.getName()), this.Messages_gKt));
        }
        WatchlistModelFull watchlistModelFull = new WatchlistModelFull(WatchlistMapper.ColorUtils(p0, arrayList3));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return watchlistModelFull;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final Flowable<WatchlistModel> IsEnabledMessageCompanion(WatchlistVO p0) {
        int i = 2 % 2;
        if (p0 != null) {
            WatchlistMapper watchlistMapper = WatchlistMapper.INSTANCE;
            Flowable<WatchlistModel> flowableColorUtils = ColorUtils(WatchlistMapper.ColorUtils(p0));
            int i2 = WakelockPlusApiCompanioncodec2 + 111;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 == 0) {
                return flowableColorUtils;
            }
            int i3 = 5 / 5;
            return flowableColorUtils;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            Flowable<WatchlistModel> flowableIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils.IsEnabledMessageCompanion());
            Intrinsics.checkNotNull(flowableIsEnabledMessageCompanion);
            return flowableIsEnabledMessageCompanion;
        }
        Flowable<WatchlistModel> flowableIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(this.ColorUtils.IsEnabledMessageCompanion());
        Intrinsics.checkNotNull(flowableIsEnabledMessageCompanion2);
        int i5 = 21 / 0;
        return flowableIsEnabledMessageCompanion2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return Boolean.valueOf(zBooleanValue);
    }

    private static /* synthetic */ Object _CREATION(Object[] objArr) throws WatchlistEmptyException {
        WatchlistInteractorImp watchlistInteractorImp = (WatchlistInteractorImp) objArr[0];
        Response response = (Response) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(response, "");
        boolean zWakelockPlusApiCompanion = WakelockPlusApiCompanion((Response<List<Watchlist>>) response);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return Boolean.valueOf(zWakelockPlusApiCompanion);
    }

    private static final List ColorUtils(Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(response, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(response, "");
        List list = (List) response.body;
        int i3 = WakelockPlusApiCompanioncodec2 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return list;
    }

    private static final List ICustomTabsServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private static /* synthetic */ Object ICustomTabsCallback_Parcel(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Watchlist watchlist = (Watchlist) function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 17 / 0;
        }
        return watchlist;
    }

    private static final Watchlist ColorUtilsCompanion(WatchlistInteractorImp watchlistInteractorImp, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(list, "");
        Watchlist watchlistIsEnabledMessage = IsEnabledMessage((List<Watchlist>) list);
        int i4 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 90 / 0;
        }
        return watchlistIsEnabledMessage;
    }

    private static final WatchlistVO IPostMessageService(Function1 function1, Object obj) {
        WatchlistVO watchlistVO;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            watchlistVO = (WatchlistVO) function1.invoke(obj);
            int i3 = 9 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            watchlistVO = (WatchlistVO) function1.invoke(obj);
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return watchlistVO;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final Single<WatchlistVO> ColorUtilsCompanion(WatchlistVO p0) {
        String strIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        WatchlistRepository watchlistRepository = this.IsEnabledMessageCompanion;
        if (p0 == null || (strIsEnabledMessageCompanion = p0.getId()) == null) {
            strIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion();
        }
        Single<Response<List<Watchlist>>> singleIsEnabledMessage = watchlistRepository.IsEnabledMessage(strIsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda22
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 15;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                boolean zColorUtils = WatchlistInteractorImp.ColorUtils(this.IsEnabledMessage, (Response) obj2);
                if (i5 == 0) {
                    return Boolean.valueOf(zColorUtils);
                }
                Boolean.valueOf(zColorUtils);
                throw null;
            }
        };
        Maybe<Response<List<Watchlist>>> maybeFilter = singleIsEnabledMessage.filter(new Predicate() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda33
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj2) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 25;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                boolean zIsEnabledMessageCompanion = WatchlistInteractorImp.IsEnabledMessageCompanion(function1, obj2);
                int i6 = ColorUtils + 39;
                FlutterError = i6 % 128;
                if (i6 % 2 == 0) {
                    return zIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda44
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 59;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                List listIsEnabledMessage = WatchlistInteractorImp.IsEnabledMessage((Response) obj2);
                int i6 = ColorUtils + 121;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 93 / 0;
                }
                return listIsEnabledMessage;
            }
        };
        Maybe<R> map = maybeFilter.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda51
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj2) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 29;
                ColorUtilsCompanion = i4 % 128;
                Object obj3 = null;
                if (i4 % 2 != 0) {
                    WatchlistInteractorImp.ICustomTabsService(function12, obj2);
                    obj3.hashCode();
                    throw null;
                }
                List listICustomTabsService = WatchlistInteractorImp.ICustomTabsService(function12, obj2);
                int i5 = IsEnabledMessage + 13;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return listICustomTabsService;
                }
                obj3.hashCode();
                throw null;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda52
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 83;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    WatchlistInteractorImp.FlutterError(this.IsEnabledMessageCompanion, (List) obj2);
                    Object obj3 = null;
                    obj3.hashCode();
                    throw null;
                }
                Watchlist watchlistFlutterError = WatchlistInteractorImp.FlutterError(this.IsEnabledMessageCompanion, (List) obj2);
                int i5 = ColorUtilsCompanion + 15;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return watchlistFlutterError;
            }
        };
        Maybe map2 = map.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda53
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj2) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 71;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                Watchlist watchlistICustomTabsCallbackStubProxy = WatchlistInteractorImp.ICustomTabsCallbackStubProxy(function13, obj2);
                if (i5 == 0) {
                    int i6 = 62 / 0;
                }
                return watchlistICustomTabsCallbackStubProxy;
            }
        });
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda54
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 123;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return (WatchlistVO) WatchlistInteractorImp.IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion, (Watchlist) obj2}, -199799304, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 199799307, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
                }
                throw null;
            }
        };
        Single<WatchlistVO> single = map2.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda55
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj2) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 111;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                WatchlistVO watchlistVOICustomTabsService_Parcel = WatchlistInteractorImp.ICustomTabsService_Parcel(function14, obj2);
                if (i5 == 0) {
                    int i6 = 74 / 0;
                }
                return watchlistVOICustomTabsService_Parcel;
            }
        }).toSingle();
        Intrinsics.checkNotNullExpressionValue(single, "");
        int i3 = WakelockPlusApiCompanioncodec2 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return single;
    }

    private static final WatchlistVO IsEnabledMessageCompanion(WatchlistInteractorImp watchlistInteractorImp, Watchlist watchlist) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(watchlist, "");
        watchlistInteractorImp.ColorUtils.IsEnabledMessage(watchlist.getId());
        WatchlistVO watchlistVO = (WatchlistVO) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, watchlist}, 456472558, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -456472539, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
        int i4 = WakelockPlusApiCompanioncodec2 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return watchlistVO;
        }
        throw null;
    }

    private static final boolean INotificationSideChannelDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            ((Boolean) function1.invoke(obj)).booleanValue();
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return zBooleanValue;
    }

    private static final boolean ToggleMessage(WatchlistInteractorImp watchlistInteractorImp, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(response, "");
        boolean zFlutterError = FlutterError((Response<List<Watchlist>>) response);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return zFlutterError;
    }

    private static final boolean ITrustedWebActivityService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            ((Boolean) function1.invoke(obj)).booleanValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return zBooleanValue;
        }
        throw null;
    }

    private static final boolean WakelockPlusApiCodec(WatchlistInteractorImp watchlistInteractorImp, Response response) throws WatchlistEmptyException {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(response, "");
        boolean zWakelockPlusApiCompanion = WakelockPlusApiCompanion((Response<List<Watchlist>>) response);
        int i4 = WakelockPlusApiCompanioncodec2 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return zWakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Watchlist ITrustedWebActivityServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Watchlist) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final Maybe<Watchlist> ColorUtils(WatchlistVO p0) {
        String strIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 == null || (strIsEnabledMessageCompanion = p0.getId()) == null) {
            strIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion();
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
        }
        Single<Response<List<Watchlist>>> singleColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(strIsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda38
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 1;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                Boolean boolValueOf = Boolean.valueOf(WatchlistInteractorImp.FlutterError(this.ColorUtils, (Response) obj2));
                int i8 = FlutterError + 59;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                return boolValueOf;
            }
        };
        Single<Response<List<Watchlist>>> singleSwitchIfEmpty = singleColorUtilsCompanion.filter(new Predicate() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda39
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj2) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 33;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                Function1 function12 = function1;
                if (i7 != 0) {
                    return WatchlistInteractorImp.CoroutineDebuggingKt(function12, obj2);
                }
                WatchlistInteractorImp.CoroutineDebuggingKt(function12, obj2);
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        }).switchIfEmpty(WatchlistRepository.DefaultImpls.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion));
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda40
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 11;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                Boolean boolValueOf = Boolean.valueOf(WatchlistInteractorImp.IsEnabledMessage(this.ColorUtils, (Response) obj2));
                int i8 = IsEnabledMessage + 79;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                return boolValueOf;
            }
        };
        Maybe<Response<List<Watchlist>>> maybeFilter = singleSwitchIfEmpty.filter(new Predicate() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda41
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj2) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 19;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                boolean zBooleanValue = ((Boolean) WatchlistInteractorImp.IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function12, obj2}, -780665203, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 780665221, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils())).booleanValue();
                int i8 = ColorUtilsCompanion + 115;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                return zBooleanValue;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda42
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 63;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    WatchlistInteractorImp.IsEnabledMessageCompanion(this.FlutterError, (Response) obj2);
                    Object obj3 = null;
                    obj3.hashCode();
                    throw null;
                }
                Watchlist watchlistIsEnabledMessageCompanion = WatchlistInteractorImp.IsEnabledMessageCompanion(this.FlutterError, (Response) obj2);
                int i7 = IsEnabledMessageCompanion + 99;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                return watchlistIsEnabledMessageCompanion;
            }
        };
        Maybe map = maybeFilter.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda43
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj2) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 99;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                Watchlist watchlistWakelockPlusApiCompanionExternalSyntheticLambda0 = WatchlistInteractorImp.WakelockPlusApiCompanionExternalSyntheticLambda0(function13, obj2);
                if (i7 != 0) {
                    int i8 = 17 / 0;
                }
                return watchlistWakelockPlusApiCompanionExternalSyntheticLambda0;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        return map;
    }

    private static final Watchlist WakelockPlusApiCompanioncodec2(WatchlistInteractorImp watchlistInteractorImp, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Watchlist watchlistIsEnabledMessage = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
            Intrinsics.checkNotNullParameter(response, "");
            watchlistIsEnabledMessage.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(response, "");
        List list = (List) response.body;
        if (list != null) {
            watchlistIsEnabledMessage = IsEnabledMessage((List<Watchlist>) list);
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
        }
        if (watchlistIsEnabledMessage != null) {
            watchlistInteractorImp.ColorUtils.IsEnabledMessage(watchlistIsEnabledMessage.getId());
        }
        watchlistInteractorImp.ToggleMessageCompanion();
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 2 / 0;
        }
        return watchlistIsEnabledMessage;
    }

    private static final List ITrustedWebActivityCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final Single<List<SecurityListResponse>> IsEnabledMessageCompanion(final Watchlist p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<List<SecurityListResponse>>> singleColorUtilsCompanion = this.ToggleMessageCompanion.ColorUtilsCompanion(p0.getSymbols());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda18
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 65;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                List listColorUtils = WatchlistInteractorImp.ColorUtils(this.FlutterError, p0, (Response) obj);
                int i5 = ColorUtilsCompanion + 125;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return listColorUtils;
            }
        };
        Single map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda19
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 9;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                List listMessages_gKt = WatchlistInteractorImp.Messages_gKt(function1, obj);
                int i5 = IsEnabledMessageCompanion + 73;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return listMessages_gKt;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final List IsEnabledMessageCompanion(WatchlistInteractorImp watchlistInteractorImp, Watchlist watchlist, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(watchlist, "");
        Intrinsics.checkNotNullParameter(response, "");
        watchlistInteractorImp.WakelockPlusApi.clear();
        watchlistInteractorImp.WakelockPlusApi.addAll(watchlist.getSymbols());
        List list = (List) response.body;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final List ITrustedWebActivityCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final List IPostMessageServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final Single<List<Quote>> IsEnabledMessageCompanion(final List<SecurityListResponse> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ExchangeWatchlistRepository exchangeWatchlistRepository = this.ToggleMessageCompanion;
        List<SecurityListResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = WakelockPlusApiCompanioncodec2 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            String stock = ((SecurityListResponse) it.next()).getStock();
            if (stock == null) {
                stock = "";
            }
            arrayList.add(stock);
        }
        Single<Response<List<QuoteSnapshotResponse>>> singleIsEnabledMessageCompanion = exchangeWatchlistRepository.IsEnabledMessageCompanion(arrayList);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 83;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                List list2 = p0;
                if (i6 == 0) {
                    return WatchlistInteractorImp.ColorUtils(list2, this, (Response) obj);
                }
                WatchlistInteractorImp.ColorUtils(list2, this, (Response) obj);
                throw null;
            }
        };
        Single<R> map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 105;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                List listColorUtils = WatchlistInteractorImp.ColorUtils(function1, obj);
                if (i6 != 0) {
                    int i7 = 15 / 0;
                }
                return listColorUtils;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 41;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                List list2 = (List) WatchlistInteractorImp.IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{this.ColorUtilsCompanion, (List) obj}, -329804504, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 329804505, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
                int i7 = IsEnabledMessageCompanion + 47;
                FlutterError = i7 % 128;
                if (i7 % 2 == 0) {
                    return list2;
                }
                throw null;
            }
        };
        Single<List<Quote>> map2 = map.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                List listIEngagementSignalsCallback;
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 75;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    listIEngagementSignalsCallback = WatchlistInteractorImp.IEngagementSignalsCallback(function12, obj);
                    int i6 = 46 / 0;
                } else {
                    listIEngagementSignalsCallback = WatchlistInteractorImp.IEngagementSignalsCallback(function12, obj);
                }
                int i7 = IsEnabledMessageCompanion + 9;
                FlutterError = i7 % 128;
                if (i7 % 2 == 0) {
                    return listIEngagementSignalsCallback;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "");
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return map2;
    }

    private static final List WakelockPlusApi(WatchlistInteractorImp watchlistInteractorImp, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(list, "");
        watchlistInteractorImp.WakelockPlusApiCompanion.clear();
        watchlistInteractorImp.WakelockPlusApiCompanion.addAll(list);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    private static final boolean ITrustedWebActivityCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ((Boolean) function1.invoke(obj)).booleanValue();
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final boolean WakelockPlusApiCompanion(WatchlistInteractorImp watchlistInteractorImp, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(response, "");
        boolean zFlutterError = FlutterError((Response<List<Watchlist>>) response);
        int i4 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
        return zFlutterError;
    }

    private static final boolean ITrustedWebActivityServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ((Boolean) function1.invoke(obj)).booleanValue();
        throw null;
    }

    private static final boolean WakelockPlusApi(WatchlistInteractorImp watchlistInteractorImp, Response response) throws WatchlistEmptyException {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(response, "");
        boolean zWakelockPlusApiCompanion = WakelockPlusApiCompanion((Response<List<Watchlist>>) response);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return zWakelockPlusApiCompanion;
    }

    private static final List ColorUtilsCompanion(Response response) {
        List list;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(response, "");
            list = (List) response.body;
            int i3 = 1 / 0;
        } else {
            Intrinsics.checkNotNullParameter(response, "");
            list = (List) response.body;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private static final List ITrustedWebActivityCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsCallback(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Watchlist) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final Watchlist Messages_gKt(WatchlistInteractorImp watchlistInteractorImp, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
            Intrinsics.checkNotNullParameter(list, "");
            return IsEnabledMessage((List<Watchlist>) list);
        }
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(list, "");
        IsEnabledMessage((List<Watchlist>) list);
        throw null;
    }

    private static final Publisher ITrustedWebActivityCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return publisher;
        }
        throw null;
    }

    private final Flowable<WatchlistModel> IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        Single<Response<List<Watchlist>>> singleColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda27
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(WatchlistInteractorImp.ToggleMessageCompanion(this.FlutterError, (Response) obj));
                int i5 = ColorUtils + 55;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return boolValueOf;
            }
        };
        Single<Response<List<Watchlist>>> singleSwitchIfEmpty = singleColorUtilsCompanion.filter(new Predicate() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda28
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 103;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                boolean zColorUtilsCompanion = WatchlistInteractorImp.ColorUtilsCompanion(function1, obj);
                int i5 = ColorUtils + 113;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return zColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).switchIfEmpty(WatchlistRepository.DefaultImpls.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion));
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda29
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 89;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(((Boolean) WatchlistInteractorImp.IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{this.ColorUtilsCompanion, (Response) obj}, 1080646110, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1080646096, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils())).booleanValue());
                int i5 = ColorUtils + 101;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return boolValueOf;
            }
        };
        Maybe<Response<List<Watchlist>>> maybeFilter = singleSwitchIfEmpty.filter(new Predicate() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda30
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 89;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                boolean zICustomTabsServiceDefault = WatchlistInteractorImp.ICustomTabsServiceDefault(function12, obj);
                int i5 = FlutterError + 119;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return zICustomTabsServiceDefault;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda31
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 3;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                List listIsEnabledMessageCompanion = WatchlistInteractorImp.IsEnabledMessageCompanion((Response) obj);
                int i5 = FlutterError + 103;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return listIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Maybe<R> map = maybeFilter.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda32
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                List list;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 31;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    list = (List) WatchlistInteractorImp.IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function13, obj}, -1078940354, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 1078940379, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
                    int i4 = 81 / 0;
                } else {
                    list = (List) WatchlistInteractorImp.IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function13, obj}, -1078940354, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 1078940379, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
                }
                int i5 = FlutterError + 95;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return list;
                }
                throw null;
            }
        });
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda34
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Watchlist watchlistIsEnabledMessage = WatchlistInteractorImp.IsEnabledMessage(this.FlutterError, (List) obj);
                int i5 = IsEnabledMessageCompanion + 5;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 8 / 0;
                }
                return watchlistIsEnabledMessage;
            }
        };
        Flowable flowable = map.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda35
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 21;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function15 = function14;
                if (i4 == 0) {
                    return WatchlistInteractorImp.ICustomTabsCallbackDefault(function15, obj);
                }
                WatchlistInteractorImp.ICustomTabsCallbackDefault(function15, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).toFlowable();
        final Function1 function15 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda36
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisher = (Publisher) WatchlistInteractorImp.IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{this.IsEnabledMessage, (Watchlist) obj}, 1215968524, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1215968516, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
                int i5 = ColorUtilsCompanion + 115;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return publisher;
            }
        };
        Flowable<WatchlistModel> flowableFlatMap = flowable.flatMap(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda37
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 7;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherIEngagementSignalsCallbackDefault = WatchlistInteractorImp.IEngagementSignalsCallbackDefault(function15, obj);
                int i5 = ColorUtilsCompanion + 39;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return publisherIEngagementSignalsCallbackDefault;
            }
        });
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return flowableFlatMap;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Publisher IsEnabledMessage(WatchlistInteractorImp watchlistInteractorImp, Watchlist watchlist) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(watchlist, "");
        Flowable<WatchlistModel> flowableColorUtils = watchlistInteractorImp.ColorUtils(watchlist);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 13 / 0;
        }
        return flowableColorUtils;
    }

    private static final Pair IPostMessageService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 38 / 0;
        }
        return pair;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        WatchlistInteractorImp watchlistInteractorImp = (WatchlistInteractorImp) objArr[0];
        Watchlist watchlist = (Watchlist) objArr[1];
        List list = (List) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(watchlist, "");
        Intrinsics.checkNotNullParameter(list, "");
        watchlistInteractorImp.ColorUtils.IsEnabledMessage(watchlist.getId());
        Pair pair = new Pair(watchlist, list);
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return pair;
    }

    private final Flowable<WatchlistModel> ColorUtils(final Watchlist p0) {
        int i = 2 % 2;
        Flowable<List<Quote>> flowableColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(p0.getSymbols());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda14
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Pair pairIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 87;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    pairIsEnabledMessage = WatchlistInteractorImp.IsEnabledMessage(this.ColorUtilsCompanion, p0, (List) obj);
                    int i4 = 23 / 0;
                } else {
                    pairIsEnabledMessage = WatchlistInteractorImp.IsEnabledMessage(this.ColorUtilsCompanion, p0, (List) obj);
                }
                int i5 = FlutterError + 89;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 43 / 0;
                }
                return pairIsEnabledMessage;
            }
        };
        Flowable<R> map = flowableColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda15
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Pair pairToggleMessageCompanion = WatchlistInteractorImp.ToggleMessageCompanion(function1, obj);
                int i5 = FlutterError + 47;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return pairToggleMessageCompanion;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda16
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 117;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    WatchlistInteractorImp.ColorUtilsCompanion(this.ColorUtilsCompanion, (Pair) obj);
                    throw null;
                }
                WatchlistModel watchlistModelColorUtilsCompanion = WatchlistInteractorImp.ColorUtilsCompanion(this.ColorUtilsCompanion, (Pair) obj);
                int i4 = IsEnabledMessageCompanion + 27;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return watchlistModelColorUtilsCompanion;
                }
                throw null;
            }
        };
        Flowable<WatchlistModel> map2 = map.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda17
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 57;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                WatchlistModel watchlistModelWakelockPlusApiCompanioncodec2 = WatchlistInteractorImp.WakelockPlusApiCompanioncodec2(function12, obj);
                int i5 = FlutterError + 117;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return watchlistModelWakelockPlusApiCompanioncodec2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return map2;
        }
        throw null;
    }

    private static final WatchlistModel IPostMessageServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        WatchlistModel watchlistModel = (WatchlistModel) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return watchlistModel;
    }

    private static final WatchlistModel IsEnabledMessageCompanion(WatchlistInteractorImp watchlistInteractorImp, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(pair, "");
        Watchlist watchlist = (Watchlist) pair.getFirst();
        Object second = pair.getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "");
        WatchlistModel watchlistModelIsEnabledMessageCompanion = watchlistInteractorImp.IsEnabledMessageCompanion(watchlist, (List<Quote>) second);
        int i4 = WakelockPlusApiCompanioncodec2 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return watchlistModelIsEnabledMessageCompanion;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003a, code lost:
    
        if (r6.IsEnabledMessage.ICustomTabsCallback() == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
    
        r1 = br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistMapper.INSTANCE;
        r8 = IsEnabledMessage(r7.getSymbols(), r8);
        r1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(r8, 10));
        r8 = r8.iterator();
        r2 = br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp.WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp.WakelockPlusApiCompanioncodec2 = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0064, code lost:
    
        if (r8.hasNext() == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0066, code lost:
    
        r2 = br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp.WakelockPlusApiCompanioncodec2 + 5;
        br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2 % 128;
        r2 = r2 % 2;
        r2 = (br.com.xpinc.stock.exchange.domain.model.Quote) r8.next();
        r3 = br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistMapper.INSTANCE;
        r1.add(br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistMapper.FlutterError(r2, r6.WakelockPlusApiCompanioncodec2.get(r2.getName()), r6.Messages_gKt));
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x008f, code lost:
    
        r8 = new br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistModelFull(br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistMapper.ColorUtils(r7, r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x009b, code lost:
    
        r1 = br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistMapper.INSTANCE;
        r8 = r8;
        r1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(r8, 10));
        r8 = r8.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00b2, code lost:
    
        if (r8.hasNext() == true) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b4, code lost:
    
        r8 = new br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistModelFull(br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistMapper.ColorUtils(r7, r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c2, code lost:
    
        r3 = br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp.WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp.WakelockPlusApiCompanioncodec2 = r3 % 128;
        r3 = r3 % 2;
        r3 = (br.com.xpinc.stock.exchange.domain.model.Quote) r8.next();
        r4 = br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistMapper.INSTANCE;
        r1.add(br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistMapper.FlutterError(r3, r6.WakelockPlusApiCompanioncodec2.get(r3.getName()), r6.Messages_gKt));
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00eb, code lost:
    
        r0 = br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistMapper.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00fc, code lost:
    
        return new br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistModelEmpty(br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistMapper.ColorUtils(r7, kotlin.collections.CollectionsKt.emptyList()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001f, code lost:
    
        if ((!r8.isEmpty()) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0030, code lost:
    
        if ((!r8.isEmpty()) != false) goto L9;
     */
    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistModel IsEnabledMessageCompanion(br.com.xpinc.stock.exchange.domain.model.Watchlist r7, java.util.List<br.com.xpinc.stock.exchange.domain.model.Quote> r8) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp.IsEnabledMessageCompanion(br.com.xpinc.stock.exchange.domain.model.Watchlist, java.util.List):br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistModel");
    }

    private static List<Quote> IsEnabledMessage(List<String> p0, List<Quote> p1) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = p0.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
                WakelockPlusApiCompanioncodec2 = i2 % 128;
                if (i2 % 2 != 0) {
                    return arrayList;
                }
                throw null;
            }
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            if (i3 % 2 == 0) {
                p1.iterator();
                throw null;
            }
            String str = (String) it.next();
            Iterator<T> it2 = p1.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (Intrinsics.areEqual(((Quote) next).getName(), str)) {
                    obj = next;
                    break;
                }
            }
            Quote quote = (Quote) obj;
            if (quote != null) {
                arrayList.add(quote);
            }
        }
    }

    private static /* synthetic */ Object _BOUNDARY(Object[] objArr) {
        Watchlist watchlist = (Watchlist) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlist, "");
        WatchlistMapper watchlistMapper = WatchlistMapper.INSTANCE;
        WatchlistVO watchlistVOColorUtils = WatchlistMapper.ColorUtils(watchlist, CollectionsKt.emptyList());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
        return watchlistVOColorUtils;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final Completable Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError.FlutterError();
        }
        this.FlutterError.FlutterError();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final Flowable<Completable> ToggleMessageCompanion() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt.toList(this.WakelockPlusApiCompanion).iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                if (arrayList.size() == 0) {
                    Flowable<Completable> flowableJust = Flowable.just(Completable.complete());
                    Intrinsics.checkNotNullExpressionValue(flowableJust, "");
                    return flowableJust;
                }
                int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
                WakelockPlusApiCompanioncodec2 = i2 % 128;
                if (i2 % 2 == 0) {
                    Intrinsics.checkNotNullExpressionValue(this.ColorUtilsCompanion.FlutterError(arrayList).toFlowable(), "");
                    throw null;
                }
                Flowable<Completable> flowable = this.ColorUtilsCompanion.FlutterError(arrayList).toFlowable();
                Intrinsics.checkNotNullExpressionValue(flowable, "");
                return flowable;
            }
            String name = ((Quote) it.next()).getName();
            if (name == null) {
                int i3 = WakelockPlusApiCompanioncodec2 + 61;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
            } else {
                str = name;
            }
            arrayList.add(str);
        }
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        WatchlistInteractorImp watchlistInteractorImp = (WatchlistInteractorImp) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Observable<StockExchangeConnectionState> observableColorUtilsCompanion = watchlistInteractorImp.FlutterError.ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanioncodec2 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return observableColorUtilsCompanion;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        boolean zICustomTabsServiceStubProxy = this.IsEnabledMessage.ICustomTabsServiceStubProxy();
        int i4 = WakelockPlusApiCompanioncodec2 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return zICustomTabsServiceStubProxy;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        boolean zICustomTabsServiceStubProxy = i2 % 2 == 0 ? this.IsEnabledMessage.ICustomTabsServiceStubProxy() : !this.IsEnabledMessage.ICustomTabsServiceStubProxy();
        int i3 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return zICustomTabsServiceStubProxy;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final boolean WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage._BOUNDARY();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if ((!this.IsEnabledMessage._BOUNDARY()) || this.ColorUtils.ColorUtils()) {
            return false;
        }
        int i3 = WakelockPlusApiCompanioncodec2 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.FlutterError();
            return;
        }
        this.ColorUtils.FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Watchlist IsEnabledMessage(List<Watchlist> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Watchlist watchlist = (Watchlist) CollectionsKt.first((List) p0);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return watchlist;
        }
        throw null;
    }

    private static boolean WakelockPlusApiCompanion(Response<List<Watchlist>> p0) throws WatchlistEmptyException {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            if (!FlutterError(p0)) {
                throw new WatchlistEmptyException();
            }
            int i3 = WakelockPlusApiCompanioncodec2 + 9;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            return true;
        }
        FlutterError(p0);
        throw null;
    }

    private static boolean FlutterError(Response<List<Watchlist>> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 4 / 0;
            if (!p0.rawResponse.isSuccessful()) {
                return false;
            }
        } else if (!p0.rawResponse.isSuccessful()) {
            return false;
        }
        List<Watchlist> list = p0.body;
        if (list == null) {
            return false;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return list.isEmpty() ^ true;
    }

    private static /* synthetic */ Object ICustomTabsCallbackDefault(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return publisher;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final Flowable<List<Quote>> ColorUtilsCompanion(final List<Quote> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Flowable<ConnectionResult> flowableWakelockPlusApiCodec = WakelockPlusApiCodec();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda45
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 77;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Publisher) WatchlistInteractorImp.IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{this.ColorUtilsCompanion, p0, (ConnectionResult) obj}, -182924047, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 182924068, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable flowableFlatMap = flowableWakelockPlusApiCodec.flatMap(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda46
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 21;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherWakelockPlusApiCompanion = WatchlistInteractorImp.WakelockPlusApiCompanion(function1, obj);
                int i5 = IsEnabledMessageCompanion + 85;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 7 / 0;
                }
                return publisherWakelockPlusApiCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFlatMap, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return flowableFlatMap;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final List INotificationSideChannel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        WatchlistInteractorImp watchlistInteractorImp = (WatchlistInteractorImp) objArr[0];
        Quote quote = (Quote) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(quote, "");
        for (Quote quote2 : watchlistInteractorImp.WakelockPlusApiCompanion) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            if (Intrinsics.areEqual(quote2.getName(), quote.getName())) {
                int i4 = WakelockPlusApiCompanioncodec2 + 69;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
                if (i4 % 2 != 0) {
                    quote2.merge(quote);
                    quote2.convertQuoteValueString(watchlistInteractorImp.Messages_gKt);
                    throw null;
                }
                quote2.merge(quote);
                quote2.convertQuoteValueString(watchlistInteractorImp.Messages_gKt);
            }
        }
        List list = CollectionsKt.toList(watchlistInteractorImp.WakelockPlusApiCompanion);
        int i5 = WakelockPlusApiCompanioncodec2 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 60 / 0;
        }
        return list;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        final WatchlistInteractorImp watchlistInteractorImp = (WatchlistInteractorImp) objArr[0];
        List list = (List) objArr[1];
        ConnectionResult connectionResult = (ConnectionResult) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(connectionResult, "");
        watchlistInteractorImp.WakelockPlusApiCompanion.clear();
        watchlistInteractorImp.WakelockPlusApiCompanion.addAll(list);
        watchlistInteractorImp.ColorUtilsCompanion.ColorUtilsCompanion();
        Flowable<Quote> flowableColorUtils = watchlistInteractorImp.ColorUtilsCompanion.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda23
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 125;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                WatchlistInteractorImp watchlistInteractorImp2 = this.ColorUtils;
                Quote quote = (Quote) obj;
                if (i4 != 0) {
                    return WatchlistInteractorImp.ColorUtilsCompanion(watchlistInteractorImp2, quote);
                }
                WatchlistInteractorImp.ColorUtilsCompanion(watchlistInteractorImp2, quote);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable flowableStartWith = flowableColorUtils.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda24
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 45;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                List listIsEnabledMessage = WatchlistInteractorImp.IsEnabledMessage(function1, obj);
                int i5 = IsEnabledMessage + 65;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return listIsEnabledMessage;
                }
                throw null;
            }
        }).startWith(list);
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return flowableStartWith;
    }

    private static final Publisher read(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return publisher;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final Flowable<List<Quote>> ColorUtils(final List<Quote> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Flowable<ConnectionResult> flowableWakelockPlusApiCodec = WakelockPlusApiCodec();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda49
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 41;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherIsEnabledMessageCompanion = WatchlistInteractorImp.IsEnabledMessageCompanion(this.ColorUtilsCompanion, p0, (ConnectionResult) obj);
                int i5 = ColorUtils + 99;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return publisherIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Flowable flowableFlatMap = flowableWakelockPlusApiCodec.flatMap(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda50
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 3;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisher = (Publisher) WatchlistInteractorImp.IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, -387979255, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 387979264, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
                int i5 = FlutterError + 101;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return publisher;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFlatMap, "");
        int i2 = WakelockPlusApiCompanioncodec2 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return flowableFlatMap;
    }

    private static final List RemoteActionCompatParcelizer(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i3 = 79 / 0;
        return list;
    }

    private static /* synthetic */ Object ICustomTabsServiceDefault(Object[] objArr) {
        WatchlistInteractorImp watchlistInteractorImp = (WatchlistInteractorImp) objArr[0];
        Quote quote = (Quote) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(quote, "");
        Integer numValueOf = Integer.valueOf(watchlistInteractorImp.WakelockPlusApiCompanion.indexOf(quote));
        if (numValueOf.intValue() < 0) {
            int i2 = WakelockPlusApiCompanioncodec2;
            int i3 = i2 + 1;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 19;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            numValueOf = null;
        }
        if (numValueOf != null) {
            int i7 = WakelockPlusApiCompanioncodec2 + 35;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
            int i8 = i7 % 2;
            watchlistInteractorImp.WakelockPlusApiCompanion.set(numValueOf.intValue(), quote);
        }
        return CollectionsKt.toList(watchlistInteractorImp.WakelockPlusApiCompanion);
    }

    private static final Publisher ColorUtils(final WatchlistInteractorImp watchlistInteractorImp, List list, ConnectionResult connectionResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(connectionResult, "");
        watchlistInteractorImp.WakelockPlusApiCompanion.clear();
        watchlistInteractorImp.WakelockPlusApiCompanion.addAll(list);
        watchlistInteractorImp.ColorUtilsCompanion.ColorUtilsCompanion();
        Flowable<Quote> flowableColorUtils = watchlistInteractorImp.ColorUtilsCompanion.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda20
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 51;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                List listFlutterError = WatchlistInteractorImp.FlutterError(this.ColorUtilsCompanion, (Quote) obj);
                int i5 = IsEnabledMessage + 103;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return listFlutterError;
            }
        };
        Flowable flowableStartWith = flowableColorUtils.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda21
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 109;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return WatchlistInteractorImp.WakelockPlusApiCompanionExternalSyntheticLambda1(function12, obj);
                }
                WatchlistInteractorImp.WakelockPlusApiCompanionExternalSyntheticLambda1(function12, obj);
                throw null;
            }
        }).startWith(list);
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return flowableStartWith;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Publisher) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final Flowable<List<Quote>> FlutterError(final List<SecurityListResponse> p0) {
        int i = 2 % 2;
        Flowable<ConnectionResult> flowableWakelockPlusApiCodec = WakelockPlusApiCodec();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda25
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 97;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    WatchlistInteractorImp.FlutterError(this.FlutterError, p0, (ConnectionResult) obj);
                    throw null;
                }
                Publisher publisherFlutterError = WatchlistInteractorImp.FlutterError(this.FlutterError, p0, (ConnectionResult) obj);
                int i4 = ColorUtils + 41;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return publisherFlutterError;
            }
        };
        Flowable flowableFlatMap = flowableWakelockPlusApiCodec.flatMap(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda26
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return WatchlistInteractorImp.WakelockPlusApiCodec(function12, obj);
                }
                WatchlistInteractorImp.WakelockPlusApiCodec(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFlatMap, "");
        int i2 = WakelockPlusApiCompanioncodec2 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 95 / 0;
        }
        return flowableFlatMap;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final List ToggleMessageCompanion(WatchlistInteractorImp watchlistInteractorImp, List list) {
        Object next;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(list, "");
        List<Quote> list2 = watchlistInteractorImp.WakelockPlusApiCompanion;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (Quote quote : list2) {
            int i2 = WakelockPlusApiCompanioncodec2 + 31;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            Iterator it = list.iterator();
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((Quote) next).getName(), quote.getName())) {
                    break;
                }
            }
            Quote quote2 = (Quote) next;
            if (quote2 != null) {
                quote.merge(quote2);
                quote.convertQuoteValueString(watchlistInteractorImp.Messages_gKt);
            }
            arrayList.add(Unit.INSTANCE);
        }
        return CollectionsKt.toList(watchlistInteractorImp.WakelockPlusApiCompanion);
    }

    private static final Publisher Messages_gKt(final WatchlistInteractorImp watchlistInteractorImp, List list, ConnectionResult connectionResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(connectionResult, "");
        List<Quote> list2 = watchlistInteractorImp.WakelockPlusApiCompanion;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        int i2 = WakelockPlusApiCompanioncodec2 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            String name = ((Quote) it.next()).getName();
            if (name == null) {
                int i4 = WakelockPlusApiCompanioncodec2 + 1;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 27 / 0;
                }
                name = "";
            }
            arrayList.add(name);
        }
        Maybe<List<Quote>> maybeColorUtils = watchlistInteractorImp.ColorUtilsCompanion.ColorUtils(arrayList, list);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 119;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                WatchlistInteractorImp watchlistInteractorImp2 = this.ColorUtilsCompanion;
                List list3 = (List) obj;
                if (i8 != 0) {
                    return WatchlistInteractorImp.IsEnabledMessageCompanion(watchlistInteractorImp2, list3);
                }
                List listIsEnabledMessageCompanion = WatchlistInteractorImp.IsEnabledMessageCompanion(watchlistInteractorImp2, list3);
                int i9 = 89 / 0;
                return listIsEnabledMessageCompanion;
            }
        };
        Flowable flowable = maybeColorUtils.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 77;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                List listArtificialStackFrames = WatchlistInteractorImp.ArtificialStackFrames(function1, obj);
                if (i8 == 0) {
                    int i9 = 83 / 0;
                }
                return listArtificialStackFrames;
            }
        }).toFlowable();
        int i6 = WakelockPlusApiCompanioncodec2 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        int i7 = i6 % 2;
        return flowable;
    }

    private static final Publisher write(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return publisher;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final Flowable<List<Quote>> IsEnabledMessage(final Watchlist p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Flowable<ConnectionResult> flowableWakelockPlusApiCodec = WakelockPlusApiCodec();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda47
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 63;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistInteractorImp watchlistInteractorImp = this.IsEnabledMessageCompanion;
                if (i4 == 0) {
                    return WatchlistInteractorImp.FlutterError(watchlistInteractorImp, p0, (ConnectionResult) obj);
                }
                WatchlistInteractorImp.FlutterError(watchlistInteractorImp, p0, (ConnectionResult) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable flowableFlatMap = flowableWakelockPlusApiCodec.flatMap(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda48
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 79;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherICustomTabsCallback_Parcel = WatchlistInteractorImp.ICustomTabsCallback_Parcel(function1, obj);
                int i5 = ColorUtilsCompanion + 103;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 47 / 0;
                }
                return publisherICustomTabsCallback_Parcel;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFlatMap, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 53 / 0;
        }
        return flowableFlatMap;
    }

    private static final List INotificationSideChannel_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final List ColorUtilsCompanion(WatchlistInteractorImp watchlistInteractorImp, Watchlist watchlist, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(watchlist, "");
        Intrinsics.checkNotNullParameter(list, "");
        watchlistInteractorImp.WakelockPlusApi.clear();
        watchlistInteractorImp.WakelockPlusApi.addAll(watchlist.getSymbols());
        int i4 = WakelockPlusApiCompanioncodec2 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private static /* synthetic */ Object IEngagementSignalsCallback(Object[] objArr) {
        final WatchlistInteractorImp watchlistInteractorImp = (WatchlistInteractorImp) objArr[0];
        final Watchlist watchlist = (Watchlist) objArr[1];
        ConnectionResult connectionResult = (ConnectionResult) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(watchlist, "");
        Intrinsics.checkNotNullParameter(connectionResult, "");
        Single<List<Quote>> singleSwitchIfEmpty = watchlistInteractorImp.ColorUtilsCompanion.IsEnabledMessageCompanion(watchlist.getSymbols()).switchIfEmpty(Single.just(CollectionsKt.emptyList()));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    WatchlistInteractorImp.ColorUtils(this.IsEnabledMessage, watchlist, (List) obj);
                    obj2.hashCode();
                    throw null;
                }
                List listColorUtils = WatchlistInteractorImp.ColorUtils(this.IsEnabledMessage, watchlist, (List) obj);
                int i4 = ColorUtilsCompanion + 15;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return listColorUtils;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Flowable flowable = singleSwitchIfEmpty.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 37;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                List list = (List) WatchlistInteractorImp.IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, 212528329, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -212528317, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
                int i4 = ColorUtils + 85;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 14 / 0;
                }
                return list;
            }
        }).toFlowable();
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return flowable;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        WatchlistInteractorImp watchlistInteractorImp = (WatchlistInteractorImp) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            watchlistInteractorImp.IsEnabledMessage.ICustomTabsServiceDefault();
            throw null;
        }
        boolean zICustomTabsServiceDefault = watchlistInteractorImp.IsEnabledMessage.ICustomTabsServiceDefault();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return Boolean.valueOf(zICustomTabsServiceDefault);
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final boolean ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.IsEnabledMessage("stock_show_switch_watchlist");
            obj.hashCode();
            throw null;
        }
        boolean z = false;
        if (this.IsEnabledMessage.IsEnabledMessage("stock_show_switch_watchlist") && (!this.IsEnabledMessage.IsEnabledMessage("stocks_show_home_onboarding"))) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            if (i3 % 2 == 0) {
                this.IsEnabledMessageCompanion.ColorUtilsCompanion();
                throw null;
            }
            boolean zColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            if (zColorUtilsCompanion) {
                this.IsEnabledMessageCompanion.FlutterError();
            }
            if (zColorUtilsCompanion) {
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
                WakelockPlusApiCompanioncodec2 = i4 % 128;
                if (i4 % 2 != 0) {
                    z = true;
                }
            }
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<java.lang.Boolean> FlutterError(br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.stock.analysis.watchlist.list.data.WatchlistRepository r1 = r6.IsEnabledMessageCompanion
            java.lang.String r2 = ""
            if (r7 == 0) goto L18
            int r3 = br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r3 = r3 + 53
            int r4 = r3 % 128
            br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp.WakelockPlusApiCompanioncodec2 = r4
            int r3 = r3 % r0
            java.lang.String r3 = r7.getName()
            if (r3 != 0) goto L19
        L18:
            r3 = r2
        L19:
            if (r7 == 0) goto L2c
            int r4 = br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r4 = r4 + 107
            int r5 = r4 % 128
            br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp.WakelockPlusApiCompanioncodec2 = r5
            int r4 = r4 % r0
            java.lang.String r7 = r7.getName()
            if (r7 != 0) goto L2b
            goto L2c
        L2b:
            r2 = r7
        L2c:
            io.reactivex.Single r7 = r1.IsEnabledMessageCompanion(r3, r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp.FlutterError(br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO):io.reactivex.Single");
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final StockOnboardingItems ColorUtils() {
        int i = 2 % 2;
        String string = this.ToggleMessage.getString(R.string.IEngagementSignalsCallbackStub);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.ToggleMessage.getString(R.string.IEngagementSignalsCallback_Parcel);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = this.ToggleMessage.getString(R.string.ICustomTabsService_Parcel);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String string4 = this.ToggleMessage.getString(R.string.IEngagementSignalsCallbackDefault);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        String string5 = this.ToggleMessage.getString(R.string.ICustomTabsServiceStubProxy);
        Intrinsics.checkNotNullExpressionValue(string5, "");
        String string6 = this.ToggleMessage.getString(R.string.IEngagementSignalsCallback);
        Intrinsics.checkNotNullExpressionValue(string6, "");
        StockOnboardingItems stockOnboardingItems = new StockOnboardingItems(CollectionsKt.listOf((Object[]) new StockOnboardingUIModel[]{new StockOnboardingUIModel(string, string2, R.drawable.ArtificialStackFrames, null, 8, null), new StockOnboardingUIModel(string3, string4, R.drawable.WakelockPlusApiCompanioncodec2, null, 8, null), new StockOnboardingUIModel(string5, string6, R.drawable.WakelockPlusApiCodec, this.ToggleMessage.getString(R.string.ICustomTabsServiceStub))}));
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return stockOnboardingItems;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Publisher IEngagementSignalsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return publisher;
        }
        throw null;
    }

    private Flowable<ConnectionResult> WakelockPlusApiCodec() {
        int i = 2 % 2;
        Flowable flowable = Single.just(Boolean.valueOf(this.ColorUtilsCompanion.IsEnabledMessage())).toFlowable();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 81;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherColorUtilsCompanion = WatchlistInteractorImp.ColorUtilsCompanion(this.IsEnabledMessage, (Boolean) obj);
                if (i4 == 0) {
                    int i5 = 11 / 0;
                }
                return publisherColorUtilsCompanion;
            }
        };
        Flowable<ConnectionResult> flowableFlatMap = flowable.flatMap(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 93;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    WatchlistInteractorImp.ICustomTabsCallback(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Publisher publisherICustomTabsCallback = WatchlistInteractorImp.ICustomTabsCallback(function1, obj);
                int i4 = ColorUtilsCompanion + 85;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return publisherICustomTabsCallback;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFlatMap, "");
        int i2 = WakelockPlusApiCompanioncodec2 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return flowableFlatMap;
    }

    private static final ConnectionResult IPostMessageServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ConnectionResult connectionResult = (ConnectionResult) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return connectionResult;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final ConnectionResult FlutterError(Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        ConnectionResult connectionResult = new ConnectionResult(false, null, th, 2, null);
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return connectionResult;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Publisher IEngagementSignalsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return publisher;
    }

    private static final Publisher IsEnabledMessage(WatchlistInteractorImp watchlistInteractorImp, ConnectionResult connectionResult) {
        Flowable flowableJust;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
            Intrinsics.checkNotNullParameter(connectionResult, "");
            connectionResult.getConnected();
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(connectionResult, "");
        if (connectionResult.getConnected()) {
            flowableJust = Flowable.just(connectionResult);
        } else {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            if (i3 % 2 == 0) {
                watchlistInteractorImp.ColorUtilsCompanion.ToggleMessage();
                connectionResult.getThrowable();
                throw null;
            }
            Completable completableToggleMessage = watchlistInteractorImp.ColorUtilsCompanion.ToggleMessage();
            StockWatchlistException throwable = connectionResult.getThrowable();
            if (throwable == null) {
                throwable = new StockWatchlistException("WatchList Connection Error - ExchangeQuote.connect", null, 2, null);
            }
            flowableJust = completableToggleMessage.andThen(Flowable.error(throwable));
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
        }
        return flowableJust;
    }

    private static final Publisher IsEnabledMessageCompanion(final WatchlistInteractorImp watchlistInteractorImp, Boolean bool) {
        Flowable flowableJust;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(bool, "");
        if (bool.booleanValue()) {
            flowableJust = Flowable.just(new ConnectionResult(true, null, null, 6, null));
        } else {
            Flowable<ConnectionResult> flowable = watchlistInteractorImp.ColorUtilsCompanion.Messages_gKt().toFlowable();
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda7
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 85;
                    ColorUtils = i5 % 128;
                    Throwable th = (Throwable) obj;
                    Object[] objArr = new Object[1];
                    if (i5 % 2 != 0) {
                        objArr[0] = th;
                        return (ConnectionResult) WatchlistInteractorImp.IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), objArr, -1528729248, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 1528729264, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
                    }
                    objArr[0] = th;
                    int i6 = 5 / 0;
                    return (ConnectionResult) WatchlistInteractorImp.IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), objArr, -1528729248, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 1528729264, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
                }
            };
            Flowable<ConnectionResult> flowableOnErrorReturn = flowable.onErrorReturn(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda8
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 75;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 != 0) {
                        throw null;
                    }
                    ConnectionResult connectionResult = (ConnectionResult) WatchlistInteractorImp.IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, -840378009, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 840378011, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
                    int i6 = IsEnabledMessage + 103;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    return connectionResult;
                }
            });
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda9
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 43;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        WatchlistInteractorImp.FlutterError(this.FlutterError, (ConnectionResult) obj);
                        throw null;
                    }
                    Publisher publisherFlutterError = WatchlistInteractorImp.FlutterError(this.FlutterError, (ConnectionResult) obj);
                    int i6 = ColorUtilsCompanion + 107;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    return publisherFlutterError;
                }
            };
            flowableJust = flowableOnErrorReturn.flatMap(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp$$ExternalSyntheticLambda10
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 45;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    Publisher publisher = (Publisher) WatchlistInteractorImp.IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function12, obj}, -1593671270, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 1593671294, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
                    int i7 = FlutterError + 67;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    return publisher;
                }
            }).timeout(20L, TimeUnit.SECONDS);
        }
        Flowable flowable2 = flowableJust;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return flowable2;
    }

    private static /* synthetic */ Object ICustomTabsService_Parcel(Object[] objArr) {
        List list = (List) objArr[0];
        WatchlistInteractorImp watchlistInteractorImp = (WatchlistInteractorImp) objArr[1];
        Response response = (Response) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        ArrayList arrayList = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
            Intrinsics.checkNotNullParameter(response, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(watchlistInteractorImp, "");
        Intrinsics.checkNotNullParameter(response, "");
        List list2 = (List) response.body;
        if (list2 != null) {
            List list3 = list2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it = list3.iterator();
            while (!(!it.hasNext())) {
                QuoteSnapshotResponse quoteSnapshotResponse = (QuoteSnapshotResponse) it.next();
                boolean z = false;
                Object obj = null;
                for (Object obj2 : list) {
                    int i3 = WakelockPlusApiCompanioncodec2 + 109;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
                    int i4 = i3 % 2;
                    if (Intrinsics.areEqual(((SecurityListResponse) obj2).getStock(), quoteSnapshotResponse.getName())) {
                        if (z) {
                            throw new IllegalArgumentException("Collection contains more than one matching element.");
                        }
                        z = true;
                        obj = obj2;
                    }
                }
                if (!z) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                int i5 = WakelockPlusApiCompanioncodec2 + 121;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
                int i6 = i5 % 2;
                arrayList2.add(QuoteSnapshotMapperKt.IsEnabledMessage(quoteSnapshotResponse, (SecurityListResponse) obj).convertQuoteValueString(watchlistInteractorImp.Messages_gKt));
            }
            arrayList = arrayList2;
        }
        int i7 = WakelockPlusApiCompanioncodec2 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        int i8 = i7 % 2;
        return arrayList;
    }

    private static /* synthetic */ Object ICustomTabsCallbackStubProxy(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        List listITrustedWebActivityCallback_Parcel = ITrustedWebActivityCallback_Parcel(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return listITrustedWebActivityCallback_Parcel;
    }

    private static /* synthetic */ Object ICustomTabsCallbackStub(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            IEngagementSignalsCallbackStubProxy(function1, obj);
            obj2.hashCode();
            throw null;
        }
        Publisher publisherIEngagementSignalsCallbackStubProxy = IEngagementSignalsCallbackStubProxy(function1, obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return publisherIEngagementSignalsCallbackStubProxy;
        }
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsService(Object[] objArr) {
        WatchlistInteractorImp watchlistInteractorImp = (WatchlistInteractorImp) objArr[0];
        List list = (List) objArr[1];
        ConnectionResult connectionResult = (ConnectionResult) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisher = (Publisher) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, list, connectionResult}, 1930417599, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1930417594, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
        int i4 = WakelockPlusApiCompanioncodec2 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return publisher;
        }
        throw null;
    }

    private static /* synthetic */ Object CoroutineDebuggingKt(Object[] objArr) {
        Throwable th = (Throwable) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(th);
        }
        FlutterError(th);
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) throws WatchlistEmptyException {
        WatchlistInteractorImp watchlistInteractorImp = (WatchlistInteractorImp) objArr[0];
        Response response = (Response) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        boolean zWakelockPlusApi = WakelockPlusApi(watchlistInteractorImp, response);
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        return Boolean.valueOf(zWakelockPlusApi);
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        List listINotificationSideChannel_Parcel = INotificationSideChannel_Parcel(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return listINotificationSideChannel_Parcel;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisher = read(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 59 / 0;
        }
        return publisher;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        WatchlistInteractorImp watchlistInteractorImp = (WatchlistInteractorImp) objArr[0];
        Watchlist watchlist = (Watchlist) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherIsEnabledMessage = IsEnabledMessage(watchlistInteractorImp, watchlist);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 / 0;
        }
        return publisherIsEnabledMessage;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        WatchlistInteractorImp watchlistInteractorImp = (WatchlistInteractorImp) objArr[0];
        Watchlist watchlist = (Watchlist) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        WatchlistVO watchlistVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(watchlistInteractorImp, watchlist);
        int i4 = WakelockPlusApiCompanioncodec2 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return watchlistVOIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return IPostMessageServiceDefault(function1, obj);
        }
        IPostMessageServiceDefault(function1, obj);
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        WatchlistInteractorImp watchlistInteractorImp = (WatchlistInteractorImp) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        List listWakelockPlusApi = WakelockPlusApi(watchlistInteractorImp, list);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return listWakelockPlusApi;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final boolean WakelockPlusApiCompanion() {
        return ((Boolean) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{this}, 1025137139, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1025137139, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils())).booleanValue();
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final WatchlistVO FlutterError(Watchlist p0) {
        return (WatchlistVO) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{this, p0}, 456472558, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -456472539, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor
    public final Observable<StockExchangeConnectionState> FlutterError() {
        return (Observable) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{this}, 843815695, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -843815689, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    private static final Publisher ColorUtilsCompanion(WatchlistInteractorImp watchlistInteractorImp, Watchlist watchlist, ConnectionResult connectionResult) {
        return (Publisher) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, watchlist, connectionResult}, -2049186911, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 2049186938, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    private static final Publisher INotificationSideChannelStub(Function1 function1, Object obj) {
        return (Publisher) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, 237634074, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -237634061, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    private static final List INotificationSideChannelStubProxy(Function1 function1, Object obj) {
        return (List) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, 1107032009, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1107032002, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    private static final List ColorUtils(WatchlistInteractorImp watchlistInteractorImp, Quote quote) {
        return (List) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, quote}, 534525089, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -534525067, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    private static final Publisher ITrustedWebActivityServiceStubProxy(Function1 function1, Object obj) {
        return (Publisher) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, 689835338, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -689835323, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    private static final List IsEnabledMessageCompanion(WatchlistInteractorImp watchlistInteractorImp, Quote quote) {
        return (List) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, quote}, 43521195, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -43521185, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    private static final Publisher ColorUtilsCompanion(WatchlistInteractorImp watchlistInteractorImp, List list, ConnectionResult connectionResult) {
        return (Publisher) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, list, connectionResult}, 1930417599, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1930417594, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    private static final Watchlist ITrustedWebActivityService(Function1 function1, Object obj) {
        return (Watchlist) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, -214819715, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 214819732, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    private static final List IsEnabledMessage(List list, WatchlistInteractorImp watchlistInteractorImp, Response response) {
        return (List) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{list, watchlistInteractorImp, response}, 1384607811, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1384607785, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    private static final Pair IsEnabledMessageCompanion(WatchlistInteractorImp watchlistInteractorImp, Watchlist watchlist, List list) {
        return (Pair) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, watchlist, list}, 1741389646, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1741389635, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    private static final Watchlist IEngagementSignalsCallbackStub(Function1 function1, Object obj) {
        return (Watchlist) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, 2024143203, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -2024143180, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    private static final boolean ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        return ((Boolean) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, 640178503, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -640178499, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils())).booleanValue();
    }

    private static final boolean Messages_gKt(WatchlistInteractorImp watchlistInteractorImp, Response response) {
        return ((Boolean) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, response}, -2139950982, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 2139951002, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils())).booleanValue();
    }

    public static /* synthetic */ Publisher IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherITrustedWebActivityCallbackStub = ITrustedWebActivityCallbackStub(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return publisherITrustedWebActivityCallbackStub;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ WatchlistVO ICustomTabsService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        WatchlistVO watchlistVOIPostMessageService = IPostMessageService(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return watchlistVOIPostMessageService;
    }

    public static /* synthetic */ List ColorUtils(WatchlistInteractorImp watchlistInteractorImp, Watchlist watchlist, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(watchlistInteractorImp, watchlist, list);
            throw null;
        }
        List listColorUtilsCompanion = ColorUtilsCompanion(watchlistInteractorImp, watchlist, list);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return listColorUtilsCompanion;
    }

    public static /* synthetic */ List IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        List listIPostMessageServiceStubProxy = IPostMessageServiceStubProxy(function1, obj);
        if (i3 == 0) {
            int i4 = 90 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 32 / 0;
        }
        return listIPostMessageServiceStubProxy;
    }

    public static /* synthetic */ Watchlist IsEnabledMessage(WatchlistInteractorImp watchlistInteractorImp, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return Messages_gKt(watchlistInteractorImp, list);
        }
        Messages_gKt(watchlistInteractorImp, list);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Watchlist ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return (Watchlist) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, 2024143203, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -2024143180, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
        }
        Object[] objArr = {function1, obj};
        int i3 = 15 / 0;
        return (Watchlist) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), objArr, 2024143203, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -2024143180, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    public static /* synthetic */ boolean ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        boolean zITrustedWebActivityServiceDefault = ITrustedWebActivityServiceDefault(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
        return zITrustedWebActivityServiceDefault;
    }

    public static /* synthetic */ Publisher ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherWrite = write(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return publisherWrite;
        }
        throw null;
    }

    public static /* synthetic */ List ICustomTabsService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        List listICustomTabsServiceStub = ICustomTabsServiceStub(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return listICustomTabsServiceStub;
    }

    public static /* synthetic */ Publisher ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherIEngagementSignalsCallback_Parcel = IEngagementSignalsCallback_Parcel(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
        return publisherIEngagementSignalsCallback_Parcel;
    }

    public static /* synthetic */ Publisher IsEnabledMessage(WatchlistInteractorImp watchlistInteractorImp, List list, ConnectionResult connectionResult) {
        return (Publisher) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, list, connectionResult}, -182924047, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 182924068, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    public static /* synthetic */ Watchlist ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj2 = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = function1;
            objArr[1] = obj;
            throw null;
        }
        objArr[0] = function1;
        objArr[1] = obj;
        Watchlist watchlist = (Watchlist) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), objArr, -214819715, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 214819732, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return watchlist;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ ConnectionResult _CREATION(Function1 function1, Object obj) {
        return (ConnectionResult) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, -840378009, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 840378011, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    public static /* synthetic */ List _BOUNDARY(Function1 function1, Object obj) {
        return (List) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, 212528329, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -212528317, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    public static /* synthetic */ boolean CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        boolean zINotificationSideChannelDefault = INotificationSideChannelDefault(function1, obj);
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        return zINotificationSideChannelDefault;
    }

    public static /* synthetic */ List IsEnabledMessage(Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtils = ColorUtils(response);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return listColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ List WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        List listRemoteActionCompatParcelizer = RemoteActionCompatParcelizer(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return listRemoteActionCompatParcelizer;
    }

    public static /* synthetic */ WatchlistModel WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            IPostMessageServiceStub(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        WatchlistModel watchlistModelIPostMessageServiceStub = IPostMessageServiceStub(function1, obj);
        int i3 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 96 / 0;
        }
        return watchlistModelIPostMessageServiceStub;
    }

    public static /* synthetic */ Publisher WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisher = (Publisher) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, 237634074, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -237634061, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
        int i4 = WakelockPlusApiCompanioncodec2 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return publisher;
    }

    public static /* synthetic */ boolean ToggleMessageCompanion(WatchlistInteractorImp watchlistInteractorImp, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        boolean zWakelockPlusApiCompanion = WakelockPlusApiCompanion(watchlistInteractorImp, response);
        int i4 = WakelockPlusApiCompanioncodec2 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return zWakelockPlusApiCompanion;
    }

    public static /* synthetic */ Publisher IsEnabledMessageCompanion(WatchlistInteractorImp watchlistInteractorImp, List list, ConnectionResult connectionResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils(watchlistInteractorImp, list, connectionResult);
            obj.hashCode();
            throw null;
        }
        Publisher publisherColorUtils = ColorUtils(watchlistInteractorImp, list, connectionResult);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return publisherColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher ColorUtilsCompanion(WatchlistInteractorImp watchlistInteractorImp, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherIsEnabledMessageCompanion = IsEnabledMessageCompanion(watchlistInteractorImp, bool);
        if (i3 != 0) {
            int i4 = 64 / 0;
        }
        return publisherIsEnabledMessageCompanion;
    }

    public static /* synthetic */ boolean ColorUtils(WatchlistInteractorImp watchlistInteractorImp, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, response}, -2139950982, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 2139951002, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils())).booleanValue();
        int i4 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    public static /* synthetic */ List FlutterError(WatchlistInteractorImp watchlistInteractorImp, Quote quote) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return (List) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, quote}, 534525089, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -534525067, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
        }
        int i3 = 2 / 0;
        return (List) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, quote}, 534525089, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -534525067, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    public static /* synthetic */ boolean IsEnabledMessage(WatchlistInteractorImp watchlistInteractorImp, Response response) throws WatchlistEmptyException {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        boolean zWakelockPlusApiCodec = WakelockPlusApiCodec(watchlistInteractorImp, response);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return zWakelockPlusApiCodec;
    }

    public static /* synthetic */ List ColorUtils(WatchlistInteractorImp watchlistInteractorImp, List list) {
        return (List) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, list}, -329804504, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 329804505, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    public static /* synthetic */ List ColorUtils(List list, WatchlistInteractorImp watchlistInteractorImp, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        List list2 = (List) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{list, watchlistInteractorImp, response}, 1384607811, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1384607785, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
        int i4 = WakelockPlusApiCompanioncodec2 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return list2;
    }

    public static /* synthetic */ Watchlist WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Watchlist watchlistITrustedWebActivityServiceStub = ITrustedWebActivityServiceStub(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return watchlistITrustedWebActivityServiceStub;
        }
        throw null;
    }

    public static /* synthetic */ Publisher FlutterError(WatchlistInteractorImp watchlistInteractorImp, ConnectionResult connectionResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherIsEnabledMessage = IsEnabledMessage(watchlistInteractorImp, connectionResult);
        if (i3 != 0) {
            int i4 = 60 / 0;
        }
        return publisherIsEnabledMessage;
    }

    public static /* synthetic */ List ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        List list = (List) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, 1107032009, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1107032002, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
        int i4 = WakelockPlusApiCompanioncodec2 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public static /* synthetic */ Pair ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Pair pairIPostMessageService_Parcel = IPostMessageService_Parcel(function1, obj);
        if (i3 == 0) {
            int i4 = 74 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return pairIPostMessageService_Parcel;
    }

    public static /* synthetic */ List WakelockPlusApi(Function1 function1, Object obj) {
        return (List) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, -1078940354, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 1078940379, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtilsCompanion = ColorUtilsCompanion(response);
        if (i3 != 0) {
            int i4 = 96 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 21 / 0;
        }
        return listColorUtilsCompanion;
    }

    public static /* synthetic */ Publisher WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Publisher publisher = (Publisher) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, 689835338, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -689835323, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
        int i3 = WakelockPlusApiCompanioncodec2 + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return publisher;
    }

    public static /* synthetic */ List ColorUtilsCompanion(WatchlistInteractorImp watchlistInteractorImp, Quote quote) {
        List list;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            list = (List) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, quote}, 43521195, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -43521185, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
            int i3 = 98 / 0;
        } else {
            list = (List) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, quote}, 43521195, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -43521185, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public static /* synthetic */ WatchlistVO ColorUtils(WatchlistInteractorImp watchlistInteractorImp, Watchlist watchlist) {
        return (WatchlistVO) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, watchlist}, -199799304, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 199799307, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(WatchlistInteractorImp watchlistInteractorImp, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return ToggleMessageCompanion(watchlistInteractorImp, list);
        }
        ToggleMessageCompanion(watchlistInteractorImp, list);
        throw null;
    }

    public static /* synthetic */ Watchlist FlutterError(WatchlistInteractorImp watchlistInteractorImp, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Watchlist watchlistColorUtilsCompanion = ColorUtilsCompanion(watchlistInteractorImp, list);
        int i4 = WakelockPlusApiCompanioncodec2 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return watchlistColorUtilsCompanion;
    }

    public static /* synthetic */ Publisher FlutterError(WatchlistInteractorImp watchlistInteractorImp, Watchlist watchlist, ConnectionResult connectionResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Publisher publisher = (Publisher) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, watchlist, connectionResult}, -2049186911, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 2049186938, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return publisher;
    }

    public static /* synthetic */ Publisher FlutterError(WatchlistInteractorImp watchlistInteractorImp, Watchlist watchlist) {
        return (Publisher) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, watchlist}, 1215968524, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1215968516, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    public static /* synthetic */ WatchlistModel ColorUtilsCompanion(WatchlistInteractorImp watchlistInteractorImp, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        WatchlistModel watchlistModelIsEnabledMessageCompanion = IsEnabledMessageCompanion(watchlistInteractorImp, pair);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 77 / 0;
        }
        return watchlistModelIsEnabledMessageCompanion;
    }

    public static /* synthetic */ List Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            ITrustedWebActivityCallbackDefault(function1, obj);
            obj2.hashCode();
            throw null;
        }
        List listITrustedWebActivityCallbackDefault = ITrustedWebActivityCallbackDefault(function1, obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return listITrustedWebActivityCallbackDefault;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher ToggleMessage(Function1 function1, Object obj) {
        return (Publisher) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, -1593671270, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 1593671294, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    public static /* synthetic */ Pair IsEnabledMessage(WatchlistInteractorImp watchlistInteractorImp, Watchlist watchlist, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return (Pair) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{watchlistInteractorImp, watchlist, list}, 1741389646, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1741389635, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
        }
        Object[] objArr = {watchlistInteractorImp, watchlist, list};
        int i3 = 54 / 0;
        return (Pair) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), objArr, 1741389646, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1741389635, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj2 = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 == 0) {
            objArr[0] = function1;
            objArr[1] = obj;
            ((Boolean) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), objArr, 640178503, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -640178499, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils())).booleanValue();
            obj2.hashCode();
            throw null;
        }
        objArr[0] = function1;
        objArr[1] = obj;
        boolean zBooleanValue = ((Boolean) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), objArr, 640178503, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -640178499, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils())).booleanValue();
        int i3 = WakelockPlusApiCompanioncodec2 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return zBooleanValue;
        }
        throw null;
    }

    public static /* synthetic */ List ColorUtils(WatchlistInteractorImp watchlistInteractorImp, Watchlist watchlist, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        List listIsEnabledMessageCompanion = IsEnabledMessageCompanion(watchlistInteractorImp, watchlist, response);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return listIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Publisher FlutterError(WatchlistInteractorImp watchlistInteractorImp, List list, ConnectionResult connectionResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherMessages_gKt = Messages_gKt(watchlistInteractorImp, list, connectionResult);
        int i4 = WakelockPlusApiCompanioncodec2 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return publisherMessages_gKt;
        }
        throw null;
    }

    public static /* synthetic */ List IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            INotificationSideChannel(function1, obj);
            throw null;
        }
        List listINotificationSideChannel = INotificationSideChannel(function1, obj);
        int i3 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return listINotificationSideChannel;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean FlutterError(WatchlistInteractorImp watchlistInteractorImp, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        boolean zToggleMessage = ToggleMessage(watchlistInteractorImp, response);
        if (i3 != 0) {
            int i4 = 75 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            return zToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ List ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        List listITrustedWebActivityCallback = ITrustedWebActivityCallback(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return listITrustedWebActivityCallback;
        }
        throw null;
    }

    public static /* synthetic */ Watchlist IsEnabledMessageCompanion(WatchlistInteractorImp watchlistInteractorImp, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Watchlist watchlistWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(watchlistInteractorImp, response);
        int i4 = WakelockPlusApiCompanioncodec2 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return watchlistWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        boolean zITrustedWebActivityCallbackStubProxy = ITrustedWebActivityCallbackStubProxy(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return zITrustedWebActivityCallbackStubProxy;
        }
        throw null;
    }

    public static /* synthetic */ Publisher FlutterError(Function1 function1, Object obj) {
        return (Publisher) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{function1, obj}, -387979255, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 387979264, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    public static /* synthetic */ ConnectionResult IsEnabledMessageCompanion(Throwable th) {
        return (ConnectionResult) IsEnabledMessage(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{th}, -1528729248, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 1528729264, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }
}
