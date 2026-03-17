package androidx.media3.exoplayer.hls;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.text.DefaultSubtitleParserFactory;
import androidx.media3.extractor.text.SubtitleParser;
import com.google.common.primitives.Ints;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultHlsExtractorFactory implements HlsExtractorFactory {
    private static final int[] IsEnabledMessage = {8, 13, 11, 2, 0, 1, 7};
    private final boolean ColorUtils;
    private final int ColorUtilsCompanion;
    private boolean IsEnabledMessageCompanion;
    private SubtitleParser.Factory ToggleMessage;

    public DefaultHlsExtractorFactory() {
        this((byte) 0);
    }

    private DefaultHlsExtractorFactory(byte b) {
        this.ColorUtilsCompanion = 0;
        this.ColorUtils = true;
        this.ToggleMessage = new DefaultSubtitleParserFactory();
    }

    @Override // androidx.media3.exoplayer.hls.HlsExtractorFactory
    public final Format IsEnabledMessage(Format format) {
        String string;
        if (!this.IsEnabledMessageCompanion || !this.ToggleMessage.ColorUtils(format)) {
            return format;
        }
        Format.Builder builder = new Format.Builder(format, (byte) 0);
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames("application/x-media3-cues");
        builder.WakelockPlusApiCompanion = this.ToggleMessage.ColorUtilsCompanion(format);
        StringBuilder sb = new StringBuilder();
        sb.append(format.MediaBrowserCompatApi21Impl);
        if (format.IPostMessageServiceStub != null) {
            StringBuilder sb2 = new StringBuilder(" ");
            sb2.append(format.IPostMessageServiceStub);
            string = sb2.toString();
        } else {
            string = "";
        }
        sb.append(string);
        builder.ColorUtilsCompanion = sb.toString();
        builder.IPostMessageService = Long.MAX_VALUE;
        return new Format(builder, (byte) 0);
    }

    private static void ColorUtils(int i, List<Integer> list) {
        if (Ints.indexOf(IsEnabledMessage, i) == -1 || list.contains(Integer.valueOf(i))) {
            return;
        }
        list.add(Integer.valueOf(i));
    }

    private static boolean FlutterError(Extractor extractor, ExtractorInput extractorInput) throws IOException {
        try {
            boolean zColorUtilsCompanion = extractor.ColorUtilsCompanion(extractorInput);
            extractorInput.IsEnabledMessageCompanion();
            return zColorUtilsCompanion;
        } catch (EOFException unused) {
            extractorInput.IsEnabledMessageCompanion();
            return false;
        } catch (Throwable th) {
            extractorInput.IsEnabledMessageCompanion();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0125  */
    @Override // androidx.media3.exoplayer.hls.HlsExtractorFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ androidx.media3.exoplayer.hls.HlsMediaChunkExtractor IsEnabledMessage(android.net.Uri r24, androidx.media3.common.Format r25, java.util.List r26, androidx.media3.common.util.TimestampAdjuster r27, java.util.Map r28, androidx.media3.extractor.ExtractorInput r29, androidx.media3.exoplayer.analytics.PlayerId r30) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 419
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.hls.DefaultHlsExtractorFactory.IsEnabledMessage(android.net.Uri, androidx.media3.common.Format, java.util.List, androidx.media3.common.util.TimestampAdjuster, java.util.Map, androidx.media3.extractor.ExtractorInput, androidx.media3.exoplayer.analytics.PlayerId):androidx.media3.exoplayer.hls.HlsMediaChunkExtractor");
    }

    @Override // androidx.media3.exoplayer.hls.HlsExtractorFactory
    public final /* bridge */ /* synthetic */ HlsExtractorFactory IsEnabledMessageCompanion(boolean z) {
        this.IsEnabledMessageCompanion = z;
        return this;
    }

    @Override // androidx.media3.exoplayer.hls.HlsExtractorFactory
    public final /* bridge */ /* synthetic */ HlsExtractorFactory ColorUtilsCompanion(SubtitleParser.Factory factory) {
        this.ToggleMessage = factory;
        return this;
    }
}
