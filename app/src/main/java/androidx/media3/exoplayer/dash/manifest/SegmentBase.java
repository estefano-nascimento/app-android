package androidx.media3.exoplayer.dash.manifest;

import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.math.BigIntegerMath;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SegmentBase {
    final RangedUri FlutterError;
    final long IsEnabledMessage;
    final long IsEnabledMessageCompanion;

    public SegmentBase(RangedUri rangedUri, long j, long j2) {
        this.FlutterError = rangedUri;
        this.IsEnabledMessageCompanion = j;
        this.IsEnabledMessage = j2;
    }

    public static class SingleSegmentBase extends SegmentBase {
        final long ColorUtils;
        final long ColorUtilsCompanion;

        public SingleSegmentBase(RangedUri rangedUri, long j, long j2, long j3, long j4) {
            super(rangedUri, j, j2);
            this.ColorUtilsCompanion = j3;
            this.ColorUtils = j4;
        }

        public SingleSegmentBase() {
            this(null, 1L, 0L, 0L, 0L);
        }
    }

    public static abstract class MultiSegmentBase extends SegmentBase {
        final long ColorUtils;
        final long ColorUtilsCompanion;
        private final long Messages_gKt;
        private final long ToggleMessage;
        final long WakelockPlusApi;
        final List<SegmentTimelineElement> WakelockPlusApiCompanion;

        public abstract RangedUri ColorUtilsCompanion(Representation representation, long j);

        public abstract long IsEnabledMessage(long j);

        public MultiSegmentBase(RangedUri rangedUri, long j, long j2, long j3, long j4, List<SegmentTimelineElement> list, long j5, long j6, long j7) {
            super(rangedUri, j, j2);
            this.WakelockPlusApi = j3;
            this.ColorUtils = j4;
            this.WakelockPlusApiCompanion = list;
            this.ColorUtilsCompanion = j5;
            this.Messages_gKt = j6;
            this.ToggleMessage = j7;
        }

        public final long IsEnabledMessage(long j, long j2) {
            List<SegmentTimelineElement> list = this.WakelockPlusApiCompanion;
            if (list != null) {
                return (list.get((int) (j - this.WakelockPlusApi)).IsEnabledMessageCompanion * 1000000) / this.IsEnabledMessageCompanion;
            }
            long jIsEnabledMessage = IsEnabledMessage(j2);
            if (jIsEnabledMessage != -1 && j == (this.WakelockPlusApi + jIsEnabledMessage) - 1) {
                return j2 - IsEnabledMessageCompanion(j);
            }
            return (this.ColorUtils * 1000000) / this.IsEnabledMessageCompanion;
        }

        public final long IsEnabledMessageCompanion(long j) {
            List<SegmentTimelineElement> list = this.WakelockPlusApiCompanion;
            return Util.ColorUtils(list != null ? list.get((int) (j - this.WakelockPlusApi)).ColorUtilsCompanion - this.IsEnabledMessage : (j - this.WakelockPlusApi) * this.ColorUtils, 1000000L, this.IsEnabledMessageCompanion);
        }

        public final long IsEnabledMessageCompanion(long j, long j2) {
            if (IsEnabledMessage(j) == -1) {
                long j3 = this.Messages_gKt;
                if (j3 != C.TIME_UNSET) {
                    return Math.max(this.WakelockPlusApi, ColorUtilsCompanion((j2 - this.ToggleMessage) - j3, j));
                }
            }
            return this.WakelockPlusApi;
        }

        public final long ColorUtils(long j, long j2) {
            long jIsEnabledMessage = IsEnabledMessage(j);
            if (jIsEnabledMessage != -1) {
                return jIsEnabledMessage;
            }
            return (int) (ColorUtilsCompanion((j2 - this.ToggleMessage) + this.ColorUtilsCompanion, j) - IsEnabledMessageCompanion(j, j2));
        }

        public final long ColorUtilsCompanion(long j, long j2) {
            long j3 = this.WakelockPlusApi;
            long jIsEnabledMessage = IsEnabledMessage(j2);
            if (jIsEnabledMessage == 0) {
                return j3;
            }
            if (this.WakelockPlusApiCompanion == null) {
                long j4 = this.WakelockPlusApi + (j / ((this.ColorUtils * 1000000) / this.IsEnabledMessageCompanion));
                return j4 < j3 ? j3 : jIsEnabledMessage != -1 ? Math.min(j4, (j3 + jIsEnabledMessage) - 1) : j4;
            }
            long j5 = (jIsEnabledMessage + j3) - 1;
            long j6 = j3;
            while (j6 <= j5) {
                long j7 = ((j5 - j6) / 2) + j6;
                long jIsEnabledMessageCompanion = IsEnabledMessageCompanion(j7);
                if (jIsEnabledMessageCompanion < j) {
                    j6 = j7 + 1;
                } else {
                    if (jIsEnabledMessageCompanion <= j) {
                        return j7;
                    }
                    j5 = j7 - 1;
                }
            }
            return j6 == j3 ? j6 : j5;
        }

        public boolean FlutterError() {
            return this.WakelockPlusApiCompanion != null;
        }
    }

    public static final class SegmentList extends MultiSegmentBase {
        final List<RangedUri> ToggleMessage;

        @Override // androidx.media3.exoplayer.dash.manifest.SegmentBase.MultiSegmentBase
        public final boolean FlutterError() {
            return true;
        }

        public SegmentList(RangedUri rangedUri, long j, long j2, long j3, long j4, List<SegmentTimelineElement> list, long j5, List<RangedUri> list2, long j6, long j7) {
            super(rangedUri, j, j2, j3, j4, list, j5, j6, j7);
            this.ToggleMessage = list2;
        }

        @Override // androidx.media3.exoplayer.dash.manifest.SegmentBase.MultiSegmentBase
        public final RangedUri ColorUtilsCompanion(Representation representation, long j) {
            return this.ToggleMessage.get((int) (j - this.WakelockPlusApi));
        }

        @Override // androidx.media3.exoplayer.dash.manifest.SegmentBase.MultiSegmentBase
        public final long IsEnabledMessage(long j) {
            return this.ToggleMessage.size();
        }
    }

    public static final class SegmentTemplate extends MultiSegmentBase {
        final UrlTemplate Messages_gKt;
        final UrlTemplate ToggleMessage;
        final long ToggleMessageCompanion;

        public SegmentTemplate(RangedUri rangedUri, long j, long j2, long j3, long j4, long j5, List<SegmentTimelineElement> list, long j6, UrlTemplate urlTemplate, UrlTemplate urlTemplate2, long j7, long j8) {
            super(rangedUri, j, j2, j3, j5, list, j6, j7, j8);
            this.ToggleMessage = urlTemplate;
            this.Messages_gKt = urlTemplate2;
            this.ToggleMessageCompanion = j4;
        }

        @Override // androidx.media3.exoplayer.dash.manifest.SegmentBase
        public final RangedUri IsEnabledMessage(Representation representation) {
            UrlTemplate urlTemplate = this.ToggleMessage;
            if (urlTemplate != null) {
                return new RangedUri(urlTemplate.ColorUtilsCompanion(representation.FlutterError.ITrustedWebActivityServiceStub, 0L, representation.FlutterError.IEngagementSignalsCallbackStubProxy, 0L), 0L, -1L);
            }
            return super.IsEnabledMessage(representation);
        }

        @Override // androidx.media3.exoplayer.dash.manifest.SegmentBase.MultiSegmentBase
        public final RangedUri ColorUtilsCompanion(Representation representation, long j) {
            long j2;
            if (this.WakelockPlusApiCompanion != null) {
                j2 = this.WakelockPlusApiCompanion.get((int) (j - this.WakelockPlusApi)).ColorUtilsCompanion;
            } else {
                j2 = (j - this.WakelockPlusApi) * this.ColorUtils;
            }
            return new RangedUri(this.Messages_gKt.ColorUtilsCompanion(representation.FlutterError.ITrustedWebActivityServiceStub, j, representation.FlutterError.IEngagementSignalsCallbackStubProxy, j2), 0L, -1L);
        }

        @Override // androidx.media3.exoplayer.dash.manifest.SegmentBase.MultiSegmentBase
        public final long IsEnabledMessage(long j) {
            if (this.WakelockPlusApiCompanion != null) {
                return this.WakelockPlusApiCompanion.size();
            }
            long j2 = this.ToggleMessageCompanion;
            if (j2 != -1) {
                return (j2 - this.WakelockPlusApi) + 1;
            }
            if (j != C.TIME_UNSET) {
                return BigIntegerMath.divide(BigInteger.valueOf(j).multiply(BigInteger.valueOf(this.IsEnabledMessageCompanion)), BigInteger.valueOf(this.ColorUtils).multiply(BigInteger.valueOf(1000000L)), RoundingMode.CEILING).longValue();
            }
            return -1L;
        }
    }

    public static final class SegmentTimelineElement {
        final long ColorUtilsCompanion;
        final long IsEnabledMessageCompanion;

        public SegmentTimelineElement(long j, long j2) {
            this.ColorUtilsCompanion = j;
            this.IsEnabledMessageCompanion = j2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            SegmentTimelineElement segmentTimelineElement = (SegmentTimelineElement) obj;
            return this.ColorUtilsCompanion == segmentTimelineElement.ColorUtilsCompanion && this.IsEnabledMessageCompanion == segmentTimelineElement.IsEnabledMessageCompanion;
        }

        public final int hashCode() {
            return (((int) this.ColorUtilsCompanion) * 31) + ((int) this.IsEnabledMessageCompanion);
        }
    }

    public RangedUri IsEnabledMessage(Representation representation) {
        return this.FlutterError;
    }
}
