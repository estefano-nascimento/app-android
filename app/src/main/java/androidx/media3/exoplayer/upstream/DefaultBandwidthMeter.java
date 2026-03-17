package androidx.media3.exoplayer.upstream;

import android.content.Context;
import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultBandwidthMeter implements BandwidthMeter, TransferListener {
    private static DefaultBandwidthMeter WakelockPlusApiCompanion;
    private int ArtificialStackFrames;
    private final SlidingPercentile CoroutineDebuggingKt;
    private long ICustomTabsCallback;
    private int ICustomTabsCallbackDefault;
    private long ICustomTabsCallbackStub;
    private long ICustomTabsCallbackStubProxy;
    private long Messages_gKt;
    private final Clock ToggleMessageCompanion;
    private final BandwidthMeter.EventListener.EventDispatcher WakelockPlusApi;
    private int WakelockPlusApiCodec;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final ImmutableMap<Integer, Long> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long WakelockPlusApiCompanioncodec2;
    private final boolean _BOUNDARY;
    private long _CREATION;
    public static final ImmutableList<Long> ToggleMessage = ImmutableList.of(4300000L, 3200000L, 2400000L, 1700000L, 860000L);
    public static final ImmutableList<Long> ColorUtilsCompanion = ImmutableList.of(1500000L, 980000L, 750000L, 520000L, 290000L);
    public static final ImmutableList<Long> FlutterError = ImmutableList.of(2000000L, 1300000L, 1000000L, 860000L, 610000L);
    public static final ImmutableList<Long> ColorUtils = ImmutableList.of(2500000L, 1700000L, 1200000L, 970000L, 680000L);
    public static final ImmutableList<Long> IsEnabledMessage = ImmutableList.of(4700000L, 2800000L, 2100000L, 1700000L, 980000L);
    public static final ImmutableList<Long> IsEnabledMessageCompanion = ImmutableList.of(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    public final TransferListener ColorUtilsCompanion() {
        return this;
    }

    @Override // androidx.media3.datasource.TransferListener
    public final void ColorUtilsCompanion(DataSpec dataSpec, boolean z) {
    }

    private /* synthetic */ DefaultBandwidthMeter(Context context, Map map, int i, Clock clock, boolean z, byte b) {
        this(context, map, i, clock, z);
    }

    public static final class Builder {
        boolean ColorUtils;
        int ColorUtilsCompanion;
        Clock FlutterError;
        Map<Integer, Long> IsEnabledMessage;
        final Context IsEnabledMessageCompanion;

        public Builder(Context context) {
            this.IsEnabledMessageCompanion = context == null ? null : context.getApplicationContext();
            int[] iArrFlutterError = DefaultBandwidthMeter.FlutterError(Util.IsEnabledMessage(context));
            HashMap map = new HashMap(8);
            map.put(0, 1000000L);
            map.put(2, DefaultBandwidthMeter.ToggleMessage.get(iArrFlutterError[0]));
            map.put(3, DefaultBandwidthMeter.ColorUtilsCompanion.get(iArrFlutterError[1]));
            map.put(4, DefaultBandwidthMeter.FlutterError.get(iArrFlutterError[2]));
            map.put(5, DefaultBandwidthMeter.ColorUtils.get(iArrFlutterError[3]));
            map.put(10, DefaultBandwidthMeter.IsEnabledMessage.get(iArrFlutterError[4]));
            map.put(9, DefaultBandwidthMeter.IsEnabledMessageCompanion.get(iArrFlutterError[5]));
            map.put(7, DefaultBandwidthMeter.ToggleMessage.get(iArrFlutterError[0]));
            this.IsEnabledMessage = map;
            this.ColorUtilsCompanion = 2000;
            this.FlutterError = Clock.ColorUtilsCompanion;
            this.ColorUtils = true;
        }
    }

    public static DefaultBandwidthMeter ColorUtilsCompanion(Context context) {
        DefaultBandwidthMeter defaultBandwidthMeter;
        synchronized (DefaultBandwidthMeter.class) {
            if (WakelockPlusApiCompanion == null) {
                Builder builder = new Builder(context);
                WakelockPlusApiCompanion = new DefaultBandwidthMeter(builder.IsEnabledMessageCompanion, builder.IsEnabledMessage, builder.ColorUtilsCompanion, builder.FlutterError, builder.ColorUtils, (byte) 0);
            }
            defaultBandwidthMeter = WakelockPlusApiCompanion;
        }
        return defaultBandwidthMeter;
    }

    private DefaultBandwidthMeter(Context context, Map<Integer, Long> map, int i, Clock clock, boolean z) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = ImmutableMap.copyOf((Map) map);
        this.WakelockPlusApi = new BandwidthMeter.EventListener.EventDispatcher();
        this.CoroutineDebuggingKt = new SlidingPercentile(i);
        this.ToggleMessageCompanion = clock;
        this._BOUNDARY = z;
        if (context != null) {
            final NetworkTypeObserver networkTypeObserverIsEnabledMessageCompanion = NetworkTypeObserver.IsEnabledMessageCompanion(context);
            int iColorUtils = networkTypeObserverIsEnabledMessageCompanion.ColorUtils();
            this.ArtificialStackFrames = iColorUtils;
            this.Messages_gKt = ColorUtilsCompanion(iColorUtils);
            final NetworkTypeObserver.Listener listener = new NetworkTypeObserver.Listener() { // from class: androidx.media3.exoplayer.upstream.DefaultBandwidthMeter$$ExternalSyntheticLambda0
                @Override // androidx.media3.common.util.NetworkTypeObserver.Listener
                public final void IsEnabledMessageCompanion(int i2) {
                    DefaultBandwidthMeter.FlutterError(this.FlutterError, i2);
                }
            };
            for (WeakReference<NetworkTypeObserver.Listener> weakReference : networkTypeObserverIsEnabledMessageCompanion.ColorUtils) {
                if (weakReference.get() == null) {
                    networkTypeObserverIsEnabledMessageCompanion.ColorUtils.remove(weakReference);
                }
            }
            networkTypeObserverIsEnabledMessageCompanion.ColorUtils.add(new WeakReference<>(listener));
            networkTypeObserverIsEnabledMessageCompanion.IsEnabledMessage.post(new Runnable() { // from class: androidx.media3.common.util.NetworkTypeObserver$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    listener.IsEnabledMessageCompanion(networkTypeObserverIsEnabledMessageCompanion.ColorUtils());
                }
            });
            return;
        }
        this.ArtificialStackFrames = 0;
        this.Messages_gKt = ColorUtilsCompanion(0);
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    public final long FlutterError() {
        long j;
        synchronized (this) {
            j = this.Messages_gKt;
        }
        return j;
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    public final void ColorUtils(Handler handler, BandwidthMeter.EventListener eventListener) {
        Assertions.FlutterError(handler);
        Assertions.FlutterError(eventListener);
        this.WakelockPlusApi.IsEnabledMessage(handler, eventListener);
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    public final void FlutterError(BandwidthMeter.EventListener eventListener) {
        this.WakelockPlusApi.IsEnabledMessageCompanion(eventListener);
    }

    @Override // androidx.media3.datasource.TransferListener
    public final void ColorUtils(DataSpec dataSpec, boolean z) {
        synchronized (this) {
            if (IsEnabledMessage(dataSpec, z)) {
                if (this.ICustomTabsCallbackDefault == 0) {
                    this._CREATION = this.ToggleMessageCompanion.FlutterError();
                }
                this.ICustomTabsCallbackDefault++;
            }
        }
    }

    @Override // androidx.media3.datasource.TransferListener
    public final void ColorUtilsCompanion(DataSpec dataSpec, boolean z, int i) {
        synchronized (this) {
            if (IsEnabledMessage(dataSpec, z)) {
                this.ICustomTabsCallback += (long) i;
            }
        }
    }

    @Override // androidx.media3.datasource.TransferListener
    public final void FlutterError(DataSpec dataSpec, boolean z) {
        synchronized (this) {
            if (IsEnabledMessage(dataSpec, z)) {
                Assertions.FlutterError(this.ICustomTabsCallbackDefault > 0);
                long jFlutterError = this.ToggleMessageCompanion.FlutterError();
                int i = (int) (jFlutterError - this._CREATION);
                this.ICustomTabsCallbackStub += (long) i;
                long j = this.ICustomTabsCallbackStubProxy;
                long j2 = this.ICustomTabsCallback;
                this.ICustomTabsCallbackStubProxy = j + j2;
                if (i > 0) {
                    this.CoroutineDebuggingKt.FlutterError((int) Math.sqrt(j2), (j2 * 8000.0f) / i);
                    if (this.ICustomTabsCallbackStub >= ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS || this.ICustomTabsCallbackStubProxy >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                        this.Messages_gKt = (long) this.CoroutineDebuggingKt.IsEnabledMessage(0.5f);
                    }
                    ColorUtils(i, this.ICustomTabsCallback, this.Messages_gKt);
                    this._CREATION = jFlutterError;
                    this.ICustomTabsCallback = 0L;
                }
                this.ICustomTabsCallbackDefault--;
            }
        }
    }

    private void ColorUtils(int i, long j, long j2) {
        if (i == 0 && j == 0 && j2 == this.WakelockPlusApiCompanioncodec2) {
            return;
        }
        this.WakelockPlusApiCompanioncodec2 = j2;
        this.WakelockPlusApi.IsEnabledMessage(i, j, j2);
    }

    private long ColorUtilsCompanion(int i) {
        Long l = this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(Integer.valueOf(i));
        if (l == null) {
            l = this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:742:0x0b5f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int[] FlutterError(java.lang.String r3) {
        /*
            Method dump skipped, instruction units count: 7954
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.upstream.DefaultBandwidthMeter.FlutterError(java.lang.String):int[]");
    }

    public static /* synthetic */ void FlutterError(DefaultBandwidthMeter defaultBandwidthMeter, int i) {
        synchronized (defaultBandwidthMeter) {
            int i2 = defaultBandwidthMeter.ArtificialStackFrames;
            if (i2 == 0 || defaultBandwidthMeter._BOUNDARY) {
                if (defaultBandwidthMeter.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                    i = defaultBandwidthMeter.WakelockPlusApiCodec;
                }
                if (i2 == i) {
                    return;
                }
                defaultBandwidthMeter.ArtificialStackFrames = i;
                if (i == 1 || i == 0 || i == 8) {
                    return;
                }
                defaultBandwidthMeter.Messages_gKt = defaultBandwidthMeter.ColorUtilsCompanion(i);
                long jFlutterError = defaultBandwidthMeter.ToggleMessageCompanion.FlutterError();
                defaultBandwidthMeter.ColorUtils(defaultBandwidthMeter.ICustomTabsCallbackDefault > 0 ? (int) (jFlutterError - defaultBandwidthMeter._CREATION) : 0, defaultBandwidthMeter.ICustomTabsCallback, defaultBandwidthMeter.Messages_gKt);
                defaultBandwidthMeter._CREATION = jFlutterError;
                defaultBandwidthMeter.ICustomTabsCallback = 0L;
                defaultBandwidthMeter.ICustomTabsCallbackStubProxy = 0L;
                defaultBandwidthMeter.ICustomTabsCallbackStub = 0L;
                SlidingPercentile slidingPercentile = defaultBandwidthMeter.CoroutineDebuggingKt;
                slidingPercentile.IsEnabledMessageCompanion.clear();
                slidingPercentile.FlutterError = -1;
                slidingPercentile.ColorUtilsCompanion = 0;
                slidingPercentile.IsEnabledMessage = 0;
            }
        }
    }

    private static boolean IsEnabledMessage(DataSpec dataSpec, boolean z) {
        return z && (dataSpec.IsEnabledMessage & 8) != 8;
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    public final /* synthetic */ long IsEnabledMessageCompanion() {
        return BandwidthMeter.CC.IsEnabledMessageCompanion();
    }
}
