package br.com.xp.shared.legacy.extensions;

import androidx.view.MutableLiveData;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a7\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t"}, d2 = {"T", "Landroidx/lifecycle/MutableLiveData;", "p0", "", "p1", "Lio/reactivex/Scheduler;", "p2", "Lio/reactivex/disposables/Disposable;", "FlutterError", "(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;JLio/reactivex/Scheduler;)Lio/reactivex/disposables/Disposable;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LiveDataExtensionsKt {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static /* synthetic */ Disposable FlutterError$default(MutableLiveData mutableLiveData, Object obj, long j, Scheduler scheduler, int i, Object obj2) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0 ? (i & 4) != 0 : (i & 2) != 0) {
            scheduler = Schedulers.ColorUtilsCompanion();
            int i4 = IsEnabledMessageCompanion + 1;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        return FlutterError(mutableLiveData, obj, j, scheduler);
    }

    private static <T> Disposable FlutterError(final MutableLiveData<T> mutableLiveData, final T t, long j, Scheduler scheduler) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Disposable disposableColorUtilsCompanion = KotlinExtensionsKt.ColorUtilsCompanion(mutableLiveData, j, scheduler, new Function0() { // from class: br.com.xp.shared.legacy.extensions.LiveDataExtensionsKt$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$WNeXoThkfiNvd9cCE3SZiDDC2OU = LiveDataExtensionsKt.$r8$lambda$WNeXoThkfiNvd9cCE3SZiDDC2OU(mutableLiveData, t);
                int i5 = IsEnabledMessageCompanion + 83;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$WNeXoThkfiNvd9cCE3SZiDDC2OU;
            }
        });
        int i2 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return disposableColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(MutableLiveData mutableLiveData, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        mutableLiveData.setValue(obj);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit $r8$lambda$WNeXoThkfiNvd9cCE3SZiDDC2OU(MutableLiveData mutableLiveData, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(mutableLiveData, obj);
        int i4 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return unitIsEnabledMessage;
    }
}
