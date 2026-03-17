package androidx.camera.core.impl;

import androidx.camera.core.CameraFilter;
import androidx.camera.core.impl.Config;

/* JADX INFO: loaded from: classes6.dex */
public interface CameraConfig extends ReadableConfig {
    public static final Config.Option<CameraFilter> FlutterError = Config.Option.IsEnabledMessageCompanion("camerax.core.camera.cameraFilter", CameraFilter.class);
    public static final Config.Option<UseCaseConfigFactory> IsEnabledMessage = Config.Option.IsEnabledMessageCompanion("camerax.core.camera.useCaseConfigFactory", UseCaseConfigFactory.class);

    public interface Builder<B> {
    }

    UseCaseConfigFactory FlutterError();
}
