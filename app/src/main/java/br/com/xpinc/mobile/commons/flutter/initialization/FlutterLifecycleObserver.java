package br.com.xpinc.mobile.commons.flutter.initialization;

import android.app.Application;
import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.OnLifecycleEvent;
import br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager;
import br.com.xpinc.mobile.commons.flutter.configuration.FlutterEngineConfigurationsManagerImpl;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/initialization/FlutterLifecycleObserver;", "Landroidx/lifecycle/LifecycleObserver;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;", "channelConfigurationManager", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "<init>", "(Landroid/app/Application;Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "onCreateApp", "()V", "onDestroyApp", "Landroid/app/Application;", "Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlutterLifecycleObserver implements LifecycleObserver {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Application application;
    private final FlutterChannelConfigurationManager channelConfigurationManager;
    private final IReporter reporter;

    @Inject
    public FlutterLifecycleObserver(Application application, FlutterChannelConfigurationManager flutterChannelConfigurationManager, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(application, "");
        Intrinsics.checkNotNullParameter(flutterChannelConfigurationManager, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.application = application;
        this.channelConfigurationManager = flutterChannelConfigurationManager;
        this.reporter = iReporter;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreateApp() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterEngineManager flutterEngineManager = FlutterEngineManager.INSTANCE;
        flutterEngineManager.setupEngineGroup(this.application);
        flutterEngineManager.getCachedEngine(this.application, this.channelConfigurationManager, FlutterEngineConfigurationsManagerImpl.DEFAULT_ENGINE_ID);
        int i4 = FlutterError + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 / 0;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroyApp() {
        int i = 2 % 2;
        FlutterEngineManager flutterEngineManager = FlutterEngineManager.INSTANCE;
        flutterEngineManager.destroy(FlutterEngineConfigurationsManagerImpl.DEFAULT_ENGINE_ID, new FlutterLifecycleObserver$onDestroyApp$1$1(this.reporter));
        flutterEngineManager.clean(new FlutterLifecycleObserver$onDestroyApp$1$2(this.reporter));
        int i2 = FlutterError + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }
}
