package br.com.xpinc.stock.analysis.watchlist.ordination.data;

import br.com.xpinc.commons.shared.repositories.auth.AuthRepository;
import br.com.xpinc.stock.analysis.watchlist.ordination.data.model.OrdinationRequest;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\f\u0012\b\u0012\u0006*\u00020\u000b0\u000b0\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/WatchlistOrdinationRepositoryImp;", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/WatchlistOrdinationRepository;", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/WatchlistOrdinationService;", "p0", "Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;", "p1", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/WatchlistOrdinationService;Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;)V", "", "", "Lio/reactivex/Single;", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/model/OrdinationRequest;", "ColorUtils", "(Ljava/util/List;)Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/model/OrdinationRequest;", "IsEnabledMessage", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/WatchlistOrdinationService;", "ColorUtilsCompanion", "Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistOrdinationRepositoryImp implements WatchlistOrdinationRepository {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final AuthRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final WatchlistOrdinationService ColorUtils;

    @Inject
    public WatchlistOrdinationRepositoryImp(WatchlistOrdinationService watchlistOrdinationService, AuthRepository authRepository) {
        Intrinsics.checkNotNullParameter(watchlistOrdinationService, "");
        Intrinsics.checkNotNullParameter(authRepository, "");
        this.ColorUtils = watchlistOrdinationService;
        this.ColorUtilsCompanion = authRepository;
    }

    private static final Boolean IsEnabledMessage(Function1 function1, Object obj) {
        Boolean bool;
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            bool = (Boolean) function1.invoke(obj);
            int i3 = 55 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            bool = (Boolean) function1.invoke(obj);
        }
        int i4 = FlutterError + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.ordination.data.WatchlistOrdinationRepository
    public final Single<Boolean> IsEnabledMessageCompanion(List<String> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<ResponseBody>> singleColorUtils = this.ColorUtils.ColorUtils(this.ColorUtilsCompanion.IsEnabledMessageCompanion(), ColorUtils(p0));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.data.WatchlistOrdinationRepositoryImp$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 117;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolIsEnabledMessage = WatchlistOrdinationRepositoryImp.IsEnabledMessage((Response) obj);
                int i5 = ColorUtilsCompanion + 77;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return boolIsEnabledMessage;
                }
                throw null;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.ordination.data.WatchlistOrdinationRepositoryImp$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 101;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return WatchlistOrdinationRepositoryImp.ColorUtilsCompanion(function12, obj);
                }
                WatchlistOrdinationRepositoryImp.ColorUtilsCompanion(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Boolean ColorUtilsCompanion(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(response, "");
            return Boolean.valueOf(KotlinExtensionsKt.ColorUtils(response.rawResponse.code()));
        }
        Intrinsics.checkNotNullParameter(response, "");
        Boolean.valueOf(KotlinExtensionsKt.ColorUtils(response.rawResponse.code()));
        throw null;
    }

    private static OrdinationRequest ColorUtils(List<String> list) {
        int i = 2 % 2;
        OrdinationRequest ordinationRequest = new OrdinationRequest(list);
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return ordinationRequest;
    }

    public static /* synthetic */ Boolean IsEnabledMessage(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtilsCompanion = ColorUtilsCompanion(response);
        int i4 = ColorUtils + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return boolColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(function1, obj);
        }
        IsEnabledMessage(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
