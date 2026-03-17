package androidx.media3.extractor.avi;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;

/* JADX INFO: loaded from: classes6.dex */
final class ListChunk implements AviChunk {
    public final ImmutableList<AviChunk> ColorUtilsCompanion;
    final int IsEnabledMessage;

    public static ListChunk ColorUtils(int i, ParsableByteArray parsableByteArray) {
        AviChunk aviChunkColorUtils;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        int i2 = parsableByteArray.ColorUtilsCompanion;
        int i3 = -2;
        while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 8) {
            int iIsEnabledMessageCompanion = parsableByteArray.IsEnabledMessageCompanion();
            int iIsEnabledMessageCompanion2 = parsableByteArray.ColorUtils + parsableByteArray.IsEnabledMessageCompanion();
            boolean z = false;
            Assertions.ColorUtilsCompanion(iIsEnabledMessageCompanion2 >= 0 && iIsEnabledMessageCompanion2 <= parsableByteArray.IsEnabledMessage.length);
            parsableByteArray.ColorUtilsCompanion = iIsEnabledMessageCompanion2;
            if (iIsEnabledMessageCompanion == 1414744396) {
                aviChunkColorUtils = ColorUtils(parsableByteArray.IsEnabledMessageCompanion(), parsableByteArray);
            } else {
                switch (iIsEnabledMessageCompanion) {
                    case com.appsamurai.storyly.exoplayer2.extractor.extractor.avi.AviExtractor.FOURCC_strf /* 1718776947 */:
                        aviChunkColorUtils = StreamFormatChunk.ColorUtils(i3, parsableByteArray);
                        break;
                    case com.appsamurai.storyly.exoplayer2.extractor.extractor.avi.AviExtractor.FOURCC_avih /* 1751742049 */:
                        aviChunkColorUtils = AviMainHeaderChunk.ColorUtilsCompanion(parsableByteArray);
                        break;
                    case com.appsamurai.storyly.exoplayer2.extractor.extractor.avi.AviExtractor.FOURCC_strh /* 1752331379 */:
                        aviChunkColorUtils = AviStreamHeaderChunk.IsEnabledMessage(parsableByteArray);
                        break;
                    case com.appsamurai.storyly.exoplayer2.extractor.extractor.avi.AviExtractor.FOURCC_strn /* 1852994675 */:
                        aviChunkColorUtils = StreamNameChunk.ColorUtilsCompanion(parsableByteArray);
                        break;
                    default:
                        aviChunkColorUtils = null;
                        break;
                }
            }
            if (aviChunkColorUtils != null) {
                if (aviChunkColorUtils.FlutterError() == 1752331379) {
                    AviStreamHeaderChunk aviStreamHeaderChunk = (AviStreamHeaderChunk) aviChunkColorUtils;
                    int i4 = aviStreamHeaderChunk.IsEnabledMessageCompanion;
                    if (i4 == 1935960438) {
                        i3 = 2;
                    } else if (i4 == 1935963489) {
                        i3 = 1;
                    } else if (i4 != 1937012852) {
                        StringBuilder sb = new StringBuilder("Found unsupported streamType fourCC: ");
                        sb.append(Integer.toHexString(aviStreamHeaderChunk.IsEnabledMessageCompanion));
                        Log.ColorUtils("AviStreamHeaderChunk", sb.toString());
                        i3 = -1;
                    } else {
                        i3 = 3;
                    }
                }
                builder.add(aviChunkColorUtils);
            }
            Assertions.ColorUtilsCompanion(iIsEnabledMessageCompanion2 >= 0 && iIsEnabledMessageCompanion2 <= parsableByteArray.ColorUtilsCompanion);
            parsableByteArray.ColorUtils = iIsEnabledMessageCompanion2;
            if (i2 >= 0 && i2 <= parsableByteArray.IsEnabledMessage.length) {
                z = true;
            }
            Assertions.ColorUtilsCompanion(z);
            parsableByteArray.ColorUtilsCompanion = i2;
        }
        return new ListChunk(i, builder.build());
    }

    private ListChunk(int i, ImmutableList<AviChunk> immutableList) {
        this.IsEnabledMessage = i;
        this.ColorUtilsCompanion = immutableList;
    }

    public final <T extends AviChunk> T FlutterError(Class<T> cls) {
        UnmodifiableIterator<AviChunk> it = this.ColorUtilsCompanion.iterator();
        while (it.hasNext()) {
            T t = (T) it.next();
            if (t.getClass() == cls) {
                return t;
            }
        }
        return null;
    }

    @Override // androidx.media3.extractor.avi.AviChunk
    public final int FlutterError() {
        return this.IsEnabledMessage;
    }
}
