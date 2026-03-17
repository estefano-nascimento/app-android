package androidx.media3.exoplayer;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.ForwardingTimeline;
import androidx.media3.exoplayer.source.ShuffleOrder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
final class PlaylistTimeline extends AbstractConcatenatedTimeline {
    final Timeline[] ColorUtils;
    private final int[] FlutterError;
    private final int[] IsEnabledMessage;
    private final HashMap<Object, Integer> IsEnabledMessageCompanion;
    private final int Messages_gKt;
    private final Object[] ToggleMessageCompanion;
    private final int WakelockPlusApi;

    public PlaylistTimeline(Collection<? extends MediaSourceInfoHolder> collection, ShuffleOrder shuffleOrder) {
        this(ColorUtils(collection), IsEnabledMessageCompanion(collection), shuffleOrder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PlaylistTimeline(Timeline[] timelineArr, Object[] objArr, ShuffleOrder shuffleOrder) {
        super(false, shuffleOrder);
        int i = 0;
        int length = timelineArr.length;
        this.ColorUtils = timelineArr;
        this.IsEnabledMessage = new int[length];
        this.FlutterError = new int[length];
        this.ToggleMessageCompanion = objArr;
        this.IsEnabledMessageCompanion = new HashMap<>();
        int length2 = timelineArr.length;
        int iIsEnabledMessage = 0;
        int iFlutterError = 0;
        int i2 = 0;
        while (i < length2) {
            Timeline timeline = timelineArr[i];
            this.ColorUtils[i2] = timeline;
            this.FlutterError[i2] = iIsEnabledMessage;
            this.IsEnabledMessage[i2] = iFlutterError;
            iIsEnabledMessage += timeline.IsEnabledMessage();
            iFlutterError += this.ColorUtils[i2].FlutterError();
            this.IsEnabledMessageCompanion.put(objArr[i2], Integer.valueOf(i2));
            i++;
            i2++;
        }
        this.WakelockPlusApi = iIsEnabledMessage;
        this.Messages_gKt = iFlutterError;
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    protected final int IsEnabledMessageCompanion(int i) {
        return Util.FlutterError(this.IsEnabledMessage, i + 1, false, false);
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    protected final int ColorUtilsCompanion(int i) {
        return Util.FlutterError(this.FlutterError, i + 1, false, false);
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    protected final int FlutterError(Object obj) {
        Integer num = this.IsEnabledMessageCompanion.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    protected final Timeline Messages_gKt(int i) {
        return this.ColorUtils[i];
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    protected final int IsEnabledMessage(int i) {
        return this.IsEnabledMessage[i];
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    protected final int ToggleMessage(int i) {
        return this.FlutterError[i];
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    protected final Object FlutterError(int i) {
        return this.ToggleMessageCompanion[i];
    }

    public final PlaylistTimeline ColorUtilsCompanion(ShuffleOrder shuffleOrder) {
        Timeline[] timelineArr = new Timeline[this.ColorUtils.length];
        for (int i = 0; i < this.ColorUtils.length; i++) {
            timelineArr[i] = new ForwardingTimeline(this.ColorUtils[i]) { // from class: androidx.media3.exoplayer.PlaylistTimeline.1
                private final Timeline.Window FlutterError = new Timeline.Window();

                @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
                public final Timeline.Period IsEnabledMessage(int i2, Timeline.Period period, boolean z) {
                    Timeline.Period periodIsEnabledMessage = super.IsEnabledMessage(i2, period, z);
                    if (IsEnabledMessageCompanion(periodIsEnabledMessage.Messages_gKt, this.FlutterError, 0L).ToggleMessage != null) {
                        periodIsEnabledMessage.IsEnabledMessageCompanion(period.ColorUtils, period.WakelockPlusApi, period.Messages_gKt, period.FlutterError, period.IsEnabledMessage, AdPlaybackState.IsEnabledMessage, true);
                    } else {
                        periodIsEnabledMessage.ColorUtilsCompanion = true;
                    }
                    return periodIsEnabledMessage;
                }
            };
        }
        return new PlaylistTimeline(timelineArr, this.ToggleMessageCompanion, shuffleOrder);
    }

    private static Object[] IsEnabledMessageCompanion(Collection<? extends MediaSourceInfoHolder> collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator<? extends MediaSourceInfoHolder> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            objArr[i] = it.next().ColorUtilsCompanion();
            i++;
        }
        return objArr;
    }

    private static Timeline[] ColorUtils(Collection<? extends MediaSourceInfoHolder> collection) {
        Timeline[] timelineArr = new Timeline[collection.size()];
        Iterator<? extends MediaSourceInfoHolder> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            timelineArr[i] = it.next().IsEnabledMessageCompanion();
            i++;
        }
        return timelineArr;
    }

    @Override // androidx.media3.common.Timeline
    public final int IsEnabledMessage() {
        return this.WakelockPlusApi;
    }

    @Override // androidx.media3.common.Timeline
    public final int FlutterError() {
        return this.Messages_gKt;
    }
}
