package br.com.xpinc.finance.activation.feedback.presentation.di;

import br.com.xpinc.finance.activation.feedback.presentation.DigitalAccountActivationFeedbackActivity;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/activation/feedback/presentation/di/DigitalAccountActivationFeedbackModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/finance/activation/feedback/presentation/DigitalAccountActivationFeedbackActivity;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/finance/activation/feedback/presentation/DigitalAccountActivationFeedbackActivity;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DigitalAccountActivationFeedbackModuleBuilder {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @ContributesAndroidInjector
    public abstract DigitalAccountActivationFeedbackActivity IsEnabledMessageCompanion();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/activation/feedback/presentation/di/DigitalAccountActivationFeedbackModuleBuilder$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "FlutterError", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @IntoMap
        @IntentResolverKey
        public final IntentResolver<?> FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 61;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            DigitalAccountActivationFeedbackActivity.Companion companion_ = DigitalAccountActivationFeedbackActivity.INSTANCE;
            int i4 = ColorUtilsCompanion + 111;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return companion_;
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
    @IntoMap
    @IntentResolverKey
    public static final IntentResolver<?> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.FlutterError();
            throw null;
        }
        IntentResolver<?> intentResolverFlutterError = INSTANCE.FlutterError();
        int i3 = FlutterError + 11;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return intentResolverFlutterError;
        }
        throw null;
    }

    static {
        int i = ColorUtils + 23;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 45 / 0;
        }
    }
}
