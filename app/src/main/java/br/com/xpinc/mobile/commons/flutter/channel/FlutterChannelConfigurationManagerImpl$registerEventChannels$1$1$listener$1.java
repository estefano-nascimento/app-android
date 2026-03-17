package br.com.xpinc.mobile.commons.flutter.channel;

import br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManagerImpl;
import io.flutter.plugin.common.EventChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1;", "Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManagerImpl$EventListener;", "", "event", "Lio/flutter/plugin/common/EventChannel$EventSink;", "sink", "", "onEvent", "(Ljava/lang/Object;Lio/flutter/plugin/common/EventChannel$EventSink;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1 implements FlutterChannelConfigurationManagerImpl.EventListener {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    FlutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1() {
    }

    @Override // br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManagerImpl.EventListener
    public final void onEvent(Object event, EventChannel.EventSink sink) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(event, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(event, "");
        if (sink != null) {
            int i3 = ColorUtils + 81;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            sink.success(event);
            if (i4 != 0) {
                int i5 = 83 / 0;
            }
        }
        int i6 = IsEnabledMessageCompanion + 121;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
    }
}
