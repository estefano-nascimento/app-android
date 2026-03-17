package okio;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u000b8\u0006X\u0086D¢\u0006\u0006\n\u0004\b\t\u0010\fR\"\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013"}, d2 = {"Lokio/SegmentPool;", "", "<init>", "()V", "Lokio/Segment;", "p0", "", "ColorUtilsCompanion", "(Lokio/Segment;)V", "ColorUtils", "()Lokio/Segment;", "", "I", "FlutterError", "IsEnabledMessageCompanion", "Lokio/Segment;", "IsEnabledMessage", "", "Ljava/util/concurrent/atomic/AtomicReference;", "[Ljava/util/concurrent/atomic/AtomicReference;"}, k = 1, mv = {1, 4, 1})
public final class SegmentPool {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final AtomicReference<Segment>[] IsEnabledMessageCompanion;
    public static final SegmentPool INSTANCE = new SegmentPool();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final int IsEnabledMessage = C.DEFAULT_BUFFER_SEGMENT_SIZE;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final Segment ColorUtilsCompanion = new Segment(new byte[0], 0, 0, false, false);

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        FlutterError = iHighestOneBit;
        AtomicReference<Segment>[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference<>();
        }
        IsEnabledMessageCompanion = atomicReferenceArr;
    }

    private SegmentPool() {
    }

    @JvmStatic
    public static final void ColorUtilsCompanion(Segment p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.next != null || p0.prev != null) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (p0.shared) {
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "");
        AtomicReference<Segment> atomicReference = IsEnabledMessageCompanion[(int) (threadCurrentThread.getId() & (((long) FlutterError) - 1))];
        Segment segment = atomicReference.get();
        if (segment == ColorUtilsCompanion) {
            return;
        }
        int i = segment != null ? segment.limit : 0;
        if (i >= IsEnabledMessage) {
            return;
        }
        p0.next = segment;
        p0.pos = 0;
        p0.limit = i + 8192;
        if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReference, segment, p0)) {
            return;
        }
        p0.next = null;
    }

    @JvmStatic
    public static final Segment ColorUtils() {
        Thread threadCurrentThread = Thread.currentThread();
        Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "");
        AtomicReference<Segment> atomicReference = IsEnabledMessageCompanion[(int) (threadCurrentThread.getId() & (((long) FlutterError) - 1))];
        Segment segment = ColorUtilsCompanion;
        Segment andSet = atomicReference.getAndSet(segment);
        if (andSet == segment) {
            return new Segment();
        }
        if (andSet == null) {
            atomicReference.set(null);
            return new Segment();
        }
        atomicReference.set(andSet.next);
        andSet.next = null;
        andSet.limit = 0;
        return andSet;
    }
}
