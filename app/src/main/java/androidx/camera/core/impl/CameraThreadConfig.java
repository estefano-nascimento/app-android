package androidx.camera.core.impl;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public abstract class CameraThreadConfig {
    public abstract Executor IsEnabledMessage();

    public abstract Handler IsEnabledMessageCompanion();

    public static CameraThreadConfig IsEnabledMessage(Executor executor, Handler handler) {
        return new AutoValue_CameraThreadConfig(executor, handler);
    }
}
