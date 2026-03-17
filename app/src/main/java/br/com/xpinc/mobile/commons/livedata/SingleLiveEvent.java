package br.com.xpinc.mobile.commons.livedata;

import androidx.view.LifecycleOwner;
import androidx.view.MutableLiveData;
import androidx.view.Observer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "T", "Landroidx/lifecycle/MutableLiveData;", "<init>", "()V", "Landroidx/lifecycle/LifecycleOwner;", "p0", "Landroidx/lifecycle/Observer;", "p1", "", "observe", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V", "setValue", "(Ljava/lang/Object;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "IsEnabledMessage", "Ljava/util/concurrent/atomic/AtomicBoolean;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SingleLiveEvent<T> extends MutableLiveData<T> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AtomicBoolean ColorUtils = new AtomicBoolean(false);

    @Override // androidx.view.LiveData
    public final void observe(LifecycleOwner p0, final Observer<? super T> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        super.observe(p0, new Observer() { // from class: br.com.xpinc.mobile.commons.livedata.SingleLiveEvent$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 65;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    SingleLiveEvent.ColorUtilsCompanion(this.ColorUtils, p1, obj);
                    obj2.hashCode();
                    throw null;
                }
                SingleLiveEvent.ColorUtilsCompanion(this.ColorUtils, p1, obj);
                int i4 = IsEnabledMessage + 103;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        });
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(SingleLiveEvent singleLiveEvent, Observer observer, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(singleLiveEvent, "");
            Intrinsics.checkNotNullParameter(observer, "");
            if (!singleLiveEvent.ColorUtils.compareAndSet(false, false)) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(singleLiveEvent, "");
            Intrinsics.checkNotNullParameter(observer, "");
            if (!singleLiveEvent.ColorUtils.compareAndSet(true, false)) {
                return;
            }
        }
        int i3 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        observer.onChanged(obj);
        if (i4 != 0) {
            throw null;
        }
    }

    @Override // androidx.view.MutableLiveData, androidx.view.LiveData
    public final void setValue(T p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        (i2 % 2 != 0 ? this.ColorUtils : this.ColorUtils).set(true);
        super.setValue(p0);
        int i3 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(SingleLiveEvent singleLiveEvent, Observer observer, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(singleLiveEvent, observer, obj);
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
        int i5 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }
}
