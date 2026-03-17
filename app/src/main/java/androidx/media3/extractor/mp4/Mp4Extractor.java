package androidx.media3.extractor.mp4;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SniffFailure;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.TrueHdSampleRechunker;
import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import androidx.media3.extractor.mp4.Atom;
import androidx.media3.extractor.mp4.SefReader;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.SubtitleTranscodingExtractorOutput;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class Mp4Extractor implements Extractor, SeekMap {

    @Deprecated
    public static final ExtractorsFactory ColorUtilsCompanion = new ExtractorsFactory() { // from class: androidx.media3.extractor.mp4.Mp4Extractor$$ExternalSyntheticLambda1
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
            return Mp4Extractor.IsEnabledMessageCompanion();
        }
    };
    private int ArtificialStackFrames;
    private long[][] ColorUtils;
    private int CoroutineDebuggingKt;
    public final int FlutterError;
    private final ParsableByteArray ICustomTabsCallback;
    private int ICustomTabsCallbackDefault;
    private int ICustomTabsCallbackStub;
    private final ParsableByteArray ICustomTabsCallbackStubProxy;
    private boolean ICustomTabsCallback_Parcel;
    private int ICustomTabsService;
    private int ICustomTabsServiceDefault;
    private final List<Metadata.Entry> ICustomTabsServiceStubProxy;
    private final SefReader ICustomTabsService_Parcel;
    private Mp4Track[] IEngagementSignalsCallbackDefault;
    public ExtractorOutput IsEnabledMessage;
    public final SubtitleParser.Factory IsEnabledMessageCompanion;
    private int Messages_gKt;
    private long ToggleMessage;
    private final ParsableByteArray ToggleMessageCompanion;
    private int WakelockPlusApi;
    private int WakelockPlusApiCodec;
    private ParsableByteArray WakelockPlusApiCompanion;
    private final ArrayDeque<Atom.ContainerAtom> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private ImmutableList<SniffFailure> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long WakelockPlusApiCompanioncodec2;
    private final ParsableByteArray _BOUNDARY;
    private MotionPhotoMetadata _CREATION;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    static /* synthetic */ Track IsEnabledMessageCompanion(Track track) {
        return track;
    }

    @Override // androidx.media3.extractor.SeekMap
    public final boolean ColorUtilsCompanion() {
        return true;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    static /* synthetic */ Extractor[] ColorUtilsCompanion(SubtitleParser.Factory factory) {
        return new Extractor[]{new Mp4Extractor(factory)};
    }

    static /* synthetic */ Extractor[] IsEnabledMessageCompanion() {
        return new Extractor[]{new Mp4Extractor(SubtitleParser.Factory.ColorUtilsCompanion, 16)};
    }

    @Deprecated
    public Mp4Extractor() {
        this(SubtitleParser.Factory.ColorUtilsCompanion, 16);
    }

    private Mp4Extractor(SubtitleParser.Factory factory) {
        this(factory, 0);
    }

    public Mp4Extractor(SubtitleParser.Factory factory, int i) {
        this.IsEnabledMessageCompanion = factory;
        this.FlutterError = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = ImmutableList.of();
        this.ICustomTabsCallbackDefault = (i & 4) != 0 ? 3 : 0;
        this.ICustomTabsService_Parcel = new SefReader();
        this.ICustomTabsServiceStubProxy = new ArrayList();
        this.ToggleMessageCompanion = new ParsableByteArray(16);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new ArrayDeque<>();
        this._BOUNDARY = new ParsableByteArray(NalUnitUtil.ColorUtils);
        this.ICustomTabsCallback = new ParsableByteArray(4);
        this.ICustomTabsCallbackStubProxy = new ParsableByteArray();
        this.ICustomTabsService = -1;
        this.IsEnabledMessage = ExtractorOutput.IEngagementSignalsCallbackStubProxy;
        this.IEngagementSignalsCallbackDefault = new Mp4Track[0];
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        SniffFailure sniffFailureColorUtilsCompanion = Sniffer.ColorUtilsCompanion(extractorInput, (this.FlutterError & 2) != 0);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = sniffFailureColorUtilsCompanion != null ? ImmutableList.of(sniffFailureColorUtilsCompanion) : ImmutableList.of();
        return sniffFailureColorUtilsCompanion == null;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        if ((this.FlutterError & 16) == 0) {
            extractorOutput = new SubtitleTranscodingExtractorOutput(extractorOutput, this.IsEnabledMessageCompanion);
        }
        this.IsEnabledMessage = extractorOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.clear();
        this.Messages_gKt = 0;
        this.ICustomTabsService = -1;
        this.CoroutineDebuggingKt = 0;
        this.ICustomTabsServiceDefault = 0;
        this.ICustomTabsCallbackStub = 0;
        if (j == 0) {
            if (this.ICustomTabsCallbackDefault == 3) {
                SefReader sefReader = this.ICustomTabsService_Parcel;
                sefReader.ColorUtils.clear();
                sefReader.IsEnabledMessage = 0;
                this.ICustomTabsServiceStubProxy.clear();
                return;
            }
            this.ICustomTabsCallbackDefault = 0;
            this.Messages_gKt = 0;
            return;
        }
        for (Mp4Track mp4Track : this.IEngagementSignalsCallbackDefault) {
            FlutterError(mp4Track, j2);
            if (mp4Track.IsEnabledMessageCompanion != null) {
                TrueHdSampleRechunker trueHdSampleRechunker = mp4Track.IsEnabledMessageCompanion;
                trueHdSampleRechunker.FlutterError = false;
                trueHdSampleRechunker.IsEnabledMessageCompanion = 0;
            }
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        int i;
        boolean z;
        Atom.ContainerAtom containerAtomPeek;
        while (true) {
            int i2 = this.ICustomTabsCallbackDefault;
            int i3 = 2;
            int i4 = 8;
            if (i2 == 0) {
                if (this.Messages_gKt == 0) {
                    if (!extractorInput.ColorUtilsCompanion(this.ToggleMessageCompanion.IsEnabledMessage, 0, 8, true)) {
                        if (this.WakelockPlusApiCodec != 2 || (this.FlutterError & 2) == 0) {
                            return -1;
                        }
                        TrackOutput trackOutputIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(0, 4);
                        MotionPhotoMetadata motionPhotoMetadata = this._CREATION;
                        Metadata metadata = motionPhotoMetadata == null ? null : new Metadata(motionPhotoMetadata);
                        Format.Builder builder = new Format.Builder();
                        builder.ICustomTabsCallbackStub = metadata;
                        trackOutputIsEnabledMessage.ColorUtilsCompanion(new Format(builder, (byte) 0));
                        this.IsEnabledMessage.ColorUtilsCompanion();
                        this.IsEnabledMessage.IsEnabledMessageCompanion(new SeekMap.Unseekable(C.TIME_UNSET));
                        return -1;
                    }
                    this.Messages_gKt = 8;
                    ParsableByteArray parsableByteArray = this.ToggleMessageCompanion;
                    Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
                    parsableByteArray.ColorUtils = 0;
                    this.ToggleMessage = this.ToggleMessageCompanion.ICustomTabsCallbackDefault();
                    this.WakelockPlusApi = this.ToggleMessageCompanion.FlutterError();
                }
                long j = this.ToggleMessage;
                if (j == 1) {
                    extractorInput.IsEnabledMessage(this.ToggleMessageCompanion.IsEnabledMessage, 8, 8);
                    this.Messages_gKt += 8;
                    this.ToggleMessage = this.ToggleMessageCompanion.ICustomTabsCallback();
                } else if (j == 0) {
                    long jColorUtils = extractorInput.ColorUtils();
                    if (jColorUtils == -1 && (containerAtomPeek = this.WakelockPlusApiCompanionExternalSyntheticLambda0.peek()) != null) {
                        jColorUtils = containerAtomPeek.IsEnabledMessageCompanion;
                    }
                    if (jColorUtils != -1) {
                        this.ToggleMessage = (jColorUtils - extractorInput.ColorUtilsCompanion()) + ((long) this.Messages_gKt);
                    }
                }
                long j2 = this.ToggleMessage;
                int i5 = this.Messages_gKt;
                if (j2 < i5) {
                    throw ParserException.IsEnabledMessageCompanion("Atom size less than header length (unsupported).");
                }
                int i6 = this.WakelockPlusApi;
                if (i6 == 1836019574 || i6 == 1953653099 || i6 == 1835297121 || i6 == 1835626086 || i6 == 1937007212 || i6 == 1701082227 || i6 == 1835365473) {
                    long jColorUtilsCompanion = extractorInput.ColorUtilsCompanion();
                    long j3 = this.ToggleMessage;
                    long j4 = this.Messages_gKt;
                    long j5 = (jColorUtilsCompanion + j3) - j4;
                    if (j3 != j4 && this.WakelockPlusApi == 1835365473) {
                        this.ICustomTabsCallbackStubProxy.ColorUtilsCompanion(8);
                        extractorInput.IsEnabledMessageCompanion(this.ICustomTabsCallbackStubProxy.IsEnabledMessage, 0, 8);
                        AtomParsers.ColorUtilsCompanion(this.ICustomTabsCallbackStubProxy);
                        extractorInput.IsEnabledMessageCompanion(this.ICustomTabsCallbackStubProxy.ColorUtils);
                        extractorInput.IsEnabledMessageCompanion();
                    }
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.push(new Atom.ContainerAtom(this.WakelockPlusApi, j5));
                    if (this.ToggleMessage == this.Messages_gKt) {
                        IsEnabledMessageCompanion(j5);
                    } else {
                        this.ICustomTabsCallbackDefault = 0;
                        this.Messages_gKt = 0;
                    }
                } else if (i6 == 1835296868 || i6 == 1836476516 || i6 == 1751411826 || i6 == 1937011556 || i6 == 1937011827 || i6 == 1937011571 || i6 == 1668576371 || i6 == 1701606260 || i6 == 1937011555 || i6 == 1937011578 || i6 == 1937013298 || i6 == 1937007471 || i6 == 1668232756 || i6 == 1953196132 || i6 == 1718909296 || i6 == 1969517665 || i6 == 1801812339 || i6 == 1768715124) {
                    Assertions.FlutterError(i5 == 8);
                    Assertions.FlutterError(this.ToggleMessage <= 2147483647L);
                    ParsableByteArray parsableByteArray2 = new ParsableByteArray((int) this.ToggleMessage);
                    System.arraycopy(this.ToggleMessageCompanion.IsEnabledMessage, 0, parsableByteArray2.IsEnabledMessage, 0, 8);
                    this.WakelockPlusApiCompanion = parsableByteArray2;
                    this.ICustomTabsCallbackDefault = 1;
                } else {
                    long jColorUtilsCompanion2 = extractorInput.ColorUtilsCompanion();
                    int i7 = this.Messages_gKt;
                    long j6 = jColorUtilsCompanion2 - ((long) i7);
                    if (this.WakelockPlusApi == 1836086884) {
                        long j7 = i7;
                        this._CREATION = new MotionPhotoMetadata(0L, j6, C.TIME_UNSET, j6 + j7, this.ToggleMessage - j7);
                    }
                    this.WakelockPlusApiCompanion = null;
                    this.ICustomTabsCallbackDefault = 1;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            SefReader sefReader = this.ICustomTabsService_Parcel;
                            List<Metadata.Entry> list = this.ICustomTabsServiceStubProxy;
                            int i8 = sefReader.IsEnabledMessage;
                            if (i8 != 0) {
                                if (i8 != 1) {
                                    short s = 2817;
                                    short s2 = 2816;
                                    short s3 = 2192;
                                    if (i8 != 2) {
                                        if (i8 != 3) {
                                            throw new IllegalStateException();
                                        }
                                        long jColorUtilsCompanion3 = extractorInput.ColorUtilsCompanion();
                                        int iColorUtils = (int) ((extractorInput.ColorUtils() - extractorInput.ColorUtilsCompanion()) - ((long) sefReader.IsEnabledMessageCompanion));
                                        ParsableByteArray parsableByteArray3 = new ParsableByteArray(iColorUtils);
                                        extractorInput.IsEnabledMessage(parsableByteArray3.IsEnabledMessage, 0, iColorUtils);
                                        for (int i9 = 0; i9 < sefReader.ColorUtils.size(); i9++) {
                                            SefReader.DataReference dataReference = sefReader.ColorUtils.get(i9);
                                            int i10 = (int) (dataReference.ColorUtils - jColorUtilsCompanion3);
                                            Assertions.ColorUtilsCompanion(i10 >= 0 && i10 <= parsableByteArray3.ColorUtilsCompanion);
                                            parsableByteArray3.ColorUtils = i10;
                                            parsableByteArray3.IsEnabledMessageCompanion(4);
                                            int iIsEnabledMessageCompanion = parsableByteArray3.IsEnabledMessageCompanion();
                                            int iColorUtils2 = SefReader.ColorUtils(parsableByteArray3.FlutterError(iIsEnabledMessageCompanion));
                                            int i11 = dataReference.IsEnabledMessage;
                                            if (iColorUtils2 == 2192) {
                                                list.add(SefReader.ColorUtils(parsableByteArray3, i11 - (iIsEnabledMessageCompanion + 8)));
                                            } else if (iColorUtils2 != 2816 && iColorUtils2 != 2817 && iColorUtils2 != 2819 && iColorUtils2 != 2820) {
                                                throw new IllegalStateException();
                                            }
                                        }
                                        positionHolder.ColorUtils = 0L;
                                    } else {
                                        long jColorUtils2 = extractorInput.ColorUtils();
                                        int i12 = sefReader.IsEnabledMessageCompanion - 20;
                                        ParsableByteArray parsableByteArray4 = new ParsableByteArray(i12);
                                        extractorInput.IsEnabledMessage(parsableByteArray4.IsEnabledMessage, 0, i12);
                                        int i13 = 0;
                                        while (i13 < i12 / 12) {
                                            parsableByteArray4.IsEnabledMessageCompanion(i3);
                                            short sToggleMessage = parsableByteArray4.ToggleMessage();
                                            if (sToggleMessage == s3 || sToggleMessage == s2 || sToggleMessage == s || sToggleMessage == 2819 || sToggleMessage == 2820) {
                                                sefReader.ColorUtils.add(new SefReader.DataReference(sToggleMessage, (jColorUtils2 - ((long) sefReader.IsEnabledMessageCompanion)) - ((long) parsableByteArray4.IsEnabledMessageCompanion()), parsableByteArray4.IsEnabledMessageCompanion()));
                                            } else {
                                                parsableByteArray4.IsEnabledMessageCompanion(i4);
                                            }
                                            i13++;
                                            s = 2817;
                                            s2 = 2816;
                                            i3 = 2;
                                            i4 = 8;
                                            s3 = 2192;
                                        }
                                        if (sefReader.ColorUtils.isEmpty()) {
                                            positionHolder.ColorUtils = 0L;
                                        } else {
                                            sefReader.IsEnabledMessage = 3;
                                            positionHolder.ColorUtils = sefReader.ColorUtils.get(0).ColorUtils;
                                        }
                                    }
                                } else {
                                    ParsableByteArray parsableByteArray5 = new ParsableByteArray(8);
                                    extractorInput.IsEnabledMessage(parsableByteArray5.IsEnabledMessage, 0, 8);
                                    sefReader.IsEnabledMessageCompanion = parsableByteArray5.IsEnabledMessageCompanion() + 8;
                                    if (parsableByteArray5.FlutterError() != 1397048916) {
                                        positionHolder.ColorUtils = 0L;
                                    } else {
                                        positionHolder.ColorUtils = extractorInput.ColorUtilsCompanion() - ((long) (sefReader.IsEnabledMessageCompanion - 12));
                                        sefReader.IsEnabledMessage = 2;
                                    }
                                }
                                i = 1;
                            } else {
                                long jColorUtils3 = extractorInput.ColorUtils();
                                positionHolder.ColorUtils = (jColorUtils3 == -1 || jColorUtils3 < 8) ? 0L : jColorUtils3 - 8;
                                i = 1;
                                sefReader.IsEnabledMessage = 1;
                            }
                            if (positionHolder.ColorUtils == 0) {
                                this.ICustomTabsCallbackDefault = 0;
                                this.Messages_gKt = 0;
                            }
                            return i;
                        }
                        throw new IllegalStateException();
                    }
                    long jColorUtilsCompanion4 = extractorInput.ColorUtilsCompanion();
                    if (this.ICustomTabsService == -1) {
                        long j8 = Long.MAX_VALUE;
                        long j9 = Long.MAX_VALUE;
                        long j10 = Long.MAX_VALUE;
                        int i14 = -1;
                        int i15 = -1;
                        boolean z2 = true;
                        boolean z3 = true;
                        int i16 = 0;
                        while (true) {
                            Mp4Track[] mp4TrackArr = this.IEngagementSignalsCallbackDefault;
                            if (i16 >= mp4TrackArr.length) {
                                break;
                            }
                            Mp4Track mp4Track = mp4TrackArr[i16];
                            int i17 = mp4Track.ColorUtils;
                            if (i17 != mp4Track.ColorUtilsCompanion.IsEnabledMessageCompanion) {
                                long j11 = mp4Track.ColorUtilsCompanion.IsEnabledMessage[i17];
                                long j12 = ((long[][]) Util.ColorUtilsCompanion(this.ColorUtils))[i16][i17];
                                long j13 = j11 - jColorUtilsCompanion4;
                                boolean z4 = j13 < 0 || j13 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                                if ((!z4 && z3) || (z4 == z3 && j13 < j10)) {
                                    z3 = z4;
                                    j9 = j12;
                                    i15 = i16;
                                    j10 = j13;
                                }
                                if (j12 < j8) {
                                    z2 = z4;
                                    j8 = j12;
                                    i14 = i16;
                                }
                            }
                            i16++;
                        }
                        if (j8 == Long.MAX_VALUE || !z2 || j9 < j8 + 10485760) {
                            i14 = i15;
                        }
                        this.ICustomTabsService = i14;
                        if (i14 == -1) {
                            return -1;
                        }
                    }
                    Mp4Track mp4Track2 = this.IEngagementSignalsCallbackDefault[this.ICustomTabsService];
                    TrackOutput trackOutput = mp4Track2.IsEnabledMessage;
                    int i18 = mp4Track2.ColorUtils;
                    long j14 = mp4Track2.ColorUtilsCompanion.IsEnabledMessage[i18];
                    int i19 = mp4Track2.ColorUtilsCompanion.WakelockPlusApi[i18];
                    TrueHdSampleRechunker trueHdSampleRechunker = mp4Track2.IsEnabledMessageCompanion;
                    long j15 = (j14 - jColorUtilsCompanion4) + ((long) this.CoroutineDebuggingKt);
                    if (j15 < 0 || j15 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        positionHolder.ColorUtils = j14;
                        return 1;
                    }
                    if (mp4Track2.FlutterError.Messages_gKt == 1) {
                        j15 += 8;
                        i19 -= 8;
                    }
                    extractorInput.IsEnabledMessageCompanion((int) j15);
                    if (mp4Track2.FlutterError.ToggleMessageCompanion == 0) {
                        if (MimeTypes.AUDIO_AC4.equals(mp4Track2.FlutterError.ColorUtilsCompanion.MediaBrowserCompatApi21Impl)) {
                            if (this.ICustomTabsServiceDefault == 0) {
                                Ac4Util.IsEnabledMessage(i19, this.ICustomTabsCallbackStubProxy);
                                trackOutput.FlutterError(this.ICustomTabsCallbackStubProxy, 7);
                                this.ICustomTabsServiceDefault += 7;
                            }
                            i19 += 7;
                        } else if (trueHdSampleRechunker != null) {
                            trueHdSampleRechunker.ColorUtilsCompanion(extractorInput);
                        }
                        while (true) {
                            int i20 = this.ICustomTabsServiceDefault;
                            if (i20 >= i19) {
                                break;
                            }
                            int iColorUtils3 = trackOutput.ColorUtils(extractorInput, i19 - i20, false);
                            this.CoroutineDebuggingKt += iColorUtils3;
                            this.ICustomTabsServiceDefault += iColorUtils3;
                            this.ICustomTabsCallbackStub -= iColorUtils3;
                        }
                    } else {
                        byte[] bArr = this.ICustomTabsCallback.IsEnabledMessage;
                        bArr[0] = 0;
                        bArr[1] = 0;
                        bArr[2] = 0;
                        int i21 = mp4Track2.FlutterError.ToggleMessageCompanion;
                        int i22 = 4 - mp4Track2.FlutterError.ToggleMessageCompanion;
                        while (this.ICustomTabsServiceDefault < i19) {
                            int i23 = this.ICustomTabsCallbackStub;
                            if (i23 == 0) {
                                extractorInput.IsEnabledMessage(bArr, i22, i21);
                                this.CoroutineDebuggingKt += i21;
                                ParsableByteArray parsableByteArray6 = this.ICustomTabsCallback;
                                Assertions.ColorUtilsCompanion(parsableByteArray6.ColorUtilsCompanion >= 0);
                                parsableByteArray6.ColorUtils = 0;
                                int iFlutterError = this.ICustomTabsCallback.FlutterError();
                                if (iFlutterError < 0) {
                                    throw ParserException.ColorUtils("Invalid NAL length", null);
                                }
                                this.ICustomTabsCallbackStub = iFlutterError;
                                ParsableByteArray parsableByteArray7 = this._BOUNDARY;
                                Assertions.ColorUtilsCompanion(parsableByteArray7.ColorUtilsCompanion >= 0);
                                parsableByteArray7.ColorUtils = 0;
                                trackOutput.FlutterError(this._BOUNDARY, 4);
                                this.ICustomTabsServiceDefault += 4;
                                i19 += i22;
                            } else {
                                int iColorUtils4 = trackOutput.ColorUtils(extractorInput, i23, false);
                                this.CoroutineDebuggingKt += iColorUtils4;
                                this.ICustomTabsServiceDefault += iColorUtils4;
                                this.ICustomTabsCallbackStub -= iColorUtils4;
                            }
                        }
                    }
                    int i24 = i19;
                    long j16 = mp4Track2.ColorUtilsCompanion.ToggleMessage[i18];
                    int i25 = mp4Track2.ColorUtilsCompanion.ColorUtilsCompanion[i18];
                    if (trueHdSampleRechunker != null) {
                        trueHdSampleRechunker.IsEnabledMessage(trackOutput, j16, i25, i24, 0, null);
                        if (i18 + 1 == mp4Track2.ColorUtilsCompanion.IsEnabledMessageCompanion) {
                            trueHdSampleRechunker.FlutterError(trackOutput, null);
                        }
                    } else {
                        trackOutput.ColorUtilsCompanion(j16, i25, i24, 0, null);
                    }
                    mp4Track2.ColorUtils++;
                    this.ICustomTabsService = -1;
                    this.CoroutineDebuggingKt = 0;
                    this.ICustomTabsServiceDefault = 0;
                    this.ICustomTabsCallbackStub = 0;
                    return 0;
                }
                long j17 = this.ToggleMessage - ((long) this.Messages_gKt);
                long jColorUtilsCompanion5 = extractorInput.ColorUtilsCompanion();
                ParsableByteArray parsableByteArray8 = this.WakelockPlusApiCompanion;
                if (parsableByteArray8 != null) {
                    extractorInput.IsEnabledMessage(parsableByteArray8.IsEnabledMessage, this.Messages_gKt, (int) j17);
                    if (this.WakelockPlusApi != 1718909296) {
                        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0.isEmpty()) {
                            this.WakelockPlusApiCompanionExternalSyntheticLambda0.peek().ColorUtils.add(new Atom.LeafAtom(this.WakelockPlusApi, parsableByteArray8));
                        }
                    } else {
                        this.ICustomTabsCallback_Parcel = true;
                        Assertions.ColorUtilsCompanion(8 <= parsableByteArray8.ColorUtilsCompanion);
                        parsableByteArray8.ColorUtils = 8;
                        int iFlutterError2 = parsableByteArray8.FlutterError();
                        int i26 = iFlutterError2 != 1751476579 ? iFlutterError2 != 1903435808 ? 0 : 1 : 2;
                        if (i26 == 0) {
                            parsableByteArray8.IsEnabledMessageCompanion(4);
                            while (true) {
                                if (parsableByteArray8.ColorUtilsCompanion - parsableByteArray8.ColorUtils <= 0) {
                                    i26 = 0;
                                    break;
                                }
                                int iFlutterError3 = parsableByteArray8.FlutterError();
                                i26 = iFlutterError3 != 1751476579 ? iFlutterError3 != 1903435808 ? 0 : 1 : 2;
                                if (i26 != 0) {
                                    break;
                                }
                            }
                        }
                        this.WakelockPlusApiCodec = i26;
                    }
                } else {
                    if (!this.ICustomTabsCallback_Parcel && this.WakelockPlusApi == 1835295092) {
                        this.WakelockPlusApiCodec = 1;
                    }
                    if (j17 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        extractorInput.IsEnabledMessageCompanion((int) j17);
                    } else {
                        positionHolder.ColorUtils = extractorInput.ColorUtilsCompanion() + j17;
                        z = true;
                        IsEnabledMessageCompanion(jColorUtilsCompanion5 + j17);
                        if (z && this.ICustomTabsCallbackDefault != 2) {
                            return 1;
                        }
                    }
                }
                z = false;
                IsEnabledMessageCompanion(jColorUtilsCompanion5 + j17);
                if (z) {
                    continue;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007b A[EDGE_INSN: B:40:0x007b->B:34:0x007b BREAK  A[LOOP:0: B:26:0x005f->B:33:0x0078], SYNTHETIC] */
    @Override // androidx.media3.extractor.SeekMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.media3.extractor.SeekMap.SeekPoints ColorUtils(long r12) {
        /*
            r11 = this;
            androidx.media3.extractor.mp4.Mp4Extractor$Mp4Track[] r0 = r11.IEngagementSignalsCallbackDefault
            int r1 = r0.length
            if (r1 != 0) goto Ld
            androidx.media3.extractor.SeekMap$SeekPoints r12 = new androidx.media3.extractor.SeekMap$SeekPoints
            androidx.media3.extractor.SeekPoint r13 = androidx.media3.extractor.SeekPoint.IsEnabledMessage
            r12.<init>(r13)
            return r12
        Ld:
            int r1 = r11.ArtificialStackFrames
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4 = -1
            if (r1 == r4) goto L54
            r0 = r0[r1]
            androidx.media3.extractor.mp4.TrackSampleTable r0 = r0.ColorUtilsCompanion
            int r1 = r0.IsEnabledMessage(r12)
            if (r1 != r4) goto L25
            int r1 = r0.ColorUtilsCompanion(r12)
        L25:
            if (r1 != r4) goto L2f
            androidx.media3.extractor.SeekMap$SeekPoints r12 = new androidx.media3.extractor.SeekMap$SeekPoints
            androidx.media3.extractor.SeekPoint r13 = androidx.media3.extractor.SeekPoint.IsEnabledMessage
            r12.<init>(r13)
            return r12
        L2f:
            long[] r5 = r0.ToggleMessage
            r6 = r5[r1]
            long[] r5 = r0.IsEnabledMessage
            r8 = r5[r1]
            int r5 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r5 >= 0) goto L52
            int r5 = r0.IsEnabledMessageCompanion
            int r5 = r5 + (-1)
            if (r1 >= r5) goto L52
            int r12 = r0.ColorUtilsCompanion(r12)
            if (r12 == r4) goto L52
            if (r12 == r1) goto L52
            long[] r13 = r0.ToggleMessage
            r4 = r13[r12]
            long[] r13 = r0.IsEnabledMessage
            r12 = r13[r12]
            goto L5e
        L52:
            r12 = r6
            goto L59
        L54:
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L59:
            r0 = -1
            r6 = r12
            r12 = r0
            r4 = r2
        L5e:
            r0 = 0
        L5f:
            androidx.media3.extractor.mp4.Mp4Extractor$Mp4Track[] r1 = r11.IEngagementSignalsCallbackDefault
            int r10 = r1.length
            if (r0 >= r10) goto L7b
            int r10 = r11.ArtificialStackFrames
            if (r0 == r10) goto L78
            r1 = r1[r0]
            androidx.media3.extractor.mp4.TrackSampleTable r1 = r1.ColorUtilsCompanion
            long r8 = IsEnabledMessageCompanion(r1, r6, r8)
            int r10 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r10 == 0) goto L78
            long r12 = IsEnabledMessageCompanion(r1, r4, r12)
        L78:
            int r0 = r0 + 1
            goto L5f
        L7b:
            androidx.media3.extractor.SeekPoint r0 = new androidx.media3.extractor.SeekPoint
            r0.<init>(r6, r8)
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L8a
            androidx.media3.extractor.SeekMap$SeekPoints r12 = new androidx.media3.extractor.SeekMap$SeekPoints
            r12.<init>(r0)
            return r12
        L8a:
            androidx.media3.extractor.SeekPoint r1 = new androidx.media3.extractor.SeekPoint
            r1.<init>(r4, r12)
            androidx.media3.extractor.SeekMap$SeekPoints r12 = new androidx.media3.extractor.SeekMap$SeekPoints
            r12.<init>(r0, r1)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.mp4.Mp4Extractor.ColorUtils(long):androidx.media3.extractor.SeekMap$SeekPoints");
    }

    private void IsEnabledMessageCompanion(long j) throws ParserException {
        Metadata metadata;
        long j2;
        List<TrackSampleTable> list;
        int i;
        while (!this.WakelockPlusApiCompanionExternalSyntheticLambda0.isEmpty() && this.WakelockPlusApiCompanionExternalSyntheticLambda0.peek().IsEnabledMessageCompanion == j) {
            Atom.ContainerAtom containerAtomPop = this.WakelockPlusApiCompanionExternalSyntheticLambda0.pop();
            if (containerAtomPop.IsEnabledMessage != 1836019574) {
                if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0.isEmpty()) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.peek().FlutterError.add(containerAtomPop);
                }
            } else {
                ArrayList arrayList = new ArrayList();
                boolean z = this.WakelockPlusApiCodec == 1;
                GaplessInfoHolder gaplessInfoHolder = new GaplessInfoHolder();
                Atom.LeafAtom leafAtomFlutterError = containerAtomPop.FlutterError(com.appsamurai.storyly.exoplayer2.extractor.extractor.mp4.Atom.TYPE_udta);
                if (leafAtomFlutterError != null) {
                    Metadata metadataColorUtils = AtomParsers.ColorUtils(leafAtomFlutterError);
                    gaplessInfoHolder.ColorUtils(metadataColorUtils);
                    metadata = metadataColorUtils;
                } else {
                    metadata = null;
                }
                Atom.ContainerAtom containerAtomIsEnabledMessage = containerAtomPop.IsEnabledMessage(com.appsamurai.storyly.exoplayer2.extractor.extractor.mp4.Atom.TYPE_meta);
                Metadata metadataIsEnabledMessageCompanion = containerAtomIsEnabledMessage != null ? AtomParsers.IsEnabledMessageCompanion(containerAtomIsEnabledMessage) : null;
                Metadata metadata2 = new Metadata(AtomParsers.FlutterError(((Atom.LeafAtom) Assertions.FlutterError(containerAtomPop.FlutterError(com.appsamurai.storyly.exoplayer2.extractor.extractor.mp4.Atom.TYPE_mvhd))).FlutterError));
                Metadata metadata3 = metadataIsEnabledMessageCompanion;
                List<TrackSampleTable> listFlutterError = AtomParsers.FlutterError(containerAtomPop, gaplessInfoHolder, C.TIME_UNSET, null, (this.FlutterError & 1) != 0, z, new Function() { // from class: androidx.media3.extractor.mp4.Mp4Extractor$$ExternalSyntheticLambda2
                    @Override // com.google.common.base.Function
                    public final Object apply(Object obj) {
                        return Mp4Extractor.IsEnabledMessageCompanion((Track) obj);
                    }
                });
                long j3 = C.TIME_UNSET;
                int i2 = 0;
                int i3 = 0;
                long j4 = -9223372036854775807L;
                int size = -1;
                while (true) {
                    j2 = 0;
                    if (i2 >= listFlutterError.size()) {
                        break;
                    }
                    TrackSampleTable trackSampleTable = listFlutterError.get(i2);
                    if (trackSampleTable.IsEnabledMessageCompanion == 0) {
                        list = listFlutterError;
                    } else {
                        Track track = trackSampleTable.ToggleMessageCompanion;
                        list = listFlutterError;
                        long j5 = track.IsEnabledMessage != j3 ? track.IsEnabledMessage : trackSampleTable.FlutterError;
                        long jMax = Math.max(j4, j5);
                        int i4 = i3 + 1;
                        Mp4Track mp4Track = new Mp4Track(track, trackSampleTable, this.IsEnabledMessage.IsEnabledMessage(i3, track.WakelockPlusApiCompanionExternalSyntheticLambda0));
                        if (MimeTypes.AUDIO_TRUEHD.equals(track.ColorUtilsCompanion.MediaBrowserCompatApi21Impl)) {
                            i = trackSampleTable.ColorUtils * 16;
                        } else {
                            i = trackSampleTable.ColorUtils + 30;
                        }
                        Format.Builder builder = new Format.Builder(track.ColorUtilsCompanion, (byte) 0);
                        builder.ICustomTabsCallback = i;
                        if (track.WakelockPlusApiCompanionExternalSyntheticLambda0 == 2) {
                            if ((this.FlutterError & 8) != 0) {
                                builder.ICustomTabsService_Parcel = track.ColorUtilsCompanion.write | (size == -1 ? 1 : 2);
                            }
                            if (j5 > 0 && trackSampleTable.IsEnabledMessageCompanion > 0) {
                                builder.WakelockPlusApiCompanionExternalSyntheticLambda0 = trackSampleTable.IsEnabledMessageCompanion / (j5 / 1000000.0f);
                            }
                        }
                        MetadataUtil.FlutterError(track.WakelockPlusApiCompanionExternalSyntheticLambda0, gaplessInfoHolder, builder);
                        int i5 = track.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        Metadata[] metadataArr = new Metadata[3];
                        metadataArr[0] = this.ICustomTabsServiceStubProxy.isEmpty() ? null : new Metadata(this.ICustomTabsServiceStubProxy);
                        metadataArr[1] = metadata;
                        metadataArr[2] = metadata2;
                        MetadataUtil.IsEnabledMessageCompanion(i5, metadata3, builder, metadataArr);
                        mp4Track.IsEnabledMessage.ColorUtilsCompanion(new Format(builder, (byte) 0));
                        if (track.WakelockPlusApiCompanionExternalSyntheticLambda0 == 2 && size == -1) {
                            size = arrayList.size();
                        }
                        arrayList.add(mp4Track);
                        i3 = i4;
                        j4 = jMax;
                    }
                    i2++;
                    listFlutterError = list;
                    j3 = C.TIME_UNSET;
                }
                this.ArtificialStackFrames = size;
                this.WakelockPlusApiCompanioncodec2 = j4;
                Mp4Track[] mp4TrackArr = (Mp4Track[]) arrayList.toArray(new Mp4Track[0]);
                this.IEngagementSignalsCallbackDefault = mp4TrackArr;
                long[][] jArr = new long[mp4TrackArr.length][];
                int[] iArr = new int[mp4TrackArr.length];
                long[] jArr2 = new long[mp4TrackArr.length];
                boolean[] zArr = new boolean[mp4TrackArr.length];
                for (int i6 = 0; i6 < mp4TrackArr.length; i6++) {
                    jArr[i6] = new long[mp4TrackArr[i6].ColorUtilsCompanion.IsEnabledMessageCompanion];
                    jArr2[i6] = mp4TrackArr[i6].ColorUtilsCompanion.ToggleMessage[0];
                }
                int i7 = 0;
                while (i7 < mp4TrackArr.length) {
                    long j6 = Long.MAX_VALUE;
                    int i8 = -1;
                    for (int i9 = 0; i9 < mp4TrackArr.length; i9++) {
                        if (!zArr[i9]) {
                            long j7 = jArr2[i9];
                            if (j7 <= j6) {
                                i8 = i9;
                                j6 = j7;
                            }
                        }
                    }
                    int i10 = iArr[i8];
                    jArr[i8][i10] = j2;
                    j2 += (long) mp4TrackArr[i8].ColorUtilsCompanion.WakelockPlusApi[i10];
                    int i11 = i10 + 1;
                    iArr[i8] = i11;
                    if (i11 < jArr[i8].length) {
                        jArr2[i8] = mp4TrackArr[i8].ColorUtilsCompanion.ToggleMessage[i11];
                    } else {
                        zArr[i8] = true;
                        i7++;
                    }
                }
                this.ColorUtils = jArr;
                this.IsEnabledMessage.ColorUtilsCompanion();
                this.IsEnabledMessage.IsEnabledMessageCompanion(this);
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.clear();
                this.ICustomTabsCallbackDefault = 2;
            }
        }
        if (this.ICustomTabsCallbackDefault != 2) {
            this.ICustomTabsCallbackDefault = 0;
            this.Messages_gKt = 0;
        }
    }

    private static void FlutterError(Mp4Track mp4Track, long j) {
        TrackSampleTable trackSampleTable = mp4Track.ColorUtilsCompanion;
        int iIsEnabledMessage = trackSampleTable.IsEnabledMessage(j);
        if (iIsEnabledMessage == -1) {
            iIsEnabledMessage = trackSampleTable.ColorUtilsCompanion(j);
        }
        mp4Track.ColorUtils = iIsEnabledMessage;
    }

    static final class Mp4Track {
        public int ColorUtils;
        public final TrackSampleTable ColorUtilsCompanion;
        public final Track FlutterError;
        public final TrackOutput IsEnabledMessage;
        public final TrueHdSampleRechunker IsEnabledMessageCompanion;

        public Mp4Track(Track track, TrackSampleTable trackSampleTable, TrackOutput trackOutput) {
            this.FlutterError = track;
            this.ColorUtilsCompanion = trackSampleTable;
            this.IsEnabledMessage = trackOutput;
            this.IsEnabledMessageCompanion = MimeTypes.AUDIO_TRUEHD.equals(track.ColorUtilsCompanion.MediaBrowserCompatApi21Impl) ? new TrueHdSampleRechunker() : null;
        }
    }

    private static long IsEnabledMessageCompanion(TrackSampleTable trackSampleTable, long j, long j2) {
        int iIsEnabledMessage = trackSampleTable.IsEnabledMessage(j);
        if (iIsEnabledMessage == -1) {
            iIsEnabledMessage = trackSampleTable.ColorUtilsCompanion(j);
        }
        return iIsEnabledMessage == -1 ? j2 : Math.min(trackSampleTable.IsEnabledMessage[iIsEnabledMessage], j2);
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* bridge */ /* synthetic */ List IsEnabledMessage() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ Extractor ColorUtils() {
        return Extractor.CC.ColorUtilsCompanion(this);
    }

    @Override // androidx.media3.extractor.SeekMap
    public final long FlutterError() {
        return this.WakelockPlusApiCompanioncodec2;
    }
}
