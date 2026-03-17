package br.com.xpinc.mobile.facialbiometrics.shared;

import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.OnLifecycleEvent;
import androidx.view.ViewModel;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u000b\u0010\u0004J\u001c\u0010\u000f\u001a\u00020\u0005*\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0011\u0010\u0004R\u001a\u0010\u0015\u001a\u00020\f8\u0005X\u0084\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/shared/BaseViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "<init>", "()V", "", "onCreate", "onStart", "onResume", "onPause", "onStop", "onDestroy", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/Disposable;", "p0", "ColorUtilsCompanion", "(Lio/reactivex/disposables/CompositeDisposable;Lio/reactivex/disposables/Disposable;)V", "onCleared", "Lio/reactivex/disposables/CompositeDisposable;", "_BOUNDARY", "()Lio/reactivex/disposables/CompositeDisposable;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseViewModel extends ViewModel implements LifecycleObserver {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CompositeDisposable IsEnabledMessageCompanion = new CompositeDisposable();

    public static void ColorUtilsCompanion(CompositeDisposable compositeDisposable, Disposable disposable) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(compositeDisposable, "");
        Intrinsics.checkNotNullParameter(disposable, "");
        compositeDisposable.ColorUtilsCompanion(disposable);
        int i4 = FlutterError + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.view.ViewModel
    public void onCleared() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCleared();
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        int i4 = FlutterError + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    protected final CompositeDisposable _BOUNDARY() {
        CompositeDisposable compositeDisposable;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            compositeDisposable = this.IsEnabledMessageCompanion;
            int i4 = 9 / 0;
        } else {
            compositeDisposable = this.IsEnabledMessageCompanion;
        }
        int i5 = i2 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return compositeDisposable;
    }
}
