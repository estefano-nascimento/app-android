package br.com.xpinc.stock.analysis.watchlistdetail.data;

import android.content.Context;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.CandleHistoryRequest;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.CandleHistoryResponse;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.WatchlistDetailPeriodicityResponse;
import br.com.xpinc.stock.analysis.watchlistdetail.data.service.WatchlistDetailService;
import br.com.xpinc.stock.commons.remoteConfig.model.SharingData;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.moshi.Moshi;
import io.reactivex.Completable;
import io.reactivex.Single;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 )2\u00020\u0001:\u0001)B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u000e2\u0006\u0010\u0003\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u0019\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u0019\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010\"R\u0011\u0010!\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u001c\u0010$R\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010%R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010&R\u0014\u0010#\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010'R\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010("}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WatchlistDetailRepositoryImpl;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WatchlistDetailRepository;", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/service/WatchlistDetailService;", "p1", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WarningConfig;", "p2", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p3", "Lcom/squareup/moshi/Moshi;", "p4", "<init>", "(Landroid/content/Context;Lbr/com/xpinc/stock/analysis/watchlistdetail/data/service/WatchlistDetailService;Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WarningConfig;Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lcom/squareup/moshi/Moshi;)V", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/WatchlistDetailPeriodicityResponse;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "ToggleMessage", "()Lio/reactivex/Completable;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistoryRequest;", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistoryResponse;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistoryRequest;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingData;", "ColorUtils", "()Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingData;", "", "()I", "", "FlutterError", "()Ljava/lang/String;", "ColorUtilsCompanion", "Landroid/content/Context;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/service/WatchlistDetailService;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WarningConfig;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "Lcom/squareup/moshi/Moshi;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistDetailRepositoryImpl implements WatchlistDetailRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Context FlutterError;
    private final FirebaseRemoteConfig ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final WarningConfig IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final WatchlistDetailService ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Moshi IsEnabledMessage;

    @Inject
    public WatchlistDetailRepositoryImpl(Context context, WatchlistDetailService watchlistDetailService, WarningConfig warningConfig, FirebaseRemoteConfig firebaseRemoteConfig, Moshi moshi) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(watchlistDetailService, "");
        Intrinsics.checkNotNullParameter(warningConfig, "");
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        this.FlutterError = context;
        this.ColorUtils = watchlistDetailService;
        this.IsEnabledMessageCompanion = warningConfig;
        this.ColorUtilsCompanion = firebaseRemoteConfig;
        this.IsEnabledMessage = moshi;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WatchlistDetailRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.data.WatchlistDetailRepository
    public final Single<List<WatchlistDetailPeriodicityResponse>> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.IsEnabledMessage();
            throw null;
        }
        Single<List<WatchlistDetailPeriodicityResponse>> singleIsEnabledMessage = this.ColorUtils.IsEnabledMessage();
        int i3 = Messages_gKt + 119;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleIsEnabledMessage;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.data.WatchlistDetailRepository
    public final Completable ToggleMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Completable completableFlutterError = this.IsEnabledMessageCompanion.FlutterError();
        int i4 = Messages_gKt + 85;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return completableFlutterError;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.data.WatchlistDetailRepository
    public final Single<Response<CandleHistoryResponse>> IsEnabledMessageCompanion(CandleHistoryRequest p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        WatchlistDetailService watchlistDetailService = this.ColorUtils;
        String string = this.ColorUtilsCompanion.getString("stock_graph_candle_history_url");
        Intrinsics.checkNotNullExpressionValue(string, "");
        Single<Response<CandleHistoryResponse>> singleIsEnabledMessageCompanion = watchlistDetailService.IsEnabledMessageCompanion(string, p0.getStock(), p0.getStartDate(), p0.getEndDate(), p0.getInterval(), p0.getPeriodicity());
        int i4 = Messages_gKt + 103;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.data.WatchlistDetailRepository
    public final SharingData ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        ToggleMessage = i2 % 128;
        SharingData sharingData = null;
        if (i2 % 2 != 0) {
            sharingData.hashCode();
            throw null;
        }
        sharingData = (SharingData) this.IsEnabledMessage.adapter(SharingData.class).fromJson(this.ColorUtilsCompanion.getString("stock_product_share"));
        int i3 = ToggleMessage + 113;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 92 / 0;
        }
        return sharingData;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.data.WatchlistDetailRepository
    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return (int) this.ColorUtilsCompanion.getLong("stock_max_number_of_tooltip_should_be_shown");
        }
        this.ColorUtilsCompanion.getLong("stock_max_number_of_tooltip_should_be_shown");
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.data.WatchlistDetailRepository
    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullExpressionValue(this.ColorUtilsCompanion.getString("product_share_uri_prefix"), "");
            throw null;
        }
        String string = this.ColorUtilsCompanion.getString("product_share_uri_prefix");
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.data.WatchlistDetailRepository
    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String string = this.ColorUtilsCompanion.getString("product_share_lp_url");
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i4 = Messages_gKt + 89;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ToggleMessageCompanion + 7;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }
}
