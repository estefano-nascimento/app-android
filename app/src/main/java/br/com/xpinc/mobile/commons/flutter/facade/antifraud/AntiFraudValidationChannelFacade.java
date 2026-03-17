package br.com.xpinc.mobile.commons.flutter.facade.antifraud;

import androidx.view.LifecycleObserver;
import br.com.xpinc.mobile.commons.flutter.facade.event.FacadeEventChannel;
import br.com.xpinc.mobile.facade.AntifraudValidationChannel;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/AntiFraudValidationChannelFacade;", "Lbr/com/xpinc/mobile/facade/AntifraudValidationChannel;", "Lbr/com/xpinc/mobile/commons/flutter/facade/event/FacadeEventChannel;", "Landroidx/lifecycle/LifecycleObserver;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AntiFraudValidationChannelFacade extends AntifraudValidationChannel, FacadeEventChannel, LifecycleObserver {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        public static String getChannelName(AntiFraudValidationChannelFacade antiFraudValidationChannelFacade) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 21;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String channelName = AntifraudValidationChannel.DefaultImpls.getChannelName(antiFraudValidationChannelFacade);
            int i4 = IsEnabledMessageCompanion + 55;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return channelName;
        }

        public static String getEventChannelName(AntiFraudValidationChannelFacade antiFraudValidationChannelFacade) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 59;
            IsEnabledMessageCompanion = i2 % 128;
            AntiFraudValidationChannelFacade antiFraudValidationChannelFacade2 = antiFraudValidationChannelFacade;
            if (i2 % 2 == 0) {
                return AntifraudValidationChannel.DefaultImpls.getEventChannelName(antiFraudValidationChannelFacade2);
            }
            AntifraudValidationChannel.DefaultImpls.getEventChannelName(antiFraudValidationChannelFacade2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
