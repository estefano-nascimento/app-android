package br.com.xpinc.mobile.commons.flutter.channel;

import io.flutter.embedding.engine.FlutterEngine;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;", "", "Lio/flutter/embedding/engine/FlutterEngine;", "flutterEngine", "", "registerMethodChannels", "(Lio/flutter/embedding/engine/FlutterEngine;)V", "registerEventChannels"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FlutterChannelConfigurationManager {
    void registerEventChannels(FlutterEngine flutterEngine);

    void registerMethodChannels(FlutterEngine flutterEngine);
}
