package androidx.media3.exoplayer.hls.playlist;

import android.net.Uri;
import androidx.media3.common.DrmInitData;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class HlsMediaPlaylist extends HlsPlaylist {
    public final List<Segment> ArtificialStackFrames;
    public final boolean ColorUtils;
    public final long ColorUtilsCompanion;
    public final long CoroutineDebuggingKt;
    public final boolean FlutterError;
    public final int ICustomTabsCallbackDefault;
    public final int IsEnabledMessage;
    public final boolean IsEnabledMessageCompanion;
    public final long Messages_gKt;
    public final long ToggleMessage;
    public final boolean ToggleMessageCompanion;
    public final boolean WakelockPlusApi;
    public final long WakelockPlusApiCodec;
    public final int WakelockPlusApiCompanion;
    public final DrmInitData WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final ServerControl WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final Map<Uri, RenditionReport> WakelockPlusApiCompanioncodec2;
    public final List<Part> _BOUNDARY;
    public final long _CREATION;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlaylistType {
    }

    @Override // androidx.media3.exoplayer.offline.FilterableManifest
    public final /* bridge */ /* synthetic */ HlsPlaylist ColorUtils(List list) {
        return this;
    }

    public static final class ServerControl {
        public final long ColorUtils;
        public final long ColorUtilsCompanion;
        public final boolean FlutterError;
        public final boolean IsEnabledMessage;
        public final long IsEnabledMessageCompanion;

        public ServerControl(long j, boolean z, long j2, long j3, boolean z2) {
            this.ColorUtils = j;
            this.FlutterError = z;
            this.IsEnabledMessageCompanion = j2;
            this.ColorUtilsCompanion = j3;
            this.IsEnabledMessage = z2;
        }
    }

    public static final class Segment extends SegmentBase {
        public final String FlutterError;
        public final List<Part> IsEnabledMessageCompanion;

        public Segment(String str, long j, long j2, String str2, String str3) {
            this(str, null, "", 0L, -1, C.TIME_UNSET, null, str2, str3, j, j2, false, ImmutableList.of());
        }

        public Segment(String str, Segment segment, String str2, long j, int i, long j2, DrmInitData drmInitData, String str3, String str4, long j3, long j4, boolean z, List<Part> list) {
            super(str, segment, j, i, j2, drmInitData, str3, str4, j3, j4, z, (byte) 0);
            this.FlutterError = str2;
            this.IsEnabledMessageCompanion = ImmutableList.copyOf((Collection) list);
        }
    }

    public static final class Part extends SegmentBase {
        public final boolean ColorUtilsCompanion;
        public final boolean IsEnabledMessageCompanion;

        public Part(String str, Segment segment, long j, int i, long j2, DrmInitData drmInitData, String str2, String str3, long j3, long j4, boolean z, boolean z2, boolean z3) {
            super(str, segment, j, i, j2, drmInitData, str2, str3, j3, j4, z, (byte) 0);
            this.ColorUtilsCompanion = z2;
            this.IsEnabledMessageCompanion = z3;
        }
    }

    public static class SegmentBase implements Comparable<Long> {
        public final int ArtificialStackFrames;
        public final long ColorUtils;
        public final long IsEnabledMessage;
        public final long Messages_gKt;
        public final DrmInitData ToggleMessage;
        public final boolean ToggleMessageCompanion;
        public final String WakelockPlusApi;
        public final Segment WakelockPlusApiCodec;
        public final String WakelockPlusApiCompanion;
        public final String WakelockPlusApiCompanionExternalSyntheticLambda0;
        public final long WakelockPlusApiCompanionExternalSyntheticLambda1;

        @Override // java.lang.Comparable
        public /* synthetic */ int compareTo(Long l) {
            Long l2 = l;
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 > l2.longValue()) {
                return 1;
            }
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1 < l2.longValue() ? -1 : 0;
        }

        /* synthetic */ SegmentBase(String str, Segment segment, long j, int i, long j2, DrmInitData drmInitData, String str2, String str3, long j3, long j4, boolean z, byte b) {
            this(str, segment, j, i, j2, drmInitData, str2, str3, j3, j4, z);
        }

        private SegmentBase(String str, Segment segment, long j, int i, long j2, DrmInitData drmInitData, String str2, String str3, long j3, long j4, boolean z) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = str;
            this.WakelockPlusApiCodec = segment;
            this.Messages_gKt = j;
            this.ArtificialStackFrames = i;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j2;
            this.ToggleMessage = drmInitData;
            this.WakelockPlusApi = str2;
            this.WakelockPlusApiCompanion = str3;
            this.ColorUtils = j3;
            this.IsEnabledMessage = j4;
            this.ToggleMessageCompanion = z;
        }
    }

    public static final class RenditionReport {
        public final long ColorUtils;
        public final Uri FlutterError;
        public final int IsEnabledMessage;

        public RenditionReport(Uri uri, long j, int i) {
            this.FlutterError = uri;
            this.ColorUtils = j;
            this.IsEnabledMessage = i;
        }
    }

    public HlsMediaPlaylist(int i, String str, List<String> list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, DrmInitData drmInitData, List<Segment> list2, List<Part> list3, ServerControl serverControl, Map<Uri, RenditionReport> map) {
        super(str, list, z3);
        this.WakelockPlusApiCompanion = i;
        this._CREATION = j2;
        this.WakelockPlusApi = z;
        this.IsEnabledMessageCompanion = z2;
        this.IsEnabledMessage = i2;
        this.Messages_gKt = j3;
        this.ICustomTabsCallbackDefault = i3;
        this.CoroutineDebuggingKt = j4;
        this.ToggleMessage = j5;
        this.FlutterError = z4;
        this.ToggleMessageCompanion = z5;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = drmInitData;
        this.ArtificialStackFrames = ImmutableList.copyOf((Collection) list2);
        this._BOUNDARY = ImmutableList.copyOf((Collection) list3);
        this.WakelockPlusApiCompanioncodec2 = ImmutableMap.copyOf((Map) map);
        if (!list3.isEmpty()) {
            Part part = (Part) Iterables.getLast(list3);
            this.ColorUtilsCompanion = part.WakelockPlusApiCompanionExternalSyntheticLambda1 + part.Messages_gKt;
        } else if (list2.isEmpty()) {
            this.ColorUtilsCompanion = 0L;
        } else {
            Segment segment = (Segment) Iterables.getLast(list2);
            this.ColorUtilsCompanion = segment.WakelockPlusApiCompanionExternalSyntheticLambda1 + segment.Messages_gKt;
        }
        long jMax = C.TIME_UNSET;
        if (j != C.TIME_UNSET) {
            if (j >= 0) {
                jMax = Math.min(this.ColorUtilsCompanion, j);
            } else {
                jMax = Math.max(0L, this.ColorUtilsCompanion + j);
            }
        }
        this.WakelockPlusApiCodec = jMax;
        this.ColorUtils = j >= 0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = serverControl;
    }
}
