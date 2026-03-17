package androidx.camera.core.internal;

import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ReadableConfig;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public interface IoConfig extends ReadableConfig {
    public static final Config.Option<Executor> k_ = Config.Option.IsEnabledMessageCompanion("camerax.core.io.ioExecutor", Executor.class);

    public interface Builder<B> {
    }
}
