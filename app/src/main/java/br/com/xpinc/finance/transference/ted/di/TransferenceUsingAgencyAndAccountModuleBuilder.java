package br.com.xpinc.finance.transference.ted.di;

import br.com.xpinc.deeplinkhandler.XpFinanceDeepLink;
import br.com.xpinc.finance.transference.ted.deeplink.TransferenceUsingAgencyAndAccountDeeplink;
import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolverKey;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoMap;
import dagger.multibindings.IntoSet;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H!¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H!¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u0005\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/di/TransferenceUsingAgencyAndAccountModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryFlutterActivity;", "FlutterError", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryFlutterActivity;", "Lbr/com/xpinc/finance/transference/ted/deeplink/TransferenceUsingAgencyAndAccountDeeplink;", "p0", "Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "(Lbr/com/xpinc/finance/transference/ted/deeplink/TransferenceUsingAgencyAndAccountDeeplink;)Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class TransferenceUsingAgencyAndAccountModuleBuilder {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Binds
    @IntoSet
    public abstract XpFinanceDeepLink ColorUtilsCompanion(TransferenceUsingAgencyAndAccountDeeplink p0);

    @ContributesAndroidInjector
    @ActivityScope
    public abstract TransferenceUsingAgencyAndAccountActivity ColorUtilsCompanion();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract StepTransferenceSummaryFlutterActivity FlutterError();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/di/TransferenceUsingAgencyAndAccountModuleBuilder$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "FlutterError", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @IntoMap
        @IntentResolverKey
        public final IntentResolver<?> FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtils + 55;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                TransferenceUsingAgencyAndAccountActivity.Companion companion = TransferenceUsingAgencyAndAccountActivity.INSTANCE;
                throw null;
            }
            TransferenceUsingAgencyAndAccountActivity.Companion companion2 = TransferenceUsingAgencyAndAccountActivity.INSTANCE;
            int i3 = ColorUtils + 5;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return companion2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @IntoMap
    @IntentResolverKey
    public static final IntentResolver<?> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.FlutterError();
        }
        companion.FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 115;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
