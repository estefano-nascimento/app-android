package androidx.media3.extractor;

import android.net.Uri;
import androidx.media3.common.FileTypes;
import androidx.media3.common.Format;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.extractor.amr.AmrExtractor;
import androidx.media3.extractor.avi.AviExtractor;
import androidx.media3.extractor.avif.AvifExtractor;
import androidx.media3.extractor.bmp.BmpExtractor;
import androidx.media3.extractor.flac.FlacExtractor;
import androidx.media3.extractor.flv.FlvExtractor;
import androidx.media3.extractor.heif.HeifExtractor;
import androidx.media3.extractor.jpeg.JpegExtractor;
import androidx.media3.extractor.mkv.MatroskaExtractor;
import androidx.media3.extractor.mp3.Mp3Extractor;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.mp4.Mp4Extractor;
import androidx.media3.extractor.ogg.OggExtractor;
import androidx.media3.extractor.png.PngExtractor;
import androidx.media3.extractor.text.DefaultSubtitleParserFactory;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.SubtitleTranscodingExtractor;
import androidx.media3.extractor.ts.Ac3Extractor;
import androidx.media3.extractor.ts.Ac4Extractor;
import androidx.media3.extractor.ts.AdtsExtractor;
import androidx.media3.extractor.ts.DefaultTsPayloadReaderFactory;
import androidx.media3.extractor.ts.PsExtractor;
import androidx.media3.extractor.wav.WavExtractor;
import androidx.media3.extractor.webp.WebpExtractor;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultExtractorsFactory implements ExtractorsFactory {
    private static final int[] ColorUtils = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    private static final ExtensionLoader FlutterError = new ExtensionLoader(new ExtensionLoader.ConstructorSupplier() { // from class: androidx.media3.extractor.DefaultExtractorsFactory$$ExternalSyntheticLambda0
        @Override // androidx.media3.extractor.DefaultExtractorsFactory.ExtensionLoader.ConstructorSupplier
        public final Constructor IsEnabledMessageCompanion() {
            return DefaultExtractorsFactory.IsEnabledMessage();
        }
    });
    private static final ExtensionLoader IsEnabledMessage = new ExtensionLoader(new ExtensionLoader.ConstructorSupplier() { // from class: androidx.media3.extractor.DefaultExtractorsFactory$$ExternalSyntheticLambda1
        @Override // androidx.media3.extractor.DefaultExtractorsFactory.ExtensionLoader.ConstructorSupplier
        public final Constructor IsEnabledMessageCompanion() {
            return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(Extractor.class).getConstructor(new Class[0]);
        }
    });
    private int ArtificialStackFrames;
    private ImmutableList<Format> CoroutineDebuggingKt;
    private int ICustomTabsCallbackDefault;
    private int IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private int ToggleMessage;
    private boolean ToggleMessageCompanion;
    private int WakelockPlusApi;
    private int WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private int WakelockPlusApiCompanioncodec2;
    private int ICustomTabsCallback = 1;
    private int _BOUNDARY = TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES;
    private SubtitleParser.Factory WakelockPlusApiCompanionExternalSyntheticLambda1 = new DefaultSubtitleParserFactory();
    private boolean _CREATION = true;

    public final DefaultExtractorsFactory IsEnabledMessageCompanion(boolean z) {
        synchronized (this) {
            this.Messages_gKt = z;
        }
        return this;
    }

    public final DefaultExtractorsFactory ColorUtilsCompanion(boolean z) {
        synchronized (this) {
            this.ToggleMessageCompanion = z;
        }
        return this;
    }

    public final DefaultExtractorsFactory ColorUtils(int i) {
        synchronized (this) {
            this.WakelockPlusApiCodec = i;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.media3.extractor.ExtractorsFactory
    @Deprecated
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public DefaultExtractorsFactory FlutterError(boolean z) {
        synchronized (this) {
            this._CREATION = z;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.media3.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
    public DefaultExtractorsFactory ColorUtils(SubtitleParser.Factory factory) {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = factory;
        }
        return this;
    }

    public final DefaultExtractorsFactory ColorUtilsCompanion(int i) {
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 = 1;
        }
        return this;
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final Extractor[] ColorUtils() {
        Extractor[] extractorArrFlutterError;
        synchronized (this) {
            extractorArrFlutterError = FlutterError(Uri.EMPTY, new HashMap());
        }
        return extractorArrFlutterError;
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final Extractor[] FlutterError(Uri uri, Map<String, List<String>> map) {
        Extractor[] extractorArr;
        synchronized (this) {
            int[] iArr = ColorUtils;
            ArrayList arrayList = new ArrayList(iArr.length);
            int iColorUtils = FileTypes.ColorUtils(map);
            if (iColorUtils != -1) {
                IsEnabledMessage(iColorUtils, arrayList);
            }
            int iColorUtils2 = FileTypes.ColorUtils(uri);
            if (iColorUtils2 != -1 && iColorUtils2 != iColorUtils) {
                IsEnabledMessage(iColorUtils2, arrayList);
            }
            for (int i : iArr) {
                if (i != iColorUtils && i != iColorUtils2) {
                    IsEnabledMessage(i, arrayList);
                }
            }
            extractorArr = new Extractor[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Extractor subtitleTranscodingExtractor = arrayList.get(i2);
                if (this._CREATION && !(subtitleTranscodingExtractor.ColorUtils() instanceof FragmentedMp4Extractor) && !(subtitleTranscodingExtractor.ColorUtils() instanceof Mp4Extractor) && !(subtitleTranscodingExtractor.ColorUtils() instanceof androidx.media3.extractor.ts.TsExtractor) && !(subtitleTranscodingExtractor.ColorUtils() instanceof AviExtractor) && !(subtitleTranscodingExtractor.ColorUtils() instanceof MatroskaExtractor)) {
                    subtitleTranscodingExtractor = new SubtitleTranscodingExtractor(subtitleTranscodingExtractor, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                }
                extractorArr[i2] = subtitleTranscodingExtractor;
            }
        }
        return extractorArr;
    }

    private void IsEnabledMessage(int i, List<Extractor> list) {
        switch (i) {
            case 0:
                list.add(new Ac3Extractor());
                break;
            case 1:
                list.add(new Ac4Extractor());
                break;
            case 2:
                list.add(new AdtsExtractor(this.IsEnabledMessageCompanion | (this.Messages_gKt ? 1 : 0) | (this.ToggleMessageCompanion ? 2 : 0)));
                break;
            case 3:
                list.add(new AmrExtractor(this.ToggleMessage | (this.Messages_gKt ? 1 : 0) | (this.ToggleMessageCompanion ? 2 : 0)));
                break;
            case 4:
                Extractor extractorFlutterError = FlutterError.FlutterError(Integer.valueOf(this.WakelockPlusApi));
                if (extractorFlutterError != null) {
                    list.add(extractorFlutterError);
                } else {
                    list.add(new FlacExtractor(this.WakelockPlusApi));
                }
                break;
            case 5:
                list.add(new FlvExtractor());
                break;
            case 6:
                list.add(new MatroskaExtractor(this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApiCompanionExternalSyntheticLambda0 | (this._CREATION ? 0 : 2)));
                break;
            case 7:
                list.add(new Mp3Extractor(this.WakelockPlusApiCodec | (this.Messages_gKt ? 1 : 0) | (this.ToggleMessageCompanion ? 2 : 0)));
                break;
            case 8:
                list.add(new FragmentedMp4Extractor(this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApiCompanion | (this._CREATION ? 0 : 32)));
                list.add(new Mp4Extractor(this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ArtificialStackFrames | (this._CREATION ? 0 : 16)));
                break;
            case 9:
                list.add(new OggExtractor());
                break;
            case 10:
                list.add(new PsExtractor());
                break;
            case 11:
                if (this.CoroutineDebuggingKt == null) {
                    this.CoroutineDebuggingKt = ImmutableList.of();
                }
                list.add(new androidx.media3.extractor.ts.TsExtractor(this.ICustomTabsCallback, !this._CREATION ? 1 : 0, this.WakelockPlusApiCompanionExternalSyntheticLambda1, new TimestampAdjuster(0L), new DefaultTsPayloadReaderFactory(this.ICustomTabsCallbackDefault, this.CoroutineDebuggingKt), this._BOUNDARY));
                break;
            case 12:
                list.add(new WavExtractor());
                break;
            case 14:
                list.add(new JpegExtractor(this.WakelockPlusApiCompanioncodec2));
                break;
            case 15:
                Extractor extractorFlutterError2 = IsEnabledMessage.FlutterError(new Object[0]);
                if (extractorFlutterError2 != null) {
                    list.add(extractorFlutterError2);
                }
                break;
            case 16:
                list.add(new AviExtractor(!this._CREATION ? 1 : 0, this.WakelockPlusApiCompanionExternalSyntheticLambda1));
                break;
            case 17:
                list.add(new PngExtractor());
                break;
            case 18:
                list.add(new WebpExtractor());
                break;
            case 19:
                list.add(new BmpExtractor());
                break;
            case 20:
                int i2 = this.ArtificialStackFrames;
                if ((i2 & 2) == 0 && (i2 & 4) == 0) {
                    list.add(new HeifExtractor());
                    break;
                }
                break;
            case 21:
                list.add(new AvifExtractor());
                break;
        }
    }

    static final class ExtensionLoader {
        private Constructor<? extends Extractor> ColorUtilsCompanion;
        private final ConstructorSupplier IsEnabledMessage;
        private final AtomicBoolean IsEnabledMessageCompanion = new AtomicBoolean(false);

        public interface ConstructorSupplier {
            Constructor<? extends Extractor> IsEnabledMessageCompanion() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException;
        }

        public ExtensionLoader(ConstructorSupplier constructorSupplier) {
            this.IsEnabledMessage = constructorSupplier;
        }

        public final Extractor FlutterError(Object... objArr) {
            Constructor<? extends Extractor> constructorColorUtils = ColorUtils();
            if (constructorColorUtils == null) {
                return null;
            }
            try {
                return constructorColorUtils.newInstance(objArr);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating extractor", e);
            }
        }

        private Constructor<? extends Extractor> ColorUtils() {
            synchronized (this.IsEnabledMessageCompanion) {
                if (this.IsEnabledMessageCompanion.get()) {
                    return this.ColorUtilsCompanion;
                }
                try {
                    return this.IsEnabledMessage.IsEnabledMessageCompanion();
                } catch (ClassNotFoundException unused) {
                    this.IsEnabledMessageCompanion.set(true);
                    return this.ColorUtilsCompanion;
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating extension", e);
                }
            }
        }
    }

    public static /* synthetic */ Constructor IsEnabledMessage() {
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(Extractor.class).getConstructor(Integer.TYPE);
        }
        return null;
    }
}
