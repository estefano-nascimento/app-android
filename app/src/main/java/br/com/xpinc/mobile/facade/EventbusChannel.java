package br.com.xpinc.mobile.facade;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00032\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bH&¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/facade/EventbusChannel;", "Lbr/com/xpinc/mobile/facade/BaseChannel;", "Lbr/com/xpinc/mobile/facade/BaseEventChannel;", "", "getChannelName", "()Ljava/lang/String;", "getEventChannelName", "event", "", "", "value", "", "sendEvent", "(Ljava/lang/String;Ljava/util/Map;)V"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface EventbusChannel extends BaseChannel, BaseEventChannel {
    @Override // br.com.xpinc.mobile.facade.BaseChannel
    String getChannelName();

    String getEventChannelName();

    void sendEvent(String event, Map<String, ? extends Object> value);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 1;
        private static int FlutterError;

        public static String getEventChannelName(EventbusChannel eventbusChannel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 83;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return "xpinc.flutter.facade/eventbusListener";
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static String getChannelName(EventbusChannel eventbusChannel) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 63;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 113;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return "xpinc.flutter.facade/eventbus";
        }
    }
}
