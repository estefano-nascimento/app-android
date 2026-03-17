package br.com.xpinc.credit.rotativeloan.di;

import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageActivity;
import br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsActivity;
import br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentActivity;
import br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsActivity;
import br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity;
import br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity;
import br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackActivity;
import br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity;
import br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsActivity;
import br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialActivity;
import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.network.di.qualifiers.CommonsRetrofitApiGee;
import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H'¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H'¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H'¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH'¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH'¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H'¢\u0006\u0004\b#\u0010$"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/RotativeLoanModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/RotativeLoanPaymentOptionsActivity;", "WakelockPlusApiCompanion", "()Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/RotativeLoanPaymentOptionsActivity;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialActivity;", "ToggleMessage", "()Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialActivity;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeActivity;", "WakelockPlusApiCompanioncodec2", "()Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeActivity;", "Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/RotativeLoanFeedbackActivity;", "ToggleMessageCompanion", "()Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/RotativeLoanFeedbackActivity;", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/RotativeLoanContractsDetailsActivity;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/RotativeLoanContractsDetailsActivity;", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeActivity;", "ColorUtilsCompanion", "()Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeActivity;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeActivity;", "WakelockPlusApi", "()Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeActivity;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsActivity;", "IsEnabledMessage", "()Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsActivity;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageActivity;", "FlutterError", "()Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageActivity;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonActivity;", "Messages_gKt", "()Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonActivity;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentActivity;", "ColorUtils", "()Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentActivity;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RotativeLoanModuleBuilder {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @ContributesAndroidInjector
    @ActivityScope
    public abstract RotativeLoanAutomaticPaymentActivity ColorUtils();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract RotativeLoanContractsHomeActivity ColorUtilsCompanion();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract RotativeLoanActivationLandingPageActivity FlutterError();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract RotativeLoanActivationTermsActivity IsEnabledMessage();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract RotativeLoanContractsDetailsActivity IsEnabledMessageCompanion();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract RotativeLoanDeactivationReasonActivity Messages_gKt();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract RotativeLoanPaymentPartialActivity ToggleMessage();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract RotativeLoanFeedbackActivity ToggleMessageCompanion();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract RotativeLoanHomeActivity WakelockPlusApi();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract RotativeLoanPaymentOptionsActivity WakelockPlusApiCompanion();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract RotativeLoanPaymentResumeActivity WakelockPlusApiCompanioncodec2();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/RotativeLoanModuleBuilder$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final RotativeLoanApi ColorUtilsCompanion(@CommonsRetrofitApiGee Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 63;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(RotativeLoanApi.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            RotativeLoanApi rotativeLoanApi = (RotativeLoanApi) objIsEnabledMessage;
            int i4 = IsEnabledMessageCompanion + 63;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return rotativeLoanApi;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final RotativeLoanApi IsEnabledMessage(@CommonsRetrofitApiGee Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanApi rotativeLoanApiColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(retrofit);
        int i4 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return rotativeLoanApiColorUtilsCompanion;
        }
        throw null;
    }

    static {
        int i = ColorUtils + 37;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 5 / 0;
        }
    }
}
