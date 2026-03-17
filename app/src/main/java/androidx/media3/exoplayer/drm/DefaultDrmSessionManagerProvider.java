package androidx.media3.exoplayer.drm;

import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.ExoMediaDrm;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.primitives.Ints;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultDrmSessionManagerProvider implements DrmSessionManagerProvider {
    private DataSource.Factory ColorUtils;
    private MediaItem.DrmConfiguration ColorUtilsCompanion;
    private final Object FlutterError = new Object();
    private DrmSessionManager IsEnabledMessage;
    private LoadErrorHandlingPolicy IsEnabledMessageCompanion;
    private String ToggleMessage;

    @Override // androidx.media3.exoplayer.drm.DrmSessionManagerProvider
    public final DrmSessionManager ColorUtils(MediaItem mediaItem) {
        DrmSessionManager drmSessionManager;
        Assertions.FlutterError(mediaItem.IsEnabledMessage);
        MediaItem.DrmConfiguration drmConfiguration = mediaItem.IsEnabledMessage.ColorUtilsCompanion;
        if (drmConfiguration == null) {
            return DrmSessionManager.IsEnabledMessage;
        }
        synchronized (this.FlutterError) {
            if (!Util.IsEnabledMessageCompanion(drmConfiguration, this.ColorUtilsCompanion)) {
                this.ColorUtilsCompanion = drmConfiguration;
                this.IsEnabledMessage = FlutterError(drmConfiguration);
            }
            drmSessionManager = (DrmSessionManager) Assertions.FlutterError(this.IsEnabledMessage);
        }
        return drmSessionManager;
    }

    private DrmSessionManager FlutterError(MediaItem.DrmConfiguration drmConfiguration) {
        DataSource.Factory factory = this.ColorUtils;
        DataSource.Factory factory2 = factory;
        if (factory == null) {
            DefaultHttpDataSource.Factory factory3 = new DefaultHttpDataSource.Factory();
            factory3.ColorUtils = this.ToggleMessage;
            factory2 = factory3;
        }
        HttpMediaDrmCallback httpMediaDrmCallback = new HttpMediaDrmCallback(drmConfiguration.WakelockPlusApiCompanion == null ? null : drmConfiguration.WakelockPlusApiCompanion.toString(), drmConfiguration.IsEnabledMessage, factory2);
        UnmodifiableIterator<Map.Entry<String, String>> it = drmConfiguration.IsEnabledMessageCompanion.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            String key = next.getKey();
            String value = next.getValue();
            Assertions.FlutterError(key);
            Assertions.FlutterError(value);
            synchronized (httpMediaDrmCallback.IsEnabledMessage) {
                httpMediaDrmCallback.IsEnabledMessage.put(key, value);
            }
        }
        DefaultDrmSessionManager.Builder builder = new DefaultDrmSessionManager.Builder();
        UUID uuid = drmConfiguration.WakelockPlusApi;
        ExoMediaDrm.Provider provider = FrameworkMediaDrm.ColorUtilsCompanion;
        builder.WakelockPlusApi = (UUID) Assertions.FlutterError(uuid);
        builder.ColorUtilsCompanion = (ExoMediaDrm.Provider) Assertions.FlutterError(provider);
        builder.FlutterError = drmConfiguration.ToggleMessage;
        builder.IsEnabledMessageCompanion = drmConfiguration.ToggleMessageCompanion;
        DefaultDrmSessionManager.Builder builderColorUtils = builder.ColorUtils(Ints.toArray(drmConfiguration.ColorUtilsCompanion));
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.IsEnabledMessageCompanion;
        if (loadErrorHandlingPolicy != null) {
            builderColorUtils.IsEnabledMessage = (LoadErrorHandlingPolicy) Assertions.FlutterError(loadErrorHandlingPolicy);
        }
        DefaultDrmSessionManager defaultDrmSessionManager = new DefaultDrmSessionManager(builderColorUtils.WakelockPlusApi, builderColorUtils.ColorUtilsCompanion, httpMediaDrmCallback, builderColorUtils.ColorUtils, builderColorUtils.FlutterError, builderColorUtils.Messages_gKt, builderColorUtils.IsEnabledMessageCompanion, builderColorUtils.IsEnabledMessage, builderColorUtils.ToggleMessage, (byte) 0);
        byte[] bArr = drmConfiguration.FlutterError;
        defaultDrmSessionManager.FlutterError(0, bArr != null ? Arrays.copyOf(bArr, bArr.length) : null);
        return defaultDrmSessionManager;
    }
}
