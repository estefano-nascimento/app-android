package br.com.xpinc.stock.analysis.watchlist.list.data;

import android.content.SharedPreferences;
import br.com.xpinc.commons.shared.repositories.auth.AuthRepository;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import br.com.xpinc.stock.analysis.watchlist.list.data.service.WatchlistService;
import br.com.xpinc.stock.analysis.watchlist.rename.data.model.RenameWatchlistRequest;
import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J)\u0010\u0015\u001a\f\u0012\b\u0012\u0006*\u00020\u00140\u00140\r2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0011\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0011\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001e"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/data/WatchlistRepositoryImp;", "Lbr/com/xpinc/stock/analysis/watchlist/list/data/WatchlistRepository;", "Lbr/com/xpinc/stock/analysis/watchlist/list/data/service/WatchlistService;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "Landroid/content/SharedPreferences;", "p2", "Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;", "p3", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/list/data/service/WatchlistService;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Landroid/content/SharedPreferences;Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;)V", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "IsEnabledMessage", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "()Z", "", "FlutterError", "()V", "Lbr/com/xpinc/stock/analysis/watchlist/list/data/service/WatchlistService;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Landroid/content/SharedPreferences;", "Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistRepositoryImp implements WatchlistRepository {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final WatchlistService IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SharedPreferences ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CustomerCache FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AuthRepository IsEnabledMessage;

    @Inject
    public WatchlistRepositoryImp(WatchlistService watchlistService, CustomerCache customerCache, SharedPreferences sharedPreferences, AuthRepository authRepository) {
        Intrinsics.checkNotNullParameter(watchlistService, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(authRepository, "");
        this.IsEnabledMessageCompanion = watchlistService;
        this.FlutterError = customerCache;
        this.ColorUtilsCompanion = sharedPreferences;
        this.IsEnabledMessage = authRepository;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.data.WatchlistRepository
    public final Single<Response<List<Watchlist>>> ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        int i3 = 40 / 0;
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0);
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.data.WatchlistRepository
    public final Single<Response<List<Watchlist>>> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<List<Watchlist>>> singleColorUtils = this.IsEnabledMessageCompanion.ColorUtils(p0);
        int i4 = WakelockPlusApi + 17;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return singleColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        WakelockPlusApi = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i3 = ToggleMessage + 41;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return bool;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Boolean IsEnabledMessage(Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Boolean boolValueOf = Boolean.valueOf(response.rawResponse.isSuccessful());
        int i4 = WakelockPlusApi + 69;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return boolValueOf;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.data.WatchlistRepository
    public final Single<Boolean> IsEnabledMessageCompanion(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Single<Response<Watchlist>> singleColorUtils = this.IsEnabledMessageCompanion.ColorUtils(this.IsEnabledMessage.IsEnabledMessageCompanion(), new RenameWatchlistRequest(p0, p1));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.data.WatchlistRepositoryImp$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 79;
                FlutterError = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 == 0) {
                    return WatchlistRepositoryImp.ColorUtilsCompanion(response);
                }
                WatchlistRepositoryImp.ColorUtilsCompanion(response);
                throw null;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.data.WatchlistRepositoryImp$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 67;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolColorUtilsCompanion = WatchlistRepositoryImp.ColorUtilsCompanion(function1, obj);
                if (i4 != 0) {
                    int i5 = 17 / 0;
                }
                return boolColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApi + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
    @Override // br.com.xpinc.stock.analysis.watchlist.list.data.WatchlistRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtilsCompanion() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            android.content.SharedPreferences r1 = r5.ColorUtilsCompanion
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r2 = r5.FlutterError
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r2 = r2.ColorUtils()
            if (r2 == 0) goto L1c
            int r3 = br.com.xpinc.stock.analysis.watchlist.list.data.WatchlistRepositoryImp.ToggleMessage
            int r3 = r3 + 37
            int r4 = r3 % 128
            br.com.xpinc.stock.analysis.watchlist.list.data.WatchlistRepositoryImp.WakelockPlusApi = r4
            int r3 = r3 % r0
            java.lang.String r2 = r2.getAccount()
            if (r2 != 0) goto L21
        L1c:
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L21:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "new_watchlist_tutorial_first_time_"
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r3 = 1
            boolean r1 = r1.getBoolean(r2, r3)
            int r2 = br.com.xpinc.stock.analysis.watchlist.list.data.WatchlistRepositoryImp.WakelockPlusApi
            int r2 = r2 + 65
            int r3 = r2 % 128
            br.com.xpinc.stock.analysis.watchlist.list.data.WatchlistRepositoryImp.ToggleMessage = r3
            int r2 = r2 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.data.WatchlistRepositoryImp.ColorUtilsCompanion():boolean");
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.data.WatchlistRepository
    public final void FlutterError() {
        Object account;
        int i = 2 % 2;
        SharedPreferences.Editor editorEdit = this.ColorUtilsCompanion.edit();
        Customer customerColorUtils = this.FlutterError.ColorUtils();
        if (customerColorUtils == null || (account = customerColorUtils.getAccount()) == null) {
            account = 0;
            int i2 = WakelockPlusApi + 21;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        StringBuilder sb = new StringBuilder("new_watchlist_tutorial_first_time_");
        sb.append(account);
        editorEdit.putBoolean(sb.toString(), false).apply();
        int i4 = ToggleMessage + 41;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolFlutterError = FlutterError(function1, obj);
        if (i3 == 0) {
            int i4 = 40 / 0;
        }
        int i5 = ToggleMessage + 41;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return boolFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(Response response) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessage = IsEnabledMessage(response);
        int i4 = ToggleMessage + 115;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return boolIsEnabledMessage;
        }
        throw null;
    }
}
