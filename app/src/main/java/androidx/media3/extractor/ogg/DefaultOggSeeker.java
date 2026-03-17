package androidx.media3.extractor.ogg;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import com.tencent.could.huiyansdk.overseas.HuiYanOsConfig;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
final class DefaultOggSeeker implements OggSeeker {
    private long ColorUtils;
    private final OggPageHeader ColorUtilsCompanion;
    private long FlutterError;
    private final long IsEnabledMessage;
    private final long IsEnabledMessageCompanion;
    private int Messages_gKt;
    private long ToggleMessage;
    private final StreamReader ToggleMessageCompanion;
    private long WakelockPlusApi;
    private long WakelockPlusApiCodec;
    private long WakelockPlusApiCompanion;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Override // androidx.media3.extractor.ogg.OggSeeker
    public final /* synthetic */ SeekMap ColorUtils() {
        if (this.WakelockPlusApiCodec != 0) {
            return new OggSeekMap(this, (byte) 0);
        }
        return null;
    }

    public DefaultOggSeeker(StreamReader streamReader, long j, long j2, long j3, long j4, boolean z) {
        Assertions.ColorUtilsCompanion(j >= 0 && j2 > j);
        this.ToggleMessageCompanion = streamReader;
        this.IsEnabledMessage = j;
        this.IsEnabledMessageCompanion = j2;
        if (j3 == j2 - j || z) {
            this.WakelockPlusApiCodec = j4;
            this.Messages_gKt = 4;
        } else {
            this.Messages_gKt = 0;
        }
        this.ColorUtilsCompanion = new OggPageHeader();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d2  */
    @Override // androidx.media3.extractor.ogg.OggSeeker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long FlutterError(androidx.media3.extractor.ExtractorInput r26) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.ogg.DefaultOggSeeker.FlutterError(androidx.media3.extractor.ExtractorInput):long");
    }

    @Override // androidx.media3.extractor.ogg.OggSeeker
    public final void ColorUtilsCompanion(long j) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Util.IsEnabledMessage(j, 0L, this.WakelockPlusApiCodec - 1);
        this.Messages_gKt = 2;
        this.WakelockPlusApiCompanion = this.IsEnabledMessage;
        this.FlutterError = this.IsEnabledMessageCompanion;
        this.ToggleMessage = 0L;
        this.ColorUtils = this.WakelockPlusApiCodec;
    }

    final class OggSeekMap implements SeekMap {
        @Override // androidx.media3.extractor.SeekMap
        public final boolean ColorUtilsCompanion() {
            return true;
        }

        private OggSeekMap() {
        }

        /* synthetic */ OggSeekMap(DefaultOggSeeker defaultOggSeeker, byte b) {
            this();
        }

        @Override // androidx.media3.extractor.SeekMap
        public final SeekMap.SeekPoints ColorUtils(long j) {
            long j2 = (((long) DefaultOggSeeker.this.ToggleMessageCompanion.Messages_gKt) * j) / 1000000;
            return new SeekMap.SeekPoints(new SeekPoint(j, Util.IsEnabledMessage((DefaultOggSeeker.this.IsEnabledMessage + BigInteger.valueOf(j2).multiply(BigInteger.valueOf(DefaultOggSeeker.this.IsEnabledMessageCompanion - DefaultOggSeeker.this.IsEnabledMessage)).divide(BigInteger.valueOf(DefaultOggSeeker.this.WakelockPlusApiCodec)).longValue()) - HuiYanOsConfig.LONG_CHECK_OVERSEAS_DEFAULT_TIME_OUT, DefaultOggSeeker.this.IsEnabledMessage, DefaultOggSeeker.this.IsEnabledMessageCompanion - 1)));
        }

        @Override // androidx.media3.extractor.SeekMap
        public final long FlutterError() {
            StreamReader streamReader = DefaultOggSeeker.this.ToggleMessageCompanion;
            return (DefaultOggSeeker.this.WakelockPlusApiCodec * 1000000) / ((long) streamReader.Messages_gKt);
        }
    }
}
