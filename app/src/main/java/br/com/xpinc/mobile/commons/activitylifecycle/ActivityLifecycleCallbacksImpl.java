package br.com.xpinc.mobile.commons.activitylifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B0\b\u0017\u0012%\u0010\u0007\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00040\u0005¢\u0006\u0002\b\u00060\u0002¢\u0006\u0004\b\b\u0010\tB\u0017\b\u0016\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\b\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0011J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/mobile/commons/activitylifecycle/ActivityLifecycleCallbacksImpl;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "", "Ljava/lang/Class;", "Lbr/com/xpinc/mobile/commons/activitylifecycle/ActivityLifecycleListener;", "Ljavax/inject/Provider;", "Lkotlin/jvm/JvmSuppressWildcards;", "p0", "<init>", "(Ljava/util/Map;)V", "", "(Ljava/util/List;)V", "Landroid/app/Activity;", "Landroid/os/Bundle;", "p1", "", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "onActivityDestroyed", "ColorUtils", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ActivityLifecycleCallbacksImpl implements Application.ActivityLifecycleCallbacks {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<ActivityLifecycleListener> ColorUtils;

    /* JADX WARN: Multi-variable type inference failed */
    private ActivityLifecycleCallbacksImpl(List<? extends ActivityLifecycleListener> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtils = list;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        for (ActivityLifecycleListener activityLifecycleListener : this.ColorUtils) {
            int i4 = ColorUtilsCompanion + 53;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            String localClassName = p0.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName, "");
            activityLifecycleListener.IsEnabledMessageCompanion(localClassName);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        for (ActivityLifecycleListener activityLifecycleListener : this.ColorUtils) {
            String localClassName = p0.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName, "");
            activityLifecycleListener.WakelockPlusApiCompanion(localClassName);
            int i4 = IsEnabledMessageCompanion + 79;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Iterator<T> it = this.ColorUtils.iterator();
        int i2 = ColorUtilsCompanion + 95;
        while (true) {
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (!it.hasNext()) {
                return;
            }
            ActivityLifecycleListener activityLifecycleListener = (ActivityLifecycleListener) it.next();
            String localClassName = p0.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName, "");
            activityLifecycleListener.ColorUtilsCompanion(localClassName);
            i2 = ColorUtilsCompanion + 77;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Iterator<T> it = this.ColorUtils.iterator();
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        while (!(!it.hasNext())) {
            int i4 = ColorUtilsCompanion + 7;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                ActivityLifecycleListener activityLifecycleListener = (ActivityLifecycleListener) it.next();
                String localClassName = p0.getLocalClassName();
                Intrinsics.checkNotNullExpressionValue(localClassName, "");
                activityLifecycleListener.ColorUtils(localClassName);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            ActivityLifecycleListener activityLifecycleListener2 = (ActivityLifecycleListener) it.next();
            String localClassName2 = p0.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName2, "");
            activityLifecycleListener2.ColorUtils(localClassName2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity p0) {
        Iterator it;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            it = this.ColorUtils.iterator();
            int i3 = 42 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            it = this.ColorUtils.iterator();
        }
        while (it.hasNext()) {
            ActivityLifecycleListener activityLifecycleListener = (ActivityLifecycleListener) it.next();
            String localClassName = p0.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName, "");
            activityLifecycleListener.Messages_gKt(localClassName);
            int i4 = ColorUtilsCompanion + 21;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        for (ActivityLifecycleListener activityLifecycleListener : this.ColorUtils) {
            String localClassName = p0.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName, "");
            activityLifecycleListener.FlutterError(localClassName);
        }
        int i4 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Iterator<T> it = this.ColorUtils.iterator();
        while (it.hasNext()) {
            int i4 = IsEnabledMessageCompanion + 91;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                ActivityLifecycleListener activityLifecycleListener = (ActivityLifecycleListener) it.next();
                String localClassName = p0.getLocalClassName();
                Intrinsics.checkNotNullExpressionValue(localClassName, "");
                activityLifecycleListener.IsEnabledMessage(localClassName);
                int i5 = 49 / 0;
            } else {
                ActivityLifecycleListener activityLifecycleListener2 = (ActivityLifecycleListener) it.next();
                String localClassName2 = p0.getLocalClassName();
                Intrinsics.checkNotNullExpressionValue(localClassName2, "");
                activityLifecycleListener2.IsEnabledMessage(localClassName2);
            }
        }
    }

    @Inject
    public ActivityLifecycleCallbacksImpl(Map<Class<? extends ActivityLifecycleListener>, Provider<ActivityLifecycleListener>> map) {
        Intrinsics.checkNotNullParameter(map, "");
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<Class<? extends ActivityLifecycleListener>, Provider<ActivityLifecycleListener>>> it = map.entrySet().iterator();
        int i = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
        int i3 = 2 % 2;
        while (it.hasNext()) {
            int i4 = IsEnabledMessageCompanion + 39;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            arrayList.add(it.next().getValue().get());
            int i6 = IsEnabledMessageCompanion + 101;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        this(arrayList);
    }
}
