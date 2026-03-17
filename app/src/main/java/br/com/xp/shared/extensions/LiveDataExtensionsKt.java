package br.com.xp.shared.extensions;

import androidx.view.MutableLiveData;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a7\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t"}, d2 = {"T", "Landroidx/lifecycle/MutableLiveData;", "p0", "", "p1", "Lio/reactivex/Scheduler;", "p2", "Lio/reactivex/disposables/Disposable;", "ColorUtils", "(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;JLio/reactivex/Scheduler;)Lio/reactivex/disposables/Disposable;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LiveDataExtensionsKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public static /* synthetic */ Disposable ColorUtils$default(MutableLiveData mutableLiveData, Object obj, long j, Scheduler scheduler, int i, Object obj2) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 4) != 0) {
            int i6 = i3 + 115;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                Schedulers.ColorUtilsCompanion();
                throw null;
            }
            scheduler = Schedulers.ColorUtilsCompanion();
        }
        Disposable disposableColorUtils = ColorUtils(mutableLiveData, obj, j, scheduler);
        int i7 = ColorUtils + 1;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 99 / 0;
        }
        return disposableColorUtils;
    }

    private static <T> Disposable ColorUtils(final MutableLiveData<T> mutableLiveData, final T t, long j, Scheduler scheduler) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Disposable disposableIsEnabledMessage = KotlinExtensionsKt.IsEnabledMessage(mutableLiveData, j, scheduler, new Function0() { // from class: br.com.xp.shared.extensions.LiveDataExtensionsKt$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 21;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM411$r8$lambda$V2qXR1bphhFF81deYrBfA027s0 = LiveDataExtensionsKt.m411$r8$lambda$V2qXR1bphhFF81deYrBfA027s0(mutableLiveData, t);
                int i5 = ColorUtils + 51;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 41 / 0;
                }
                return unitM411$r8$lambda$V2qXR1bphhFF81deYrBfA027s0;
            }
        });
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return disposableIsEnabledMessage;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(MutableLiveData mutableLiveData, Object obj) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(mutableLiveData, "");
            mutableLiveData.setValue(obj);
            unit = Unit.INSTANCE;
            int i3 = 37 / 0;
        } else {
            Intrinsics.checkNotNullParameter(mutableLiveData, "");
            mutableLiveData.setValue(obj);
            unit = Unit.INSTANCE;
        }
        int i4 = ColorUtils + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$V2qXR1bphhFF-81deYrBfA027s0, reason: not valid java name */
    public static /* synthetic */ Unit m411$r8$lambda$V2qXR1bphhFF81deYrBfA027s0(MutableLiveData mutableLiveData, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(mutableLiveData, obj);
        int i4 = IsEnabledMessageCompanion + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}
