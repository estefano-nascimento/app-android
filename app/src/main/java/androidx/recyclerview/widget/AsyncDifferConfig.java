package androidx.recyclerview.widget;

import androidx.recyclerview.widget.DiffUtil;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class AsyncDifferConfig<T> {
    public final DiffUtil.ItemCallback<T> ColorUtilsCompanion;
    final Executor FlutterError;
    final Executor IsEnabledMessage;

    AsyncDifferConfig(Executor executor, Executor executor2, DiffUtil.ItemCallback<T> itemCallback) {
        this.IsEnabledMessage = executor;
        this.FlutterError = executor2;
        this.ColorUtilsCompanion = itemCallback;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Builder<T> {
        private static final Object ColorUtils = new Object();
        private static Executor FlutterError;
        private final DiffUtil.ItemCallback<T> ColorUtilsCompanion;
        private Executor IsEnabledMessage;
        private Executor IsEnabledMessageCompanion;

        public Builder(DiffUtil.ItemCallback<T> itemCallback) {
            this.ColorUtilsCompanion = itemCallback;
        }

        public final AsyncDifferConfig<T> IsEnabledMessageCompanion() {
            if (this.IsEnabledMessageCompanion == null) {
                synchronized (ColorUtils) {
                    if (FlutterError == null) {
                        FlutterError = Executors.newFixedThreadPool(2);
                    }
                }
                this.IsEnabledMessageCompanion = FlutterError;
            }
            return new AsyncDifferConfig<>(this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
        }
    }
}
