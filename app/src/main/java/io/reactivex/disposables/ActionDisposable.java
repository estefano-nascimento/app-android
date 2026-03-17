package io.reactivex.disposables;

import io.reactivex.functions.Action;
import io.reactivex.internal.util.ExceptionHelper;

/* JADX INFO: loaded from: classes11.dex */
final class ActionDisposable extends ReferenceDisposable<Action> {
    @Override // io.reactivex.disposables.ReferenceDisposable
    protected final /* synthetic */ void IsEnabledMessage(Action action) {
        try {
            action.run();
        } catch (Throwable th) {
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
    }
}
