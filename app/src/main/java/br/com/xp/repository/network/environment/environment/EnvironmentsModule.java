package br.com.xp.repository.network.environment.environment;

import br.com.xpinc.mobile.commons.flavor.Flavor;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/repository/network/environment/environment/EnvironmentsModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p0", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)Lbr/com/xpinc/mobile/commons/environment/Environments;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class EnvironmentsModule {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:36:0x00fa  */
    @dagger.Provides
    @javax.inject.Singleton
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.mobile.commons.environment.Environments IsEnabledMessageCompanion(br.com.xpinc.mobile.commons.flavor.SelectedFlavor r7) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.repository.network.environment.environment.EnvironmentsModule.IsEnabledMessageCompanion(br.com.xpinc.mobile.commons.flavor.SelectedFlavor):br.com.xpinc.mobile.commons.environment.Environments");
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
                int i = IsEnabledMessage + 11;
                IsEnabledMessageCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Flavor.WakelockPlusApi.ordinal()] = 2;
                int i4 = IsEnabledMessage + 107;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Flavor.ColorUtilsCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Flavor.ColorUtils.ordinal()] = 4;
                int i7 = 2 % 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Flavor.IsEnabledMessageCompanion.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Flavor.IsEnabledMessage.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Flavor.Messages_gKt.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Flavor.ToggleMessage.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Flavor.ToggleMessageCompanion.ordinal()] = 9;
                int i8 = IsEnabledMessageCompanion + 67;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 5 % 4;
                } else {
                    int i10 = 2 % 2;
                }
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
