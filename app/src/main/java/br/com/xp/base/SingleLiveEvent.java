package br.com.xp.base;

import androidx.view.LifecycleOwner;
import androidx.view.MutableLiveData;
import androidx.view.Observer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xp/base/SingleLiveEvent;", "T", "Landroidx/lifecycle/MutableLiveData;", "<init>", "()V", "Landroidx/lifecycle/LifecycleOwner;", "p0", "Landroidx/lifecycle/Observer;", "p1", "", "observe", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V", "setValue", "(Ljava/lang/Object;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "ColorUtilsCompanion", "Ljava/util/concurrent/atomic/AtomicBoolean;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SingleLiveEvent<T> extends MutableLiveData<T> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AtomicBoolean IsEnabledMessageCompanion = new AtomicBoolean(false);

    @Override // androidx.view.LiveData
    public final void observe(LifecycleOwner p0, final Observer<? super T> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        hasActiveObservers();
        super.observe(p0, new Observer() { // from class: br.com.xp.base.SingleLiveEvent$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 79;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SingleLiveEvent.m76$r8$lambda$BXJ8lRuJp2IjuNNQuouuNmAXFA(this.IsEnabledMessage, p1, obj);
                int i5 = FlutterError + 63;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessageCompanion(SingleLiveEvent singleLiveEvent, Observer observer, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(singleLiveEvent, "");
        Intrinsics.checkNotNullParameter(observer, "");
        if (singleLiveEvent.IsEnabledMessageCompanion.compareAndSet(true, false)) {
            int i4 = ColorUtils + 75;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            observer.onChanged(obj);
            if (i5 != 0) {
                int i6 = 18 / 0;
            }
            int i7 = FlutterError + 79;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    @Override // androidx.view.MutableLiveData, androidx.view.LiveData
    public final void setValue(T p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        (i2 % 2 != 0 ? this.IsEnabledMessageCompanion : this.IsEnabledMessageCompanion).set(true);
        super.setValue(p0);
        int i3 = FlutterError + 113;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$BXJ8lRuJp2Ij-uNNQuouuNmAXFA, reason: not valid java name */
    public static /* synthetic */ void m76$r8$lambda$BXJ8lRuJp2IjuNNQuouuNmAXFA(SingleLiveEvent singleLiveEvent, Observer observer, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(singleLiveEvent, observer, obj);
        int i4 = ColorUtils + 99;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
