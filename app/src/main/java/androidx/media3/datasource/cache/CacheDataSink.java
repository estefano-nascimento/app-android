package androidx.media3.datasource.cache;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSink;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.Cache;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public final class CacheDataSink implements DataSink {
    private final Cache ColorUtils;
    private final int ColorUtilsCompanion;
    private ReusableBufferedOutputStream FlutterError;
    private DataSpec IsEnabledMessage;
    private long IsEnabledMessageCompanion;
    private long Messages_gKt;
    private OutputStream ToggleMessage;
    private long ToggleMessageCompanion;
    private final long WakelockPlusApi;
    private File WakelockPlusApiCompanion;

    public static final class Factory implements DataSink.Factory {
        Cache FlutterError;
        long IsEnabledMessageCompanion = com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.CacheDataSink.DEFAULT_FRAGMENT_SIZE;
        int ColorUtilsCompanion = com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.CacheDataSink.DEFAULT_BUFFER_SIZE;

        @Override // androidx.media3.datasource.DataSink.Factory
        public final DataSink ColorUtilsCompanion() {
            return new CacheDataSink((Cache) Assertions.FlutterError(this.FlutterError), this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
        }
    }

    public static final class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    public CacheDataSink(Cache cache, long j, int i) {
        Assertions.ColorUtilsCompanion(j > 0 || j == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j != -1 && j < PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) {
            Log.ColorUtils("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.ColorUtils = (Cache) Assertions.FlutterError(cache);
        this.WakelockPlusApi = j == -1 ? Long.MAX_VALUE : j;
        this.ColorUtilsCompanion = i;
    }

    @Override // androidx.media3.datasource.DataSink
    public final void ColorUtils(DataSpec dataSpec) throws CacheDataSinkException {
        Assertions.FlutterError(dataSpec.Messages_gKt);
        if (dataSpec.ToggleMessageCompanion == -1 && (dataSpec.IsEnabledMessage & 2) == 2) {
            this.IsEnabledMessage = null;
            return;
        }
        this.IsEnabledMessage = dataSpec;
        this.ToggleMessageCompanion = (dataSpec.IsEnabledMessage & 4) == 4 ? this.WakelockPlusApi : Long.MAX_VALUE;
        this.IsEnabledMessageCompanion = 0L;
        try {
            IsEnabledMessageCompanion(dataSpec);
        } catch (IOException e) {
            throw new CacheDataSinkException(e);
        }
    }

    @Override // androidx.media3.datasource.DataSink
    public final void IsEnabledMessage(byte[] bArr, int i, int i2) throws CacheDataSinkException {
        DataSpec dataSpec = this.IsEnabledMessage;
        if (dataSpec == null) {
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            try {
                if (this.Messages_gKt == this.ToggleMessageCompanion) {
                    FlutterError();
                    IsEnabledMessageCompanion(dataSpec);
                }
                int iMin = (int) Math.min(i2 - i3, this.ToggleMessageCompanion - this.Messages_gKt);
                ((OutputStream) Util.ColorUtilsCompanion(this.ToggleMessage)).write(bArr, i + i3, iMin);
                i3 += iMin;
                long j = iMin;
                this.Messages_gKt += j;
                this.IsEnabledMessageCompanion += j;
            } catch (IOException e) {
                throw new CacheDataSinkException(e);
            }
        }
    }

    @Override // androidx.media3.datasource.DataSink
    public final void ColorUtils() throws CacheDataSinkException {
        if (this.IsEnabledMessage == null) {
            return;
        }
        try {
            FlutterError();
        } catch (IOException e) {
            throw new CacheDataSinkException(e);
        }
    }

    private void IsEnabledMessageCompanion(DataSpec dataSpec) throws IOException {
        this.WakelockPlusApiCompanion = this.ColorUtils.ColorUtils((String) Util.ColorUtilsCompanion(dataSpec.Messages_gKt), dataSpec.ToggleMessage + this.IsEnabledMessageCompanion, dataSpec.ToggleMessageCompanion != -1 ? Math.min(dataSpec.ToggleMessageCompanion - this.IsEnabledMessageCompanion, this.ToggleMessageCompanion) : -1L);
        OutputStream fileOutputStream = new FileOutputStream(this.WakelockPlusApiCompanion);
        if (this.ColorUtilsCompanion > 0) {
            ReusableBufferedOutputStream reusableBufferedOutputStream = this.FlutterError;
            if (reusableBufferedOutputStream == null) {
                this.FlutterError = new ReusableBufferedOutputStream(fileOutputStream, this.ColorUtilsCompanion);
            } else {
                reusableBufferedOutputStream.FlutterError(fileOutputStream);
            }
            fileOutputStream = this.FlutterError;
        }
        this.ToggleMessage = fileOutputStream;
        this.Messages_gKt = 0L;
    }

    private void FlutterError() throws IOException {
        OutputStream outputStream = this.ToggleMessage;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            Util.FlutterError(this.ToggleMessage);
            this.ToggleMessage = null;
            File file = (File) Util.ColorUtilsCompanion(this.WakelockPlusApiCompanion);
            this.WakelockPlusApiCompanion = null;
            this.ColorUtils.ColorUtils(file, this.Messages_gKt);
        } catch (Throwable th) {
            Util.FlutterError(this.ToggleMessage);
            this.ToggleMessage = null;
            File file2 = (File) Util.ColorUtilsCompanion(this.WakelockPlusApiCompanion);
            this.WakelockPlusApiCompanion = null;
            file2.delete();
            throw th;
        }
    }
}
