package androidx.media3.exoplayer.upstream;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.core.DefaultLoadControl;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes6.dex */
public final class Loader implements LoaderErrorThrower {
    public static final LoadErrorAction ColorUtils;
    public static final LoadErrorAction ColorUtilsCompanion;
    public static final LoadErrorAction FlutterError;
    public static final LoadErrorAction IsEnabledMessageCompanion;
    public LoadTask<? extends Loadable> IsEnabledMessage;
    public IOException Messages_gKt;
    private final ExecutorService WakelockPlusApi;

    public interface Callback<T extends Loadable> {
        void ColorUtils(T t, long j, long j2);

        void IsEnabledMessage(T t, long j, long j2, boolean z);

        LoadErrorAction IsEnabledMessageCompanion(T t, long j, long j2, IOException iOException, int i);
    }

    public interface Loadable {
        void FlutterError();

        void IsEnabledMessage() throws IOException;
    }

    public interface ReleaseCallback {
        void WakelockPlusApiCompanion();
    }

    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            String string;
            StringBuilder sb = new StringBuilder("Unexpected ");
            sb.append(th.getClass().getSimpleName());
            if (th.getMessage() != null) {
                StringBuilder sb2 = new StringBuilder(": ");
                sb2.append(th.getMessage());
                string = sb2.toString();
            } else {
                string = "";
            }
            sb.append(string);
            super(sb.toString(), th);
        }
    }

    public static final class LoadErrorAction {
        private final long FlutterError;
        public final int IsEnabledMessageCompanion;

        /* synthetic */ LoadErrorAction(int i, long j, byte b) {
            this(i, j);
        }

        private LoadErrorAction(int i, long j) {
            this.IsEnabledMessageCompanion = i;
            this.FlutterError = j;
        }
    }

    public Loader(String str) {
        StringBuilder sb = new StringBuilder("ExoPlayer:Loader:");
        sb.append(str);
        this.WakelockPlusApi = Util.IsEnabledMessageCompanion(sb.toString());
    }

    public static LoadErrorAction FlutterError(boolean z, long j) {
        return new LoadErrorAction(z ? 1 : 0, j, (byte) 0);
    }

    public final <T extends Loadable> long IsEnabledMessage(T t, Callback<T> callback, int i) {
        Looper looper = (Looper) Assertions.IsEnabledMessageCompanion(Looper.myLooper());
        this.Messages_gKt = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new LoadTask(looper, t, callback, i, jElapsedRealtime).ColorUtils(0L);
        return jElapsedRealtime;
    }

    public final void ColorUtils(ReleaseCallback releaseCallback) {
        LoadTask<? extends Loadable> loadTask = this.IsEnabledMessage;
        if (loadTask != null) {
            loadTask.ColorUtils(true);
        }
        if (releaseCallback != null) {
            this.WakelockPlusApi.execute(new ReleaseTask(releaseCallback));
        }
        this.WakelockPlusApi.shutdown();
    }

    @Override // androidx.media3.exoplayer.upstream.LoaderErrorThrower
    public final void FlutterError() throws IOException {
        FlutterError(Integer.MIN_VALUE);
    }

    public final void FlutterError(int i) throws IOException {
        IOException iOException = this.Messages_gKt;
        if (iOException != null) {
            throw iOException;
        }
        LoadTask<? extends Loadable> loadTask = this.IsEnabledMessage;
        if (loadTask != null) {
            if (i == Integer.MIN_VALUE) {
                i = loadTask.ColorUtils;
            }
            IOException iOException2 = loadTask.IsEnabledMessageCompanion;
            if (iOException2 != null && loadTask.IsEnabledMessage > i) {
                throw iOException2;
            }
        }
    }

    public final class LoadTask<T extends Loadable> extends Handler implements Runnable {
        public final int ColorUtils;
        private Callback<T> FlutterError;
        int IsEnabledMessage;
        IOException IsEnabledMessageCompanion;
        private volatile boolean Messages_gKt;
        private final T ToggleMessage;
        private Thread ToggleMessageCompanion;
        private final long WakelockPlusApi;
        private boolean WakelockPlusApiCompanion;

        public LoadTask(Looper looper, T t, Callback<T> callback, int i, long j) {
            super(looper);
            this.ToggleMessage = t;
            this.FlutterError = callback;
            this.ColorUtils = i;
            this.WakelockPlusApi = j;
        }

        public final void ColorUtils(long j) {
            Assertions.FlutterError(Loader.this.IsEnabledMessage == null);
            Loader.this.IsEnabledMessage = this;
            if (j > 0) {
                sendEmptyMessageDelayed(1, j);
            } else {
                this.IsEnabledMessageCompanion = null;
                Loader.this.WakelockPlusApi.execute((Runnable) Assertions.FlutterError(Loader.this.IsEnabledMessage));
            }
        }

        public final void ColorUtils(boolean z) {
            this.Messages_gKt = z;
            this.IsEnabledMessageCompanion = null;
            if (hasMessages(1)) {
                this.WakelockPlusApiCompanion = true;
                removeMessages(1);
                if (!z) {
                    sendEmptyMessage(2);
                }
            } else {
                synchronized (this) {
                    this.WakelockPlusApiCompanion = true;
                    this.ToggleMessage.FlutterError();
                    Thread thread = this.ToggleMessageCompanion;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            if (z) {
                Loader.this.IsEnabledMessage = null;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((Callback) Assertions.FlutterError(this.FlutterError)).IsEnabledMessage(this.ToggleMessage, jElapsedRealtime, jElapsedRealtime - this.WakelockPlusApi, true);
                this.FlutterError = null;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            try {
                synchronized (this) {
                    z = this.WakelockPlusApiCompanion;
                    this.ToggleMessageCompanion = Thread.currentThread();
                }
                if (!z) {
                    StringBuilder sb = new StringBuilder("load:");
                    sb.append(this.ToggleMessage.getClass().getSimpleName());
                    TraceUtil.IsEnabledMessageCompanion(sb.toString());
                    try {
                        this.ToggleMessage.IsEnabledMessage();
                        TraceUtil.IsEnabledMessage();
                    } catch (Throwable th) {
                        TraceUtil.IsEnabledMessage();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.ToggleMessageCompanion = null;
                    Thread.interrupted();
                }
                if (this.Messages_gKt) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e) {
                if (this.Messages_gKt) {
                    return;
                }
                obtainMessage(3, e).sendToTarget();
            } catch (Exception e2) {
                if (this.Messages_gKt) {
                    return;
                }
                Log.ColorUtilsCompanion("LoadTask", "Unexpected exception loading stream", e2);
                obtainMessage(3, new UnexpectedLoaderException(e2)).sendToTarget();
            } catch (OutOfMemoryError e3) {
                if (this.Messages_gKt) {
                    return;
                }
                Log.ColorUtilsCompanion("LoadTask", "OutOfMemory error loading stream", e3);
                obtainMessage(3, new UnexpectedLoaderException(e3)).sendToTarget();
            } catch (Error e4) {
                if (!this.Messages_gKt) {
                    Log.ColorUtilsCompanion("LoadTask", "Unexpected error loading stream", e4);
                    obtainMessage(4, e4).sendToTarget();
                }
                throw e4;
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            long jMin;
            if (this.Messages_gKt) {
                return;
            }
            if (message.what == 1) {
                this.IsEnabledMessageCompanion = null;
                Loader.this.WakelockPlusApi.execute((Runnable) Assertions.FlutterError(Loader.this.IsEnabledMessage));
                return;
            }
            if (message.what != 4) {
                Loader.this.IsEnabledMessage = null;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = jElapsedRealtime - this.WakelockPlusApi;
                Callback callback = (Callback) Assertions.FlutterError(this.FlutterError);
                if (this.WakelockPlusApiCompanion) {
                    callback.IsEnabledMessage(this.ToggleMessage, jElapsedRealtime, j, false);
                    return;
                }
                int i = message.what;
                if (i == 2) {
                    try {
                        callback.ColorUtils(this.ToggleMessage, jElapsedRealtime, j);
                        return;
                    } catch (RuntimeException e) {
                        Log.ColorUtilsCompanion("LoadTask", "Unexpected exception handling load completed", e);
                        Loader.this.Messages_gKt = new UnexpectedLoaderException(e);
                        return;
                    }
                }
                if (i == 3) {
                    IOException iOException = (IOException) message.obj;
                    this.IsEnabledMessageCompanion = iOException;
                    int i2 = this.IsEnabledMessage + 1;
                    this.IsEnabledMessage = i2;
                    LoadErrorAction loadErrorActionIsEnabledMessageCompanion = callback.IsEnabledMessageCompanion(this.ToggleMessage, jElapsedRealtime, j, iOException, i2);
                    if (loadErrorActionIsEnabledMessageCompanion.IsEnabledMessageCompanion == 3) {
                        Loader.this.Messages_gKt = this.IsEnabledMessageCompanion;
                        return;
                    } else {
                        if (loadErrorActionIsEnabledMessageCompanion.IsEnabledMessageCompanion != 2) {
                            if (loadErrorActionIsEnabledMessageCompanion.IsEnabledMessageCompanion == 1) {
                                this.IsEnabledMessage = 1;
                            }
                            if (loadErrorActionIsEnabledMessageCompanion.FlutterError != C.TIME_UNSET) {
                                jMin = loadErrorActionIsEnabledMessageCompanion.FlutterError;
                            } else {
                                jMin = Math.min((this.IsEnabledMessage - 1) * 1000, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
                            }
                            ColorUtils(jMin);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            throw ((Error) message.obj);
        }
    }

    static final class ReleaseTask implements Runnable {
        private final ReleaseCallback IsEnabledMessageCompanion;

        public ReleaseTask(ReleaseCallback releaseCallback) {
            this.IsEnabledMessageCompanion = releaseCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.IsEnabledMessageCompanion.WakelockPlusApiCompanion();
        }
    }

    static {
        byte b = 0;
        long j = C.TIME_UNSET;
        IsEnabledMessageCompanion = new LoadErrorAction(b, j, b);
        ColorUtils = new LoadErrorAction(1, j, b);
        ColorUtilsCompanion = new LoadErrorAction(2, j, b);
        FlutterError = new LoadErrorAction(3, j, b);
    }
}
