package br.com.xpinc.stock.services.list.data;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/BannerRepositoryImpl;", "Lbr/com/xpinc/stock/services/list/data/BannerRepository;", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "customerCache", "<init>", "(Landroid/content/SharedPreferences;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "", "count", "", "saveShowBanner", "(I)V", "getLocalShowBanner", "()I", "Landroid/content/SharedPreferences;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BannerRepositoryImpl implements BannerRepository {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final String SERVICES_BANNER_COUNT = "services_banner_count";
    private final CustomerCache customerCache;
    private final SharedPreferences sharedPreferences;

    @Inject
    public BannerRepositoryImpl(SharedPreferences sharedPreferences, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.sharedPreferences = sharedPreferences;
        this.customerCache = customerCache;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0029  */
    @Override // br.com.xpinc.stock.services.list.data.BannerRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void saveShowBanner(int r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.list.data.BannerRepositoryImpl.ColorUtilsCompanion
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.data.BannerRepositoryImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            android.content.SharedPreferences r1 = r5.sharedPreferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r2 = r5.customerCache
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r2 = r2.ColorUtils()
            if (r2 == 0) goto L29
            int r3 = br.com.xpinc.stock.services.list.data.BannerRepositoryImpl.ColorUtilsCompanion
            int r3 = r3 + 15
            int r4 = r3 % 128
            br.com.xpinc.stock.services.list.data.BannerRepositoryImpl.IsEnabledMessage = r4
            int r3 = r3 % r0
            java.lang.String r0 = r2.getAccount()
            if (r0 != 0) goto L2e
        L29:
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L2e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "services_banner_count_"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            android.content.SharedPreferences$Editor r6 = r1.putInt(r0, r6)
            r6.apply()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.data.BannerRepositoryImpl.saveShowBanner(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    @Override // br.com.xpinc.stock.services.list.data.BannerRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int getLocalShowBanner() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            android.content.SharedPreferences r1 = r6.sharedPreferences
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r2 = r6.customerCache
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r2 = r2.ColorUtils()
            r3 = 0
            if (r2 == 0) goto L1d
            int r4 = br.com.xpinc.stock.services.list.data.BannerRepositoryImpl.ColorUtilsCompanion
            int r4 = r4 + 107
            int r5 = r4 % 128
            br.com.xpinc.stock.services.list.data.BannerRepositoryImpl.IsEnabledMessage = r5
            int r4 = r4 % r0
            java.lang.String r2 = r2.getAccount()
            if (r2 != 0) goto L21
        L1d:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
        L21:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "services_banner_count_"
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            int r1 = r1.getInt(r2, r3)
            int r2 = br.com.xpinc.stock.services.list.data.BannerRepositoryImpl.IsEnabledMessage
            int r2 = r2 + 9
            int r4 = r2 % 128
            br.com.xpinc.stock.services.list.data.BannerRepositoryImpl.ColorUtilsCompanion = r4
            int r2 = r2 % r0
            if (r2 != 0) goto L41
            r0 = 67
            int r0 = r0 / r3
        L41:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.data.BannerRepositoryImpl.getLocalShowBanner():int");
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/BannerRepositoryImpl$Companion;", "", "<init>", "()V", "", "SERVICES_BANNER_COUNT", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 23;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
