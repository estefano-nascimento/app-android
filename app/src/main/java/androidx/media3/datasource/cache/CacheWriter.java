package androidx.media3.datasource.cache;

import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.ContentMetadata;
import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes6.dex */
public final class CacheWriter {
    public volatile boolean ColorUtils;
    private long ColorUtilsCompanion;
    private final CacheDataSource FlutterError;
    private final String IsEnabledMessage;
    private final Cache IsEnabledMessageCompanion;
    private final ProgressListener Messages_gKt;
    private final DataSpec ToggleMessage;
    private long ToggleMessageCompanion;
    private final byte[] WakelockPlusApi;
    private long WakelockPlusApiCompanion;

    public interface ProgressListener {
        void FlutterError(long j, long j2, long j3);
    }

    public CacheWriter(CacheDataSource cacheDataSource, DataSpec dataSpec, byte[] bArr, ProgressListener progressListener) {
        this.FlutterError = cacheDataSource;
        this.IsEnabledMessageCompanion = cacheDataSource.ColorUtils;
        this.ToggleMessage = dataSpec;
        this.WakelockPlusApi = bArr == null ? new byte[131072] : bArr;
        this.Messages_gKt = progressListener;
        this.IsEnabledMessage = cacheDataSource.ColorUtilsCompanion.ColorUtilsCompanion(dataSpec);
        this.WakelockPlusApiCompanion = dataSpec.ToggleMessage;
    }

    public final void IsEnabledMessageCompanion() throws IOException {
        if (!this.ColorUtils) {
            this.ColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.IsEnabledMessage, this.ToggleMessage.ToggleMessage, this.ToggleMessage.ToggleMessageCompanion);
            if (this.ToggleMessage.ToggleMessageCompanion != -1) {
                this.ToggleMessageCompanion = this.ToggleMessage.ToggleMessage + this.ToggleMessage.ToggleMessageCompanion;
            } else {
                long jIsEnabledMessageCompanion = ContentMetadata.CC.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.IsEnabledMessage(this.IsEnabledMessage));
                if (jIsEnabledMessageCompanion == -1) {
                    jIsEnabledMessageCompanion = -1;
                }
                this.ToggleMessageCompanion = jIsEnabledMessageCompanion;
            }
            ProgressListener progressListener = this.Messages_gKt;
            if (progressListener != null) {
                progressListener.FlutterError(ColorUtilsCompanion(), this.ColorUtilsCompanion, 0L);
            }
            while (true) {
                long j = this.ToggleMessageCompanion;
                if (j != -1 && this.WakelockPlusApiCompanion >= j) {
                    return;
                }
                if (!this.ColorUtils) {
                    long j2 = this.ToggleMessageCompanion;
                    long jIsEnabledMessageCompanion2 = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.IsEnabledMessage, this.WakelockPlusApiCompanion, j2 == -1 ? Long.MAX_VALUE : j2 - this.WakelockPlusApiCompanion);
                    if (jIsEnabledMessageCompanion2 > 0) {
                        this.WakelockPlusApiCompanion += jIsEnabledMessageCompanion2;
                    } else {
                        long j3 = -jIsEnabledMessageCompanion2;
                        if (j3 == Long.MAX_VALUE) {
                            j3 = -1;
                        }
                        long j4 = this.WakelockPlusApiCompanion;
                        this.WakelockPlusApiCompanion = j4 + IsEnabledMessage(j4, j3);
                    }
                } else {
                    throw new InterruptedIOException();
                }
            }
        } else {
            throw new InterruptedIOException();
        }
    }

    private void FlutterError(long j) {
        if (this.ToggleMessageCompanion == j) {
            return;
        }
        this.ToggleMessageCompanion = j;
        ProgressListener progressListener = this.Messages_gKt;
        if (progressListener != null) {
            progressListener.FlutterError(ColorUtilsCompanion(), this.ColorUtilsCompanion, 0L);
        }
    }

    private long ColorUtilsCompanion() {
        long j = this.ToggleMessageCompanion;
        if (j != -1) {
            return j - this.ToggleMessage.ToggleMessage;
        }
        return -1L;
    }

    private long IsEnabledMessage(long j, long j2) throws IOException {
        boolean z = true;
        boolean z2 = j + j2 == this.ToggleMessageCompanion || j2 == -1;
        if (j2 != -1) {
            DataSpec.Builder builder = new DataSpec.Builder(this.ToggleMessage, (byte) 0);
            builder.WakelockPlusApiCompanion = j;
            builder.WakelockPlusApi = j2;
            try {
                j2 = this.FlutterError.ColorUtilsCompanion(builder.ColorUtils());
            } catch (IOException unused) {
                DataSourceUtil.ColorUtilsCompanion(this.FlutterError);
                z = false;
            }
        } else {
            z = false;
        }
        if (!z) {
            if (this.ColorUtils) {
                throw new InterruptedIOException();
            }
            DataSpec.Builder builder2 = new DataSpec.Builder(this.ToggleMessage, (byte) 0);
            builder2.WakelockPlusApiCompanion = j;
            builder2.WakelockPlusApi = -1L;
            try {
                j2 = this.FlutterError.ColorUtilsCompanion(builder2.ColorUtils());
            } catch (IOException e) {
                DataSourceUtil.ColorUtilsCompanion(this.FlutterError);
                throw e;
            }
        }
        if (z2 && j2 != -1) {
            try {
                FlutterError(j2 + j);
            } catch (IOException e2) {
                DataSourceUtil.ColorUtilsCompanion(this.FlutterError);
                throw e2;
            }
        }
        int iColorUtilsCompanion = 0;
        int i = 0;
        while (iColorUtilsCompanion != -1) {
            if (!this.ColorUtils) {
                CacheDataSource cacheDataSource = this.FlutterError;
                byte[] bArr = this.WakelockPlusApi;
                iColorUtilsCompanion = cacheDataSource.ColorUtilsCompanion(bArr, 0, bArr.length);
                if (iColorUtilsCompanion != -1) {
                    long j3 = iColorUtilsCompanion;
                    this.ColorUtilsCompanion += j3;
                    ProgressListener progressListener = this.Messages_gKt;
                    if (progressListener != null) {
                        progressListener.FlutterError(ColorUtilsCompanion(), this.ColorUtilsCompanion, j3);
                    }
                    i += iColorUtilsCompanion;
                }
            } else {
                throw new InterruptedIOException();
            }
        }
        if (z2) {
            FlutterError(j + ((long) i));
        }
        this.FlutterError.ColorUtilsCompanion();
        return i;
    }
}
