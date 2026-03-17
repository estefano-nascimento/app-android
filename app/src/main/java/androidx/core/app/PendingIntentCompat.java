package androidx.core.app;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import java.io.Closeable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes6.dex */
public final class PendingIntentCompat {

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    private PendingIntentCompat() {
    }

    static class Api23Impl {
        private Api23Impl() {
        }
    }

    static class Api26Impl {
        private Api26Impl() {
        }
    }

    static class GatedCallback implements Closeable {
        private PendingIntent.OnFinished ColorUtils;
        private boolean ColorUtilsCompanion;
        private final CountDownLatch IsEnabledMessageCompanion;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.ColorUtilsCompanion) {
                this.ColorUtils = null;
            }
            this.IsEnabledMessageCompanion.countDown();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ColorUtils(PendingIntent pendingIntent, Intent intent, int i, String str, Bundle bundle) {
            boolean z = false;
            while (true) {
                try {
                    this.IsEnabledMessageCompanion.await();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            PendingIntent.OnFinished onFinished = this.ColorUtils;
            if (onFinished != null) {
                onFinished.onSendFinished(pendingIntent, intent, i, str, bundle);
                this.ColorUtils = null;
            }
        }
    }
}
