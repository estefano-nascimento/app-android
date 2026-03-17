package br.com.xpinc.mobile.commons.network.interceptor;

import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsCompanyInterceptor;", "Lokhttp3/Interceptor;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p0", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)V", "Lokhttp3/Interceptor$Chain;", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CommonsCompanyInterceptor implements Interceptor {
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CustomerCache IsEnabledMessageCompanion;
    private final SelectedFlavor ColorUtilsCompanion;

    @Inject
    public CommonsCompanyInterceptor(CustomerCache customerCache, SelectedFlavor selectedFlavor) {
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        this.IsEnabledMessageCompanion = customerCache;
        this.ColorUtilsCompanion = selectedFlavor;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsCompanyInterceptor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain p0) throws IOException {
        String profileName;
        Customer.CompanyUser companyUser;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Customer customerColorUtils = this.IsEnabledMessageCompanion.ColorUtils();
        String str = null;
        if (customerColorUtils == null || (companyUser = customerColorUtils.getCompanyUser()) == null) {
            int i2 = IsEnabledMessage + 61;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            profileName = null;
        } else {
            profileName = companyUser.getProfileName();
        }
        if (profileName != null) {
            int i4 = IsEnabledMessage + 111;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                profileName.hashCode();
                throw null;
            }
            switch (profileName.hashCode()) {
                case -1997400446:
                    if (profileName.equals(Customer.CompanyUser.PROFILE_MASTER)) {
                        str = "1";
                    }
                    break;
                case -503126507:
                    if (!profileName.equals(Customer.CompanyUser.PROFILE_VIEW)) {
                        int i5 = IsEnabledMessage + 79;
                        ToggleMessageCompanion = i5 % 128;
                        if (i5 % 2 == 0) {
                            int i6 = 26 / 0;
                        }
                    } else {
                        str = "4";
                    }
                    break;
                case -435924812:
                    if (profileName.equals(Customer.CompanyUser.PROFILE_OPERATOR)) {
                        str = "3";
                    }
                    break;
                case 146716317:
                    if (profileName.equals(Customer.CompanyUser.PROFILE_ADMIN)) {
                        str = "2";
                    }
                    break;
            }
        }
        Request.Builder builderNewBuilder = p0.request().newBuilder();
        if (str != null) {
            int i7 = ToggleMessageCompanion + 117;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            if (this.ColorUtilsCompanion.IsEnabledMessage() == Flavor.WakelockPlusApi) {
                int i9 = ToggleMessageCompanion + 105;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                builderNewBuilder.header("userProfileType", str);
                int i11 = ToggleMessageCompanion + 57;
                IsEnabledMessage = i11 % 128;
                int i12 = i11 % 2;
            }
        }
        Response responseProceed = p0.proceed(builderNewBuilder.build());
        Intrinsics.checkNotNullExpressionValue(responseProceed, "");
        return responseProceed;
    }

    static {
        int i = IsEnabledMessageCompanion + 123;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 86 / 0;
        }
    }
}
