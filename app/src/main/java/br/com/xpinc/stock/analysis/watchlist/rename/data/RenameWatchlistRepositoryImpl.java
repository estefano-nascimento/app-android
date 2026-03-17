package br.com.xpinc.stock.analysis.watchlist.rename.data;

import br.com.xpinc.commons.shared.repositories.auth.AuthRepository;
import br.com.xpinc.stock.analysis.watchlist.rename.data.model.RenameWatchlistRequest;
import br.com.xpinc.stock.analysis.watchlist.rename.data.service.RenameWatchlistService;
import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JA\u0010\r\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f*\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\n0\t2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n*\b\u0012\u0004\u0012\u00020\f0\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/rename/data/RenameWatchlistRepositoryImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/rename/data/RenameWatchlistRepository;", "Lbr/com/xpinc/stock/analysis/watchlist/rename/data/service/RenameWatchlistService;", "p0", "Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;", "p1", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/rename/data/service/RenameWatchlistService;Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;)V", "", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lretrofit2/Response;", "ColorUtils", "(Lretrofit2/Response;)Lkotlin/Pair;", "IsEnabledMessage", "Lbr/com/xpinc/stock/analysis/watchlist/rename/data/service/RenameWatchlistService;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RenameWatchlistRepositoryImpl implements RenameWatchlistRepository {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final AuthRepository ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RenameWatchlistService IsEnabledMessageCompanion;

    @Inject
    public RenameWatchlistRepositoryImpl(RenameWatchlistService renameWatchlistService, AuthRepository authRepository) {
        Intrinsics.checkNotNullParameter(renameWatchlistService, "");
        Intrinsics.checkNotNullParameter(authRepository, "");
        this.IsEnabledMessageCompanion = renameWatchlistService;
        this.ColorUtils = authRepository;
    }

    private static final Pair ColorUtilsCompanion(RenameWatchlistRepositoryImpl renameWatchlistRepositoryImpl, Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(renameWatchlistRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Boolean, Watchlist> pairColorUtils = ColorUtils(response);
        int i4 = FlutterError + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return pairColorUtils;
        }
        throw null;
    }

    private static final Pair IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i3 = IsEnabledMessageCompanion + 11;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return pair;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.rename.data.RenameWatchlistRepository
    public final Single<Pair<Boolean, Watchlist>> FlutterError(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Single<Response<Watchlist>> singleIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(this.ColorUtils.IsEnabledMessageCompanion(), new RenameWatchlistRequest(p0, p1));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.rename.data.RenameWatchlistRepositoryImpl$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Pair pairIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 113;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    pairIsEnabledMessageCompanion = RenameWatchlistRepositoryImpl.IsEnabledMessageCompanion(this.ColorUtils, (Response) obj);
                    int i4 = 27 / 0;
                } else {
                    pairIsEnabledMessageCompanion = RenameWatchlistRepositoryImpl.IsEnabledMessageCompanion(this.ColorUtils, (Response) obj);
                }
                int i5 = IsEnabledMessage + 85;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 66 / 0;
                }
                return pairIsEnabledMessageCompanion;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.rename.data.RenameWatchlistRepositoryImpl$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 13;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    RenameWatchlistRepositoryImpl.IsEnabledMessage(function1, obj);
                    throw null;
                }
                Pair pairIsEnabledMessage = RenameWatchlistRepositoryImpl.IsEnabledMessage(function1, obj);
                int i4 = IsEnabledMessageCompanion + 93;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 20 / 0;
                }
                return pairIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static Pair<Boolean, Watchlist> ColorUtils(Response<Watchlist> response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Watchlist watchlist = response.body;
        if (watchlist != null) {
            Pair<Boolean, Watchlist> pair = new Pair<>(Boolean.valueOf(response.rawResponse.isSuccessful()), watchlist);
            int i4 = IsEnabledMessageCompanion + 73;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return pair;
            }
            throw null;
        }
        return new Pair<>(Boolean.valueOf(response.rawResponse.isSuccessful()), new Watchlist(0, "", "", "", CollectionsKt.emptyList(), false));
    }

    public static /* synthetic */ Pair IsEnabledMessageCompanion(RenameWatchlistRepositoryImpl renameWatchlistRepositoryImpl, Response response) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(renameWatchlistRepositoryImpl, response);
        }
        ColorUtilsCompanion(renameWatchlistRepositoryImpl, response);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Pair IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = FlutterError + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 64 / 0;
        }
        return pairIsEnabledMessageCompanion;
    }
}
