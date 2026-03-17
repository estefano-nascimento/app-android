package io.reactivex.internal.util;

import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes11.dex */
public final class ConnectConsumer implements Consumer<Disposable> {
    public Disposable ColorUtilsCompanion;

    @Override // io.reactivex.functions.Consumer
    public final /* bridge */ /* synthetic */ void accept(Disposable disposable) throws Exception {
        this.ColorUtilsCompanion = disposable;
    }
}
