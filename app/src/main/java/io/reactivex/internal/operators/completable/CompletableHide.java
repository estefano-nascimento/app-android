package io.reactivex.internal.operators.completable;

import android.content.Context;
import android.media.AudioManager;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes2.dex */
public final class CompletableHide extends Completable {
    public static int FlutterError;
    public static int IsEnabledMessageCompanion;
    final CompletableSource IsEnabledMessage;

    public CompletableHide(CompletableSource completableSource) {
        this.IsEnabledMessage = completableSource;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.IsEnabledMessage.subscribe(new HideCompletableObserver(completableObserver));
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class HideCompletableObserver implements CompletableObserver, Disposable {
        final CompletableObserver IsEnabledMessage;
        Disposable IsEnabledMessageCompanion;

        HideCompletableObserver(CompletableObserver completableObserver) {
            this.IsEnabledMessage = completableObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessageCompanion.dispose();
            this.IsEnabledMessageCompanion = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion.isDisposed();
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessageCompanion, disposable)) {
                this.IsEnabledMessageCompanion = disposable;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessage.onError(th);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            this.IsEnabledMessage.onComplete();
        }
    }

    public static int ColorUtils() {
        int i = IsEnabledMessageCompanion;
        int i2 = i % 8373895;
        IsEnabledMessageCompanion = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int streamVolume = ((AudioManager) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getStreamVolume(3);
        FlutterError = streamVolume;
        return streamVolume;
    }
}
