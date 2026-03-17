package androidx.media3.extractor.ogg;

import android.net.Uri;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes6.dex */
public class OggExtractor implements Extractor {
    public static final ExtractorsFactory IsEnabledMessageCompanion = new ExtractorsFactory() { // from class: androidx.media3.extractor.ogg.OggExtractor$$ExternalSyntheticLambda0
        @Override // androidx.media3.extractor.ExtractorsFactory
        public final /* synthetic */ ExtractorsFactory ColorUtils(SubtitleParser.Factory factory) {
            return ExtractorsFactory.CC.ColorUtilsCompanion(this);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final /* synthetic */ ExtractorsFactory FlutterError(boolean z) {
            return ExtractorsFactory.CC.ColorUtils(this);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final /* synthetic */ Extractor[] FlutterError(Uri uri, Map map) {
            return ExtractorsFactory.CC.IsEnabledMessageCompanion(this);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] ColorUtils() {
            return OggExtractor.FlutterError();
        }
    };
    private StreamReader ColorUtilsCompanion;
    private ExtractorOutput FlutterError;
    private boolean IsEnabledMessage;

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    static /* synthetic */ Extractor[] FlutterError() {
        return new Extractor[]{new OggExtractor()};
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        try {
            return ColorUtils(extractorInput);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        StreamReader streamReader = this.ColorUtilsCompanion;
        if (streamReader != null) {
            streamReader.IsEnabledMessage(j, j2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e3  */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int IsEnabledMessage(androidx.media3.extractor.ExtractorInput r19, androidx.media3.extractor.PositionHolder r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.ogg.OggExtractor.IsEnabledMessage(androidx.media3.extractor.ExtractorInput, androidx.media3.extractor.PositionHolder):int");
    }

    @EnsuresNonNullIf
    private boolean ColorUtils(ExtractorInput extractorInput) throws IOException {
        OggPageHeader oggPageHeader = new OggPageHeader();
        if (oggPageHeader.ColorUtilsCompanion(extractorInput, true) && (oggPageHeader.Messages_gKt & 2) == 2) {
            int iMin = Math.min(oggPageHeader.ColorUtils, 8);
            ParsableByteArray parsableByteArray = new ParsableByteArray(iMin);
            extractorInput.IsEnabledMessageCompanion(parsableByteArray.IsEnabledMessage, 0, iMin);
            Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
            parsableByteArray.ColorUtils = 0;
            if (FlacReader.FlutterError(parsableByteArray)) {
                this.ColorUtilsCompanion = new FlacReader();
            } else {
                Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
                parsableByteArray.ColorUtils = 0;
                if (VorbisReader.ColorUtilsCompanion(parsableByteArray)) {
                    this.ColorUtilsCompanion = new VorbisReader();
                } else {
                    Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
                    parsableByteArray.ColorUtils = 0;
                    if (OpusReader.FlutterError(parsableByteArray)) {
                        this.ColorUtilsCompanion = new OpusReader();
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        this.FlutterError = extractorOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ Extractor ColorUtils() {
        return Extractor.CC.ColorUtilsCompanion(this);
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ List IsEnabledMessage() {
        return Extractor.CC.FlutterError();
    }
}
