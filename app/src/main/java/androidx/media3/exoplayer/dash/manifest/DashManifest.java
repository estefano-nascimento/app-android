package androidx.media3.exoplayer.dash.manifest;

import android.net.Uri;
import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.offline.FilterableManifest;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DashManifest implements FilterableManifest<DashManifest> {
    public final long ColorUtils;
    public final long ColorUtilsCompanion;
    public final Uri FlutterError;
    public final long IsEnabledMessage;
    public final boolean IsEnabledMessageCompanion;
    public final ServiceDescriptionElement Messages_gKt;
    public final long ToggleMessage;
    public final long ToggleMessageCompanion;
    public final ProgramInformation WakelockPlusApi;
    public final UtcTimingElement WakelockPlusApiCodec;
    public final List<Period> WakelockPlusApiCompanion;
    public final long WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final long WakelockPlusApiCompanioncodec2;

    public DashManifest(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, ProgramInformation programInformation, UtcTimingElement utcTimingElement, ServiceDescriptionElement serviceDescriptionElement, Uri uri, List<Period> list) {
        this.ColorUtils = j;
        this.ColorUtilsCompanion = j2;
        this.IsEnabledMessage = j3;
        this.IsEnabledMessageCompanion = z;
        this.ToggleMessage = j4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j5;
        this.WakelockPlusApiCompanioncodec2 = j6;
        this.ToggleMessageCompanion = j7;
        this.WakelockPlusApi = programInformation;
        this.WakelockPlusApiCodec = utcTimingElement;
        this.FlutterError = uri;
        this.Messages_gKt = serviceDescriptionElement;
        this.WakelockPlusApiCompanion = list;
    }

    public final long ColorUtilsCompanion(int i) {
        long j;
        long j2;
        if (i == this.WakelockPlusApiCompanion.size() - 1) {
            j = this.ColorUtilsCompanion;
            if (j == C.TIME_UNSET) {
                return C.TIME_UNSET;
            }
            j2 = this.WakelockPlusApiCompanion.get(i).ColorUtils;
        } else {
            j = this.WakelockPlusApiCompanion.get(i + 1).ColorUtils;
            j2 = this.WakelockPlusApiCompanion.get(i).ColorUtils;
        }
        return j - j2;
    }

    @Override // androidx.media3.exoplayer.offline.FilterableManifest
    public final /* synthetic */ DashManifest ColorUtils(List list) {
        long j;
        ArrayList arrayList;
        long j2;
        ArrayList arrayList2;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey(-1, -1, -1));
        ArrayList arrayList3 = new ArrayList();
        long j3 = 0;
        int i = 0;
        while (true) {
            int size = this.WakelockPlusApiCompanion.size();
            j = C.TIME_UNSET;
            if (i >= size) {
                break;
            }
            if (((StreamKey) linkedList.peek()).periodIndex != i) {
                long jColorUtilsCompanion = ColorUtilsCompanion(i);
                if (jColorUtilsCompanion != C.TIME_UNSET) {
                    j3 += jColorUtilsCompanion;
                }
                j2 = j3;
                arrayList2 = arrayList3;
            } else {
                Period period = this.WakelockPlusApiCompanion.get(i);
                List<AdaptationSet> list2 = period.IsEnabledMessage;
                StreamKey streamKey = (StreamKey) linkedList.poll();
                int i2 = streamKey.periodIndex;
                ArrayList arrayList4 = new ArrayList();
                while (true) {
                    int i3 = streamKey.groupIndex;
                    AdaptationSet adaptationSet = list2.get(i3);
                    List<Representation> list3 = adaptationSet.ColorUtilsCompanion;
                    ArrayList arrayList5 = new ArrayList();
                    do {
                        arrayList5.add(list3.get(streamKey.streamIndex));
                        streamKey = (StreamKey) linkedList.poll();
                        if (streamKey.periodIndex != i2) {
                            break;
                        }
                    } while (streamKey.groupIndex == i3);
                    arrayList = arrayList3;
                    j2 = j3;
                    arrayList4.add(new AdaptationSet(adaptationSet.IsEnabledMessageCompanion, adaptationSet.ToggleMessage, arrayList5, adaptationSet.IsEnabledMessage, adaptationSet.ColorUtils, adaptationSet.FlutterError));
                    if (streamKey.periodIndex != i2) {
                        break;
                    }
                    arrayList3 = arrayList;
                    j3 = j2;
                }
                linkedList.addFirst(streamKey);
                arrayList2 = arrayList;
                arrayList2.add(new Period(period.ColorUtilsCompanion, period.ColorUtils - j2, arrayList4, period.FlutterError));
            }
            i++;
            arrayList3 = arrayList2;
            j3 = j2;
        }
        long j4 = j3;
        ArrayList arrayList6 = arrayList3;
        long j5 = this.ColorUtilsCompanion;
        if (j5 != C.TIME_UNSET) {
            j = j5 - j4;
        }
        return new DashManifest(this.ColorUtils, j, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ToggleMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApiCompanioncodec2, this.ToggleMessageCompanion, this.WakelockPlusApi, this.WakelockPlusApiCodec, this.Messages_gKt, this.FlutterError, arrayList6);
    }
}
