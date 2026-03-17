package androidx.media3.extractor.text.webvtt;

import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes6.dex */
public final class Mp4WebvttParser implements SubtitleParser {
    private final ParsableByteArray ColorUtilsCompanion = new ParsableByteArray();

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final int IsEnabledMessageCompanion() {
        return 2;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final void IsEnabledMessage(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer<CuesWithTiming> consumer) {
        Cue cueColorUtils;
        ParsableByteArray parsableByteArray = this.ColorUtilsCompanion;
        parsableByteArray.IsEnabledMessage = bArr;
        parsableByteArray.ColorUtilsCompanion = i2 + i;
        parsableByteArray.ColorUtils = 0;
        ParsableByteArray parsableByteArray2 = this.ColorUtilsCompanion;
        Assertions.ColorUtilsCompanion(i >= 0 && i <= parsableByteArray2.ColorUtilsCompanion);
        parsableByteArray2.ColorUtils = i;
        ArrayList arrayList = new ArrayList();
        while (true) {
            ParsableByteArray parsableByteArray3 = this.ColorUtilsCompanion;
            if (parsableByteArray3.ColorUtilsCompanion - parsableByteArray3.ColorUtils > 0) {
                ParsableByteArray parsableByteArray4 = this.ColorUtilsCompanion;
                Assertions.FlutterError(parsableByteArray4.ColorUtilsCompanion - parsableByteArray4.ColorUtils >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
                int iFlutterError = this.ColorUtilsCompanion.FlutterError();
                if (this.ColorUtilsCompanion.FlutterError() == 1987343459) {
                    ParsableByteArray parsableByteArray5 = this.ColorUtilsCompanion;
                    int i3 = iFlutterError - 8;
                    CharSequence charSequenceIsEnabledMessage = null;
                    Cue.Builder builderIsEnabledMessage = null;
                    while (i3 > 0) {
                        Assertions.FlutterError(i3 >= 8, "Incomplete vtt cue box header found.");
                        int iFlutterError2 = parsableByteArray5.FlutterError();
                        int iFlutterError3 = parsableByteArray5.FlutterError();
                        int i4 = iFlutterError2 - 8;
                        String strColorUtilsCompanion = Util.ColorUtilsCompanion(parsableByteArray5.IsEnabledMessage, parsableByteArray5.ColorUtils, i4);
                        parsableByteArray5.IsEnabledMessageCompanion(i4);
                        i3 = (i3 - 8) - i4;
                        if (iFlutterError3 == 1937011815) {
                            builderIsEnabledMessage = WebvttCueParser.IsEnabledMessage(strColorUtilsCompanion);
                        } else if (iFlutterError3 == 1885436268) {
                            charSequenceIsEnabledMessage = WebvttCueParser.IsEnabledMessage(null, strColorUtilsCompanion.trim(), Collections.emptyList());
                        }
                    }
                    if (charSequenceIsEnabledMessage == null) {
                        charSequenceIsEnabledMessage = "";
                    }
                    if (builderIsEnabledMessage == null) {
                        cueColorUtils = WebvttCueParser.ColorUtils(charSequenceIsEnabledMessage);
                    } else {
                        builderIsEnabledMessage.WakelockPlusApiCompanioncodec2 = charSequenceIsEnabledMessage;
                        cueColorUtils = builderIsEnabledMessage.ColorUtilsCompanion();
                    }
                    arrayList.add(cueColorUtils);
                } else {
                    this.ColorUtilsCompanion.IsEnabledMessageCompanion(iFlutterError - 8);
                }
            } else {
                consumer.FlutterError(new CuesWithTiming(arrayList, C.TIME_UNSET, C.TIME_UNSET));
                return;
            }
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final /* synthetic */ void ColorUtils() {
        SubtitleParser.CC.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final /* synthetic */ Subtitle FlutterError(byte[] bArr, int i, int i2) {
        return SubtitleParser.CC.ColorUtilsCompanion(this, bArr, i, i2);
    }
}
