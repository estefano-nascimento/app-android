package androidx.media3.exoplayer.smoothstreaming.manifest;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UriUtil;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.offline.FilterableManifest;
import androidx.media3.extractor.mp4.TrackEncryptionBox;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class SsManifest implements FilterableManifest<SsManifest> {
    public final boolean ColorUtils;
    public final long ColorUtilsCompanion;
    public final long FlutterError;
    public final int IsEnabledMessage;
    public final int IsEnabledMessageCompanion;
    public final int ToggleMessage;
    public final ProtectionElement ToggleMessageCompanion;
    public final StreamElement[] WakelockPlusApi;

    public static class ProtectionElement {
        public final TrackEncryptionBox[] ColorUtils;
        public final UUID ColorUtilsCompanion;
        public final byte[] IsEnabledMessage;

        public ProtectionElement(UUID uuid, byte[] bArr, TrackEncryptionBox[] trackEncryptionBoxArr) {
            this.ColorUtilsCompanion = uuid;
            this.IsEnabledMessage = bArr;
            this.ColorUtils = trackEncryptionBoxArr;
        }
    }

    public static class StreamElement {
        public final int ArtificialStackFrames;
        public final int ColorUtils;
        public final Format[] ColorUtilsCompanion;
        public final int FlutterError;
        public final int IsEnabledMessage;
        public final long[] IsEnabledMessageCompanion;
        public final String Messages_gKt;
        public final String ToggleMessage;
        public final int ToggleMessageCompanion;
        public final String WakelockPlusApi;
        private final List<Long> WakelockPlusApiCodec;
        public final int WakelockPlusApiCompanion;
        private final String WakelockPlusApiCompanionExternalSyntheticLambda0;
        public final long WakelockPlusApiCompanionExternalSyntheticLambda1;
        private final String WakelockPlusApiCompanioncodec2;
        private final long _CREATION;

        public StreamElement(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, Format[] formatArr, List<Long> list, long j2) {
            this(str, str2, i, str3, j, str4, i2, i3, i4, i5, str5, formatArr, list, Util.IsEnabledMessageCompanion(list, j), Util.ColorUtils(j2, 1000000L, j));
        }

        private StreamElement(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, Format[] formatArr, List<Long> list, long[] jArr, long j2) {
            this.WakelockPlusApiCompanioncodec2 = str;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = str2;
            this.ArtificialStackFrames = i;
            this.Messages_gKt = str3;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j;
            this.ToggleMessage = str4;
            this.ToggleMessageCompanion = i2;
            this.WakelockPlusApiCompanion = i3;
            this.IsEnabledMessage = i4;
            this.FlutterError = i5;
            this.WakelockPlusApi = str5;
            this.ColorUtilsCompanion = formatArr;
            this.WakelockPlusApiCodec = list;
            this.IsEnabledMessageCompanion = jArr;
            this._CREATION = j2;
            this.ColorUtils = list.size();
        }

        public final StreamElement ColorUtils(Format[] formatArr) {
            return new StreamElement(this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ArtificialStackFrames, this.Messages_gKt, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ToggleMessage, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, this.IsEnabledMessage, this.FlutterError, this.WakelockPlusApi, formatArr, this.WakelockPlusApiCodec, this.IsEnabledMessageCompanion, this._CREATION);
        }

        public final long IsEnabledMessageCompanion(int i) {
            if (i == this.ColorUtils - 1) {
                return this._CREATION;
            }
            long[] jArr = this.IsEnabledMessageCompanion;
            return jArr[i + 1] - jArr[i];
        }

        public final Uri IsEnabledMessage(int i, int i2) {
            Assertions.FlutterError(this.ColorUtilsCompanion != null);
            Assertions.FlutterError(this.WakelockPlusApiCodec != null);
            Assertions.FlutterError(i2 < this.WakelockPlusApiCodec.size());
            String string = Integer.toString(this.ColorUtilsCompanion[i].IEngagementSignalsCallbackStubProxy);
            String string2 = this.WakelockPlusApiCodec.get(i2).toString();
            return UriUtil.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCompanionExternalSyntheticLambda0.replace("{bitrate}", string).replace("{Bitrate}", string).replace("{start time}", string2).replace("{start_time}", string2));
        }
    }

    public SsManifest(int i, int i2, long j, long j2, long j3, int i3, boolean z, ProtectionElement protectionElement, StreamElement[] streamElementArr) {
        this(i, i2, j2 == 0 ? -9223372036854775807L : Util.ColorUtils(j2, 1000000L, j), j3 != 0 ? Util.ColorUtils(j3, 1000000L, j) : C.TIME_UNSET, i3, z, protectionElement, streamElementArr);
    }

    private SsManifest(int i, int i2, long j, long j2, int i3, boolean z, ProtectionElement protectionElement, StreamElement[] streamElementArr) {
        this.IsEnabledMessageCompanion = i;
        this.ToggleMessage = i2;
        this.ColorUtilsCompanion = j;
        this.FlutterError = j2;
        this.IsEnabledMessage = i3;
        this.ColorUtils = z;
        this.ToggleMessageCompanion = protectionElement;
        this.WakelockPlusApi = streamElementArr;
    }

    @Override // androidx.media3.exoplayer.offline.FilterableManifest
    public final /* synthetic */ SsManifest ColorUtils(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        StreamElement streamElement = null;
        int i = 0;
        while (i < arrayList.size()) {
            StreamKey streamKey = (StreamKey) arrayList.get(i);
            StreamElement streamElement2 = this.WakelockPlusApi[streamKey.groupIndex];
            if (streamElement2 != streamElement && streamElement != null) {
                arrayList2.add(streamElement.ColorUtils((Format[]) arrayList3.toArray(new Format[0])));
                arrayList3.clear();
            }
            arrayList3.add(streamElement2.ColorUtilsCompanion[streamKey.streamIndex]);
            i++;
            streamElement = streamElement2;
        }
        if (streamElement != null) {
            arrayList2.add(streamElement.ColorUtils((Format[]) arrayList3.toArray(new Format[0])));
        }
        return new SsManifest(this.IsEnabledMessageCompanion, this.ToggleMessage, this.ColorUtilsCompanion, this.FlutterError, this.IsEnabledMessage, this.ColorUtils, this.ToggleMessageCompanion, (StreamElement[]) arrayList2.toArray(new StreamElement[0]));
    }
}
