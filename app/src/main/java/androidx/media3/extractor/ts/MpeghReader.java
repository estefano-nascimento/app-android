package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.ts.MpeghUtil;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes6.dex */
public final class MpeghReader implements ElementaryStreamReader {
    private int ColorUtilsCompanion;
    private int CoroutineDebuggingKt;
    private String FlutterError;
    private int ICustomTabsCallback_Parcel;
    private boolean IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;
    private int ToggleMessage;
    private int WakelockPlusApiCodec;
    private TrackOutput WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int _CREATION = 0;
    private final ParsableByteArray WakelockPlusApi = new ParsableByteArray(new byte[15], 2);
    private final ParsableBitArray WakelockPlusApiCompanion = new ParsableBitArray();
    private final ParsableByteArray ColorUtils = new ParsableByteArray();
    private MpeghUtil.MhasPacketHeader Messages_gKt = new MpeghUtil.MhasPacketHeader();
    private int WakelockPlusApiCompanioncodec2 = C.RATE_UNSET_INT;
    private int _BOUNDARY = -1;
    private long ArtificialStackFrames = -1;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
    private boolean ToggleMessageCompanion = true;
    private double ICustomTabsCallback = -9.223372036854776E18d;
    private double ICustomTabsCallbackDefault = -9.223372036854776E18d;

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void ColorUtilsCompanion(boolean z) {
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage() {
        this._CREATION = 0;
        this.CoroutineDebuggingKt = 0;
        this.WakelockPlusApi.ColorUtilsCompanion(2);
        this.WakelockPlusApiCodec = 0;
        this.ToggleMessage = 0;
        this.WakelockPlusApiCompanioncodec2 = C.RATE_UNSET_INT;
        this._BOUNDARY = -1;
        this.ICustomTabsCallback_Parcel = 0;
        this.ArtificialStackFrames = -1L;
        this.IsEnabledMessage = false;
        this.IsEnabledMessageCompanion = false;
        this.ToggleMessageCompanion = true;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        this.ICustomTabsCallback = -9.223372036854776E18d;
        this.ICustomTabsCallbackDefault = -9.223372036854776E18d;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.FlutterError();
        if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
            this.FlutterError = trackIdGenerator.IsEnabledMessage;
            if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 1);
                return;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage(ParsableByteArray parsableByteArray) throws ParserException {
        int i;
        Assertions.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 0) {
            int i2 = this._CREATION;
            if (i2 == 0) {
                int i3 = this.ColorUtilsCompanion;
                if ((i3 & 2) != 0) {
                    if ((i3 & 4) == 0) {
                        while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 0) {
                            int i4 = this.CoroutineDebuggingKt << 8;
                            this.CoroutineDebuggingKt = i4;
                            byte[] bArr = parsableByteArray.IsEnabledMessage;
                            int i5 = parsableByteArray.ColorUtils;
                            parsableByteArray.ColorUtils = i5 + 1;
                            int i6 = i4 | (bArr[i5] & 255);
                            this.CoroutineDebuggingKt = i6;
                            if (MpeghUtil.IsEnabledMessage(i6)) {
                                int i7 = parsableByteArray.ColorUtils - 3;
                                Assertions.ColorUtilsCompanion(i7 >= 0 && i7 <= parsableByteArray.ColorUtilsCompanion);
                                parsableByteArray.ColorUtils = i7;
                                this.CoroutineDebuggingKt = 0;
                            }
                        }
                    }
                    this._CREATION = 1;
                } else {
                    int i8 = parsableByteArray.ColorUtilsCompanion;
                    Assertions.ColorUtilsCompanion(i8 >= 0 && i8 <= parsableByteArray.ColorUtilsCompanion);
                    parsableByteArray.ColorUtils = i8;
                }
            } else if (i2 == 1) {
                FlutterError(parsableByteArray, this.WakelockPlusApi, false);
                ParsableByteArray parsableByteArray2 = this.WakelockPlusApi;
                if (parsableByteArray2.ColorUtilsCompanion - parsableByteArray2.ColorUtils == 0) {
                    int i9 = this.WakelockPlusApi.ColorUtilsCompanion;
                    ParsableBitArray parsableBitArray = this.WakelockPlusApiCompanion;
                    parsableBitArray.ColorUtils = this.WakelockPlusApi.IsEnabledMessage;
                    parsableBitArray.FlutterError = 0;
                    parsableBitArray.IsEnabledMessage = 0;
                    parsableBitArray.ColorUtilsCompanion = i9;
                    boolean zColorUtilsCompanion = MpeghUtil.ColorUtilsCompanion(this.WakelockPlusApiCompanion, this.Messages_gKt);
                    if (zColorUtilsCompanion) {
                        this.WakelockPlusApiCodec = 0;
                        this.ToggleMessage += this.Messages_gKt.ColorUtils + i9;
                    }
                    if (zColorUtilsCompanion) {
                        ParsableByteArray parsableByteArray3 = this.WakelockPlusApi;
                        Assertions.ColorUtilsCompanion(parsableByteArray3.ColorUtilsCompanion >= 0);
                        parsableByteArray3.ColorUtils = 0;
                        TrackOutput trackOutput = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        ParsableByteArray parsableByteArray4 = this.WakelockPlusApi;
                        trackOutput.FlutterError(parsableByteArray4, parsableByteArray4.ColorUtilsCompanion);
                        this.WakelockPlusApi.ColorUtilsCompanion(2);
                        this.ColorUtils.ColorUtilsCompanion(this.Messages_gKt.ColorUtils);
                        this.ToggleMessageCompanion = true;
                        this._CREATION = 2;
                    } else if (this.WakelockPlusApi.ColorUtilsCompanion < 15) {
                        ParsableByteArray parsableByteArray5 = this.WakelockPlusApi;
                        int i10 = parsableByteArray5.ColorUtilsCompanion + 1;
                        Assertions.ColorUtilsCompanion(i10 >= 0 && i10 <= parsableByteArray5.IsEnabledMessage.length);
                        parsableByteArray5.ColorUtilsCompanion = i10;
                    }
                }
                this.ToggleMessageCompanion = false;
            } else if (i2 == 2) {
                int i11 = this.Messages_gKt.IsEnabledMessageCompanion;
                if (i11 == 1 || i11 == 17) {
                    FlutterError(parsableByteArray, this.ColorUtils, true);
                }
                int iMin = Math.min(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils, this.Messages_gKt.ColorUtils - this.WakelockPlusApiCodec);
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(parsableByteArray, iMin);
                int i12 = this.WakelockPlusApiCodec + iMin;
                this.WakelockPlusApiCodec = i12;
                if (i12 == this.Messages_gKt.ColorUtils) {
                    if (this.Messages_gKt.IsEnabledMessageCompanion != 1) {
                        if (this.Messages_gKt.IsEnabledMessageCompanion == 17) {
                            this.ICustomTabsCallback_Parcel = MpeghUtil.ColorUtils(new ParsableBitArray(this.ColorUtils.IsEnabledMessage));
                        } else if (this.Messages_gKt.IsEnabledMessageCompanion == 2) {
                            if (this.IsEnabledMessage) {
                                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
                                i = 1;
                            } else {
                                i = 0;
                            }
                            double d = (((double) (this._BOUNDARY - this.ICustomTabsCallback_Parcel)) * 1000000.0d) / ((double) this.WakelockPlusApiCompanioncodec2);
                            long jRound = Math.round(this.ICustomTabsCallback);
                            if (this.IsEnabledMessageCompanion) {
                                this.IsEnabledMessageCompanion = false;
                                this.ICustomTabsCallback = this.ICustomTabsCallbackDefault;
                            } else {
                                this.ICustomTabsCallback += d;
                            }
                            this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(jRound, i, this.ToggleMessage, 0, null);
                            this.IsEnabledMessage = false;
                            this.ICustomTabsCallback_Parcel = 0;
                            this.ToggleMessage = 0;
                        }
                    } else {
                        MpeghUtil.Mpegh3daConfig mpegh3daConfigIsEnabledMessage = MpeghUtil.IsEnabledMessage(new ParsableBitArray(this.ColorUtils.IsEnabledMessage));
                        this.WakelockPlusApiCompanioncodec2 = mpegh3daConfigIsEnabledMessage.FlutterError;
                        this._BOUNDARY = mpegh3daConfigIsEnabledMessage.ColorUtils;
                        if (this.ArtificialStackFrames != this.Messages_gKt.FlutterError) {
                            this.ArtificialStackFrames = this.Messages_gKt.FlutterError;
                            String string = "mhm1";
                            if (mpegh3daConfigIsEnabledMessage.IsEnabledMessage != -1) {
                                StringBuilder sb = new StringBuilder("mhm1");
                                sb.append(String.format(".%02X", Integer.valueOf(mpegh3daConfigIsEnabledMessage.IsEnabledMessage)));
                                string = sb.toString();
                            }
                            ImmutableList immutableListOf = (mpegh3daConfigIsEnabledMessage.IsEnabledMessageCompanion == null || mpegh3daConfigIsEnabledMessage.IsEnabledMessageCompanion.length <= 0) ? null : ImmutableList.of(Util.ColorUtilsCompanion, mpegh3daConfigIsEnabledMessage.IsEnabledMessageCompanion);
                            Format.Builder builder = new Format.Builder();
                            builder.WakelockPlusApiCompanioncodec2 = this.FlutterError;
                            builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_MPEGH_MHM1);
                            builder.ICustomTabsServiceStubProxy = this.WakelockPlusApiCompanioncodec2;
                            builder.ColorUtilsCompanion = string;
                            builder._CREATION = immutableListOf;
                            this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(new Format(builder, (byte) 0));
                        }
                        this.IsEnabledMessage = true;
                    }
                    this._CREATION = 1;
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }

    private static void FlutterError(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z) {
        int i = parsableByteArray.ColorUtils;
        int iMin = Math.min(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils, parsableByteArray2.ColorUtilsCompanion - parsableByteArray2.ColorUtils);
        parsableByteArray.IsEnabledMessageCompanion(parsableByteArray2.IsEnabledMessage, parsableByteArray2.ColorUtils, iMin);
        parsableByteArray2.IsEnabledMessageCompanion(iMin);
        if (z) {
            Assertions.ColorUtilsCompanion(i >= 0 && i <= parsableByteArray.ColorUtilsCompanion);
            parsableByteArray.ColorUtils = i;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(long j, int i) {
        this.ColorUtilsCompanion = i;
        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0 && (this.ToggleMessage != 0 || !this.ToggleMessageCompanion)) {
            this.IsEnabledMessageCompanion = true;
        }
        if (j != C.TIME_UNSET) {
            double d = j;
            if (this.IsEnabledMessageCompanion) {
                this.ICustomTabsCallbackDefault = d;
            } else {
                this.ICustomTabsCallback = d;
            }
        }
    }
}
