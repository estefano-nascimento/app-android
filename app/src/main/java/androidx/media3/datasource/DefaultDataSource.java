package androidx.media3.datasource;

import android.content.Context;
import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultDataSource implements DataSource {
    private DataSource ArtificialStackFrames;
    private final DataSource ColorUtils;
    private DataSource ColorUtilsCompanion;
    private DataSource FlutterError;
    private final Context IsEnabledMessage;
    private DataSource IsEnabledMessageCompanion;
    private DataSource Messages_gKt;
    private DataSource ToggleMessage;
    private DataSource ToggleMessageCompanion;
    private final List<TransferListener> WakelockPlusApi = new ArrayList();
    private DataSource WakelockPlusApiCompanion;

    public static final class Factory implements DataSource.Factory {
        private TransferListener ColorUtils;
        private final DataSource.Factory FlutterError;
        private final Context IsEnabledMessage;

        public Factory(Context context) {
            this(context, new DefaultHttpDataSource.Factory());
        }

        public Factory(Context context, DataSource.Factory factory) {
            this.IsEnabledMessage = context.getApplicationContext();
            this.FlutterError = factory;
        }

        @Override // androidx.media3.datasource.DataSource.Factory
        public final /* synthetic */ DataSource IsEnabledMessage() {
            DefaultDataSource defaultDataSource = new DefaultDataSource(this.IsEnabledMessage, this.FlutterError.IsEnabledMessage());
            TransferListener transferListener = this.ColorUtils;
            if (transferListener != null) {
                defaultDataSource.ColorUtils(transferListener);
            }
            return defaultDataSource;
        }
    }

    public DefaultDataSource(Context context, DataSource dataSource) {
        this.IsEnabledMessage = context.getApplicationContext();
        this.ColorUtils = (DataSource) Assertions.FlutterError(dataSource);
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtils(TransferListener transferListener) {
        Assertions.FlutterError(transferListener);
        this.ColorUtils.ColorUtils(transferListener);
        this.WakelockPlusApi.add(transferListener);
        DataSource dataSource = this.ToggleMessageCompanion;
        if (dataSource != null) {
            dataSource.ColorUtils(transferListener);
        }
        DataSource dataSource2 = this.IsEnabledMessageCompanion;
        if (dataSource2 != null) {
            dataSource2.ColorUtils(transferListener);
        }
        DataSource dataSource3 = this.FlutterError;
        if (dataSource3 != null) {
            dataSource3.ColorUtils(transferListener);
        }
        DataSource dataSource4 = this.WakelockPlusApiCompanion;
        if (dataSource4 != null) {
            dataSource4.ColorUtils(transferListener);
        }
        DataSource dataSource5 = this.ArtificialStackFrames;
        if (dataSource5 != null) {
            dataSource5.ColorUtils(transferListener);
        }
        DataSource dataSource6 = this.ColorUtilsCompanion;
        if (dataSource6 != null) {
            dataSource6.ColorUtils(transferListener);
        }
        DataSource dataSource7 = this.ToggleMessage;
        if (dataSource7 != null) {
            dataSource7.ColorUtils(transferListener);
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) throws IOException {
        Assertions.FlutterError(this.Messages_gKt == null);
        String scheme = dataSpec.WakelockPlusApi.getScheme();
        if (Util.ColorUtilsCompanion(dataSpec.WakelockPlusApi)) {
            String path = dataSpec.WakelockPlusApi.getPath();
            if (path != null && path.startsWith("/android_asset/")) {
                this.Messages_gKt = IsEnabledMessage();
            } else {
                if (this.ToggleMessageCompanion == null) {
                    FileDataSource fileDataSource = new FileDataSource();
                    this.ToggleMessageCompanion = fileDataSource;
                    FlutterError(fileDataSource);
                }
                this.Messages_gKt = this.ToggleMessageCompanion;
            }
        } else if ("asset".equals(scheme)) {
            this.Messages_gKt = IsEnabledMessage();
        } else if ("content".equals(scheme)) {
            if (this.FlutterError == null) {
                ContentDataSource contentDataSource = new ContentDataSource(this.IsEnabledMessage);
                this.FlutterError = contentDataSource;
                FlutterError(contentDataSource);
            }
            this.Messages_gKt = this.FlutterError;
        } else if ("rtmp".equals(scheme)) {
            this.Messages_gKt = FlutterError();
        } else if ("udp".equals(scheme)) {
            if (this.ArtificialStackFrames == null) {
                UdpDataSource udpDataSource = new UdpDataSource();
                this.ArtificialStackFrames = udpDataSource;
                FlutterError(udpDataSource);
            }
            this.Messages_gKt = this.ArtificialStackFrames;
        } else if ("data".equals(scheme)) {
            if (this.ColorUtilsCompanion == null) {
                DataSchemeDataSource dataSchemeDataSource = new DataSchemeDataSource();
                this.ColorUtilsCompanion = dataSchemeDataSource;
                FlutterError(dataSchemeDataSource);
            }
            this.Messages_gKt = this.ColorUtilsCompanion;
        } else if (com.appsamurai.storyly.exoplayer2.datasource.upstream.RawResourceDataSource.RAW_RESOURCE_SCHEME.equals(scheme) || "android.resource".equals(scheme)) {
            if (this.ToggleMessage == null) {
                RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.IsEnabledMessage);
                this.ToggleMessage = rawResourceDataSource;
                FlutterError(rawResourceDataSource);
            }
            this.Messages_gKt = this.ToggleMessage;
        } else {
            this.Messages_gKt = this.ColorUtils;
        }
        return this.Messages_gKt.ColorUtilsCompanion(dataSpec);
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
        return ((DataSource) Assertions.FlutterError(this.Messages_gKt)).ColorUtilsCompanion(bArr, i, i2);
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        DataSource dataSource = this.Messages_gKt;
        if (dataSource == null) {
            return null;
        }
        return dataSource.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.datasource.DataSource
    public final Map<String, List<String>> ColorUtils() {
        DataSource dataSource = this.Messages_gKt;
        return dataSource == null ? Collections.emptyMap() : dataSource.ColorUtils();
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() throws IOException {
        DataSource dataSource = this.Messages_gKt;
        if (dataSource != null) {
            try {
                dataSource.ColorUtilsCompanion();
            } finally {
                this.Messages_gKt = null;
            }
        }
    }

    private DataSource IsEnabledMessage() {
        if (this.IsEnabledMessageCompanion == null) {
            AssetDataSource assetDataSource = new AssetDataSource(this.IsEnabledMessage);
            this.IsEnabledMessageCompanion = assetDataSource;
            FlutterError(assetDataSource);
        }
        return this.IsEnabledMessageCompanion;
    }

    private DataSource FlutterError() {
        if (this.WakelockPlusApiCompanion == null) {
            try {
                DataSource dataSource = (DataSource) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                this.WakelockPlusApiCompanion = dataSource;
                FlutterError(dataSource);
            } catch (ClassNotFoundException unused) {
                Log.ColorUtils("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.WakelockPlusApiCompanion == null) {
                this.WakelockPlusApiCompanion = this.ColorUtils;
            }
        }
        return this.WakelockPlusApiCompanion;
    }

    private void FlutterError(DataSource dataSource) {
        for (int i = 0; i < this.WakelockPlusApi.size(); i++) {
            dataSource.ColorUtils(this.WakelockPlusApi.get(i));
        }
    }
}
