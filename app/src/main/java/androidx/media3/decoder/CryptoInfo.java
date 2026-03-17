package androidx.media3.decoder;

import android.media.MediaCodec;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.Util$$ExternalSyntheticApiModelOutline5;

/* JADX INFO: loaded from: classes6.dex */
public final class CryptoInfo {
    public byte[] ColorUtils;
    public int ColorUtilsCompanion;
    public int FlutterError;
    public byte[] IsEnabledMessage;
    public final MediaCodec.CryptoInfo IsEnabledMessageCompanion;
    public int[] Messages_gKt;
    public final PatternHolderV24 ToggleMessage;
    public int[] ToggleMessageCompanion;
    public int WakelockPlusApi;
    public int WakelockPlusApiCompanion;

    public CryptoInfo() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.IsEnabledMessageCompanion = cryptoInfo;
        this.ToggleMessage = Util.ToggleMessage >= 24 ? new PatternHolderV24(cryptoInfo) : null;
    }

    public static final class PatternHolderV24 {
        private final MediaCodec.CryptoInfo ColorUtils;
        private final MediaCodec.CryptoInfo.Pattern ColorUtilsCompanion;

        private PatternHolderV24(MediaCodec.CryptoInfo cryptoInfo) {
            this.ColorUtils = cryptoInfo;
            this.ColorUtilsCompanion = Util$$ExternalSyntheticApiModelOutline5.lr_(0, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void IsEnabledMessage(int i, int i2) {
            this.ColorUtilsCompanion.set(i, i2);
            this.ColorUtils.setPattern(this.ColorUtilsCompanion);
        }
    }
}
