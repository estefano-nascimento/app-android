package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.Collections;

/* JADX INFO: loaded from: classes6.dex */
public final class LatmReader implements ElementaryStreamReader {
    private final ParsableByteArray ArtificialStackFrames;
    private Format ColorUtils;
    private int ColorUtilsCompanion;
    private int CoroutineDebuggingKt;
    private int FlutterError;
    private int ICustomTabsCallback;
    private int ICustomTabsCallbackDefault;
    private long ICustomTabsCallbackStub;
    private boolean ICustomTabsService;
    private int IsEnabledMessage;
    private String IsEnabledMessageCompanion;
    private long Messages_gKt;
    private int ToggleMessage;
    private String ToggleMessageCompanion;
    private final String WakelockPlusApi;
    private final int WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private TrackOutput WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final ParsableBitArray WakelockPlusApiCompanioncodec2;
    private int _BOUNDARY;
    private long _CREATION;

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void ColorUtilsCompanion(boolean z) {
    }

    public LatmReader(String str, int i) {
        this.WakelockPlusApi = str;
        this.WakelockPlusApiCodec = i;
        ParsableByteArray parsableByteArray = new ParsableByteArray(1024);
        this.ArtificialStackFrames = parsableByteArray;
        this.WakelockPlusApiCompanioncodec2 = new ParsableBitArray(parsableByteArray.IsEnabledMessage);
        this.ICustomTabsCallbackStub = C.TIME_UNSET;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.FlutterError();
        if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 1);
            if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                this.ToggleMessageCompanion = trackIdGenerator.IsEnabledMessage;
                return;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage(ParsableByteArray parsableByteArray) throws ParserException {
        int i;
        boolean zColorUtilsCompanion;
        Assertions.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 0) {
            int i2 = this._BOUNDARY;
            if (i2 == 0) {
                byte[] bArr = parsableByteArray.IsEnabledMessage;
                int i3 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i3 + 1;
                if ((bArr[i3] & 255) == 86) {
                    this._BOUNDARY = 1;
                }
            } else if (i2 == 1) {
                byte[] bArr2 = parsableByteArray.IsEnabledMessage;
                int i4 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i4 + 1;
                byte b = bArr2[i4];
                int i5 = b & 255;
                if ((b & 224) == 224) {
                    this.ICustomTabsCallback = i5;
                    this._BOUNDARY = 2;
                } else if (i5 != 86) {
                    this._BOUNDARY = 0;
                }
            } else if (i2 == 2) {
                int i6 = (this.ICustomTabsCallback & (-225)) << 8;
                byte[] bArr3 = parsableByteArray.IsEnabledMessage;
                int i7 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i7 + 1;
                int i8 = i6 | (255 & bArr3[i7]);
                this.ICustomTabsCallbackDefault = i8;
                if (i8 > this.ArtificialStackFrames.IsEnabledMessage.length) {
                    this.ArtificialStackFrames.ColorUtilsCompanion(this.ICustomTabsCallbackDefault);
                    ParsableBitArray parsableBitArray = this.WakelockPlusApiCompanioncodec2;
                    byte[] bArr4 = this.ArtificialStackFrames.IsEnabledMessage;
                    int length = bArr4.length;
                    parsableBitArray.ColorUtils = bArr4;
                    parsableBitArray.FlutterError = 0;
                    parsableBitArray.IsEnabledMessage = 0;
                    parsableBitArray.ColorUtilsCompanion = length;
                }
                this.FlutterError = 0;
                this._BOUNDARY = 3;
            } else if (i2 == 3) {
                int iMin = Math.min(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils, this.ICustomTabsCallbackDefault - this.FlutterError);
                parsableByteArray.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2.ColorUtils, this.FlutterError, iMin);
                int i9 = this.FlutterError + iMin;
                this.FlutterError = i9;
                if (i9 == this.ICustomTabsCallbackDefault) {
                    ParsableBitArray parsableBitArray2 = this.WakelockPlusApiCompanioncodec2;
                    int i10 = 0 / 8;
                    parsableBitArray2.FlutterError = 0;
                    parsableBitArray2.IsEnabledMessage = 0;
                    parsableBitArray2.FlutterError();
                    ParsableBitArray parsableBitArray3 = this.WakelockPlusApiCompanioncodec2;
                    if (parsableBitArray3.ColorUtilsCompanion()) {
                        if (this.ICustomTabsService) {
                        }
                        this._BOUNDARY = 0;
                    } else {
                        this.ICustomTabsService = true;
                        int iIsEnabledMessage = parsableBitArray3.IsEnabledMessage(1);
                        int iIsEnabledMessage2 = iIsEnabledMessage == 1 ? parsableBitArray3.IsEnabledMessage(1) : 0;
                        this.IsEnabledMessage = iIsEnabledMessage2;
                        if (iIsEnabledMessage2 == 0) {
                            if (iIsEnabledMessage == 1) {
                                parsableBitArray3.IsEnabledMessage((parsableBitArray3.IsEnabledMessage(2) + 1) * 8);
                            }
                            if (!parsableBitArray3.ColorUtilsCompanion()) {
                                throw ParserException.ColorUtils(null, null);
                            }
                            this.WakelockPlusApiCompanion = parsableBitArray3.IsEnabledMessage(6);
                            int iIsEnabledMessage3 = parsableBitArray3.IsEnabledMessage(4);
                            int iIsEnabledMessage4 = parsableBitArray3.IsEnabledMessage(3);
                            if (iIsEnabledMessage3 != 0 || iIsEnabledMessage4 != 0) {
                                throw ParserException.ColorUtils(null, null);
                            }
                            if (iIsEnabledMessage != 0) {
                                parsableBitArray3.ColorUtils(parsableBitArray3.IsEnabledMessage((parsableBitArray3.IsEnabledMessage(2) + 1) * 8) - FlutterError(parsableBitArray3));
                            } else {
                                int i11 = (parsableBitArray3.FlutterError * 8) + parsableBitArray3.IsEnabledMessage;
                                int iFlutterError = FlutterError(parsableBitArray3);
                                int i12 = i11 / 8;
                                parsableBitArray3.FlutterError = i12;
                                parsableBitArray3.IsEnabledMessage = i11 - (i12 * 8);
                                parsableBitArray3.FlutterError();
                                byte[] bArr5 = new byte[(iFlutterError + 7) / 8];
                                parsableBitArray3.ColorUtilsCompanion(bArr5, 0, iFlutterError);
                                Format.Builder builder = new Format.Builder();
                                builder.WakelockPlusApiCompanioncodec2 = this.ToggleMessageCompanion;
                                builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AAC);
                                builder.ColorUtilsCompanion = this.IsEnabledMessageCompanion;
                                builder.FlutterError = this.ColorUtilsCompanion;
                                builder.ICustomTabsServiceStubProxy = this.CoroutineDebuggingKt;
                                builder._CREATION = Collections.singletonList(bArr5);
                                builder._BOUNDARY = this.WakelockPlusApi;
                                builder.ICustomTabsService_Parcel = this.WakelockPlusApiCodec;
                                Format format = new Format(builder, (byte) 0);
                                if (!format.equals(this.ColorUtils)) {
                                    this.ColorUtils = format;
                                    this._CREATION = 1024000000 / ((long) format.AudioAttributesImplBaseParcelizer);
                                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(format);
                                }
                            }
                            int iIsEnabledMessage5 = parsableBitArray3.IsEnabledMessage(3);
                            this.ToggleMessage = iIsEnabledMessage5;
                            if (iIsEnabledMessage5 == 0) {
                                parsableBitArray3.ColorUtils(8);
                            } else if (iIsEnabledMessage5 == 1) {
                                parsableBitArray3.ColorUtils(9);
                            } else if (iIsEnabledMessage5 == 3 || iIsEnabledMessage5 == 4 || iIsEnabledMessage5 == 5) {
                                parsableBitArray3.ColorUtils(6);
                            } else if (iIsEnabledMessage5 == 6 || iIsEnabledMessage5 == 7) {
                                parsableBitArray3.ColorUtils(1);
                            } else {
                                throw new IllegalStateException();
                            }
                            boolean zColorUtilsCompanion2 = parsableBitArray3.ColorUtilsCompanion();
                            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = zColorUtilsCompanion2;
                            this.Messages_gKt = 0L;
                            if (zColorUtilsCompanion2) {
                                if (iIsEnabledMessage == 1) {
                                    this.Messages_gKt = parsableBitArray3.IsEnabledMessage((parsableBitArray3.IsEnabledMessage(2) + 1) * 8);
                                } else {
                                    do {
                                        zColorUtilsCompanion = parsableBitArray3.ColorUtilsCompanion();
                                        this.Messages_gKt = (this.Messages_gKt << 8) + ((long) parsableBitArray3.IsEnabledMessage(8));
                                    } while (zColorUtilsCompanion);
                                }
                            }
                            if (parsableBitArray3.ColorUtilsCompanion()) {
                                parsableBitArray3.ColorUtils(8);
                            }
                        } else {
                            throw ParserException.ColorUtils(null, null);
                        }
                    }
                    if (this.IsEnabledMessage != 0) {
                        throw ParserException.ColorUtils(null, null);
                    }
                    if (this.WakelockPlusApiCompanion != 0) {
                        throw ParserException.ColorUtils(null, null);
                    }
                    if (this.ToggleMessage != 0) {
                        throw ParserException.ColorUtils(null, null);
                    }
                    int i13 = 0;
                    while (true) {
                        int iIsEnabledMessage6 = parsableBitArray3.IsEnabledMessage(8);
                        i = i13 + iIsEnabledMessage6;
                        if (iIsEnabledMessage6 != 255) {
                            break;
                        } else {
                            i13 = i;
                        }
                    }
                    int i14 = (parsableBitArray3.FlutterError * 8) + parsableBitArray3.IsEnabledMessage;
                    if ((i14 & 7) == 0) {
                        ParsableByteArray parsableByteArray2 = this.ArtificialStackFrames;
                        int i15 = i14 >> 3;
                        Assertions.ColorUtilsCompanion(i15 >= 0 && i15 <= parsableByteArray2.ColorUtilsCompanion);
                        parsableByteArray2.ColorUtils = i15;
                    } else {
                        parsableBitArray3.ColorUtilsCompanion(this.ArtificialStackFrames.IsEnabledMessage, 0, i * 8);
                        ParsableByteArray parsableByteArray3 = this.ArtificialStackFrames;
                        Assertions.ColorUtilsCompanion(parsableByteArray3.ColorUtilsCompanion >= 0);
                        parsableByteArray3.ColorUtils = 0;
                    }
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(this.ArtificialStackFrames, i);
                    Assertions.FlutterError(this.ICustomTabsCallbackStub != C.TIME_UNSET);
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(this.ICustomTabsCallbackStub, 1, i, 0, null);
                    this.ICustomTabsCallbackStub += this._CREATION;
                    if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                        parsableBitArray3.ColorUtils((int) this.Messages_gKt);
                    }
                    this._BOUNDARY = 0;
                } else {
                    continue;
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }

    private int FlutterError(ParsableBitArray parsableBitArray) throws ParserException {
        int i = ((parsableBitArray.ColorUtilsCompanion - parsableBitArray.FlutterError) * 8) - parsableBitArray.IsEnabledMessage;
        AacUtil.Config configColorUtilsCompanion = AacUtil.ColorUtilsCompanion(parsableBitArray, true);
        this.IsEnabledMessageCompanion = configColorUtilsCompanion.ColorUtils;
        this.CoroutineDebuggingKt = configColorUtilsCompanion.FlutterError;
        this.ColorUtilsCompanion = configColorUtilsCompanion.IsEnabledMessageCompanion;
        return i - (((parsableBitArray.ColorUtilsCompanion - parsableBitArray.FlutterError) * 8) - parsableBitArray.IsEnabledMessage);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage() {
        this._BOUNDARY = 0;
        this.ICustomTabsCallbackStub = C.TIME_UNSET;
        this.ICustomTabsService = false;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(long j, int i) {
        this.ICustomTabsCallbackStub = j;
    }
}
