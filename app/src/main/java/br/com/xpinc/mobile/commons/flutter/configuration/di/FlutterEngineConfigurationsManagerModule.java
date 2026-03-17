package br.com.xpinc.mobile.commons.flutter.configuration.di;

import br.com.xpinc.mobile.commons.flutter.configuration.FlutterEngineConfigurationsManager;
import br.com.xpinc.mobile.commons.flutter.configuration.FlutterEngineConfigurationsManagerImpl;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/configuration/di/FlutterEngineConfigurationsManagerModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/flutter/configuration/FlutterEngineConfigurationsManagerImpl;", "engineIDManagerImpl", "Lbr/com/xpinc/mobile/commons/flutter/configuration/FlutterEngineConfigurationsManager;", "bindsFlutterEngineConfigurationsManagerProvider", "(Lbr/com/xpinc/mobile/commons/flutter/configuration/FlutterEngineConfigurationsManagerImpl;)Lbr/com/xpinc/mobile/commons/flutter/configuration/FlutterEngineConfigurationsManager;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class FlutterEngineConfigurationsManagerModule {
    @Binds
    public abstract FlutterEngineConfigurationsManager bindsFlutterEngineConfigurationsManagerProvider(FlutterEngineConfigurationsManagerImpl engineIDManagerImpl);
}
