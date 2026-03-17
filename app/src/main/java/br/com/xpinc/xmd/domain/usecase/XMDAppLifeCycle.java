package br.com.xpinc.xmd.domain.usecase;

import androidx.view.DefaultLifecycleObserver;
import androidx.view.LifecycleOwner;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import x.k;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/xmd/domain/usecase/XMDAppLifeCycle;", "Landroidx/lifecycle/DefaultLifecycleObserver;"}, k = 1, mv = {1, 7, 1})
final class XMDAppLifeCycle implements DefaultLifecycleObserver {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    public final List<k> ColorUtilsCompanion;

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        if (i3 == 0) {
            this.ColorUtilsCompanion.iterator();
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        for (k kVar : this.ColorUtilsCompanion) {
            int i6 = FlutterError + 97;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            try {
                Result.Companion companion = Result.INSTANCE;
                kVar.ColorUtilsCompanion();
                Result.m1872constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m1872constructorimpl(ResultKt.createFailure(th));
            }
        }
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        int i8 = ColorUtils + 51;
        FlutterError = i8 % 128;
        if (i8 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        Iterator<T> it = this.ColorUtilsCompanion.iterator();
        while (it.hasNext()) {
            int i4 = ColorUtils + 117;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                k kVar = (k) it.next();
                Result.Companion companion = Result.INSTANCE;
                kVar.IsEnabledMessage();
                Result.m1872constructorimpl(Unit.INSTANCE);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            k kVar2 = (k) it.next();
            try {
                Result.Companion companion2 = Result.INSTANCE;
                kVar2.IsEnabledMessage();
                Result.m1872constructorimpl(Unit.INSTANCE);
                int i5 = FlutterError + 113;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m1872constructorimpl(ResultKt.createFailure(th));
            }
            Result.Companion companion32 = Result.INSTANCE;
            Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        int i7 = ColorUtils + 57;
        FlutterError = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 9 / 0;
        }
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtils + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        int i4 = FlutterError + 125;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        if (i3 == 0) {
            int i4 = 74 / 0;
        }
        int i5 = FlutterError + 49;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        Iterator<T> it = this.ColorUtilsCompanion.iterator();
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = FlutterError + 69;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                k kVar = (k) it.next();
                Result.Companion companion = Result.INSTANCE;
                kVar.FlutterError();
                Result.m1872constructorimpl(Unit.INSTANCE);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            k kVar2 = (k) it.next();
            try {
                Result.Companion companion2 = Result.INSTANCE;
                kVar2.FlutterError();
                Result.m1872constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m1872constructorimpl(ResultKt.createFailure(th));
            }
            Result.Companion companion32 = Result.INSTANCE;
            Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public XMDAppLifeCycle(List<? extends k> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtilsCompanion = list;
    }
}
