package br.com.xpinc.finance.remoteconfig.account.investment;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/remoteconfig/account/investment/InvestmentAccountFeatureToggle;", "Lbr/com/xpinc/finance/remoteconfig/account/investment/IInvestmentAccountFeatureToggle;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p0", "<init>", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;)V", "", "ColorUtilsCompanion", "()Z", "IsEnabledMessage", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountFeatureToggle implements IInvestmentAccountFeatureToggle {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FirebaseRemoteConfig FlutterError;

    @Inject
    public InvestmentAccountFeatureToggle(FirebaseRemoteConfig firebaseRemoteConfig) {
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        this.FlutterError = firebaseRemoteConfig;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/remoteconfig/account/investment/InvestmentAccountFeatureToggle$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.remoteconfig.account.investment.IInvestmentAccountFeatureToggle
    public final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.FlutterError.getBoolean("is_digital_account_widget_enabled");
        int i4 = ColorUtilsCompanion + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    static {
        int i = ColorUtils + 117;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
