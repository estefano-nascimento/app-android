package x;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements Application.ActivityLifecycleCallbacks {
    public final List<f> ColorUtilsCompanion;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(bundle, "");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
        new b(activity.getClass());
        Iterator<T> it = this.ColorUtilsCompanion.iterator();
        while (it.hasNext()) {
            ((f) it.next()).IsEnabledMessageCompanion();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
    }

    public final /* synthetic */ class a extends FunctionReferenceImpl implements Function0<String> {
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return ((Class) this.receiver).getName();
        }

        public a(Class cls) {
            super(0, cls, Class.class, "getName", "getName()Ljava/lang/String;", 0);
        }
    }

    public final /* synthetic */ class b extends FunctionReferenceImpl implements Function0<String> {
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return ((Class) this.receiver).getName();
        }

        public b(Class cls) {
            super(0, cls, Class.class, "getName", "getName()Ljava/lang/String;", 0);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "");
        new a(activity.getClass());
        for (f fVar : this.ColorUtilsCompanion) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(List<? extends f> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtilsCompanion = list;
    }
}
