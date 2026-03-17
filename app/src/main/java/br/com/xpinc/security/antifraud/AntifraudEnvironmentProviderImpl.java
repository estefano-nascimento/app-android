package br.com.xpinc.security.antifraud;

import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/security/antifraud/AntifraudEnvironmentProviderImpl;", "Lbr/com/xpinc/security/antifraud/AntifraudEnvironmentProvider;", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;)V", "Lbr/com/xpinc/security/antifraud/AntifraudNetworkEnvironment;", "IsEnabledMessage", "()Lbr/com/xpinc/security/antifraud/AntifraudNetworkEnvironment;", "FlutterError", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudEnvironmentProviderImpl implements AntifraudEnvironmentProvider {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SelectedEnvironment IsEnabledMessage;

    @Inject
    public AntifraudEnvironmentProviderImpl(SelectedEnvironment selectedEnvironment) {
        Intrinsics.checkNotNullParameter(selectedEnvironment, "");
        this.IsEnabledMessage = selectedEnvironment;
    }

    @Override // br.com.xpinc.security.antifraud.AntifraudEnvironmentProvider
    public final AntifraudNetworkEnvironment IsEnabledMessage() {
        AntifraudNetworkEnvironment antifraudNetworkEnvironment;
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Environments environmentsIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion();
        int i5 = WhenMappings.$EnumSwitchMapping$0[environmentsIsEnabledMessageCompanion.ToggleMessage().ordinal()];
        if (i5 == 1) {
            return new AntifraudNetworkEnvironment(environmentsIsEnabledMessageCompanion.IsEnabledMessage(), "https://antifraud-orchestratormfa-sse-prd.xpi.com.br/", environmentsIsEnabledMessageCompanion.Messages_gKt(), "63e36b90127fb258d024f3b2c55c0df4e1e256c3d8870dea3e1c51bf1eacae79");
        }
        int i6 = ColorUtils + 1;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0 ? i5 == 2 : i5 == 3) {
            antifraudNetworkEnvironment = new AntifraudNetworkEnvironment(environmentsIsEnabledMessageCompanion.IsEnabledMessage(), "https://antifraud-orchestratormfa-sse-hml.xpi.com.br/", environmentsIsEnabledMessageCompanion.Messages_gKt(), "8b51d71e341e1fd7204470645fa6fd682e56609401134478b7efcc2dfdaa7cef");
            i = ColorUtils + 119;
            IsEnabledMessage = i % 128;
        } else {
            if (i5 != 3) {
                return new AntifraudNetworkEnvironment(environmentsIsEnabledMessageCompanion.IsEnabledMessage(), "https://antifraud-orchestratormfa-sse-prd.xpi.com.br/", environmentsIsEnabledMessageCompanion.Messages_gKt(), "63e36b90127fb258d024f3b2c55c0df4e1e256c3d8870dea3e1c51bf1eacae79");
            }
            antifraudNetworkEnvironment = new AntifraudNetworkEnvironment(environmentsIsEnabledMessageCompanion.IsEnabledMessage(), "https://antifraud-orchestratormfa-sse-dsv.xpi.com.br/", environmentsIsEnabledMessageCompanion.Messages_gKt(), "eaf8e1a4b5407bf7c51466071044767c65494c26fc31b7b5f38121c6a87084fa");
            i = IsEnabledMessage + 31;
            ColorUtils = i % 128;
        }
        int i7 = i % 2;
        return antifraudNetworkEnvironment;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[EnvironmentType.values().length];
            try {
                iArr[EnvironmentType.ColorUtils.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnvironmentType.ColorUtilsCompanion.ordinal()] = 2;
                int i = FlutterError + 67;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnvironmentType.IsEnabledMessage.ordinal()] = 3;
                int i4 = IsEnabledMessage + 39;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
