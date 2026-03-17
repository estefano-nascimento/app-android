package br.com.xpinc.commons.shared;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.commons.shared.reporter.CrashReporterImpl;
import br.com.xpinc.commons.shared.repositories.auth.AuthRepository;
import br.com.xpinc.commons.shared.repositories.auth.AuthRepositoryImpl;
import br.com.xpinc.commons.shared.sse.SseTokenService;
import br.com.xpinc.commons.shared.util.NetInfo;
import br.com.xpinc.commons.shared.util.NetworkInfoHelper;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/commons/shared/SharedModule;", "", "<init>", "()V", "Lbr/com/xpinc/commons/shared/util/NetworkInfoHelper;", "p0", "Lbr/com/xpinc/commons/shared/util/NetInfo;", "ColorUtilsCompanion", "(Lbr/com/xpinc/commons/shared/util/NetworkInfoHelper;)Lbr/com/xpinc/commons/shared/util/NetInfo;", "Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepositoryImpl;", "Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;", "IsEnabledMessage", "(Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepositoryImpl;)Lbr/com/xpinc/commons/shared/repositories/auth/AuthRepository;", "Lbr/com/xpinc/commons/shared/reporter/CrashReporterImpl;", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/commons/shared/reporter/CrashReporterImpl;)Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class SharedModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Singleton
    @Binds
    public abstract NetInfo ColorUtilsCompanion(NetworkInfoHelper p0);

    @Binds
    public abstract AuthRepository IsEnabledMessage(AuthRepositoryImpl p0);

    @Binds
    public abstract CrashReporter IsEnabledMessageCompanion(CrashReporterImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/shared/SharedModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/commons/shared/sse/SseTokenService;", "IsEnabledMessageCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/commons/shared/sse/SseTokenService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final SseTokenService IsEnabledMessageCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(SseTokenService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            SseTokenService sseTokenService = (SseTokenService) objIsEnabledMessage;
            int i4 = ColorUtilsCompanion + 11;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return sseTokenService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final SseTokenService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SseTokenService sseTokenServiceIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(retrofit);
        int i4 = FlutterError + 33;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return sseTokenServiceIsEnabledMessageCompanion;
    }

    static {
        int i = IsEnabledMessage + 69;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
