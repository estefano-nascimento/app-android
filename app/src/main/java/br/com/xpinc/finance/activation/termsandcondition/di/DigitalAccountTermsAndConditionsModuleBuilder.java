package br.com.xpinc.finance.activation.termsandcondition.di;

import br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolverKey;
import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H!¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/di/DigitalAccountTermsAndConditionsModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsActivity;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsActivity;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DigitalAccountTermsAndConditionsModuleBuilder {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @ContributesAndroidInjector
    @ActivityScope
    public abstract DigitalAccountTermsAndConditionsActivity ColorUtilsCompanion();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/di/DigitalAccountTermsAndConditionsModuleBuilder$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "ColorUtilsCompanion", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @IntoMap
        @IntentResolverKey
        public final IntentResolver<?> ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 61;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                DigitalAccountTermsAndConditionsActivity.Companion companion_ = DigitalAccountTermsAndConditionsActivity.INSTANCE;
                throw null;
            }
            DigitalAccountTermsAndConditionsActivity.Companion companion_2 = DigitalAccountTermsAndConditionsActivity.INSTANCE;
            int i3 = FlutterError + 9;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return companion_2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @IntoMap
    @IntentResolverKey
    public static final IntentResolver<?> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IntentResolver<?> intentResolverColorUtilsCompanion = INSTANCE.ColorUtilsCompanion();
        int i3 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return intentResolverColorUtilsCompanion;
    }

    static {
        int i = ColorUtils + 85;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
