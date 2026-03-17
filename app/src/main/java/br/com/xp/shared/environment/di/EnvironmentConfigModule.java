package br.com.xp.shared.environment.di;

import br.com.xp.shared.environment.AzimutEnvironments;
import br.com.xp.shared.environment.ClearEnvironments;
import br.com.xp.shared.environment.IEnvironmentConfig;
import br.com.xp.shared.environment.ModalEnvironments;
import br.com.xp.shared.environment.MontebravoEnvironments;
import br.com.xp.shared.environment.OrizEnvironments;
import br.com.xp.shared.environment.PJEnvironments;
import br.com.xp.shared.environment.RicoEnvironments;
import br.com.xp.shared.environment.WhgEnvironments;
import br.com.xp.shared.environment.XPEnvironments;
import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/shared/environment/di/EnvironmentConfigModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p0", "Lbr/com/xp/shared/environment/IEnvironmentConfig;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)Lbr/com/xp/shared/environment/IEnvironmentConfig;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class EnvironmentConfigModule {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Provides
    @Singleton
    public final IEnvironmentConfig IsEnabledMessage(SelectedFlavor p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            int i3 = WhenMappings.$EnumSwitchMapping$0[p0.IsEnabledMessage().ordinal()];
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        switch (WhenMappings.$EnumSwitchMapping$0[p0.IsEnabledMessage().ordinal()]) {
            case 1:
                return new XPEnvironments();
            case 2:
                return new PJEnvironments();
            case 3:
                ClearEnvironments clearEnvironments = new ClearEnvironments();
                int i4 = IsEnabledMessage + 97;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return clearEnvironments;
            case 4:
                return new MontebravoEnvironments();
            case 5:
                return new AzimutEnvironments();
            case 6:
                return new WhgEnvironments();
            case 7:
                return new ModalEnvironments();
            case 8:
                return new RicoEnvironments();
            case 9:
                return new OrizEnvironments();
            default:
                XPEnvironments xPEnvironments = new XPEnvironments();
                int i6 = FlutterError + 89;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return xPEnvironments;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[Flavor.values().length];
            try {
                iArr[Flavor.WakelockPlusApiCompanioncodec2.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Flavor.WakelockPlusApi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Flavor.ColorUtilsCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Flavor.ColorUtils.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Flavor.IsEnabledMessageCompanion.ordinal()] = 5;
                int i = IsEnabledMessage + 99;
                IsEnabledMessageCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Flavor.Messages_gKt.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Flavor.IsEnabledMessage.ordinal()] = 7;
                int i4 = 2 % 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Flavor.ToggleMessage.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Flavor.ToggleMessageCompanion.ordinal()] = 9;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i6 = IsEnabledMessageCompanion + 79;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
    }
}
