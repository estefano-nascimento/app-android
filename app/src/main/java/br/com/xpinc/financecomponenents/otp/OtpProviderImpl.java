package br.com.xpinc.financecomponenents.otp;

import android.content.SharedPreferences;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\fH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/financecomponenents/otp/OtpProviderImpl;", "Lbr/com/xpinc/financecomponenents/otp/OtpProvider;", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "Landroid/content/SharedPreferences;", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "<init>", "(Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Landroid/content/SharedPreferences;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lio/reactivex/Single;", "", "ColorUtils", "()Lio/reactivex/Single;", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/model/CustomerOtp;", "IsEnabledMessageCompanion", "IsEnabledMessage", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Landroid/content/SharedPreferences;", "FlutterError", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OtpProviderImpl implements OtpProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final OtpGenerator ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SharedPreferences IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IReporter ColorUtilsCompanion;
    private final CustomerCache IsEnabledMessage;

    @Inject
    public OtpProviderImpl(OtpGenerator otpGenerator, CustomerCache customerCache, SharedPreferences sharedPreferences, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(otpGenerator, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.ColorUtils = otpGenerator;
        this.IsEnabledMessage = customerCache;
        this.IsEnabledMessageCompanion = sharedPreferences;
        this.ColorUtilsCompanion = iReporter;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/otp/OtpProviderImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final String IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        String str = (String) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 101;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // br.com.xpinc.financecomponenents.otp.OtpProvider
    public final Single<String> ColorUtils() {
        int i = 2 % 2;
        Single singleColorUtils = OtpGenerator.DefaultImpls.ColorUtils(this.ColorUtils, IsEnabledMessage());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financecomponenents.otp.OtpProviderImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 119;
                ColorUtils = i3 % 128;
                CustomerOtp customerOtp = (CustomerOtp) obj;
                if (i3 % 2 == 0) {
                    OtpProviderImpl.IsEnabledMessageCompanion(customerOtp);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                String strIsEnabledMessageCompanion = OtpProviderImpl.IsEnabledMessageCompanion(customerOtp);
                int i4 = ColorUtils + 101;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return strIsEnabledMessageCompanion;
            }
        };
        Single<String> map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.financecomponenents.otp.OtpProviderImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 45;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                String strIsEnabledMessageCompanion = OtpProviderImpl.IsEnabledMessageCompanion(function1, obj);
                if (i4 != 0) {
                    int i5 = 65 / 0;
                }
                return strIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final String FlutterError(CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(customerOtp, "");
            customerOtp.getOtp();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(customerOtp, "");
        String otp = customerOtp.getOtp();
        int i3 = IsEnabledMessageCompanion + 101;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return otp;
    }

    @Override // br.com.xpinc.financecomponenents.otp.OtpProvider
    public final Single<CustomerOtp> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return OtpGenerator.DefaultImpls.ColorUtils(this.ColorUtils, IsEnabledMessage());
        }
        OtpGenerator.DefaultImpls.ColorUtils(this.ColorUtils, IsEnabledMessage());
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String IsEnabledMessage() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.otp.OtpProviderImpl.WakelockPlusApiCompanion
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.otp.OtpProviderImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r1 = r7.IsEnabledMessage
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r1 = r1.ColorUtils()
            r2 = 0
            if (r1 == 0) goto L1a
            java.lang.String r1 = r1.getAccount()
            goto L24
        L1a:
            int r1 = br.com.xpinc.financecomponenents.otp.OtpProviderImpl.IsEnabledMessageCompanion
            int r1 = r1 + 3
            int r3 = r1 % 128
            br.com.xpinc.financecomponenents.otp.OtpProviderImpl.WakelockPlusApiCompanion = r3
            int r1 = r1 % r0
            r1 = r2
        L24:
            r3 = r1
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.String r4 = "EmptyOtpInvestigation"
            if (r3 == 0) goto L44
            int r5 = br.com.xpinc.financecomponenents.otp.OtpProviderImpl.IsEnabledMessageCompanion
            int r5 = r5 + 41
            int r6 = r5 % 128
            br.com.xpinc.financecomponenents.otp.OtpProviderImpl.WakelockPlusApiCompanion = r6
            int r5 = r5 % r0
            if (r5 == 0) goto L3d
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 == 0) goto L53
            goto L44
        L3d:
            kotlin.text.StringsKt.isBlank(r3)
            r2.hashCode()
            throw r2
        L44:
            br.com.xpinc.mobile.commons.reporter.IReporter r0 = r7.ColorUtilsCompanion
            java.lang.String r1 = "account is null or empty"
            r0.FlutterError(r4, r1)
            java.lang.String r1 = r7.ColorUtilsCompanion()
            if (r1 != 0) goto L53
            java.lang.String r1 = ""
        L53:
            br.com.xpinc.mobile.commons.reporter.IReporter r0 = r7.ColorUtilsCompanion
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "new account: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            r0.FlutterError(r4, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.otp.OtpProviderImpl.IsEnabledMessage():java.lang.String");
    }

    private final String ColorUtilsCompanion() {
        Object objFromJson;
        int i = 2 % 2;
        this.ColorUtilsCompanion.FlutterError("EmptyOtpInvestigation", "getting account from prefs");
        String str = "";
        String string = this.IsEnabledMessageCompanion.getString("prefs_customer", "");
        if (string != null) {
            int i2 = WakelockPlusApiCompanion;
            int i3 = i2 + 75;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 46 / 0;
            }
            int i5 = i2 + 69;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str = string;
        }
        try {
            objFromJson = MoshiUtilsKt.FlutterError().adapter(Customer.class).fromJson(str);
        } catch (Exception unused) {
            objFromJson = null;
        }
        Customer customer = (Customer) objFromJson;
        if (customer != null) {
            return customer.getAccount();
        }
        return null;
    }

    static {
        int i = ToggleMessage + 27;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ String IsEnabledMessageCompanion(CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError(customerOtp);
        int i4 = WakelockPlusApiCompanion + 69;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strFlutterError;
    }

    public static /* synthetic */ String IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = WakelockPlusApiCompanion + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessage;
    }
}
