package br.com.xpinc.mobile.commons.session.customer.data;

import br.com.xp.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.session.auth.data.model.CustomerObject;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 #2\u00020\u0001:\u0001#B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R(\u0010\u0015\u001a\u0004\u0018\u00010\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u00128W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u0013\"\u0004\b\u000b\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0017R$\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00198W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\fR(\u0010\u001c\u001a\u0004\u0018\u00010\u00162\b\u0010\u0003\u001a\u0004\u0018\u00010\u00168W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0010\u0010\u001eR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00168W@VX\u0096\f¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010 8W@VX\u0096\f¢\u0006\u0006\u001a\u0004\b\u0018\u0010!R\u0016\u0010\"\u001a\u00020\u00198W@VX\u0096\f¢\u0006\u0006\u001a\u0004\b\"\u0010\u001b"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCacheImpl;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p1", "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;Lcom/google/firebase/crashlytics/FirebaseCrashlytics;)V", "", "FlutterError", "()V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "ColorUtilsCompanion", "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "()Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "(Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;)V", "IsEnabledMessageCompanion", "", "()Ljava/lang/String;", "IsEnabledMessage", "", "WakelockPlusApiCompanion", "()Z", "ToggleMessageCompanion", "ToggleMessage", "(Ljava/lang/String;)V", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType;", "()Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType;", "WakelockPlusApi", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CustomerCacheImpl implements CustomerCache {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private final ICache ColorUtils;
    private final FirebaseCrashlytics ColorUtilsCompanion;
    private final BearerProviderSession FlutterError;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = (~((~i4) | i6)) | (~(i6 | i2));
        int i8 = (~i6) | (~i2);
        int i9 = i7 | (~(i8 | i4));
        int i10 = (~i8) | i4;
        int i11 = ~(i2 | i4);
        int i12 = i4 + i6 + i + ((-417414852) * i5) + (1247522396 * i3);
        int i13 = i12 * i12;
        int i14 = (i4 * (-1219797419)) + 1526988800 + ((-1219797419) * i6) + (825712212 * i9) + ((-1651424424) * i10) + ((-825712212) * i11) + ((-2045509632) * i) + ((-2135949312) * i5) + ((-953155584) * i3) + ((-430374912) * i13);
        int i15 = ((i4 * 184508743) - 476012450) + (i6 * 184508743) + (i9 * (-996)) + (i10 * 1992) + (i11 * 996) + (i * 184509739) + (i5 * (-953474796)) + (i3 * (-288057996)) + (i13 * (-839712768));
        return i14 + ((i15 * i15) * 1709113344) != 1 ? IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    @Inject
    public CustomerCacheImpl(ICache iCache, BearerProviderSession bearerProviderSession, FirebaseCrashlytics firebaseCrashlytics) {
        Intrinsics.checkNotNullParameter(iCache, "");
        Intrinsics.checkNotNullParameter(bearerProviderSession, "");
        Intrinsics.checkNotNullParameter(firebaseCrashlytics, "");
        this.ColorUtils = iCache;
        this.FlutterError = bearerProviderSession;
        this.ColorUtilsCompanion = firebaseCrashlytics;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCacheImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.session.customer.data.CustomerCache
    public final Customer ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Customer customer = (Customer) this.ColorUtils.ColorUtils("customer_cache_entry");
        int i4 = ToggleMessage + 15;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return customer;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.session.customer.data.CustomerCache
    public final void FlutterError(Customer customer) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.ColorUtils("customer_cache_entry", customer);
            this.ColorUtilsCompanion.setUserId(customer.getAccount());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ColorUtils.ColorUtils("customer_cache_entry", customer);
        this.ColorUtilsCompanion.setUserId(customer.getAccount());
        int i3 = ToggleMessage + 53;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.session.customer.data.CustomerCache
    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        Customer customerColorUtils = ColorUtils();
        String account = customerColorUtils != null ? customerColorUtils.getAccount() : null;
        if (account == null) {
            int i2 = ToggleMessage + 101;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            account = "";
        }
        int i4 = ToggleMessage + 87;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return account;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        boolean zBooleanValue = false;
        int i = 2 % 2;
        Boolean bool = (Boolean) ((CustomerCacheImpl) objArr[0]).ColorUtils.ColorUtils("logged_cache_entry");
        if (bool != null) {
            int i2 = ToggleMessage + 59;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                bool.booleanValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            zBooleanValue = bool.booleanValue();
        } else {
            int i3 = Messages_gKt + 63;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        CustomerCacheImpl customerCacheImpl = (CustomerCacheImpl) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 11;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            customerCacheImpl.ColorUtils.ColorUtils("logged_cache_entry", Boolean.TRUE);
            throw null;
        }
        customerCacheImpl.ColorUtils.ColorUtils("logged_cache_entry", Boolean.TRUE);
        int i3 = Messages_gKt + 11;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.session.customer.data.CustomerCache
    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) this.ColorUtils.ColorUtils("customer_full_name");
        int i4 = Messages_gKt + 123;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // br.com.xpinc.mobile.commons.session.customer.data.CustomerCache
    public final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        if (str != null) {
            int i2 = ToggleMessage + 59;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            this.ColorUtils.ColorUtils("customer_full_name", str);
        }
        int i4 = ToggleMessage + 63;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.session.customer.data.CustomerCache
    public final String ToggleMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) this.ColorUtils.ColorUtils("suitabilityTypeDescription");
        int i4 = ToggleMessage + 119;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.session.customer.data.CustomerCache
    public final SuitabilityType IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityType suitabilityType = (SuitabilityType) this.ColorUtils.ColorUtils("suitabilityType");
        int i4 = Messages_gKt + 15;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return suitabilityType;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.session.customer.data.CustomerCache
    public final boolean WakelockPlusApi() {
        int i = 2 % 2;
        Boolean bool = (Boolean) this.ColorUtils.ColorUtils("isBetaUser");
        if (bool == null) {
            int i2 = Messages_gKt + 79;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        int i4 = Messages_gKt + 23;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return bool.booleanValue();
        }
        bool.booleanValue();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.session.customer.data.CustomerCache
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        CustomerObject.INSTANCE.setInstance(null);
        ICache iCache = this.ColorUtils;
        iCache.IsEnabledMessageCompanion("customer_cache_entry");
        iCache.IsEnabledMessageCompanion("logged_cache_entry");
        iCache.IsEnabledMessageCompanion("card_availability_entry");
        iCache.IsEnabledMessageCompanion("customer_full_name");
        iCache.IsEnabledMessageCompanion("suitabilityTypeDescription");
        iCache.IsEnabledMessageCompanion("suitabilityType");
        iCache.IsEnabledMessageCompanion("isBetaUser");
        this.FlutterError.ColorUtils();
        int i4 = ToggleMessage + 73;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.session.customer.data.CustomerCache
    public final void ToggleMessageCompanion() {
        int iColorUtils = SafeObserver.ColorUtils();
        ColorUtils(SafeObserver.ColorUtils(), iColorUtils, SafeObserver.ColorUtils(), -479964984, new Object[]{this}, SafeObserver.ColorUtils(), 479964985);
    }

    @Override // br.com.xpinc.mobile.commons.session.customer.data.CustomerCache
    public final boolean WakelockPlusApiCompanion() {
        Object[] objArr = {this};
        return ((Boolean) ColorUtils(SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), 584277124, objArr, SafeObserver.ColorUtils(), -584277124)).booleanValue();
    }

    static {
        int i = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 7 / 0;
        }
    }
}
