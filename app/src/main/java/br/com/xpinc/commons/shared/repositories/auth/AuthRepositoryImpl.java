package br.com.xpinc.commons.shared.repositories.auth;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016"}, d2 = {"Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepositoryImpl;", "Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;", "Landroid/content/SharedPreferences;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "<init>", "(Landroid/content/SharedPreferences;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "", "", "IsEnabledMessage", "(I)V", "", "IsEnabledMessageCompanion", "()Ljava/lang/String;", "", "ColorUtils", "()Z", "FlutterError", "()V", "ColorUtilsCompanion", "Landroid/content/SharedPreferences;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AuthRepositoryImpl implements AuthRepository {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SharedPreferences FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CustomerCache IsEnabledMessageCompanion;

    @Inject
    public AuthRepositoryImpl(SharedPreferences sharedPreferences, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.FlutterError = sharedPreferences;
        this.IsEnabledMessageCompanion = customerCache;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    @Override // br.com.xpinc.commons.shared.repositories.auth.AuthRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(int r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.shared.repositories.auth.AuthRepositoryImpl.IsEnabledMessage
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.commons.shared.repositories.auth.AuthRepositoryImpl.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L52
            android.content.SharedPreferences r1 = r6.FlutterError
            android.content.SharedPreferences$Editor r1 = r1.edit()
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r3 = r6.IsEnabledMessageCompanion
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r3 = r3.ColorUtils()
            if (r3 == 0) goto L33
            int r4 = br.com.xpinc.commons.shared.repositories.auth.AuthRepositoryImpl.IsEnabledMessage
            int r4 = r4 + 57
            int r5 = r4 % 128
            br.com.xpinc.commons.shared.repositories.auth.AuthRepositoryImpl.WakelockPlusApiCompanion = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L2f
            java.lang.String r0 = r3.getAccount()
            if (r0 != 0) goto L38
            goto L33
        L2f:
            r3.getAccount()
            throw r2
        L33:
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L38:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "last_watchlist_viewed_"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r7 = java.lang.String.valueOf(r7)
            android.content.SharedPreferences$Editor r7 = r1.putString(r0, r7)
            r7.apply()
            return
        L52:
            android.content.SharedPreferences r7 = r6.FlutterError
            r7.edit()
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r7 = r6.IsEnabledMessageCompanion
            r7.ColorUtils()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.shared.repositories.auth.AuthRepositoryImpl.IsEnabledMessage(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    @Override // br.com.xpinc.commons.shared.repositories.auth.AuthRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String IsEnabledMessageCompanion() {
        /*
            r6 = this;
            java.lang.String r0 = ""
            r1 = 2
            int r2 = r1 % r1
            android.content.SharedPreferences r2 = r6.FlutterError
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r3 = r6.IsEnabledMessageCompanion
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r3 = r3.ColorUtils()
            if (r3 == 0) goto L29
            int r4 = br.com.xpinc.commons.shared.repositories.auth.AuthRepositoryImpl.IsEnabledMessage
            int r4 = r4 + 31
            int r5 = r4 % 128
            br.com.xpinc.commons.shared.repositories.auth.AuthRepositoryImpl.WakelockPlusApiCompanion = r5
            int r4 = r4 % r1
            if (r4 == 0) goto L21
            java.lang.String r3 = r3.getAccount()
            if (r3 != 0) goto L37
            goto L29
        L21:
            r3.getAccount()
            r0 = 0
            r0.hashCode()
            throw r0
        L29:
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = br.com.xpinc.commons.shared.repositories.auth.AuthRepositoryImpl.IsEnabledMessage
            int r4 = r4 + 49
            int r5 = r4 % 128
            br.com.xpinc.commons.shared.repositories.auth.AuthRepositoryImpl.WakelockPlusApiCompanion = r5
            int r4 = r4 % r1
        L37:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "last_watchlist_viewed_"
            r1.<init>(r4)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r2.getString(r1, r0)
            if (r1 == 0) goto L4c
            r0 = r1
        L4c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.shared.repositories.auth.AuthRepositoryImpl.IsEnabledMessageCompanion():java.lang.String");
    }

    @Override // br.com.xpinc.commons.shared.repositories.auth.AuthRepository
    public final boolean ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.FlutterError.getBoolean("bdr_banner_closed", false);
        int i4 = WakelockPlusApiCompanion + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    @Override // br.com.xpinc.commons.shared.repositories.auth.AuthRepository
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.edit().putBoolean("bdr_banner_closed", true).apply();
        int i4 = WakelockPlusApiCompanion + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 61;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 88 / 0;
        }
    }
}
