package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.Format;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DataChunk extends Chunk {
    public byte[] ColorUtils;
    private volatile boolean ColorUtilsCompanion;

    protected abstract void ColorUtils(byte[] bArr, int i) throws IOException;

    public DataChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i, Object obj, byte[] bArr) {
        DataChunk dataChunk;
        byte[] bArr2;
        super(dataSource, dataSpec, 3, format, i, obj, C.TIME_UNSET, C.TIME_UNSET);
        if (bArr == null) {
            bArr2 = Util.ColorUtilsCompanion;
            dataChunk = this;
        } else {
            dataChunk = this;
            bArr2 = bArr;
        }
        dataChunk.ColorUtils = bArr2;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void IsEnabledMessage() throws IOException {
        try {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            int iColorUtilsCompanion = 0;
            int i = 0;
            while (iColorUtilsCompanion != -1 && !this.ColorUtilsCompanion) {
                byte[] bArr = this.ColorUtils;
                if (bArr.length < i + 16384) {
                    this.ColorUtils = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                iColorUtilsCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(this.ColorUtils, i, 16384);
                if (iColorUtilsCompanion != -1) {
                    i += iColorUtilsCompanion;
                }
            }
            if (!this.ColorUtilsCompanion) {
                ColorUtils(this.ColorUtils, i);
            }
        } finally {
            DataSourceUtil.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void FlutterError() {
        this.ColorUtilsCompanion = true;
    }
}
