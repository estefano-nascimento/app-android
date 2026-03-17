package androidx.media3.exoplayer.mediacodec;

import android.content.Context;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import androidx.media3.exoplayer.mediacodec.SynchronousMediaCodecAdapter;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultMediaCodecAdapterFactory implements MediaCodecAdapter.Factory {
    private int ColorUtils;
    private boolean ColorUtilsCompanion;
    private final Context IsEnabledMessageCompanion;

    @Deprecated
    public DefaultMediaCodecAdapterFactory() {
        this.ColorUtils = 0;
        this.ColorUtilsCompanion = true;
        this.IsEnabledMessageCompanion = null;
    }

    public DefaultMediaCodecAdapterFactory(Context context) {
        this.IsEnabledMessageCompanion = context;
        this.ColorUtils = 0;
        this.ColorUtilsCompanion = true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.Factory
    public final MediaCodecAdapter IsEnabledMessageCompanion(MediaCodecAdapter.Configuration configuration) throws IOException {
        int i;
        if (Util.ToggleMessage >= 23 && ((i = this.ColorUtils) == 1 || (i == 0 && (Util.ToggleMessage >= 31 || (this.IsEnabledMessageCompanion != null && Util.ToggleMessage >= 28 && this.IsEnabledMessageCompanion.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen")))))) {
            int iIsEnabledMessageCompanion = MimeTypes.IsEnabledMessageCompanion(configuration.IsEnabledMessageCompanion.MediaBrowserCompatApi21Impl);
            StringBuilder sb = new StringBuilder("Creating an asynchronous MediaCodec adapter for track type ");
            sb.append(Util.ToggleMessage(iIsEnabledMessageCompanion));
            Log.IsEnabledMessageCompanion("DMCodecAdapterFactory", sb.toString());
            AsynchronousMediaCodecAdapter.Factory factory = new AsynchronousMediaCodecAdapter.Factory(iIsEnabledMessageCompanion);
            factory.IsEnabledMessage = this.ColorUtilsCompanion;
            return factory.IsEnabledMessageCompanion(configuration);
        }
        return new SynchronousMediaCodecAdapter.Factory().IsEnabledMessageCompanion(configuration);
    }
}
