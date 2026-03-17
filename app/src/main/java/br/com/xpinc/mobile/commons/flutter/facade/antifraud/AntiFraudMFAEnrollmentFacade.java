package br.com.xpinc.mobile.commons.flutter.facade.antifraud;

import androidx.view.LifecycleObserver;
import br.com.xpinc.mobile.commons.flutter.facade.event.FacadeEventChannel;
import br.com.xpinc.mobile.facade.AntifraudMFAEnrollmentChannel;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/AntiFraudMFAEnrollmentFacade;", "Lbr/com/xpinc/mobile/facade/AntifraudMFAEnrollmentChannel;", "Lbr/com/xpinc/mobile/commons/flutter/facade/event/FacadeEventChannel;", "Landroidx/lifecycle/LifecycleObserver;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AntiFraudMFAEnrollmentFacade extends AntifraudMFAEnrollmentChannel, FacadeEventChannel, LifecycleObserver {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        public static String getChannelName(AntiFraudMFAEnrollmentFacade antiFraudMFAEnrollmentFacade) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 19;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String channelName = AntifraudMFAEnrollmentChannel.DefaultImpls.getChannelName(antiFraudMFAEnrollmentFacade);
            if (i3 == 0) {
                int i4 = 64 / 0;
            }
            int i5 = FlutterError + 91;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return channelName;
        }

        public static String getEventChannelName(AntiFraudMFAEnrollmentFacade antiFraudMFAEnrollmentFacade) {
            int i = 2 % 2;
            int i2 = FlutterError + 15;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String eventChannelName = AntifraudMFAEnrollmentChannel.DefaultImpls.getEventChannelName(antiFraudMFAEnrollmentFacade);
            int i4 = IsEnabledMessageCompanion + 91;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return eventChannelName;
            }
            throw null;
        }
    }
}
