package androidx.media3.extractor.flac;

import android.net.Uri;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.FlacFrameReader;
import androidx.media3.extractor.FlacMetadataReader;
import androidx.media3.extractor.FlacSeekTableSeekMap;
import androidx.media3.extractor.FlacStreamMetadata;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class FlacExtractor implements Extractor {
    public static final ExtractorsFactory IsEnabledMessage = new ExtractorsFactory() { // from class: androidx.media3.extractor.flac.FlacExtractor$$ExternalSyntheticLambda0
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
            return FlacExtractor.FlutterError();
        }
    };
    private TrackOutput ArtificialStackFrames;
    private FlacBinarySearchSeeker ColorUtils;
    private final ParsableByteArray ColorUtilsCompanion;
    private int FlutterError;
    private long IsEnabledMessageCompanion;
    private Metadata Messages_gKt;
    private final boolean ToggleMessage;
    private FlacStreamMetadata ToggleMessageCompanion;
    private ExtractorOutput WakelockPlusApi;
    private int WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;
    private final byte[] WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final FlacFrameReader.SampleNumberHolder WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    static /* synthetic */ Extractor[] FlutterError() {
        return new Extractor[]{new FlacExtractor()};
    }

    public FlacExtractor() {
        this(0);
    }

    public FlacExtractor(int i) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new byte[42];
        this.ColorUtilsCompanion = new ParsableByteArray(new byte[32768], 0);
        this.ToggleMessage = (i & 1) != 0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new FlacFrameReader.SampleNumberHolder();
        this.WakelockPlusApiCompanioncodec2 = 0;
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws Throwable {
        FlacMetadataReader.IsEnabledMessageCompanion(extractorInput, false);
        return FlacMetadataReader.IsEnabledMessageCompanion(extractorInput);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        this.WakelockPlusApi = extractorOutput;
        this.ArtificialStackFrames = extractorOutput.IsEnabledMessage(0, 1);
        extractorOutput.ColorUtilsCompanion();
    }

    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        boolean zIsEnabledMessage;
        FlacStreamMetadata flacStreamMetadata;
        SeekMap unseekable;
        boolean z;
        int i = this.WakelockPlusApiCompanioncodec2;
        if (i == 0) {
            this.Messages_gKt = FlacMetadataReader.IsEnabledMessage(extractorInput, !this.ToggleMessage);
            this.WakelockPlusApiCompanioncodec2 = 1;
            return 0;
        }
        if (i == 1) {
            byte[] bArr = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            extractorInput.IsEnabledMessageCompanion(bArr, 0, bArr.length);
            extractorInput.IsEnabledMessageCompanion();
            this.WakelockPlusApiCompanioncodec2 = 2;
            return 0;
        }
        if (i == 2) {
            FlacMetadataReader.FlutterError(extractorInput);
            this.WakelockPlusApiCompanioncodec2 = 3;
            return 0;
        }
        if (i == 3) {
            FlacMetadataReader.FlacStreamMetadataHolder flacStreamMetadataHolder = new FlacMetadataReader.FlacStreamMetadataHolder(this.ToggleMessageCompanion);
            do {
                zIsEnabledMessage = FlacMetadataReader.IsEnabledMessage(extractorInput, flacStreamMetadataHolder);
                flacStreamMetadata = (FlacStreamMetadata) Util.ColorUtilsCompanion(flacStreamMetadataHolder.IsEnabledMessageCompanion);
                this.ToggleMessageCompanion = flacStreamMetadata;
            } while (!zIsEnabledMessage);
            Assertions.FlutterError(flacStreamMetadata);
            this.WakelockPlusApiCodec = Math.max(this.ToggleMessageCompanion.ToggleMessage, 6);
            ((TrackOutput) Util.ColorUtilsCompanion(this.ArtificialStackFrames)).ColorUtilsCompanion(this.ToggleMessageCompanion.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.Messages_gKt));
            this.WakelockPlusApiCompanioncodec2 = 4;
            return 0;
        }
        if (i == 4) {
            this.WakelockPlusApiCompanion = FlacMetadataReader.ColorUtils(extractorInput);
            ExtractorOutput extractorOutput = (ExtractorOutput) Util.ColorUtilsCompanion(this.WakelockPlusApi);
            long jColorUtilsCompanion = extractorInput.ColorUtilsCompanion();
            long jColorUtils = extractorInput.ColorUtils();
            Assertions.FlutterError(this.ToggleMessageCompanion);
            if (this.ToggleMessageCompanion.WakelockPlusApiCodec != null) {
                unseekable = new FlacSeekTableSeekMap(this.ToggleMessageCompanion, jColorUtilsCompanion);
            } else if (jColorUtils != -1 && this.ToggleMessageCompanion.ArtificialStackFrames > 0) {
                FlacBinarySearchSeeker flacBinarySearchSeeker = new FlacBinarySearchSeeker(this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, jColorUtilsCompanion, jColorUtils);
                this.ColorUtils = flacBinarySearchSeeker;
                unseekable = flacBinarySearchSeeker.FlutterError();
            } else {
                unseekable = new SeekMap.Unseekable(this.ToggleMessageCompanion.IsEnabledMessage());
            }
            extractorOutput.IsEnabledMessageCompanion(unseekable);
            this.WakelockPlusApiCompanioncodec2 = 5;
            return 0;
        }
        if (i != 5) {
            throw new IllegalStateException();
        }
        Assertions.FlutterError(this.ArtificialStackFrames);
        Assertions.FlutterError(this.ToggleMessageCompanion);
        FlacBinarySearchSeeker flacBinarySearchSeeker2 = this.ColorUtils;
        if (flacBinarySearchSeeker2 != null && flacBinarySearchSeeker2.ColorUtils()) {
            return this.ColorUtils.ColorUtils(extractorInput, positionHolder);
        }
        if (this.IsEnabledMessageCompanion == -1) {
            this.IsEnabledMessageCompanion = FlacFrameReader.IsEnabledMessage(extractorInput, this.ToggleMessageCompanion);
        } else {
            int i2 = this.ColorUtilsCompanion.ColorUtilsCompanion;
            if (i2 < 32768) {
                int iColorUtilsCompanion = extractorInput.ColorUtilsCompanion(this.ColorUtilsCompanion.IsEnabledMessage, i2, 32768 - i2);
                z = iColorUtilsCompanion == -1;
                if (z) {
                    ParsableByteArray parsableByteArray = this.ColorUtilsCompanion;
                    if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils == 0) {
                        IsEnabledMessageCompanion();
                        return -1;
                    }
                } else {
                    ParsableByteArray parsableByteArray2 = this.ColorUtilsCompanion;
                    int i3 = i2 + iColorUtilsCompanion;
                    Assertions.ColorUtilsCompanion(i3 >= 0 && i3 <= parsableByteArray2.IsEnabledMessage.length);
                    parsableByteArray2.ColorUtilsCompanion = i3;
                }
            } else {
                z = false;
            }
            int i4 = this.ColorUtilsCompanion.ColorUtils;
            int i5 = this.FlutterError;
            int i6 = this.WakelockPlusApiCodec;
            if (i5 < i6) {
                ParsableByteArray parsableByteArray3 = this.ColorUtilsCompanion;
                parsableByteArray3.IsEnabledMessageCompanion(Math.min(i6 - i5, parsableByteArray3.ColorUtilsCompanion - parsableByteArray3.ColorUtils));
            }
            long jIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion, z);
            int i7 = this.ColorUtilsCompanion.ColorUtils - i4;
            ParsableByteArray parsableByteArray4 = this.ColorUtilsCompanion;
            Assertions.ColorUtilsCompanion(i4 >= 0 && i4 <= parsableByteArray4.ColorUtilsCompanion);
            parsableByteArray4.ColorUtils = i4;
            this.ArtificialStackFrames.FlutterError(this.ColorUtilsCompanion, i7);
            this.FlutterError += i7;
            if (jIsEnabledMessage != -1) {
                IsEnabledMessageCompanion();
                this.FlutterError = 0;
                this.IsEnabledMessageCompanion = jIsEnabledMessage;
            }
            ParsableByteArray parsableByteArray5 = this.ColorUtilsCompanion;
            if (parsableByteArray5.ColorUtilsCompanion - parsableByteArray5.ColorUtils < 16) {
                ParsableByteArray parsableByteArray6 = this.ColorUtilsCompanion;
                int i8 = parsableByteArray6.ColorUtilsCompanion - parsableByteArray6.ColorUtils;
                System.arraycopy(this.ColorUtilsCompanion.IsEnabledMessage, this.ColorUtilsCompanion.ColorUtils, this.ColorUtilsCompanion.IsEnabledMessage, 0, i8);
                ParsableByteArray parsableByteArray7 = this.ColorUtilsCompanion;
                Assertions.ColorUtilsCompanion(parsableByteArray7.ColorUtilsCompanion >= 0);
                parsableByteArray7.ColorUtils = 0;
                ParsableByteArray parsableByteArray8 = this.ColorUtilsCompanion;
                Assertions.ColorUtilsCompanion(i8 >= 0 && i8 <= parsableByteArray8.IsEnabledMessage.length);
                parsableByteArray8.ColorUtilsCompanion = i8;
            }
        }
        return 0;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        if (j == 0) {
            this.WakelockPlusApiCompanioncodec2 = 0;
        } else {
            FlacBinarySearchSeeker flacBinarySearchSeeker = this.ColorUtils;
            if (flacBinarySearchSeeker != null) {
                flacBinarySearchSeeker.ColorUtils(j2);
            }
        }
        this.IsEnabledMessageCompanion = j2 != 0 ? -1L : 0L;
        this.FlutterError = 0;
        this.ColorUtilsCompanion.ColorUtilsCompanion(0);
    }

    private long IsEnabledMessage(ParsableByteArray parsableByteArray, boolean z) {
        boolean zColorUtilsCompanion;
        Assertions.FlutterError(this.ToggleMessageCompanion);
        int i = parsableByteArray.ColorUtils;
        while (true) {
            boolean z2 = false;
            if (i > parsableByteArray.ColorUtilsCompanion - 16) {
                if (z) {
                    while (i <= parsableByteArray.ColorUtilsCompanion - this.WakelockPlusApiCodec) {
                        Assertions.ColorUtilsCompanion(i >= 0 && i <= parsableByteArray.ColorUtilsCompanion);
                        parsableByteArray.ColorUtils = i;
                        try {
                            zColorUtilsCompanion = FlacFrameReader.ColorUtilsCompanion(parsableByteArray, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                        } catch (IndexOutOfBoundsException unused) {
                            zColorUtilsCompanion = false;
                        }
                        if (parsableByteArray.ColorUtils <= parsableByteArray.ColorUtilsCompanion && zColorUtilsCompanion) {
                            if (i >= 0 && i <= parsableByteArray.ColorUtilsCompanion) {
                                z2 = true;
                            }
                            Assertions.ColorUtilsCompanion(z2);
                            parsableByteArray.ColorUtils = i;
                            return this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage;
                        }
                        i++;
                    }
                    int i2 = parsableByteArray.ColorUtilsCompanion;
                    if (i2 >= 0 && i2 <= parsableByteArray.ColorUtilsCompanion) {
                        z2 = true;
                    }
                    Assertions.ColorUtilsCompanion(z2);
                    parsableByteArray.ColorUtils = i2;
                    return -1L;
                }
                if (i >= 0 && i <= parsableByteArray.ColorUtilsCompanion) {
                    z2 = true;
                }
                Assertions.ColorUtilsCompanion(z2);
                parsableByteArray.ColorUtils = i;
                return -1L;
            }
            Assertions.ColorUtilsCompanion(i >= 0 && i <= parsableByteArray.ColorUtilsCompanion);
            parsableByteArray.ColorUtils = i;
            if (FlacFrameReader.ColorUtilsCompanion(parsableByteArray, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, this.WakelockPlusApiCompanionExternalSyntheticLambda1)) {
                if (i >= 0 && i <= parsableByteArray.ColorUtilsCompanion) {
                    z2 = true;
                }
                Assertions.ColorUtilsCompanion(z2);
                parsableByteArray.ColorUtils = i;
                return this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage;
            }
            i++;
        }
    }

    private void IsEnabledMessageCompanion() {
        ((TrackOutput) Util.ColorUtilsCompanion(this.ArtificialStackFrames)).ColorUtilsCompanion((this.IsEnabledMessageCompanion * 1000000) / ((long) ((FlacStreamMetadata) Util.ColorUtilsCompanion(this.ToggleMessageCompanion)).ToggleMessageCompanion), 1, this.FlutterError, 0, null);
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
