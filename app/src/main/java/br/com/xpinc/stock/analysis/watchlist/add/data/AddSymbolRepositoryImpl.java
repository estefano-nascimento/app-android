package br.com.xpinc.stock.analysis.watchlist.add.data;

import br.com.xpinc.commons.shared.repositories.auth.AuthRepository;
import br.com.xpinc.stock.analysis.watchlist.add.data.model.AddSymbolsRequest;
import br.com.xpinc.stock.analysis.watchlist.add.data.service.AddSymbolService;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\f\u0012\b\u0012\u0006*\u00020\u000b0\u000b0\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/add/data/AddSymbolRepositoryImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/add/data/AddSymbolRepository;", "Lbr/com/xpinc/stock/analysis/watchlist/add/data/service/AddSymbolService;", "p0", "Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;", "p1", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/add/data/service/AddSymbolService;Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;)V", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "Lio/reactivex/Single;", "", "FlutterError", "(Ljava/util/List;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/analysis/watchlist/add/data/service/AddSymbolService;", "ColorUtilsCompanion", "IsEnabledMessage", "Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AddSymbolRepositoryImpl implements AddSymbolRepository {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AddSymbolService ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AuthRepository ColorUtils;

    @Inject
    public AddSymbolRepositoryImpl(AddSymbolService addSymbolService, AuthRepository authRepository) {
        Intrinsics.checkNotNullParameter(addSymbolService, "");
        Intrinsics.checkNotNullParameter(authRepository, "");
        this.ColorUtilsCompanion = addSymbolService;
        this.ColorUtils = authRepository;
    }

    private static final Boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    private static final Boolean ColorUtilsCompanion(Response response) {
        Boolean boolValueOf;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(response, "");
            boolValueOf = Boolean.valueOf(response.rawResponse.isSuccessful());
            int i3 = 56 / 0;
        } else {
            Intrinsics.checkNotNullParameter(response, "");
            boolValueOf = Boolean.valueOf(response.rawResponse.isSuccessful());
        }
        int i4 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
        return boolValueOf;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.add.data.AddSymbolRepository
    public final Single<Boolean> FlutterError(List<QuoteSearchItem> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        AddSymbolService addSymbolService = this.ColorUtilsCompanion;
        String strIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion();
        List<QuoteSearchItem> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = ColorUtilsCompanion + 107;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                arrayList.add(((QuoteSearchItem) it.next()).getName());
                throw null;
            }
            arrayList.add(((QuoteSearchItem) it.next()).getName());
        }
        Single<Response<ResponseBody>> singleIsEnabledMessageCompanion = addSymbolService.IsEnabledMessageCompanion(strIsEnabledMessageCompanion, new AddSymbolsRequest(arrayList));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.add.data.AddSymbolRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 107;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                Boolean boolIsEnabledMessage = AddSymbolRepositoryImpl.IsEnabledMessage((Response) obj);
                int i8 = IsEnabledMessage + 33;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                return boolIsEnabledMessage;
            }
        };
        Single map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.add.data.AddSymbolRepositoryImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 3;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                Boolean boolIsEnabledMessageCompanion = AddSymbolRepositoryImpl.IsEnabledMessageCompanion(function1, obj);
                int i8 = FlutterError + 91;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 43 / 0;
                }
                return boolIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        return map;
    }

    public static /* synthetic */ Boolean IsEnabledMessage(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(response);
        }
        ColorUtilsCompanion(response);
        throw null;
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 68 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return boolColorUtilsCompanion;
    }
}
