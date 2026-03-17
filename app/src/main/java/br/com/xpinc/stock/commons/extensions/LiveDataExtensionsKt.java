package br.com.xpinc.stock.commons.extensions;

import androidx.view.MutableLiveData;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a5\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u00022\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\t\u001a$\u0010\n\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e¨\u0006\u000f"}, d2 = {"postValueWithDelay", "Lio/reactivex/disposables/Disposable;", "T", "Landroidx/lifecycle/MutableLiveData;", "item", "delay", "", "scheduler", "Lio/reactivex/Scheduler;", "(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;JLio/reactivex/Scheduler;)Lio/reactivex/disposables/Disposable;", "observeForTesting", "", "Landroidx/lifecycle/LiveData;", "block", "Lkotlin/Function0;", "commons_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LiveDataExtensionsKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static /* synthetic */ Disposable ColorUtils(MutableLiveData mutableLiveData, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(mutableLiveData, obj, 1000L, Schedulers.ColorUtilsCompanion());
        }
        IsEnabledMessage(mutableLiveData, obj, 1000L, Schedulers.ColorUtilsCompanion());
        throw null;
    }

    private static <T> Disposable IsEnabledMessage(final MutableLiveData<T> mutableLiveData, final T t, long j, Scheduler scheduler) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Disposable disposableIsEnabledMessageCompanion = KotlinExtensionsKt.IsEnabledMessageCompanion(mutableLiveData, 1000L, scheduler, new Function0() { // from class: br.com.xpinc.stock.commons.extensions.LiveDataExtensionsKt$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 85;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                MutableLiveData mutableLiveData2 = mutableLiveData;
                if (i4 == 0) {
                    return LiveDataExtensionsKt.IsEnabledMessage(mutableLiveData2, t);
                }
                LiveDataExtensionsKt.IsEnabledMessage(mutableLiveData2, t);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 38 / 0;
        }
        return disposableIsEnabledMessageCompanion;
    }

    private static final Unit FlutterError(MutableLiveData mutableLiveData, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(obj);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(MutableLiveData mutableLiveData, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(mutableLiveData, obj);
        int i4 = FlutterError + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }
}
