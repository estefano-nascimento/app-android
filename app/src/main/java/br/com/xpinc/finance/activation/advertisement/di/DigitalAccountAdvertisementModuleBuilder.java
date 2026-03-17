package br.com.xpinc.finance.activation.advertisement.di;

import br.com.xpinc.deeplinkhandler.XpFinanceDeepLink;
import br.com.xpinc.finance.activation.advertisement.deeplink.DigitalAccountAdvertisementDeeplink;
import br.com.xpinc.finance.activation.advertisement.presentation.DigitalAccountAdvertisementActivity;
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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H!¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/di/DigitalAccountAdvertisementModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/finance/activation/advertisement/presentation/DigitalAccountAdvertisementActivity;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/activation/advertisement/presentation/DigitalAccountAdvertisementActivity;", "Lbr/com/xpinc/finance/activation/advertisement/deeplink/DigitalAccountAdvertisementDeeplink;", "p0", "Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/activation/advertisement/deeplink/DigitalAccountAdvertisementDeeplink;)Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DigitalAccountAdvertisementModuleBuilder {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @ContributesAndroidInjector
    @ActivityScope
    public abstract DigitalAccountAdvertisementActivity ColorUtilsCompanion();

    @Binds
    @IntoSet
    public abstract XpFinanceDeepLink IsEnabledMessageCompanion(DigitalAccountAdvertisementDeeplink p0);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/di/DigitalAccountAdvertisementModuleBuilder$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @IntoMap
        @IntentResolverKey
        public final IntentResolver<?> IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 61;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            DigitalAccountAdvertisementActivity.Companion companion = DigitalAccountAdvertisementActivity.INSTANCE;
            int i4 = IsEnabledMessage + 123;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 89 / 0;
            }
            return companion;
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
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverIsEnabledMessageCompanion;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = FlutterError + 105;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
