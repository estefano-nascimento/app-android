package br.com.xpinc.commons.biometric.di;

import android.content.Context;
import br.com.xpinc.commons.biometric.Biometric;
import br.com.xpinc.commons.biometric.BiometricImpl;
import br.com.xpinc.commons.biometric.domain.LocalAuthManager;
import br.com.xpinc.commons.biometric.service.KeySecretManager;
import br.com.xpinc.mobile.commons.monitor.log.logger.Logger;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/biometric/di/CommonsBiometricModule;", "", "<init>", "()V", "Lbr/com/xpinc/commons/biometric/BiometricImpl;", "p0", "Lbr/com/xpinc/commons/biometric/Biometric;", "FlutterError", "(Lbr/com/xpinc/commons/biometric/BiometricImpl;)Lbr/com/xpinc/commons/biometric/Biometric;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class CommonsBiometricModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract Biometric FlutterError(BiometricImpl p0);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/commons/biometric/di/CommonsBiometricModule$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;", "p1", "Lbr/com/xpinc/commons/biometric/domain/LocalAuthManager;", "FlutterError", "(Landroid/content/Context;Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;)Lbr/com/xpinc/commons/biometric/domain/LocalAuthManager;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final LocalAuthManager FlutterError(Context p0, Logger p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Context applicationContext = p0.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "");
            LocalAuthManager localAuthManager = new LocalAuthManager(applicationContext, p1, new KeySecretManager("signature_xp_local_auth"));
            int i2 = IsEnabledMessage + 121;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return localAuthManager;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final LocalAuthManager IsEnabledMessage(Context context, Logger logger) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LocalAuthManager localAuthManagerFlutterError = INSTANCE.FlutterError(context, logger);
        int i4 = ColorUtils + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 6 / 0;
        }
        return localAuthManagerFlutterError;
    }

    static {
        int i = FlutterError + 91;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
