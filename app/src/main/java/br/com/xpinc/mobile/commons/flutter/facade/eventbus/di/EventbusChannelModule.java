package br.com.xpinc.mobile.commons.flutter.facade.eventbus.di;

import androidx.view.LifecycleObserver;
import br.com.xpinc.mobile.commons.flutter.facade.di.FlutterChannelKey;
import br.com.xpinc.mobile.commons.flutter.facade.di.FlutterEventChannelKey;
import br.com.xpinc.mobile.commons.flutter.facade.eventbus.EventbusChannelFacade;
import br.com.xpinc.mobile.commons.flutter.facade.eventbus.EventbusChannelImpl;
import br.com.xpinc.mobile.commons.lifecycle.di.LifecycleObserverKey;
import br.com.xpinc.mobile.facade.BaseChannel;
import br.com.xpinc.mobile.facade.BaseEventChannel;
import com.appsflyer.AppsFlyerProperties;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/eventbus/di/EventbusChannelModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/flutter/facade/eventbus/EventbusChannelImpl;", AppsFlyerProperties.CHANNEL, "Lbr/com/xpinc/mobile/facade/BaseEventChannel;", "bindsEventbusEventChannel", "(Lbr/com/xpinc/mobile/commons/flutter/facade/eventbus/EventbusChannelImpl;)Lbr/com/xpinc/mobile/facade/BaseEventChannel;", "Lbr/com/xpinc/mobile/facade/BaseChannel;", "bindsEventbusChannel", "(Lbr/com/xpinc/mobile/commons/flutter/facade/eventbus/EventbusChannelImpl;)Lbr/com/xpinc/mobile/facade/BaseChannel;", "Landroidx/lifecycle/LifecycleObserver;", "bindsEventbusLifecycle", "(Lbr/com/xpinc/mobile/commons/flutter/facade/eventbus/EventbusChannelImpl;)Landroidx/lifecycle/LifecycleObserver;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class EventbusChannelModule {
    @FlutterChannelKey(EventbusChannelFacade.class)
    @Binds
    @IntoMap
    public abstract BaseChannel bindsEventbusChannel(EventbusChannelImpl channel);

    @FlutterEventChannelKey(EventbusChannelFacade.class)
    @Binds
    @IntoMap
    public abstract BaseEventChannel bindsEventbusEventChannel(EventbusChannelImpl channel);

    @LifecycleObserverKey
    @Binds
    @IntoMap
    public abstract LifecycleObserver bindsEventbusLifecycle(EventbusChannelImpl channel);
}
