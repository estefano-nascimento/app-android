package androidx.media3.exoplayer.source;

import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.AbstractConcatenatedTimeline;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ShuffleOrder;
import androidx.media3.exoplayer.upstream.Allocator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class ConcatenatingMediaSource extends CompositeMediaSource<MediaSourceHolder> {
    private static final MediaItem FlutterError;
    private boolean ArtificialStackFrames;
    private final boolean ColorUtils;
    private final Set<MediaSourceHolder> ColorUtilsCompanion;
    public final List<MediaSourceHolder> IsEnabledMessage;
    public Handler IsEnabledMessageCompanion;
    private final List<MediaSourceHolder> ToggleMessage;
    private final IdentityHashMap<MediaPeriod, MediaSourceHolder> ToggleMessageCompanion;
    private final Set<HandlerAndRunnable> WakelockPlusApiCodec;
    private final Map<Object, MediaSourceHolder> WakelockPlusApiCompanion;
    private ShuffleOrder WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private Set<HandlerAndRunnable> WakelockPlusApiCompanioncodec2;

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    protected final void ToggleMessageCompanion() {
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return false;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    protected final /* synthetic */ MediaSource.MediaPeriodId ColorUtils(MediaSourceHolder mediaSourceHolder, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaSourceHolder mediaSourceHolder2 = mediaSourceHolder;
        for (int i = 0; i < mediaSourceHolder2.IsEnabledMessage.size(); i++) {
            if (mediaSourceHolder2.IsEnabledMessage.get(i).ColorUtilsCompanion == mediaPeriodId.ColorUtilsCompanion) {
                return mediaPeriodId.IsEnabledMessageCompanion(ConcatenatedTimeline.FlutterError(mediaSourceHolder2.ToggleMessageCompanion, mediaPeriodId.IsEnabledMessage));
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: ColorUtils */
    public final /* synthetic */ void IsEnabledMessage(MediaSourceHolder mediaSourceHolder, MediaSource mediaSource, Timeline timeline) {
        MediaSourceHolder mediaSourceHolder2 = mediaSourceHolder;
        if (mediaSourceHolder2.FlutterError + 1 < this.ToggleMessage.size()) {
            int iIsEnabledMessage = timeline.IsEnabledMessage() - (this.ToggleMessage.get(mediaSourceHolder2.FlutterError + 1).IsEnabledMessageCompanion - mediaSourceHolder2.IsEnabledMessageCompanion);
            if (iIsEnabledMessage != 0) {
                ColorUtilsCompanion(mediaSourceHolder2.FlutterError + 1, 0, iIsEnabledMessage);
            }
        }
        IsEnabledMessageCompanion((HandlerAndRunnable) null);
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    protected final /* bridge */ /* synthetic */ int IsEnabledMessageCompanion(MediaSourceHolder mediaSourceHolder, int i) {
        return i + mediaSourceHolder.IsEnabledMessageCompanion;
    }

    static {
        MediaItem.Builder builder = new MediaItem.Builder();
        builder.ToggleMessageCompanion = Uri.EMPTY;
        FlutterError = builder.ColorUtils();
    }

    public ConcatenatingMediaSource(MediaSource... mediaSourceArr) {
        this(mediaSourceArr, (byte) 0);
    }

    private ConcatenatingMediaSource(MediaSource[] mediaSourceArr, byte b) {
        this(false, new ShuffleOrder.DefaultShuffleOrder(), mediaSourceArr);
    }

    private ConcatenatingMediaSource(boolean z, ShuffleOrder shuffleOrder, MediaSource... mediaSourceArr) {
        this(false, false, shuffleOrder, mediaSourceArr);
    }

    public ConcatenatingMediaSource(boolean z, boolean z2, ShuffleOrder shuffleOrder, MediaSource... mediaSourceArr) {
        for (MediaSource mediaSource : mediaSourceArr) {
            Assertions.FlutterError(mediaSource);
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = shuffleOrder.FlutterError() > 0 ? shuffleOrder.IsEnabledMessageCompanion() : shuffleOrder;
        this.ToggleMessageCompanion = new IdentityHashMap<>();
        this.WakelockPlusApiCompanion = new HashMap();
        ArrayList arrayList = new ArrayList();
        this.IsEnabledMessage = arrayList;
        this.ToggleMessage = new ArrayList();
        this.WakelockPlusApiCompanioncodec2 = new HashSet();
        this.WakelockPlusApiCodec = new HashSet();
        this.ColorUtilsCompanion = new HashSet();
        this.ColorUtils = z;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z2;
        List listAsList = Arrays.asList(mediaSourceArr);
        synchronized (this) {
            IsEnabledMessageCompanion(arrayList.size(), listAsList, null, null);
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final Timeline WakelockPlusApiCompanion() {
        ConcatenatedTimeline concatenatedTimeline;
        synchronized (this) {
            concatenatedTimeline = new ConcatenatedTimeline(this.IsEnabledMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError() != this.IsEnabledMessage.size() ? this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion().IsEnabledMessage(0, this.IsEnabledMessage.size()) : this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ColorUtils);
        }
        return concatenatedTimeline;
    }

    private int WakelockPlusApiCodec() {
        int size;
        synchronized (this) {
            size = this.IsEnabledMessage.size();
        }
        return size;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtilsCompanion(TransferListener transferListener) {
        synchronized (this) {
            super.ColorUtilsCompanion(transferListener);
            this.IsEnabledMessageCompanion = new Handler(new Handler.Callback() { // from class: androidx.media3.exoplayer.source.ConcatenatingMediaSource$$ExternalSyntheticLambda0
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    return ConcatenatingMediaSource.FlutterError(this.IsEnabledMessage, message);
                }
            });
            if (this.IsEnabledMessage.isEmpty()) {
                WakelockPlusApiCompanioncodec2();
            } else {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(0, this.IsEnabledMessage.size());
                IsEnabledMessage(0, this.IsEnabledMessage);
                IsEnabledMessageCompanion((HandlerAndRunnable) null);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        Object objIsEnabledMessageCompanion = ConcatenatedTimeline.IsEnabledMessageCompanion(mediaPeriodId.IsEnabledMessage);
        MediaSource.MediaPeriodId mediaPeriodIdIsEnabledMessageCompanion = mediaPeriodId.IsEnabledMessageCompanion(ConcatenatedTimeline.IsEnabledMessage(mediaPeriodId.IsEnabledMessage));
        MediaSourceHolder mediaSourceHolder = this.WakelockPlusApiCompanion.get(objIsEnabledMessageCompanion);
        if (mediaSourceHolder == null) {
            mediaSourceHolder = new MediaSourceHolder(new FakeMediaSource((byte) 0), this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            mediaSourceHolder.ColorUtils = true;
            FlutterError(mediaSourceHolder, mediaSourceHolder.ColorUtilsCompanion);
        }
        this.ColorUtilsCompanion.add(mediaSourceHolder);
        ColorUtilsCompanion(mediaSourceHolder);
        mediaSourceHolder.IsEnabledMessage.add(mediaPeriodIdIsEnabledMessageCompanion);
        MaskingMediaPeriod maskingMediaPeriodColorUtilsCompanion = mediaSourceHolder.ColorUtilsCompanion.ColorUtilsCompanion(mediaPeriodIdIsEnabledMessageCompanion, allocator, j);
        this.ToggleMessageCompanion.put(maskingMediaPeriodColorUtilsCompanion, mediaSourceHolder);
        ColorUtilsCompanion();
        return maskingMediaPeriodColorUtilsCompanion;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) Assertions.FlutterError(this.ToggleMessageCompanion.remove(mediaPeriod));
        mediaSourceHolder.ColorUtilsCompanion.IsEnabledMessageCompanion(mediaPeriod);
        mediaSourceHolder.IsEnabledMessage.remove(((MaskingMediaPeriod) mediaPeriod).FlutterError);
        if (!this.ToggleMessageCompanion.isEmpty()) {
            ColorUtilsCompanion();
        }
        IsEnabledMessageCompanion(mediaSourceHolder);
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    protected final void WakelockPlusApi() {
        super.WakelockPlusApi();
        this.ColorUtilsCompanion.clear();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtils() {
        synchronized (this) {
            super.ColorUtils();
            this.ToggleMessage.clear();
            this.ColorUtilsCompanion.clear();
            this.WakelockPlusApiCompanion.clear();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion();
            Handler handler = this.IsEnabledMessageCompanion;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.IsEnabledMessageCompanion = null;
            }
            this.ArtificialStackFrames = false;
            this.WakelockPlusApiCompanioncodec2.clear();
            IsEnabledMessage(this.WakelockPlusApiCodec);
        }
    }

    public final void IsEnabledMessageCompanion(int i, Collection<MediaSource> collection, Handler handler, Runnable runnable) {
        Assertions.ColorUtilsCompanion((handler == null) == (runnable == null));
        Handler handler2 = this.IsEnabledMessageCompanion;
        Iterator<MediaSource> it = collection.iterator();
        while (it.hasNext()) {
            Assertions.FlutterError(it.next());
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<MediaSource> it2 = collection.iterator();
        while (it2.hasNext()) {
            arrayList.add(new MediaSourceHolder(it2.next(), this.WakelockPlusApiCompanionExternalSyntheticLambda1));
        }
        this.IsEnabledMessage.addAll(i, arrayList);
        if (handler2 != null && !collection.isEmpty()) {
            handler2.obtainMessage(1, new MessageData(i, arrayList, IsEnabledMessage(handler, runnable))).sendToTarget();
        } else {
            if (runnable == null || handler == null) {
                return;
            }
            handler.post(runnable);
        }
    }

    public final HandlerAndRunnable IsEnabledMessage(Handler handler, Runnable runnable) {
        if (handler == null || runnable == null) {
            return null;
        }
        HandlerAndRunnable handlerAndRunnable = new HandlerAndRunnable(handler, runnable);
        this.WakelockPlusApiCodec.add(handlerAndRunnable);
        return handlerAndRunnable;
    }

    private void IsEnabledMessageCompanion(HandlerAndRunnable handlerAndRunnable) {
        if (!this.ArtificialStackFrames) {
            ((Handler) Assertions.FlutterError(this.IsEnabledMessageCompanion)).obtainMessage(5).sendToTarget();
            this.ArtificialStackFrames = true;
        }
        if (handlerAndRunnable != null) {
            this.WakelockPlusApiCompanioncodec2.add(handlerAndRunnable);
        }
    }

    private void WakelockPlusApiCompanioncodec2() {
        this.ArtificialStackFrames = false;
        Set<HandlerAndRunnable> set = this.WakelockPlusApiCompanioncodec2;
        this.WakelockPlusApiCompanioncodec2 = new HashSet();
        ColorUtilsCompanion((Timeline) new ConcatenatedTimeline(this.ToggleMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ColorUtils));
        ((Handler) Assertions.FlutterError(this.IsEnabledMessageCompanion)).obtainMessage(6, set).sendToTarget();
    }

    private void IsEnabledMessage(Set<HandlerAndRunnable> set) {
        synchronized (this) {
            for (HandlerAndRunnable handlerAndRunnable : set) {
                handlerAndRunnable.IsEnabledMessage.post(handlerAndRunnable.ColorUtilsCompanion);
            }
            this.WakelockPlusApiCodec.removeAll(set);
        }
    }

    private void IsEnabledMessage(int i, Collection<MediaSourceHolder> collection) {
        Iterator<MediaSourceHolder> it = collection.iterator();
        while (it.hasNext()) {
            IsEnabledMessage(i, it.next());
            i++;
        }
    }

    private void IsEnabledMessage(int i, MediaSourceHolder mediaSourceHolder) {
        if (i > 0) {
            MediaSourceHolder mediaSourceHolder2 = this.ToggleMessage.get(i - 1);
            int iIsEnabledMessage = mediaSourceHolder2.IsEnabledMessageCompanion + mediaSourceHolder2.ColorUtilsCompanion.IsEnabledMessageCompanion.IsEnabledMessage();
            mediaSourceHolder.FlutterError = i;
            mediaSourceHolder.IsEnabledMessageCompanion = iIsEnabledMessage;
            mediaSourceHolder.ColorUtils = false;
            mediaSourceHolder.IsEnabledMessage.clear();
        } else {
            mediaSourceHolder.FlutterError = i;
            mediaSourceHolder.IsEnabledMessageCompanion = 0;
            mediaSourceHolder.ColorUtils = false;
            mediaSourceHolder.IsEnabledMessage.clear();
        }
        ColorUtilsCompanion(i, 1, mediaSourceHolder.ColorUtilsCompanion.IsEnabledMessageCompanion.IsEnabledMessage());
        this.ToggleMessage.add(i, mediaSourceHolder);
        this.WakelockPlusApiCompanion.put(mediaSourceHolder.ToggleMessageCompanion, mediaSourceHolder);
        FlutterError(mediaSourceHolder, mediaSourceHolder.ColorUtilsCompanion);
        if (ToggleMessage() && this.ToggleMessageCompanion.isEmpty()) {
            this.ColorUtilsCompanion.add(mediaSourceHolder);
        } else {
            IsEnabledMessageCompanion(mediaSourceHolder);
        }
    }

    private void ColorUtilsCompanion(int i, int i2, int i3) {
        while (i < this.ToggleMessage.size()) {
            MediaSourceHolder mediaSourceHolder = this.ToggleMessage.get(i);
            mediaSourceHolder.FlutterError += i2;
            mediaSourceHolder.IsEnabledMessageCompanion += i3;
            i++;
        }
    }

    private void IsEnabledMessageCompanion(MediaSourceHolder mediaSourceHolder) {
        if (mediaSourceHolder.ColorUtils && mediaSourceHolder.IsEnabledMessage.isEmpty()) {
            this.ColorUtilsCompanion.remove(mediaSourceHolder);
            ColorUtils(mediaSourceHolder);
        }
    }

    private void ColorUtilsCompanion() {
        Iterator<MediaSourceHolder> it = this.ColorUtilsCompanion.iterator();
        while (it.hasNext()) {
            MediaSourceHolder next = it.next();
            if (next.IsEnabledMessage.isEmpty()) {
                IsEnabledMessageCompanion(next);
                it.remove();
            }
        }
    }

    public static final class MediaSourceHolder {
        public boolean ColorUtils;
        public final MaskingMediaSource ColorUtilsCompanion;
        public int FlutterError;
        public int IsEnabledMessageCompanion;
        public final List<MediaSource.MediaPeriodId> IsEnabledMessage = new ArrayList();
        public final Object ToggleMessageCompanion = new Object();

        public MediaSourceHolder(MediaSource mediaSource, boolean z) {
            this.ColorUtilsCompanion = new MaskingMediaSource(mediaSource, z);
        }
    }

    public static final class MessageData<T> {
        public final HandlerAndRunnable ColorUtils;
        public final int FlutterError;
        public final T IsEnabledMessage;

        public MessageData(int i, T t, HandlerAndRunnable handlerAndRunnable) {
            this.FlutterError = i;
            this.IsEnabledMessage = t;
            this.ColorUtils = handlerAndRunnable;
        }
    }

    static final class ConcatenatedTimeline extends AbstractConcatenatedTimeline {
        private final HashMap<Object, Integer> ColorUtils;
        private final int[] FlutterError;
        private final int IsEnabledMessage;
        private final int[] IsEnabledMessageCompanion;
        private final Object[] Messages_gKt;
        private final int ToggleMessage;
        private final Timeline[] WakelockPlusApiCompanion;

        public ConcatenatedTimeline(Collection<MediaSourceHolder> collection, ShuffleOrder shuffleOrder, boolean z) {
            super(z, shuffleOrder);
            int size = collection.size();
            this.FlutterError = new int[size];
            this.IsEnabledMessageCompanion = new int[size];
            this.WakelockPlusApiCompanion = new Timeline[size];
            this.Messages_gKt = new Object[size];
            this.ColorUtils = new HashMap<>();
            int iIsEnabledMessage = 0;
            int iFlutterError = 0;
            int i = 0;
            for (MediaSourceHolder mediaSourceHolder : collection) {
                this.WakelockPlusApiCompanion[i] = mediaSourceHolder.ColorUtilsCompanion.IsEnabledMessageCompanion;
                this.IsEnabledMessageCompanion[i] = iIsEnabledMessage;
                this.FlutterError[i] = iFlutterError;
                iIsEnabledMessage += this.WakelockPlusApiCompanion[i].IsEnabledMessage();
                iFlutterError += this.WakelockPlusApiCompanion[i].FlutterError();
                this.Messages_gKt[i] = mediaSourceHolder.ToggleMessageCompanion;
                this.ColorUtils.put(this.Messages_gKt[i], Integer.valueOf(i));
                i++;
            }
            this.ToggleMessage = iIsEnabledMessage;
            this.IsEnabledMessage = iFlutterError;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        public final int IsEnabledMessageCompanion(int i) {
            return Util.FlutterError(this.FlutterError, i + 1, false, false);
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        public final int ColorUtilsCompanion(int i) {
            return Util.FlutterError(this.IsEnabledMessageCompanion, i + 1, false, false);
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        public final int FlutterError(Object obj) {
            Integer num = this.ColorUtils.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        public final Timeline Messages_gKt(int i) {
            return this.WakelockPlusApiCompanion[i];
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        public final int IsEnabledMessage(int i) {
            return this.FlutterError[i];
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        public final int ToggleMessage(int i) {
            return this.IsEnabledMessageCompanion[i];
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        public final Object FlutterError(int i) {
            return this.Messages_gKt[i];
        }

        @Override // androidx.media3.common.Timeline
        public final int IsEnabledMessage() {
            return this.ToggleMessage;
        }

        @Override // androidx.media3.common.Timeline
        public final int FlutterError() {
            return this.IsEnabledMessage;
        }
    }

    static final class FakeMediaSource extends BaseMediaSource {
        @Override // androidx.media3.exoplayer.source.BaseMediaSource
        protected final void ColorUtils() {
        }

        @Override // androidx.media3.exoplayer.source.BaseMediaSource
        protected final void ColorUtilsCompanion(TransferListener transferListener) {
        }

        @Override // androidx.media3.exoplayer.source.MediaSource
        public final void FlutterError() {
        }

        @Override // androidx.media3.exoplayer.source.MediaSource
        public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        }

        private FakeMediaSource() {
        }

        /* synthetic */ FakeMediaSource(byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.source.MediaSource
        public final MediaItem IsEnabledMessageCompanion() {
            return ConcatenatingMediaSource.FlutterError;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource
        public final MediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class HandlerAndRunnable {
        final Runnable ColorUtilsCompanion;
        final Handler IsEnabledMessage;

        public HandlerAndRunnable(Handler handler, Runnable runnable) {
            this.IsEnabledMessage = handler;
            this.ColorUtilsCompanion = runnable;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean FlutterError(ConcatenatingMediaSource concatenatingMediaSource, Message message) {
        switch (message.what) {
            case 1:
                MessageData messageData = (MessageData) Util.ColorUtilsCompanion(message.obj);
                concatenatingMediaSource.WakelockPlusApiCompanionExternalSyntheticLambda0 = concatenatingMediaSource.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(messageData.FlutterError, ((Collection) messageData.IsEnabledMessage).size());
                concatenatingMediaSource.IsEnabledMessage(messageData.FlutterError, (Collection<MediaSourceHolder>) messageData.IsEnabledMessage);
                concatenatingMediaSource.IsEnabledMessageCompanion(messageData.ColorUtils);
                return true;
            case 2:
                MessageData messageData2 = (MessageData) Util.ColorUtilsCompanion(message.obj);
                int i = messageData2.FlutterError;
                int iIntValue = ((Integer) messageData2.IsEnabledMessage).intValue();
                if (i == 0 && iIntValue == concatenatingMediaSource.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError()) {
                    concatenatingMediaSource.WakelockPlusApiCompanionExternalSyntheticLambda0 = concatenatingMediaSource.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion();
                } else {
                    concatenatingMediaSource.WakelockPlusApiCompanionExternalSyntheticLambda0 = concatenatingMediaSource.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(i, iIntValue);
                }
                while (true) {
                    iIntValue--;
                    if (iIntValue < i) {
                        concatenatingMediaSource.IsEnabledMessageCompanion(messageData2.ColorUtils);
                        return true;
                    }
                    MediaSourceHolder mediaSourceHolderRemove = concatenatingMediaSource.ToggleMessage.remove(iIntValue);
                    concatenatingMediaSource.WakelockPlusApiCompanion.remove(mediaSourceHolderRemove.ToggleMessageCompanion);
                    concatenatingMediaSource.ColorUtilsCompanion(iIntValue, -1, -mediaSourceHolderRemove.ColorUtilsCompanion.IsEnabledMessageCompanion.IsEnabledMessage());
                    mediaSourceHolderRemove.ColorUtils = true;
                    concatenatingMediaSource.IsEnabledMessageCompanion(mediaSourceHolderRemove);
                }
                break;
            case 3:
                MessageData messageData3 = (MessageData) Util.ColorUtilsCompanion(message.obj);
                ShuffleOrder shuffleOrderColorUtilsCompanion = concatenatingMediaSource.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(messageData3.FlutterError, messageData3.FlutterError + 1);
                concatenatingMediaSource.WakelockPlusApiCompanionExternalSyntheticLambda0 = shuffleOrderColorUtilsCompanion;
                concatenatingMediaSource.WakelockPlusApiCompanionExternalSyntheticLambda0 = shuffleOrderColorUtilsCompanion.IsEnabledMessage(((Integer) messageData3.IsEnabledMessage).intValue(), 1);
                int i2 = messageData3.FlutterError;
                int iIntValue2 = ((Integer) messageData3.IsEnabledMessage).intValue();
                int iMin = Math.min(i2, iIntValue2);
                int iMax = Math.max(i2, iIntValue2);
                int iIsEnabledMessage = concatenatingMediaSource.ToggleMessage.get(iMin).IsEnabledMessageCompanion;
                List<MediaSourceHolder> list = concatenatingMediaSource.ToggleMessage;
                list.add(iIntValue2, list.remove(i2));
                while (iMin <= iMax) {
                    MediaSourceHolder mediaSourceHolder = concatenatingMediaSource.ToggleMessage.get(iMin);
                    mediaSourceHolder.FlutterError = iMin;
                    mediaSourceHolder.IsEnabledMessageCompanion = iIsEnabledMessage;
                    iIsEnabledMessage += mediaSourceHolder.ColorUtilsCompanion.IsEnabledMessageCompanion.IsEnabledMessage();
                    iMin++;
                }
                concatenatingMediaSource.IsEnabledMessageCompanion(messageData3.ColorUtils);
                return true;
            case 4:
                MessageData messageData4 = (MessageData) Util.ColorUtilsCompanion(message.obj);
                concatenatingMediaSource.WakelockPlusApiCompanionExternalSyntheticLambda0 = (ShuffleOrder) messageData4.IsEnabledMessage;
                concatenatingMediaSource.IsEnabledMessageCompanion(messageData4.ColorUtils);
                return true;
            case 5:
                concatenatingMediaSource.WakelockPlusApiCompanioncodec2();
                return true;
            case 6:
                concatenatingMediaSource.IsEnabledMessage((Set<HandlerAndRunnable>) Util.ColorUtilsCompanion(message.obj));
                return true;
            default:
                throw new IllegalStateException();
        }
    }

    public final void ColorUtilsCompanion(ShuffleOrder shuffleOrder) {
        synchronized (this) {
            Assertions.ColorUtilsCompanion(true);
            Handler handler = this.IsEnabledMessageCompanion;
            if (handler != null) {
                int iWakelockPlusApiCodec = WakelockPlusApiCodec();
                if (shuffleOrder.FlutterError() != iWakelockPlusApiCodec) {
                    shuffleOrder = shuffleOrder.IsEnabledMessageCompanion().IsEnabledMessage(0, iWakelockPlusApiCodec);
                }
                handler.obtainMessage(4, new MessageData(0, shuffleOrder, IsEnabledMessage((Handler) null, (Runnable) null))).sendToTarget();
            } else {
                if (shuffleOrder.FlutterError() > 0) {
                    shuffleOrder = shuffleOrder.IsEnabledMessageCompanion();
                }
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = shuffleOrder;
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaItem IsEnabledMessageCompanion() {
        return FlutterError;
    }
}
