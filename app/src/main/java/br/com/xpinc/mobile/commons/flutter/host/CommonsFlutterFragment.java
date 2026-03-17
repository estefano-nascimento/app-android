package br.com.xpinc.mobile.commons.flutter.host;

import android.content.Context;
import br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager;
import br.com.xpinc.mobile.commons.flutter.initialization.FlutterEngineManager;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.android.AndroidInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.HasAndroidInjector;
import dagger.android.support.AndroidSupportInjection;
import io.flutter.embedding.android.FlutterFragment;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.MethodChannel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u001aR(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0 8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u0010\u0013\u001a\u00020\u00128'X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0014R\u0014\u00108\u001a\u0002058'X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010:\u001a\u0002058'X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u00107R\u0014\u0010<\u001a\u00020\u000f8'X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\u0011R\u001a\u0010=\u001a\u00020\u00158\u0017X\u0097\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/host/CommonsFlutterFragment;", "Lio/flutter/embedding/android/FlutterFragment;", "Ldagger/android/HasAndroidInjector;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "onDestroyView", "onDetach", "Lio/flutter/embedding/engine/FlutterEngine;", "provideFlutterEngine", "(Landroid/content/Context;)Lio/flutter/embedding/engine/FlutterEngine;", "Lio/flutter/embedding/android/RenderMode;", "getRenderMode", "()Lio/flutter/embedding/android/RenderMode;", "", "shouldAttachEngineToActivity", "()Z", "Lio/flutter/embedding/android/TransparencyMode;", "getTransparencyMode", "()Lio/flutter/embedding/android/TransparencyMode;", "flutterEngine", "configureFlutterEngine", "(Lio/flutter/embedding/engine/FlutterEngine;)V", "Ldagger/android/AndroidInjector;", "", "androidInjector", "()Ldagger/android/AndroidInjector;", "sendInitialRoute", "Ldagger/android/DispatchingAndroidInjector;", "Ldagger/android/DispatchingAndroidInjector;", "getAndroidInjector", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;", "flutterChannelConfigurationManager", "Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;", "getFlutterChannelConfigurationManager", "()Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;", "setFlutterChannelConfigurationManager", "(Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;)V", "getShouldAttachEngineToActivity", "", "getEngineId", "()Ljava/lang/String;", "engineId", "getXpInitialRoute", "xpInitialRoute", "getEngineRenderMode", "engineRenderMode", "transparency", "Lio/flutter/embedding/android/TransparencyMode;", "getTransparency"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CommonsFlutterFragment extends FlutterFragment implements HasAndroidInjector {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    @Inject
    public DispatchingAndroidInjector<Object> androidInjector;

    @Inject
    public FlutterChannelConfigurationManager flutterChannelConfigurationManager;

    @Inject
    public IReporter reporter;
    private final TransparencyMode transparency = getTransparencyMode();

    public abstract String getEngineId();

    public abstract RenderMode getEngineRenderMode();

    public abstract boolean getShouldAttachEngineToActivity();

    public abstract String getXpInitialRoute();

    public final DispatchingAndroidInjector<Object> getAndroidInjector() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 73;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 22 / 0;
        }
        return dispatchingAndroidInjector;
    }

    public final IReporter getReporter() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IReporter iReporter = this.reporter;
        if (iReporter != null) {
            return iReporter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = ColorUtilsCompanion + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final FlutterChannelConfigurationManager getFlutterChannelConfigurationManager() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        FlutterChannelConfigurationManager flutterChannelConfigurationManager = this.flutterChannelConfigurationManager;
        if (flutterChannelConfigurationManager != null) {
            return flutterChannelConfigurationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = ColorUtilsCompanion + 91;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // io.flutter.embedding.android.FlutterFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        AndroidSupportInjection.ColorUtilsCompanion(this);
        super.onAttach(context);
        int i4 = ColorUtilsCompanion + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // io.flutter.embedding.android.FlutterFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        try {
            super.onDestroyView();
            int i4 = ColorUtils + 117;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 44 / 0;
            }
        } catch (Exception unused) {
            IReporter reporter = getReporter();
            String engineId = getEngineId();
            StringBuilder sb = new StringBuilder("CommonsFlutterFragment - detachFromFlutterEngine on a null object - Custom Exception - ");
            sb.append(engineId);
            reporter.FlutterError(new RuntimeException(sb.toString()));
        }
    }

    /* JADX INFO: renamed from: br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment$onDetach$1 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 47;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            invoke2(th);
            Unit unit = Unit.INSTANCE;
            int i4 = ColorUtilsCompanion + 91;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return unit;
        }

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(Throwable th) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 117;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(th, "");
            ((IReporter) this.receiver).FlutterError(th);
            int i4 = IsEnabledMessageCompanion + 3;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 52 / 0;
            }
        }

        AnonymousClass1(Object obj) {
            super(1, obj, IReporter.class, "logErrorEvent", "logErrorEvent(Ljava/lang/Throwable;)V", 0);
        }
    }

    @Override // io.flutter.embedding.android.FlutterFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        int i = 2 % 2;
        FlutterEngineManager.INSTANCE.destroy(getEngineId(), new AnonymousClass1(getReporter()));
        super.onDetach();
        int i2 = ColorUtils + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // io.flutter.embedding.android.FlutterFragment, io.flutter.embedding.android.FlutterActivityAndFragmentDelegate.Host, io.flutter.embedding.android.FlutterEngineProvider
    public FlutterEngine provideFlutterEngine(Context context) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        FlutterEngine cachedEngine = FlutterEngineManager.INSTANCE.getCachedEngine(context, getFlutterChannelConfigurationManager(), getEngineId());
        int i4 = ColorUtilsCompanion + 25;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return cachedEngine;
    }

    @Override // io.flutter.embedding.android.FlutterFragment, io.flutter.embedding.android.FlutterActivityAndFragmentDelegate.Host
    public RenderMode getRenderMode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RenderMode engineRenderMode = getEngineRenderMode();
        int i4 = ColorUtils + 95;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return engineRenderMode;
        }
        throw null;
    }

    @Override // io.flutter.embedding.android.FlutterFragment, io.flutter.embedding.android.FlutterActivityAndFragmentDelegate.Host
    public boolean shouldAttachEngineToActivity() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return getShouldAttachEngineToActivity();
        }
        getShouldAttachEngineToActivity();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // io.flutter.embedding.android.FlutterFragment, io.flutter.embedding.android.FlutterActivityAndFragmentDelegate.Host
    public TransparencyMode getTransparencyMode() {
        TransparencyMode transparency;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            transparency = getTransparency();
            int i3 = 46 / 0;
        } else {
            transparency = getTransparency();
        }
        int i4 = ColorUtils + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return transparency;
        }
        throw null;
    }

    @Override // io.flutter.embedding.android.FlutterFragment, io.flutter.embedding.android.FlutterActivityAndFragmentDelegate.Host, io.flutter.embedding.android.FlutterEngineConfigurator
    public void configureFlutterEngine(FlutterEngine flutterEngine) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(flutterEngine, "");
            super.configureFlutterEngine(flutterEngine);
            getFlutterChannelConfigurationManager().registerMethodChannels(flutterEngine);
            getFlutterChannelConfigurationManager().registerEventChannels(flutterEngine);
            sendInitialRoute(flutterEngine);
            return;
        }
        Intrinsics.checkNotNullParameter(flutterEngine, "");
        super.configureFlutterEngine(flutterEngine);
        getFlutterChannelConfigurationManager().registerMethodChannels(flutterEngine);
        getFlutterChannelConfigurationManager().registerEventChannels(flutterEngine);
        sendInitialRoute(flutterEngine);
        throw null;
    }

    @Override // dagger.android.HasAndroidInjector
    public AndroidInjector<Object> androidInjector() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            getAndroidInjector();
            throw null;
        }
        DispatchingAndroidInjector<Object> androidInjector = getAndroidInjector();
        int i3 = ColorUtils + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return androidInjector;
    }

    private final void sendInitialRoute(FlutterEngine flutterEngine) {
        int i = 2 % 2;
        new MethodChannel(flutterEngine.getDartExecutor(), "xpinc/router").invokeMethod("navigateToPage", getXpInitialRoute());
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 98 / 0;
        }
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtils + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setFlutterChannelConfigurationManager(FlutterChannelConfigurationManager flutterChannelConfigurationManager) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterChannelConfigurationManager, "");
        this.flutterChannelConfigurationManager = flutterChannelConfigurationManager;
        int i4 = ColorUtils + 117;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 55 / 0;
        }
    }

    public final void setAndroidInjector(DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dispatchingAndroidInjector, "");
        this.androidInjector = dispatchingAndroidInjector;
        int i4 = ColorUtilsCompanion + 93;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public TransparencyMode getTransparency() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.transparency;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
