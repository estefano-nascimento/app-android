package br.com.xpinc.mobile.commons.flutter.facade.eventbus;

import androidx.view.LifecycleObserver;
import br.com.xpinc.mobile.commons.flutter.facade.event.FacadeEventChannel;
import br.com.xpinc.mobile.facade.EventbusChannel;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/eventbus/EventbusChannelFacade;", "Lbr/com/xpinc/mobile/facade/EventbusChannel;", "Lbr/com/xpinc/mobile/commons/flutter/facade/event/FacadeEventChannel;", "Landroidx/lifecycle/LifecycleObserver;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface EventbusChannelFacade extends EventbusChannel, FacadeEventChannel, LifecycleObserver {

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        public static String getChannelName(EventbusChannelFacade eventbusChannelFacade) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 7;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String channelName = EventbusChannel.DefaultImpls.getChannelName(eventbusChannelFacade);
            int i4 = IsEnabledMessage + 1;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return channelName;
            }
            throw null;
        }

        public static String getEventChannelName(EventbusChannelFacade eventbusChannelFacade) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 99;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String eventChannelName = EventbusChannel.DefaultImpls.getEventChannelName(eventbusChannelFacade);
            if (i3 != 0) {
                int i4 = 2 / 0;
            }
            int i5 = IsEnabledMessage + 19;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return eventChannelName;
        }
    }
}
