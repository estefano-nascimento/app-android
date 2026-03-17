package io.reactivex.internal.disposables;

import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ListCompositeDisposable implements Disposable, DisposableContainer {
    List<Disposable> ColorUtils;
    volatile boolean IsEnabledMessage;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (this.IsEnabledMessage) {
            return;
        }
        synchronized (this) {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            List<Disposable> list = this.ColorUtils;
            ArrayList arrayList = null;
            this.ColorUtils = null;
            if (list != null) {
                Iterator<Disposable> it = list.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().dispose();
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th);
                    }
                }
                if (arrayList != null) {
                    if (arrayList.size() == 1) {
                        throw ExceptionHelper.ColorUtilsCompanion((Throwable) arrayList.get(0));
                    }
                    throw new CompositeException(arrayList);
                }
            }
        }
    }

    @Override // io.reactivex.internal.disposables.DisposableContainer
    public final boolean ColorUtilsCompanion(Disposable disposable) {
        ObjectHelper.ColorUtils(disposable, "d is null");
        if (!this.IsEnabledMessage) {
            synchronized (this) {
                if (!this.IsEnabledMessage) {
                    List linkedList = this.ColorUtils;
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        this.ColorUtils = linkedList;
                    }
                    linkedList.add(disposable);
                    return true;
                }
            }
        }
        disposable.dispose();
        return false;
    }

    @Override // io.reactivex.internal.disposables.DisposableContainer
    public final boolean IsEnabledMessage(Disposable disposable) {
        if (!IsEnabledMessageCompanion(disposable)) {
            return false;
        }
        disposable.dispose();
        return true;
    }

    @Override // io.reactivex.internal.disposables.DisposableContainer
    public final boolean IsEnabledMessageCompanion(Disposable disposable) {
        ObjectHelper.ColorUtils(disposable, "Disposable item is null");
        if (this.IsEnabledMessage) {
            return false;
        }
        synchronized (this) {
            if (this.IsEnabledMessage) {
                return false;
            }
            List<Disposable> list = this.ColorUtils;
            if (list != null) {
                if (list.remove(disposable)) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.IsEnabledMessage;
    }
}
