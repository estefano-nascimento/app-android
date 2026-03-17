package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Timeline {
    public static final Timeline ColorUtilsCompanion = new Timeline() { // from class: androidx.media3.common.Timeline.1
        @Override // androidx.media3.common.Timeline
        public final int ColorUtils(Object obj) {
            return -1;
        }

        @Override // androidx.media3.common.Timeline
        public final int FlutterError() {
            return 0;
        }

        @Override // androidx.media3.common.Timeline
        public final int IsEnabledMessage() {
            return 0;
        }

        @Override // androidx.media3.common.Timeline
        public final Window IsEnabledMessageCompanion(int i, Window window, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // androidx.media3.common.Timeline
        public final Period IsEnabledMessage(int i, Period period, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // androidx.media3.common.Timeline
        public final Object ColorUtils(int i) {
            throw new IndexOutOfBoundsException();
        }
    };
    private static final String ColorUtils = Util.WakelockPlusApi(0);
    private static final String FlutterError = Util.WakelockPlusApi(1);
    private static final String IsEnabledMessageCompanion = Util.WakelockPlusApi(2);

    public abstract int ColorUtils(Object obj);

    public abstract Object ColorUtils(int i);

    public abstract int FlutterError();

    public abstract int IsEnabledMessage();

    public abstract Period IsEnabledMessage(int i, Period period, boolean z);

    public abstract Window IsEnabledMessageCompanion(int i, Window window, long j);

    public static final class Window {
        private static final String ICustomTabsCallback;
        private static final String ICustomTabsCallbackStub;
        private static final String ICustomTabsCallbackStubProxy;
        private static final String ICustomTabsCallback_Parcel;
        private static final String ICustomTabsService;
        private static final String ICustomTabsServiceDefault;
        private static final String ICustomTabsServiceStub;
        private static final String ICustomTabsServiceStubProxy;
        private static final String ICustomTabsService_Parcel;
        private static final String IEngagementSignalsCallback;
        private static final String IEngagementSignalsCallbackDefault;
        private static final String IEngagementSignalsCallbackStubProxy;
        private static final MediaItem IPostMessageServiceDefault;
        public static final Object IsEnabledMessage = new Object();
        private static final Object _BOUNDARY = new Object();
        private static final String _CREATION;
        public long ColorUtils;
        public long ColorUtilsCompanion;
        public int FlutterError;
        public long ICustomTabsCallbackDefault;
        public long IsEnabledMessageCompanion;
        public boolean Messages_gKt;
        public MediaItem.LiveConfiguration ToggleMessage;
        public int ToggleMessageCompanion;
        public boolean WakelockPlusApi;

        @Deprecated
        public Object WakelockPlusApiCodec;
        public boolean WakelockPlusApiCompanion;
        public long WakelockPlusApiCompanionExternalSyntheticLambda0;
        public Object WakelockPlusApiCompanionExternalSyntheticLambda1;
        public long WakelockPlusApiCompanioncodec2;
        public Object CoroutineDebuggingKt = IsEnabledMessage;
        public MediaItem ArtificialStackFrames = IPostMessageServiceDefault;

        static {
            MediaItem.Builder builder = new MediaItem.Builder();
            builder.IsEnabledMessage = (String) Assertions.FlutterError("androidx.media3.common.Timeline");
            builder.ToggleMessageCompanion = Uri.EMPTY;
            IPostMessageServiceDefault = builder.ColorUtils();
            ICustomTabsService_Parcel = Util.WakelockPlusApi(1);
            ICustomTabsServiceStubProxy = Util.WakelockPlusApi(2);
            IEngagementSignalsCallbackStubProxy = Util.WakelockPlusApi(3);
            ICustomTabsCallbackStubProxy = Util.WakelockPlusApi(4);
            ICustomTabsCallbackStub = Util.WakelockPlusApi(5);
            ICustomTabsCallback_Parcel = Util.WakelockPlusApi(6);
            IEngagementSignalsCallback = Util.WakelockPlusApi(7);
            ICustomTabsServiceDefault = Util.WakelockPlusApi(8);
            _CREATION = Util.WakelockPlusApi(9);
            ICustomTabsCallback = Util.WakelockPlusApi(10);
            ICustomTabsService = Util.WakelockPlusApi(11);
            ICustomTabsServiceStub = Util.WakelockPlusApi(12);
            IEngagementSignalsCallbackDefault = Util.WakelockPlusApi(13);
        }

        public final Window ColorUtils(Object obj, MediaItem mediaItem, Object obj2, long j, long j2, long j3, boolean z, boolean z2, MediaItem.LiveConfiguration liveConfiguration, long j4, long j5, int i, int i2, long j6) {
            this.CoroutineDebuggingKt = obj;
            this.ArtificialStackFrames = mediaItem != null ? mediaItem : IPostMessageServiceDefault;
            this.WakelockPlusApiCodec = (mediaItem == null || mediaItem.IsEnabledMessage == null) ? null : mediaItem.IsEnabledMessage.WakelockPlusApi;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = obj2;
            this.WakelockPlusApiCompanioncodec2 = j;
            this.ICustomTabsCallbackDefault = j2;
            this.ColorUtilsCompanion = j3;
            this.WakelockPlusApiCompanion = z;
            this.WakelockPlusApi = z2;
            this.ToggleMessage = liveConfiguration;
            this.IsEnabledMessageCompanion = j4;
            this.ColorUtils = j5;
            this.FlutterError = i;
            this.ToggleMessageCompanion = i2;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j6;
            this.Messages_gKt = false;
            return this;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !getClass().equals(obj.getClass())) {
                return false;
            }
            Window window = (Window) obj;
            return Util.IsEnabledMessageCompanion(this.CoroutineDebuggingKt, window.CoroutineDebuggingKt) && Util.IsEnabledMessageCompanion(this.ArtificialStackFrames, window.ArtificialStackFrames) && Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, window.WakelockPlusApiCompanionExternalSyntheticLambda1) && Util.IsEnabledMessageCompanion(this.ToggleMessage, window.ToggleMessage) && this.WakelockPlusApiCompanioncodec2 == window.WakelockPlusApiCompanioncodec2 && this.ICustomTabsCallbackDefault == window.ICustomTabsCallbackDefault && this.ColorUtilsCompanion == window.ColorUtilsCompanion && this.WakelockPlusApiCompanion == window.WakelockPlusApiCompanion && this.WakelockPlusApi == window.WakelockPlusApi && this.Messages_gKt == window.Messages_gKt && this.IsEnabledMessageCompanion == window.IsEnabledMessageCompanion && this.ColorUtils == window.ColorUtils && this.FlutterError == window.FlutterError && this.ToggleMessageCompanion == window.ToggleMessageCompanion && this.WakelockPlusApiCompanionExternalSyntheticLambda0 == window.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }

        public final int hashCode() {
            int iHashCode = this.CoroutineDebuggingKt.hashCode();
            int iHashCode2 = this.ArtificialStackFrames.hashCode();
            Object obj = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int iHashCode3 = obj == null ? 0 : obj.hashCode();
            MediaItem.LiveConfiguration liveConfiguration = this.ToggleMessage;
            int iHashCode4 = liveConfiguration != null ? liveConfiguration.hashCode() : 0;
            long j = this.WakelockPlusApiCompanioncodec2;
            int i = (int) (j ^ (j >>> 32));
            long j2 = this.ICustomTabsCallbackDefault;
            int i2 = (int) (j2 ^ (j2 >>> 32));
            long j3 = this.ColorUtilsCompanion;
            int i3 = (int) (j3 ^ (j3 >>> 32));
            boolean z = this.WakelockPlusApiCompanion;
            boolean z2 = this.WakelockPlusApi;
            boolean z3 = this.Messages_gKt;
            long j4 = this.IsEnabledMessageCompanion;
            int i4 = (int) (j4 ^ (j4 >>> 32));
            long j5 = this.ColorUtils;
            int i5 = (int) (j5 ^ (j5 >>> 32));
            int i6 = this.FlutterError;
            int i7 = this.ToggleMessageCompanion;
            long j6 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            return ((((((((((((((((((((((((((((iHashCode + 217) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + i) * 31) + i2) * 31) + i3) * 31) + (z ? 1 : 0)) * 31) + (z2 ? 1 : 0)) * 31) + (z3 ? 1 : 0)) * 31) + i4) * 31) + i5) * 31) + i6) * 31) + i7) * 31) + ((int) ((j6 >>> 32) ^ j6));
        }

        public static Window ColorUtilsCompanion(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(ICustomTabsService_Parcel);
            MediaItem mediaItemColorUtilsCompanion = bundle2 != null ? MediaItem.ColorUtilsCompanion(bundle2) : MediaItem.ColorUtilsCompanion;
            long j = bundle.getLong(ICustomTabsServiceStubProxy, com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET);
            long j2 = bundle.getLong(IEngagementSignalsCallbackStubProxy, com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET);
            long j3 = bundle.getLong(ICustomTabsCallbackStubProxy, com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET);
            boolean z = bundle.getBoolean(ICustomTabsCallbackStub, false);
            boolean z2 = bundle.getBoolean(ICustomTabsCallback_Parcel, false);
            Bundle bundle3 = bundle.getBundle(IEngagementSignalsCallback);
            MediaItem.LiveConfiguration liveConfigurationIsEnabledMessageCompanion = bundle3 != null ? MediaItem.LiveConfiguration.IsEnabledMessageCompanion(bundle3) : null;
            boolean z3 = bundle.getBoolean(ICustomTabsServiceDefault, false);
            long j4 = bundle.getLong(_CREATION, 0L);
            long j5 = bundle.getLong(ICustomTabsCallback, com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET);
            int i = bundle.getInt(ICustomTabsService, 0);
            int i2 = bundle.getInt(ICustomTabsServiceStub, 0);
            long j6 = bundle.getLong(IEngagementSignalsCallbackDefault, 0L);
            Window window = new Window();
            window.ColorUtils(_BOUNDARY, mediaItemColorUtilsCompanion, null, j, j2, j3, z, z2, liveConfigurationIsEnabledMessageCompanion, j4, j5, i, i2, j6);
            window.Messages_gKt = z3;
            return window;
        }
    }

    public static final class Period {
        public Object ColorUtils;
        public boolean ColorUtilsCompanion;
        public long FlutterError;
        public long IsEnabledMessage;
        public AdPlaybackState IsEnabledMessageCompanion = AdPlaybackState.IsEnabledMessage;
        public int Messages_gKt;
        public Object WakelockPlusApi;
        private static final String WakelockPlusApiCompanionExternalSyntheticLambda1 = Util.WakelockPlusApi(0);
        private static final String ToggleMessageCompanion = Util.WakelockPlusApi(1);
        private static final String WakelockPlusApiCompanioncodec2 = Util.WakelockPlusApi(2);
        private static final String ToggleMessage = Util.WakelockPlusApi(3);
        private static final String WakelockPlusApiCompanion = Util.WakelockPlusApi(4);

        public final long ColorUtils(int i) {
            AdPlaybackState adPlaybackState = this.IsEnabledMessageCompanion;
            int i2 = adPlaybackState.WakelockPlusApiCompanion;
            return (i < i2 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i - i2]).Messages_gKt;
        }

        public final int FlutterError(int i) {
            AdPlaybackState adPlaybackState = this.IsEnabledMessageCompanion;
            int i2 = adPlaybackState.WakelockPlusApiCompanion;
            return (i < i2 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i - i2]).ColorUtils(-1);
        }

        public final int IsEnabledMessage(int i, int i2) {
            AdPlaybackState adPlaybackState = this.IsEnabledMessageCompanion;
            int i3 = adPlaybackState.WakelockPlusApiCompanion;
            return (i < i3 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i - i3]).ColorUtils(i2);
        }

        public final boolean ColorUtilsCompanion(int i) {
            return !(i < this.IsEnabledMessageCompanion.WakelockPlusApiCompanion ? AdPlaybackState.FlutterError : r0.ColorUtils[i - r1]).IsEnabledMessage();
        }

        public final int IsEnabledMessage(long j) {
            AdPlaybackState adPlaybackState = this.IsEnabledMessageCompanion;
            long j2 = this.FlutterError;
            int i = adPlaybackState.ColorUtilsCompanion - 1;
            int i2 = i - (adPlaybackState.IsEnabledMessage(i) ? 1 : 0);
            while (i2 >= 0 && j != Long.MIN_VALUE) {
                int i3 = adPlaybackState.WakelockPlusApiCompanion;
                AdPlaybackState.AdGroup adGroup = i2 < i3 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i2 - i3];
                long j3 = adGroup.Messages_gKt;
                if (j3 != Long.MIN_VALUE) {
                    if (j >= j3) {
                        break;
                    }
                    i2--;
                } else {
                    if (j2 != com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET && ((!adGroup.IsEnabledMessage || adGroup.FlutterError != -1) && j >= j2)) {
                        break;
                    }
                    i2--;
                }
            }
            if (i2 >= 0) {
                int i4 = adPlaybackState.WakelockPlusApiCompanion;
                if ((i2 < i4 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i2 - i4]).IsEnabledMessage()) {
                    return i2;
                }
            }
            return -1;
        }

        public final int ColorUtils(long j) {
            AdPlaybackState adPlaybackState = this.IsEnabledMessageCompanion;
            long j2 = this.FlutterError;
            if (j == Long.MIN_VALUE) {
                return -1;
            }
            if (j2 != com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET && j >= j2) {
                return -1;
            }
            int i = adPlaybackState.WakelockPlusApiCompanion;
            while (i < adPlaybackState.ColorUtilsCompanion) {
                int i2 = adPlaybackState.WakelockPlusApiCompanion;
                if ((i < i2 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i - i2]).Messages_gKt != Long.MIN_VALUE) {
                    int i3 = adPlaybackState.WakelockPlusApiCompanion;
                    if ((i < i3 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i - i3]).Messages_gKt <= j) {
                        continue;
                    }
                    i++;
                }
                int i4 = adPlaybackState.WakelockPlusApiCompanion;
                AdPlaybackState.AdGroup adGroup = i < i4 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i - i4];
                if (adGroup.FlutterError == -1 || adGroup.ColorUtils(-1) < adGroup.FlutterError) {
                    break;
                }
                i++;
            }
            if (i < adPlaybackState.ColorUtilsCompanion) {
                return i;
            }
            return -1;
        }

        public final int IsEnabledMessage(int i) {
            AdPlaybackState adPlaybackState = this.IsEnabledMessageCompanion;
            int i2 = adPlaybackState.WakelockPlusApiCompanion;
            return (i < i2 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i - i2]).FlutterError;
        }

        public final long IsEnabledMessageCompanion(int i, int i2) {
            AdPlaybackState adPlaybackState = this.IsEnabledMessageCompanion;
            int i3 = adPlaybackState.WakelockPlusApiCompanion;
            AdPlaybackState.AdGroup adGroup = i < i3 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i - i3];
            return adGroup.FlutterError != -1 ? adGroup.ColorUtilsCompanion[i2] : com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET;
        }

        public final int ColorUtils(int i, int i2) {
            AdPlaybackState adPlaybackState = this.IsEnabledMessageCompanion;
            int i3 = adPlaybackState.WakelockPlusApiCompanion;
            AdPlaybackState.AdGroup adGroup = i < i3 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i - i3];
            if (adGroup.FlutterError != -1) {
                return adGroup.ToggleMessageCompanion[i2];
            }
            return 0;
        }

        public final boolean WakelockPlusApi(int i) {
            AdPlaybackState adPlaybackState = this.IsEnabledMessageCompanion;
            int i2 = adPlaybackState.WakelockPlusApiCompanion;
            return (i < i2 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i - i2]).IsEnabledMessage;
        }

        public final long IsEnabledMessageCompanion(int i) {
            AdPlaybackState adPlaybackState = this.IsEnabledMessageCompanion;
            int i2 = adPlaybackState.WakelockPlusApiCompanion;
            return (i < i2 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i - i2]).IsEnabledMessageCompanion;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !getClass().equals(obj.getClass())) {
                return false;
            }
            Period period = (Period) obj;
            return Util.IsEnabledMessageCompanion(this.ColorUtils, period.ColorUtils) && Util.IsEnabledMessageCompanion(this.WakelockPlusApi, period.WakelockPlusApi) && this.Messages_gKt == period.Messages_gKt && this.FlutterError == period.FlutterError && this.IsEnabledMessage == period.IsEnabledMessage && this.ColorUtilsCompanion == period.ColorUtilsCompanion && Util.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, period.IsEnabledMessageCompanion);
        }

        public final int hashCode() {
            Object obj = this.ColorUtils;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.WakelockPlusApi;
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            int i = this.Messages_gKt;
            long j = this.FlutterError;
            int i2 = (int) (j ^ (j >>> 32));
            long j2 = this.IsEnabledMessage;
            return ((((((((((((iHashCode + 217) * 31) + iHashCode2) * 31) + i) * 31) + i2) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.ColorUtilsCompanion ? 1 : 0)) * 31) + this.IsEnabledMessageCompanion.hashCode();
        }

        public static Period ColorUtils(Bundle bundle) {
            AdPlaybackState adPlaybackStateColorUtils;
            int i = bundle.getInt(WakelockPlusApiCompanionExternalSyntheticLambda1, 0);
            long j = bundle.getLong(ToggleMessageCompanion, com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET);
            long j2 = bundle.getLong(WakelockPlusApiCompanioncodec2, 0L);
            boolean z = bundle.getBoolean(ToggleMessage, false);
            Bundle bundle2 = bundle.getBundle(WakelockPlusApiCompanion);
            if (bundle2 != null) {
                adPlaybackStateColorUtils = AdPlaybackState.ColorUtils(bundle2);
            } else {
                adPlaybackStateColorUtils = AdPlaybackState.IsEnabledMessage;
            }
            AdPlaybackState adPlaybackState = adPlaybackStateColorUtils;
            Period period = new Period();
            period.IsEnabledMessageCompanion(null, null, i, j, j2, adPlaybackState, z);
            return period;
        }

        public final Period IsEnabledMessageCompanion(Object obj, Object obj2, int i, long j, long j2, AdPlaybackState adPlaybackState, boolean z) {
            this.ColorUtils = obj;
            this.WakelockPlusApi = obj2;
            this.Messages_gKt = i;
            this.FlutterError = j;
            this.IsEnabledMessage = j2;
            this.IsEnabledMessageCompanion = adPlaybackState;
            this.ColorUtilsCompanion = z;
            return this;
        }
    }

    public int FlutterError(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == IsEnabledMessage(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == IsEnabledMessage(z) ? ColorUtils(z) : i + 1;
        }
        throw new IllegalStateException();
    }

    public int IsEnabledMessageCompanion(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == ColorUtils(z)) {
                return -1;
            }
            return (-1) + i;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == ColorUtils(z) ? IsEnabledMessage(z) : i - 1;
        }
        throw new IllegalStateException();
    }

    public final Pair<Object, Long> IsEnabledMessageCompanion(Window window, Period period, int i, long j, long j2) {
        Assertions.ColorUtilsCompanion(i, IsEnabledMessage());
        IsEnabledMessageCompanion(i, window, j2);
        if (j == com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) {
            j = window.IsEnabledMessageCompanion;
            if (j == com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) {
                return null;
            }
        }
        int i2 = window.FlutterError;
        IsEnabledMessage(i2, period, false);
        while (i2 < window.ToggleMessageCompanion && period.IsEnabledMessage != j) {
            int i3 = i2 + 1;
            if (IsEnabledMessage(i3, period, false).IsEnabledMessage > j) {
                break;
            }
            i2 = i3;
        }
        IsEnabledMessage(i2, period, true);
        long jMin = j - period.IsEnabledMessage;
        if (period.FlutterError != com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) {
            jMin = Math.min(jMin, period.FlutterError - 1);
        }
        return Pair.create(Assertions.FlutterError(period.WakelockPlusApi), Long.valueOf(Math.max(0L, jMin)));
    }

    public Period ColorUtils(Object obj, Period period) {
        return IsEnabledMessage(ColorUtils(obj), period, true);
    }

    public boolean equals(Object obj) {
        int iIsEnabledMessage;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Timeline)) {
            return false;
        }
        Timeline timeline = (Timeline) obj;
        if (timeline.IsEnabledMessage() != IsEnabledMessage() || timeline.FlutterError() != FlutterError()) {
            return false;
        }
        Window window = new Window();
        Period period = new Period();
        Window window2 = new Window();
        Period period2 = new Period();
        for (int i = 0; i < IsEnabledMessage(); i++) {
            if (!IsEnabledMessageCompanion(i, window, 0L).equals(timeline.IsEnabledMessageCompanion(i, window2, 0L))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < FlutterError(); i2++) {
            if (!IsEnabledMessage(i2, period, true).equals(timeline.IsEnabledMessage(i2, period2, true))) {
                return false;
            }
        }
        int iColorUtils = ColorUtils(true);
        if (iColorUtils != timeline.ColorUtils(true) || (iIsEnabledMessage = IsEnabledMessage(true)) != timeline.IsEnabledMessage(true)) {
            return false;
        }
        while (iColorUtils != iIsEnabledMessage) {
            int iFlutterError = FlutterError(iColorUtils, 0, true);
            if (iFlutterError != timeline.FlutterError(iColorUtils, 0, true)) {
                return false;
            }
            iColorUtils = iFlutterError;
        }
        return true;
    }

    public int hashCode() {
        Window window = new Window();
        Period period = new Period();
        int iIsEnabledMessage = IsEnabledMessage() + 217;
        for (int i = 0; i < IsEnabledMessage(); i++) {
            iIsEnabledMessage = (iIsEnabledMessage * 31) + IsEnabledMessageCompanion(i, window, 0L).hashCode();
        }
        int iFlutterError = (iIsEnabledMessage * 31) + FlutterError();
        for (int i2 = 0; i2 < FlutterError(); i2++) {
            iFlutterError = (iFlutterError * 31) + IsEnabledMessage(i2, period, true).hashCode();
        }
        int iColorUtils = ColorUtils(true);
        while (iColorUtils != -1) {
            iFlutterError = (iFlutterError * 31) + iColorUtils;
            iColorUtils = FlutterError(iColorUtils, 0, true);
        }
        return iFlutterError;
    }

    public static final class RemotableTimeline extends Timeline {
        private final ImmutableList<Period> ColorUtils;
        private final ImmutableList<Window> FlutterError;
        private final int[] IsEnabledMessage;
        private final int[] IsEnabledMessageCompanion;

        @Override // androidx.media3.common.Timeline
        public final int IsEnabledMessage() {
            return this.FlutterError.size();
        }

        @Override // androidx.media3.common.Timeline
        public final Window IsEnabledMessageCompanion(int i, Window window, long j) {
            Window window2 = this.FlutterError.get(i);
            window.ColorUtils(window2.CoroutineDebuggingKt, window2.ArtificialStackFrames, window2.WakelockPlusApiCompanionExternalSyntheticLambda1, window2.WakelockPlusApiCompanioncodec2, window2.ICustomTabsCallbackDefault, window2.ColorUtilsCompanion, window2.WakelockPlusApiCompanion, window2.WakelockPlusApi, window2.ToggleMessage, window2.IsEnabledMessageCompanion, window2.ColorUtils, window2.FlutterError, window2.ToggleMessageCompanion, window2.WakelockPlusApiCompanionExternalSyntheticLambda0);
            window.Messages_gKt = window2.Messages_gKt;
            return window;
        }

        @Override // androidx.media3.common.Timeline
        public final int FlutterError(int i, int i2, boolean z) {
            if (i2 == 1) {
                return i;
            }
            if (i != IsEnabledMessage(z)) {
                return z ? this.IsEnabledMessageCompanion[this.IsEnabledMessage[i] + 1] : i + 1;
            }
            if (i2 == 2) {
                return ColorUtils(z);
            }
            return -1;
        }

        @Override // androidx.media3.common.Timeline
        public final int IsEnabledMessageCompanion(int i, int i2, boolean z) {
            if (i2 == 1) {
                return i;
            }
            if (i != ColorUtils(z)) {
                return z ? this.IsEnabledMessageCompanion[this.IsEnabledMessage[i] - 1] : i - 1;
            }
            if (i2 == 2) {
                return IsEnabledMessage(z);
            }
            return -1;
        }

        @Override // androidx.media3.common.Timeline
        public final int FlutterError() {
            return this.ColorUtils.size();
        }

        @Override // androidx.media3.common.Timeline
        public final Period IsEnabledMessage(int i, Period period, boolean z) {
            Period period2 = this.ColorUtils.get(i);
            period.IsEnabledMessageCompanion(period2.ColorUtils, period2.WakelockPlusApi, period2.Messages_gKt, period2.FlutterError, period2.IsEnabledMessage, period2.IsEnabledMessageCompanion, period2.ColorUtilsCompanion);
            return period;
        }

        @Override // androidx.media3.common.Timeline
        public final int ColorUtils(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.common.Timeline
        public final Object ColorUtils(int i) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.common.Timeline
        public final int ColorUtils(boolean z) {
            if (IsEnabledMessage() == 0) {
                return -1;
            }
            if (z) {
                return this.IsEnabledMessageCompanion[0];
            }
            return 0;
        }

        @Override // androidx.media3.common.Timeline
        public final int IsEnabledMessage(boolean z) {
            if (IsEnabledMessage() == 0) {
                return -1;
            }
            if (z) {
                return this.IsEnabledMessageCompanion[this.FlutterError.size() - 1];
            }
            return this.FlutterError.size() - 1;
        }
    }

    public int ColorUtils(boolean z) {
        return IsEnabledMessage() == 0 ? -1 : 0;
    }

    public int IsEnabledMessage(boolean z) {
        if (IsEnabledMessage() == 0) {
            return -1;
        }
        return IsEnabledMessage() - 1;
    }

    public final int ColorUtils(int i, Period period, Window window, int i2, boolean z) {
        int i3 = IsEnabledMessage(i, period, false).Messages_gKt;
        if (IsEnabledMessageCompanion(i3, window, 0L).ToggleMessageCompanion != i) {
            return i + 1;
        }
        int iFlutterError = FlutterError(i3, i2, z);
        if (iFlutterError == -1) {
            return -1;
        }
        return IsEnabledMessageCompanion(iFlutterError, window, 0L).FlutterError;
    }
}
