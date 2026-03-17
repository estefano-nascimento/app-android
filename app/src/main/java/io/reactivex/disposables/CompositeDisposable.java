package io.reactivex.disposables;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableContainer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.OpenHashSet;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CompositeDisposable implements Disposable, DisposableContainer {
    volatile boolean ColorUtilsCompanion;
    OpenHashSet<Disposable> IsEnabledMessage;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (this.ColorUtilsCompanion) {
            return;
        }
        synchronized (this) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            OpenHashSet<Disposable> openHashSet = this.IsEnabledMessage;
            this.IsEnabledMessage = null;
            IsEnabledMessage(openHashSet);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [T[], java.lang.Object[]] */
    @Override // io.reactivex.internal.disposables.DisposableContainer
    public final boolean ColorUtilsCompanion(Disposable disposable) {
        Disposable disposable2;
        Disposable disposable3;
        ObjectHelper.ColorUtils(disposable, "disposable is null");
        if (!this.ColorUtilsCompanion) {
            synchronized (this) {
                if (!this.ColorUtilsCompanion) {
                    OpenHashSet<Disposable> openHashSet = this.IsEnabledMessage;
                    if (openHashSet == null) {
                        openHashSet = new OpenHashSet<>();
                        this.IsEnabledMessage = openHashSet;
                    }
                    Disposable[] disposableArr = openHashSet.IsEnabledMessageCompanion;
                    int i = openHashSet.IsEnabledMessage;
                    int iColorUtils = OpenHashSet.ColorUtils(disposable.hashCode()) & i;
                    Disposable disposable4 = disposableArr[iColorUtils];
                    if (disposable4 != null) {
                        if (!disposable4.equals(disposable)) {
                            do {
                                iColorUtils = (iColorUtils + 1) & i;
                                disposable3 = disposableArr[iColorUtils];
                                if (disposable3 == null) {
                                }
                            } while (!disposable3.equals(disposable));
                        }
                        return true;
                    }
                    disposableArr[iColorUtils] = disposable;
                    int i2 = openHashSet.FlutterError + 1;
                    openHashSet.FlutterError = i2;
                    if (i2 >= openHashSet.ColorUtilsCompanion) {
                        Disposable[] disposableArr2 = openHashSet.IsEnabledMessageCompanion;
                        int length = disposableArr2.length;
                        int i3 = length << 1;
                        int i4 = i3 - 1;
                        Object[] objArr = new Object[i3];
                        for (int i5 = openHashSet.FlutterError; i5 != 0; i5--) {
                            do {
                                length--;
                                disposable2 = disposableArr2[length];
                            } while (disposable2 == null);
                            int iColorUtils2 = OpenHashSet.ColorUtils(disposable2.hashCode()) & i4;
                            if (objArr[iColorUtils2] != 0) {
                                do {
                                    iColorUtils2 = (iColorUtils2 + 1) & i4;
                                } while (objArr[iColorUtils2] != 0);
                            }
                            objArr[iColorUtils2] = disposableArr2[length];
                        }
                        openHashSet.IsEnabledMessage = i4;
                        openHashSet.ColorUtilsCompanion = (int) (i3 * openHashSet.ColorUtils);
                        openHashSet.IsEnabledMessageCompanion = objArr;
                    }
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
        Disposable[] disposableArr;
        int i;
        int iColorUtils;
        Disposable disposable2;
        Disposable disposable3;
        boolean zColorUtilsCompanion;
        ObjectHelper.ColorUtils(disposable, "disposables is null");
        if (this.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            if (this.ColorUtilsCompanion) {
                return false;
            }
            OpenHashSet<Disposable> openHashSet = this.IsEnabledMessage;
            if (openHashSet != null && (disposable2 = (disposableArr = openHashSet.IsEnabledMessageCompanion)[(iColorUtils = OpenHashSet.ColorUtils(disposable.hashCode()) & (i = openHashSet.IsEnabledMessage))]) != null) {
                if (disposable2.equals(disposable)) {
                    zColorUtilsCompanion = openHashSet.ColorUtilsCompanion(iColorUtils, disposableArr, i);
                } else {
                    do {
                        iColorUtils = (iColorUtils + 1) & i;
                        disposable3 = disposableArr[iColorUtils];
                        if (disposable3 == null) {
                            break;
                        }
                    } while (!disposable3.equals(disposable));
                    zColorUtilsCompanion = openHashSet.ColorUtilsCompanion(iColorUtils, disposableArr, i);
                }
                if (zColorUtilsCompanion) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void ColorUtilsCompanion() {
        if (this.ColorUtilsCompanion) {
            return;
        }
        synchronized (this) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            OpenHashSet<Disposable> openHashSet = this.IsEnabledMessage;
            this.IsEnabledMessage = null;
            IsEnabledMessage(openHashSet);
        }
    }

    public final int IsEnabledMessageCompanion() {
        if (this.ColorUtilsCompanion) {
            return 0;
        }
        synchronized (this) {
            if (this.ColorUtilsCompanion) {
                return 0;
            }
            OpenHashSet<Disposable> openHashSet = this.IsEnabledMessage;
            return openHashSet != null ? openHashSet.FlutterError : 0;
        }
    }

    private static void IsEnabledMessage(OpenHashSet<Disposable> openHashSet) {
        if (openHashSet == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Disposable disposable : openHashSet.IsEnabledMessageCompanion) {
            if (disposable instanceof Disposable) {
                try {
                    disposable.dispose();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() == 1) {
                throw ExceptionHelper.ColorUtilsCompanion((Throwable) arrayList.get(0));
            }
            throw new CompositeException(arrayList);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.ColorUtilsCompanion;
    }
}
