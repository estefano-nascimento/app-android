package br.com.xpinc.mobile.facialbiometrics.configuration;

import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u0000 \n2\u00020\u0001:\u0002\u000b\nJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsInteractor;", "", "", "p0", "", "p1", "", "IsEnabledMessageCompanion", "(IJ)V", "()V", "Companion", "Listener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FacialBiometricsInteractor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final /* synthetic */ Companion INSTANCE = Companion.ColorUtilsCompanion;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsInteractor$Listener;", "", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface Listener {
        void IsEnabledMessageCompanion(FacialBiometricsResult p0);
    }

    void IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(int p0, long p1);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsInteractor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        static final /* synthetic */ Companion ColorUtilsCompanion = new Companion();
        private static int FlutterError;

        private Companion() {
        }

        static {
            int i = ColorUtils + 41;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }
}
