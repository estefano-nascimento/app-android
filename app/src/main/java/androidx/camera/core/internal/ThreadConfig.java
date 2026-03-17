package androidx.camera.core.internal;

import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ReadableConfig;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public interface ThreadConfig extends ReadableConfig {
    public static final Config.Option<Executor> j_ = Config.Option.IsEnabledMessageCompanion("camerax.core.thread.backgroundExecutor", Executor.class);

    public interface Builder<B> {
    }

    /* JADX INFO: renamed from: androidx.camera.core.internal.ThreadConfig$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    public final /* synthetic */ class CC {
        public static Executor FlutterError(ThreadConfig threadConfig, Executor executor) {
            return (Executor) threadConfig.IsEnabledMessageCompanion(ThreadConfig.j_, executor);
        }
    }
}
