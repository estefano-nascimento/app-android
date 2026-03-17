package androidx.media3.exoplayer.dash.manifest;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.dash.DashSegmentIndex;
import androidx.media3.exoplayer.dash.manifest.SegmentBase;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Representation {
    public final List<Descriptor> ColorUtils;
    public final List<Descriptor> ColorUtilsCompanion;
    public final Format FlutterError;
    public final ImmutableList<BaseUrl> IsEnabledMessage;
    public final RangedUri IsEnabledMessageCompanion;
    public final long Messages_gKt;
    public final long ToggleMessage;
    public final List<Descriptor> WakelockPlusApi;

    public abstract DashSegmentIndex ColorUtils();

    public abstract RangedUri ColorUtilsCompanion();

    public abstract String IsEnabledMessageCompanion();

    /* synthetic */ Representation(long j, Format format, List list, SegmentBase segmentBase, List list2, List list3, List list4, byte b) {
        this(j, format, list, segmentBase, list2, list3, list4);
    }

    public static Representation IsEnabledMessageCompanion(long j, Format format, List<BaseUrl> list, SegmentBase segmentBase, List<Descriptor> list2, List<Descriptor> list3, List<Descriptor> list4) {
        if (segmentBase instanceof SegmentBase.SingleSegmentBase) {
            return new SingleSegmentRepresentation(j, format, list, (SegmentBase.SingleSegmentBase) segmentBase, list2, list3, list4, null);
        }
        if (segmentBase instanceof SegmentBase.MultiSegmentBase) {
            return new MultiSegmentRepresentation(j, format, list, (SegmentBase.MultiSegmentBase) segmentBase, list2, list3, list4);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }

    private Representation(long j, Format format, List<BaseUrl> list, SegmentBase segmentBase, List<Descriptor> list2, List<Descriptor> list3, List<Descriptor> list4) {
        List<Descriptor> listUnmodifiableList;
        Assertions.ColorUtilsCompanion(!list.isEmpty());
        this.ToggleMessage = j;
        this.FlutterError = format;
        this.IsEnabledMessage = ImmutableList.copyOf((Collection) list);
        if (list2 == null) {
            listUnmodifiableList = Collections.emptyList();
        } else {
            listUnmodifiableList = Collections.unmodifiableList(list2);
        }
        this.ColorUtilsCompanion = listUnmodifiableList;
        this.ColorUtils = list3;
        this.WakelockPlusApi = list4;
        this.IsEnabledMessageCompanion = segmentBase.IsEnabledMessage(this);
        this.Messages_gKt = Util.ColorUtils(segmentBase.IsEnabledMessage, 1000000L, segmentBase.IsEnabledMessageCompanion);
    }

    public static class SingleSegmentRepresentation extends Representation {
        private final String ArtificialStackFrames;
        public final Uri ToggleMessageCompanion;
        private final RangedUri WakelockPlusApiCodec;
        public final long WakelockPlusApiCompanion;
        private final SingleSegmentIndex WakelockPlusApiCompanionExternalSyntheticLambda0;

        public SingleSegmentRepresentation(long j, Format format, List<BaseUrl> list, SegmentBase.SingleSegmentBase singleSegmentBase, List<Descriptor> list2, List<Descriptor> list3, List<Descriptor> list4, String str) {
            super(j, format, list, singleSegmentBase, list2, list3, list4, (byte) 0);
            this.ToggleMessageCompanion = Uri.parse(list.get(0).ColorUtilsCompanion);
            long j2 = singleSegmentBase.ColorUtils;
            RangedUri rangedUri = j2 <= 0 ? null : new RangedUri(null, singleSegmentBase.ColorUtilsCompanion, j2);
            this.WakelockPlusApiCodec = rangedUri;
            this.ArtificialStackFrames = null;
            this.WakelockPlusApiCompanion = -1L;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = rangedUri == null ? new SingleSegmentIndex(new RangedUri(null, 0L, -1L)) : null;
        }

        @Override // androidx.media3.exoplayer.dash.manifest.Representation
        public final RangedUri ColorUtilsCompanion() {
            return this.WakelockPlusApiCodec;
        }

        @Override // androidx.media3.exoplayer.dash.manifest.Representation
        public final DashSegmentIndex ColorUtils() {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }

        @Override // androidx.media3.exoplayer.dash.manifest.Representation
        public final String IsEnabledMessageCompanion() {
            return this.ArtificialStackFrames;
        }
    }

    public static class MultiSegmentRepresentation extends Representation implements DashSegmentIndex {
        final SegmentBase.MultiSegmentBase WakelockPlusApiCompanion;

        @Override // androidx.media3.exoplayer.dash.manifest.Representation
        public final DashSegmentIndex ColorUtils() {
            return this;
        }

        @Override // androidx.media3.exoplayer.dash.manifest.Representation
        public final RangedUri ColorUtilsCompanion() {
            return null;
        }

        @Override // androidx.media3.exoplayer.dash.manifest.Representation
        public final String IsEnabledMessageCompanion() {
            return null;
        }

        public MultiSegmentRepresentation(long j, Format format, List<BaseUrl> list, SegmentBase.MultiSegmentBase multiSegmentBase, List<Descriptor> list2, List<Descriptor> list3, List<Descriptor> list4) {
            super(j, format, list, multiSegmentBase, list2, list3, list4, (byte) 0);
            this.WakelockPlusApiCompanion = multiSegmentBase;
        }

        @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
        public final RangedUri ColorUtilsCompanion(long j) {
            return this.WakelockPlusApiCompanion.ColorUtilsCompanion(this, j);
        }

        @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
        public final long ColorUtilsCompanion(long j, long j2) {
            return this.WakelockPlusApiCompanion.ColorUtilsCompanion(j, j2);
        }

        @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
        public final long IsEnabledMessage(long j) {
            return this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(j);
        }

        @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
        public final long IsEnabledMessageCompanion(long j, long j2) {
            return this.WakelockPlusApiCompanion.IsEnabledMessage(j, j2);
        }

        @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
        public final long IsEnabledMessage(long j, long j2) {
            return this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(j, j2);
        }

        @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
        public final long FlutterError(long j) {
            return this.WakelockPlusApiCompanion.IsEnabledMessage(j);
        }

        @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
        public final long FlutterError(long j, long j2) {
            return this.WakelockPlusApiCompanion.ColorUtils(j, j2);
        }

        @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
        public final long ColorUtils(long j, long j2) {
            SegmentBase.MultiSegmentBase multiSegmentBase = this.WakelockPlusApiCompanion;
            if (multiSegmentBase.WakelockPlusApiCompanion != null) {
                return C.TIME_UNSET;
            }
            long jIsEnabledMessageCompanion = multiSegmentBase.IsEnabledMessageCompanion(j, j2) + multiSegmentBase.ColorUtils(j, j2);
            return (multiSegmentBase.IsEnabledMessageCompanion(jIsEnabledMessageCompanion) + multiSegmentBase.IsEnabledMessage(jIsEnabledMessageCompanion, j)) - multiSegmentBase.ColorUtilsCompanion;
        }

        @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
        public final boolean FlutterError() {
            return this.WakelockPlusApiCompanion.FlutterError();
        }

        @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
        public final long IsEnabledMessage() {
            return this.WakelockPlusApiCompanion.WakelockPlusApi;
        }
    }
}
