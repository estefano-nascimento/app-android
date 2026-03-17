package br.com.xpinc.mobile.commons.lifecycle;

import androidx.view.LifecycleObserver;
import androidx.view.ProcessLifecycleOwner;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B0\b\u0007\u0012%\u0010\u0007\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00040\u0005¢\u0006\u0002\b\u00060\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR3\u0010\u000f\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00040\u0005¢\u0006\u0002\b\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/lifecycle/ApplicationLifecycleObserverImpl;", "Lbr/com/xpinc/mobile/commons/lifecycle/ApplicationLifecycleObserver;", "", "Ljava/lang/Class;", "Landroidx/lifecycle/LifecycleObserver;", "Ljavax/inject/Provider;", "Lkotlin/jvm/JvmSuppressWildcards;", "p0", "<init>", "(Ljava/util/Map;)V", "", "ColorUtils", "()V", "IsEnabledMessageCompanion", "Ljava/util/Map;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ApplicationLifecycleObserverImpl implements ApplicationLifecycleObserver {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Map<Class<? extends LifecycleObserver>, Provider<LifecycleObserver>> ColorUtilsCompanion;

    @Inject
    public ApplicationLifecycleObserverImpl(Map<Class<? extends LifecycleObserver>, Provider<LifecycleObserver>> map) {
        Intrinsics.checkNotNullParameter(map, "");
        this.ColorUtilsCompanion = map;
    }

    @Override // br.com.xpinc.mobile.commons.lifecycle.ApplicationLifecycleObserver
    public final void ColorUtils() {
        Iterator<Map.Entry<Class<? extends LifecycleObserver>, Provider<LifecycleObserver>>> it;
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            it = this.ColorUtilsCompanion.entrySet().iterator();
            int i3 = 93 / 0;
        } else {
            it = this.ColorUtilsCompanion.entrySet().iterator();
        }
        while (!(!it.hasNext())) {
            int i4 = FlutterError + 57;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                ProcessLifecycleOwner.get().getLifecycle().addObserver(it.next().getValue().get());
                throw null;
            }
            ProcessLifecycleOwner.get().getLifecycle().addObserver(it.next().getValue().get());
        }
        int i5 = FlutterError + 23;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }
}
