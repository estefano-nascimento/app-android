package br.com.xpinc.stock.home.data;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.home.data.model.Home;
import br.com.xpinc.stock.home.data.model.HomeResponse;
import br.com.xpinc.stock.home.data.model.SimpleBannerResponse;
import br.com.xpinc.stock.home.domain.model.SimpleBanner;
import com.google.gson.Gson;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\fH\u0016¢\u0006\u0004\b\u0017\u0010\u000fR\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001c"}, d2 = {"Lbr/com/xpinc/stock/home/data/HomeRepositoryImpl;", "Lbr/com/xpinc/stock/home/data/HomeRepository;", "Lbr/com/xpinc/stock/home/data/HomeService;", "p0", "Landroid/content/SharedPreferences;", "p1", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p2", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p3", "<init>", "(Lbr/com/xpinc/stock/home/data/HomeService;Landroid/content/SharedPreferences;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/data/model/Home;", "IsEnabledMessage", "()Lio/reactivex/Single;", "", "IsEnabledMessageCompanion", "()Z", "", "FlutterError", "()V", "Lbr/com/xpinc/stock/home/domain/model/SimpleBanner;", "ColorUtils", "Lbr/com/xpinc/stock/home/data/HomeService;", "ColorUtilsCompanion", "Landroid/content/SharedPreferences;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HomeRepositoryImpl implements HomeRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CustomerCache IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SharedPreferences IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RemoteConfigRepository FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final HomeService ColorUtils;

    @Inject
    public HomeRepositoryImpl(HomeService homeService, SharedPreferences sharedPreferences, CustomerCache customerCache, RemoteConfigRepository remoteConfigRepository) {
        Intrinsics.checkNotNullParameter(homeService, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.ColorUtils = homeService;
        this.IsEnabledMessageCompanion = sharedPreferences;
        this.IsEnabledMessage = customerCache;
        this.FlutterError = remoteConfigRepository;
    }

    private static final SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = WakelockPlusApi + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    @Override // br.com.xpinc.stock.home.data.HomeRepository
    public final Single<Home> IsEnabledMessage() {
        int i = 2 % 2;
        Single<HomeResponse> singleColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.home.data.HomeRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 109;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = HomeRepositoryImpl.ColorUtils((HomeResponse) obj);
                int i5 = IsEnabledMessageCompanion + 59;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceColorUtils;
            }
        };
        Single singleFlatMap = singleColorUtilsCompanion.flatMap(new Function() { // from class: br.com.xpinc.stock.home.data.HomeRepositoryImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 5;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceFlutterError = HomeRepositoryImpl.FlutterError(function1, obj);
                int i5 = IsEnabledMessage + 55;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return singleSourceFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = WakelockPlusApi + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return singleFlatMap;
        }
        throw null;
    }

    private static final SingleSource ColorUtilsCompanion(HomeResponse homeResponse) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(homeResponse, "");
            Single.just(homeResponse.toDomain());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(homeResponse, "");
        Single singleJust = Single.just(homeResponse.toDomain());
        int i3 = FlutterError + 11;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return singleJust;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d A[PHI: r1
      0x002d: PHI (r1v8 android.content.SharedPreferences) = 
      (r1v4 android.content.SharedPreferences)
      (r1v5 android.content.SharedPreferences)
      (r1v9 android.content.SharedPreferences)
     binds: [B:8:0x0025, B:10:0x002b, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r1 r3
      0x0027: PHI (r1v5 android.content.SharedPreferences) = (r1v4 android.content.SharedPreferences), (r1v9 android.content.SharedPreferences) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]
      0x0027: PHI (r3v2 br.com.xpinc.mobile.commons.session.customer.data.model.Customer) = 
      (r3v1 br.com.xpinc.mobile.commons.session.customer.data.model.Customer)
      (r3v9 br.com.xpinc.mobile.commons.session.customer.data.model.Customer)
     binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.stock.home.data.HomeRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessageCompanion() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.home.data.HomeRepositoryImpl.WakelockPlusApi
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.stock.home.data.HomeRepositoryImpl.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L1d
            android.content.SharedPreferences r1 = r5.IsEnabledMessageCompanion
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r3 = r5.IsEnabledMessage
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r3 = r3.ColorUtils()
            r4 = 67
            int r4 = r4 / r2
            if (r3 == 0) goto L2d
            goto L27
        L1d:
            android.content.SharedPreferences r1 = r5.IsEnabledMessageCompanion
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r3 = r5.IsEnabledMessage
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r3 = r3.ColorUtils()
            if (r3 == 0) goto L2d
        L27:
            java.lang.String r3 = r3.getAccount()
            if (r3 != 0) goto L31
        L2d:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
        L31:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "stock_home_tutorial_first_time_"
            r2.<init>(r4)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r3 = 1
            boolean r1 = r1.getBoolean(r2, r3)
            int r2 = br.com.xpinc.stock.home.data.HomeRepositoryImpl.FlutterError
            int r2 = r2 + 89
            int r3 = r2 % 128
            br.com.xpinc.stock.home.data.HomeRepositoryImpl.WakelockPlusApi = r3
            int r2 = r2 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.data.HomeRepositoryImpl.IsEnabledMessageCompanion():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    @Override // br.com.xpinc.stock.home.data.HomeRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.home.data.HomeRepositoryImpl.FlutterError
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xpinc.stock.home.data.HomeRepositoryImpl.WakelockPlusApi = r2
            int r1 = r1 % r0
            android.content.SharedPreferences r1 = r6.IsEnabledMessageCompanion
            android.content.SharedPreferences$Editor r1 = r1.edit()
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r2 = r6.IsEnabledMessage
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r2 = r2.ColorUtils()
            r3 = 0
            if (r2 == 0) goto L36
            int r4 = br.com.xpinc.stock.home.data.HomeRepositoryImpl.WakelockPlusApi
            int r4 = r4 + 75
            int r5 = r4 % 128
            br.com.xpinc.stock.home.data.HomeRepositoryImpl.FlutterError = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L30
            java.lang.String r0 = r2.getAccount()
            r2 = 37
            int r2 = r2 / r3
            if (r0 != 0) goto L3a
            goto L36
        L30:
            java.lang.String r0 = r2.getAccount()
            if (r0 != 0) goto L3a
        L36:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
        L3a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "stock_home_tutorial_first_time_"
            r2.<init>(r4)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            android.content.SharedPreferences$Editor r0 = r1.putBoolean(r0, r3)
            r0.apply()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.data.HomeRepositoryImpl.FlutterError():void");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/data/HomeRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.stock.home.data.HomeRepository
    public final Single<SimpleBanner> ColorUtils() {
        Single<SimpleBanner> singleError;
        int i = 2 % 2;
        try {
            SimpleBannerResponse simpleBannerResponse = (SimpleBannerResponse) new Gson().fromJson(this.FlutterError.ColorUtils("stocks_home_simple_banner"), SimpleBannerResponse.class);
            SimpleBanner domain = null;
            if (simpleBannerResponse != null) {
                int i2 = WakelockPlusApi + 111;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    simpleBannerResponse.toDomain();
                    throw null;
                }
                domain = simpleBannerResponse.toDomain();
            } else {
                int i3 = FlutterError + 69;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
            }
            singleError = Single.just(domain);
        } catch (Exception unused) {
            singleError = Single.error(new Exception("Error parsing json"));
        }
        Intrinsics.checkNotNullExpressionValue(singleError, "");
        return singleError;
    }

    static {
        int i = ToggleMessage + 69;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ SingleSource ColorUtils(HomeResponse homeResponse) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(homeResponse);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(homeResponse);
        int i3 = WakelockPlusApi + 41;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 68 / 0;
        }
        return singleSourceColorUtilsCompanion;
    }

    public static /* synthetic */ SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(function1, obj);
            throw null;
        }
        SingleSource singleSourceColorUtils = ColorUtils(function1, obj);
        int i3 = FlutterError + 73;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceColorUtils;
    }
}
