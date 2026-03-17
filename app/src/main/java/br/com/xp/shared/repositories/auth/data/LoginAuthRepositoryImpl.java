package br.com.xp.shared.repositories.auth.data;

import android.content.SharedPreferences;
import br.com.xp.shared.repositories.auth.data.source.XpAccountDataSource;
import br.com.xp.shared.repositories.auth.model.SharedCustomer;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R9\u0010\r\u001a\u001a\u0012\b\u0012\u0006*\u00020\u00130\u0013*\f\u0012\b\u0012\u0006*\u00020\u00130\u00130\u00120\u00128AX\u0080\u0084\u0002¢\u0006\u0012\n\u0004\b\f\u0010\u0014\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0010\u0010\u0015"}, d2 = {"Lbr/com/xp/shared/repositories/auth/data/LoginAuthRepositoryImpl;", "Lbr/com/xp/shared/repositories/auth/data/LoginAuthRepository;", "Landroid/content/SharedPreferences;", "p0", "Lcom/squareup/moshi/Moshi;", "p1", "Lbr/com/xp/shared/repositories/auth/data/source/XpAccountDataSource;", "p2", "<init>", "(Landroid/content/SharedPreferences;Lcom/squareup/moshi/Moshi;Lbr/com/xp/shared/repositories/auth/data/source/XpAccountDataSource;)V", "ColorUtils", "Landroid/content/SharedPreferences;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Lcom/squareup/moshi/Moshi;", "IsEnabledMessage", "FlutterError", "Lbr/com/xp/shared/repositories/auth/data/source/XpAccountDataSource;", "Lcom/squareup/moshi/JsonAdapter;", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "Lkotlin/Lazy;", "()Lcom/squareup/moshi/JsonAdapter;", "getCustomerAdapter$shared_release$annotations", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LoginAuthRepositoryImpl implements LoginAuthRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SharedPreferences ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;
    private final XpAccountDataSource FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Moshi IsEnabledMessage;

    @Inject
    public LoginAuthRepositoryImpl(SharedPreferences sharedPreferences, Moshi moshi, XpAccountDataSource xpAccountDataSource) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        Intrinsics.checkNotNullParameter(xpAccountDataSource, "");
        this.ColorUtilsCompanion = sharedPreferences;
        this.IsEnabledMessage = moshi;
        this.FlutterError = xpAccountDataSource;
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xp.shared.repositories.auth.data.LoginAuthRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 51;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                JsonAdapter jsonAdapterM421$r8$lambda$PKTN4uK_vQE9Z1PbyDwDOnf3LU = LoginAuthRepositoryImpl.m421$r8$lambda$PKTN4uK_vQE9Z1PbyDwDOnf3LU(this.ColorUtils);
                int i4 = FlutterError + 71;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return jsonAdapterM421$r8$lambda$PKTN4uK_vQE9Z1PbyDwDOnf3LU;
            }
        });
    }

    private JsonAdapter<Customer> FlutterError() {
        JsonAdapter<Customer> jsonAdapter;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            jsonAdapter = (JsonAdapter) this.IsEnabledMessageCompanion.getValue();
            int i3 = 99 / 0;
        } else {
            jsonAdapter = (JsonAdapter) this.IsEnabledMessageCompanion.getValue();
        }
        int i4 = WakelockPlusApi + 61;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return jsonAdapter;
    }

    private static final JsonAdapter IsEnabledMessageCompanion(LoginAuthRepositoryImpl loginAuthRepositoryImpl) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(loginAuthRepositoryImpl, "");
        JsonAdapter jsonAdapterAdapter = loginAuthRepositoryImpl.IsEnabledMessage.adapter(Customer.class);
        int i4 = WakelockPlusApi + 111;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return jsonAdapterAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtils(LoginAuthRepositoryImpl loginAuthRepositoryImpl, Customer customer) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(loginAuthRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(customer, "");
        loginAuthRepositoryImpl.ColorUtilsCompanion.edit().putString("prefs_customer", loginAuthRepositoryImpl.FlutterError().toJson(customer)).apply();
        int i4 = WakelockPlusApi + 77;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Result ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Result result = (Result) function1.invoke(obj);
        int i4 = WakelockPlusApi + 101;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return result;
    }

    private static final Result ColorUtilsCompanion(SharedCustomer sharedCustomer) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(sharedCustomer, "");
            Result.Companion companion = Result.INSTANCE;
            return Result.m1871boximpl(Result.m1872constructorimpl(sharedCustomer));
        }
        Intrinsics.checkNotNullParameter(sharedCustomer, "");
        Result.Companion companion2 = Result.INSTANCE;
        Result.m1871boximpl(Result.m1872constructorimpl(sharedCustomer));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/shared/repositories/auth/data/LoginAuthRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ void getCustomerAdapter$shared_release$annotations() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ToggleMessage + 109;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void $r8$lambda$_wabWSE5um7UntjEw1QH7D5tTpQ(LoginAuthRepositoryImpl loginAuthRepositoryImpl, Customer customer) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(loginAuthRepositoryImpl, customer);
        int i4 = WakelockPlusApi + 113;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$UmpiUXfDHud9XRWzV9Z3Nvr-ri0, reason: not valid java name */
    public static /* synthetic */ Result m422$r8$lambda$UmpiUXfDHud9XRWzV9Z3Nvrri0(SharedCustomer sharedCustomer) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Result resultColorUtilsCompanion = ColorUtilsCompanion(sharedCustomer);
        int i4 = IsEnabledMessage + 33;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return resultColorUtilsCompanion;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$PKTN4uK-_vQE9Z1PbyDwDOnf3LU, reason: not valid java name */
    public static /* synthetic */ JsonAdapter m421$r8$lambda$PKTN4uK_vQE9Z1PbyDwDOnf3LU(LoginAuthRepositoryImpl loginAuthRepositoryImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(loginAuthRepositoryImpl);
        }
        IsEnabledMessageCompanion(loginAuthRepositoryImpl);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$92OW-MXvOEVyWXa3j6ApE0i8yAo, reason: not valid java name */
    public static /* synthetic */ Result m420$r8$lambda$92OWMXvOEVyWXa3j6ApE0i8yAo(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Result resultColorUtils = ColorUtils(function1, obj);
        int i4 = WakelockPlusApi + 83;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return resultColorUtils;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
