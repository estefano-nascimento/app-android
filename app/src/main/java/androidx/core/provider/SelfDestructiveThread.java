package androidx.core.provider;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class SelfDestructiveThread {
    HandlerThread ColorUtils;
    Handler ColorUtilsCompanion;
    final int IsEnabledMessage;
    final Object IsEnabledMessageCompanion;

    public interface ReplyCallback<T> {
    }

    /* JADX INFO: renamed from: androidx.core.provider.SelfDestructiveThread$1, reason: invalid class name */
    class AnonymousClass1 implements Handler.Callback {
        final /* synthetic */ SelfDestructiveThread ColorUtilsCompanion;

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                SelfDestructiveThread selfDestructiveThread = this.ColorUtilsCompanion;
                synchronized (selfDestructiveThread.IsEnabledMessageCompanion) {
                    if (!selfDestructiveThread.ColorUtilsCompanion.hasMessages(1)) {
                        selfDestructiveThread.ColorUtils.quit();
                        selfDestructiveThread.ColorUtils = null;
                        selfDestructiveThread.ColorUtilsCompanion = null;
                    }
                }
                return true;
            }
            if (i != 1) {
                return true;
            }
            SelfDestructiveThread selfDestructiveThread2 = this.ColorUtilsCompanion;
            ((Runnable) message.obj).run();
            synchronized (selfDestructiveThread2.IsEnabledMessageCompanion) {
                selfDestructiveThread2.ColorUtilsCompanion.removeMessages(0);
                Handler handler = selfDestructiveThread2.ColorUtilsCompanion;
                handler.sendMessageDelayed(handler.obtainMessage(0), selfDestructiveThread2.IsEnabledMessage);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.core.provider.SelfDestructiveThread$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ Handler ColorUtilsCompanion;
        final /* synthetic */ ReplyCallback FlutterError;
        final /* synthetic */ Callable IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public void run() {
            final Object objCall;
            try {
                objCall = this.IsEnabledMessageCompanion.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.ColorUtilsCompanion.post(new Runnable() { // from class: androidx.core.provider.SelfDestructiveThread.2.1
                @Override // java.lang.Runnable
                public void run() {
                    ReplyCallback replyCallback = AnonymousClass2.this.FlutterError;
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.core.provider.SelfDestructiveThread$3, reason: invalid class name */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ Callable ColorUtils;
        final /* synthetic */ AtomicReference ColorUtilsCompanion;
        final /* synthetic */ Condition FlutterError;
        final /* synthetic */ ReentrantLock IsEnabledMessage;
        final /* synthetic */ AtomicBoolean IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.ColorUtilsCompanion.set(this.ColorUtils.call());
            } catch (Exception unused) {
            }
            this.IsEnabledMessage.lock();
            try {
                this.IsEnabledMessageCompanion.set(false);
                this.FlutterError.signal();
            } finally {
                this.IsEnabledMessage.unlock();
            }
        }
    }
}
