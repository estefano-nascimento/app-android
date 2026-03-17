package io.reactivex.disposables;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;

/* JADX INFO: loaded from: classes5.dex */
public final class Disposables {
    private Disposables() {
        throw new IllegalStateException("No instances!");
    }

    public static Disposable IsEnabledMessageCompanion(Runnable runnable) {
        ObjectHelper.ColorUtils(runnable, "run is null");
        return new RunnableDisposable(runnable);
    }

    public static Disposable IsEnabledMessageCompanion() {
        Runnable runnable = Functions.ToggleMessage;
        ObjectHelper.ColorUtils(runnable, "run is null");
        return new RunnableDisposable(runnable);
    }

    public static Disposable ColorUtilsCompanion() {
        return EmptyDisposable.INSTANCE;
    }
}
