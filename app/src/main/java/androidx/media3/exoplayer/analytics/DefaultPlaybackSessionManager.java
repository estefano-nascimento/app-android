package androidx.media3.exoplayer.analytics;

import android.util.Base64;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.analytics.PlaybackSessionManager;
import androidx.media3.exoplayer.source.MediaSource;
import com.google.common.base.Supplier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultPlaybackSessionManager implements PlaybackSessionManager {
    private long ColorUtils;
    private String ColorUtilsCompanion;
    private Timeline FlutterError;
    private final Supplier<String> Messages_gKt;
    private final Timeline.Window ToggleMessage;
    private PlaybackSessionManager.Listener ToggleMessageCompanion;
    private final HashMap<String, SessionDescriptor> WakelockPlusApi;
    private final Timeline.Period WakelockPlusApiCompanion;
    public static final Supplier<String> IsEnabledMessageCompanion = new Supplier() { // from class: androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager$$ExternalSyntheticLambda0
        @Override // com.google.common.base.Supplier
        public final Object get() {
            return DefaultPlaybackSessionManager.FlutterError();
        }
    };
    private static final Random IsEnabledMessage = new Random();

    public DefaultPlaybackSessionManager() {
        this(IsEnabledMessageCompanion);
    }

    private DefaultPlaybackSessionManager(Supplier<String> supplier) {
        this.Messages_gKt = supplier;
        this.ToggleMessage = new Timeline.Window();
        this.WakelockPlusApiCompanion = new Timeline.Period();
        this.WakelockPlusApi = new HashMap<>();
        this.FlutterError = Timeline.ColorUtilsCompanion;
        this.ColorUtils = -1L;
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    public final String ColorUtilsCompanion(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        String str;
        synchronized (this) {
            str = ColorUtils(timeline.ColorUtils(mediaPeriodId.IsEnabledMessage, this.WakelockPlusApiCompanion).Messages_gKt, mediaPeriodId).WakelockPlusApiCompanion;
        }
        return str;
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    public final boolean FlutterError(AnalyticsListener.EventTime eventTime, String str) {
        synchronized (this) {
            SessionDescriptor sessionDescriptor = this.WakelockPlusApi.get(str);
            if (sessionDescriptor == null) {
                return false;
            }
            sessionDescriptor.IsEnabledMessageCompanion(eventTime.ToggleMessage, eventTime.WakelockPlusApiCompanion);
            return sessionDescriptor.IsEnabledMessage(eventTime.ToggleMessage, eventTime.WakelockPlusApiCompanion);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00db A[Catch: all -> 0x0107, TryCatch #0 {, blocks: (B:4:0x0005, B:8:0x0014, B:10:0x0018, B:15:0x0026, B:17:0x0032, B:19:0x003c, B:23:0x0046, B:25:0x0052, B:26:0x0058, B:28:0x005c, B:30:0x0063, B:32:0x0080, B:34:0x00d5, B:36:0x00db, B:37:0x00e7, B:39:0x00f3, B:41:0x00f9), top: B:47:0x0005 }] */
    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(androidx.media3.exoplayer.analytics.AnalyticsListener.EventTime r23) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager.IsEnabledMessage(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0016 A[SYNTHETIC] */
    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(androidx.media3.exoplayer.analytics.AnalyticsListener.EventTime r11) {
        /*
            r10 = this;
            monitor-enter(r10)
            androidx.media3.exoplayer.analytics.PlaybackSessionManager$Listener r0 = r10.ToggleMessageCompanion     // Catch: java.lang.Throwable -> Lb5
            androidx.media3.common.util.Assertions.FlutterError(r0)     // Catch: java.lang.Throwable -> Lb5
            androidx.media3.common.Timeline r0 = r10.FlutterError     // Catch: java.lang.Throwable -> Lb5
            androidx.media3.common.Timeline r1 = r11.Messages_gKt     // Catch: java.lang.Throwable -> Lb5
            r10.FlutterError = r1     // Catch: java.lang.Throwable -> Lb5
            java.util.HashMap<java.lang.String, androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager$SessionDescriptor> r1 = r10.WakelockPlusApi     // Catch: java.lang.Throwable -> Lb5
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> Lb5
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lb5
        L16:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> Lb5
            if (r2 == 0) goto Lb0
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> Lb5
            androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager$SessionDescriptor r2 = (androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager.SessionDescriptor) r2     // Catch: java.lang.Throwable -> Lb5
            androidx.media3.common.Timeline r3 = r10.FlutterError     // Catch: java.lang.Throwable -> Lb5
            int r4 = r2.FlutterError     // Catch: java.lang.Throwable -> Lb5
            int r5 = r0.IsEnabledMessage()     // Catch: java.lang.Throwable -> Lb5
            r6 = 0
            r7 = -1
            if (r4 < r5) goto L35
            int r5 = r3.IsEnabledMessage()     // Catch: java.lang.Throwable -> Lb5
            if (r4 < r5) goto L65
            goto L64
        L35:
            androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager r5 = androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager.this     // Catch: java.lang.Throwable -> Lb5
            androidx.media3.common.Timeline$Window r5 = r5.ToggleMessage     // Catch: java.lang.Throwable -> Lb5
            r8 = 0
            r0.IsEnabledMessageCompanion(r4, r5, r8)     // Catch: java.lang.Throwable -> Lb5
            androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager r4 = androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager.this     // Catch: java.lang.Throwable -> Lb5
            androidx.media3.common.Timeline$Window r4 = r4.ToggleMessage     // Catch: java.lang.Throwable -> Lb5
            int r4 = r4.FlutterError     // Catch: java.lang.Throwable -> Lb5
        L44:
            androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager r5 = androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager.this     // Catch: java.lang.Throwable -> Lb5
            androidx.media3.common.Timeline$Window r5 = r5.ToggleMessage     // Catch: java.lang.Throwable -> Lb5
            int r5 = r5.ToggleMessageCompanion     // Catch: java.lang.Throwable -> Lb5
            if (r4 > r5) goto L64
            java.lang.Object r5 = r0.ColorUtils(r4)     // Catch: java.lang.Throwable -> Lb5
            int r5 = r3.ColorUtils(r5)     // Catch: java.lang.Throwable -> Lb5
            if (r5 == r7) goto L61
            androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager r4 = androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager.this     // Catch: java.lang.Throwable -> Lb5
            androidx.media3.common.Timeline$Period r4 = r4.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> Lb5
            androidx.media3.common.Timeline$Period r4 = r3.IsEnabledMessage(r5, r4, r6)     // Catch: java.lang.Throwable -> Lb5
            int r4 = r4.Messages_gKt     // Catch: java.lang.Throwable -> Lb5
            goto L65
        L61:
            int r4 = r4 + 1
            goto L44
        L64:
            r4 = r7
        L65:
            r2.FlutterError = r4     // Catch: java.lang.Throwable -> Lb5
            if (r4 != r7) goto L6a
            goto L7d
        L6a:
            androidx.media3.exoplayer.source.MediaSource$MediaPeriodId r4 = r2.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> Lb5
            if (r4 != 0) goto L6f
            goto L77
        L6f:
            java.lang.Object r4 = r4.IsEnabledMessage     // Catch: java.lang.Throwable -> Lb5
            int r3 = r3.ColorUtils(r4)     // Catch: java.lang.Throwable -> Lb5
            if (r3 == r7) goto L7d
        L77:
            boolean r3 = r2.FlutterError(r11)     // Catch: java.lang.Throwable -> Lb5
            if (r3 == 0) goto L16
        L7d:
            r1.remove()     // Catch: java.lang.Throwable -> Lb5
            boolean r3 = androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager.SessionDescriptor.IsEnabledMessageCompanion(r2)     // Catch: java.lang.Throwable -> Lb5
            if (r3 == 0) goto L16
            java.lang.String r3 = androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager.SessionDescriptor.FlutterError(r2)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r4 = r10.ColorUtilsCompanion     // Catch: java.lang.Throwable -> Lb5
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> Lb5
            if (r3 == 0) goto La5
            long r3 = androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager.SessionDescriptor.ColorUtils(r2)     // Catch: java.lang.Throwable -> Lb5
            r7 = -1
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 == 0) goto La2
            long r3 = androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager.SessionDescriptor.ColorUtils(r2)     // Catch: java.lang.Throwable -> Lb5
            r10.ColorUtils = r3     // Catch: java.lang.Throwable -> Lb5
        La2:
            r3 = 0
            r10.ColorUtilsCompanion = r3     // Catch: java.lang.Throwable -> Lb5
        La5:
            androidx.media3.exoplayer.analytics.PlaybackSessionManager$Listener r3 = r10.ToggleMessageCompanion     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r2 = androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager.SessionDescriptor.FlutterError(r2)     // Catch: java.lang.Throwable -> Lb5
            r3.IsEnabledMessage(r11, r2, r6)     // Catch: java.lang.Throwable -> Lb5
            goto L16
        Lb0:
            r10.FlutterError(r11)     // Catch: java.lang.Throwable -> Lb5
            monitor-exit(r10)
            return
        Lb5:
            r11 = move-exception
            monitor-exit(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager.ColorUtils(androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime):void");
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    public final void IsEnabledMessage(AnalyticsListener.EventTime eventTime, int i) {
        synchronized (this) {
            Assertions.FlutterError(this.ToggleMessageCompanion);
            boolean z = i == 0;
            Iterator<SessionDescriptor> it = this.WakelockPlusApi.values().iterator();
            while (it.hasNext()) {
                SessionDescriptor next = it.next();
                if (next.FlutterError(eventTime)) {
                    it.remove();
                    if (next.ColorUtilsCompanion) {
                        boolean zEquals = next.WakelockPlusApiCompanion.equals(this.ColorUtilsCompanion);
                        boolean z2 = z && zEquals && next.ColorUtils;
                        if (zEquals) {
                            if (next.ToggleMessage != -1) {
                                this.ColorUtils = next.ToggleMessage;
                            }
                            this.ColorUtilsCompanion = null;
                        }
                        this.ToggleMessageCompanion.IsEnabledMessage(eventTime, next.WakelockPlusApiCompanion, z2);
                    }
                }
            }
            FlutterError(eventTime);
        }
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    public final String ColorUtils() {
        String str;
        synchronized (this) {
            str = this.ColorUtilsCompanion;
        }
        return str;
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    public final void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime) {
        PlaybackSessionManager.Listener listener;
        synchronized (this) {
            String str = this.ColorUtilsCompanion;
            if (str != null) {
                SessionDescriptor sessionDescriptor = (SessionDescriptor) Assertions.FlutterError(this.WakelockPlusApi.get(str));
                if (sessionDescriptor.ToggleMessage != -1) {
                    this.ColorUtils = sessionDescriptor.ToggleMessage;
                }
                this.ColorUtilsCompanion = null;
            }
            Iterator<SessionDescriptor> it = this.WakelockPlusApi.values().iterator();
            while (it.hasNext()) {
                SessionDescriptor next = it.next();
                it.remove();
                if (next.ColorUtilsCompanion && (listener = this.ToggleMessageCompanion) != null) {
                    listener.IsEnabledMessage(eventTime, next.WakelockPlusApiCompanion, false);
                }
            }
        }
    }

    @RequiresNonNull
    private void FlutterError(AnalyticsListener.EventTime eventTime) {
        if (eventTime.Messages_gKt.IsEnabledMessage() == 0) {
            String str = this.ColorUtilsCompanion;
            if (str != null) {
                SessionDescriptor sessionDescriptor = (SessionDescriptor) Assertions.FlutterError(this.WakelockPlusApi.get(str));
                if (sessionDescriptor.ToggleMessage != -1) {
                    this.ColorUtils = sessionDescriptor.ToggleMessage;
                }
                this.ColorUtilsCompanion = null;
                return;
            }
            return;
        }
        SessionDescriptor sessionDescriptor2 = this.WakelockPlusApi.get(this.ColorUtilsCompanion);
        SessionDescriptor sessionDescriptorColorUtils = ColorUtils(eventTime.ToggleMessage, eventTime.WakelockPlusApiCompanion);
        this.ColorUtilsCompanion = sessionDescriptorColorUtils.WakelockPlusApiCompanion;
        IsEnabledMessage(eventTime);
        if (eventTime.WakelockPlusApiCompanion == null || eventTime.WakelockPlusApiCompanion.IsEnabledMessageCompanion == -1) {
            return;
        }
        if (sessionDescriptor2 != null && sessionDescriptor2.ToggleMessage == eventTime.WakelockPlusApiCompanion.ColorUtilsCompanion && sessionDescriptor2.IsEnabledMessageCompanion != null && sessionDescriptor2.IsEnabledMessageCompanion.IsEnabledMessageCompanion == eventTime.WakelockPlusApiCompanion.IsEnabledMessageCompanion && sessionDescriptor2.IsEnabledMessageCompanion.FlutterError == eventTime.WakelockPlusApiCompanion.FlutterError) {
            return;
        }
        SessionDescriptor sessionDescriptorColorUtils2 = ColorUtils(eventTime.ToggleMessage, new MediaSource.MediaPeriodId(eventTime.WakelockPlusApiCompanion.IsEnabledMessage, eventTime.WakelockPlusApiCompanion.ColorUtilsCompanion));
        PlaybackSessionManager.Listener listener = this.ToggleMessageCompanion;
        String str2 = sessionDescriptorColorUtils2.WakelockPlusApiCompanion;
        String unused = sessionDescriptorColorUtils.WakelockPlusApiCompanion;
        listener.IsEnabledMessageCompanion(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long ColorUtilsCompanion() {
        SessionDescriptor sessionDescriptor = this.WakelockPlusApi.get(this.ColorUtilsCompanion);
        return (sessionDescriptor == null || sessionDescriptor.ToggleMessage == -1) ? this.ColorUtils + 1 : sessionDescriptor.ToggleMessage;
    }

    private SessionDescriptor ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        SessionDescriptor sessionDescriptor = null;
        long j = Long.MAX_VALUE;
        for (SessionDescriptor sessionDescriptor2 : this.WakelockPlusApi.values()) {
            sessionDescriptor2.IsEnabledMessageCompanion(i, mediaPeriodId);
            if (sessionDescriptor2.IsEnabledMessage(i, mediaPeriodId)) {
                long j2 = sessionDescriptor2.ToggleMessage;
                if (j2 == -1 || j2 < j) {
                    sessionDescriptor = sessionDescriptor2;
                    j = j2;
                } else if (j2 == j && ((SessionDescriptor) Util.ColorUtilsCompanion(sessionDescriptor)).IsEnabledMessageCompanion != null && sessionDescriptor2.IsEnabledMessageCompanion != null) {
                    sessionDescriptor = sessionDescriptor2;
                }
            }
        }
        if (sessionDescriptor != null) {
            return sessionDescriptor;
        }
        String str = this.Messages_gKt.get();
        SessionDescriptor sessionDescriptor3 = new SessionDescriptor(str, i, mediaPeriodId);
        this.WakelockPlusApi.put(str, sessionDescriptor3);
        return sessionDescriptor3;
    }

    final class SessionDescriptor {
        private boolean ColorUtils;
        private boolean ColorUtilsCompanion;
        int FlutterError;
        MediaSource.MediaPeriodId IsEnabledMessageCompanion;
        private long ToggleMessage;
        private final String WakelockPlusApiCompanion;

        static /* synthetic */ boolean ColorUtilsCompanion(SessionDescriptor sessionDescriptor) {
            sessionDescriptor.ColorUtilsCompanion = true;
            return true;
        }

        static /* synthetic */ boolean ToggleMessage(SessionDescriptor sessionDescriptor) {
            sessionDescriptor.ColorUtils = true;
            return true;
        }

        public SessionDescriptor(String str, int i, MediaSource.MediaPeriodId mediaPeriodId) {
            this.WakelockPlusApiCompanion = str;
            this.FlutterError = i;
            this.ToggleMessage = mediaPeriodId == null ? -1L : mediaPeriodId.ColorUtilsCompanion;
            if (mediaPeriodId == null || mediaPeriodId.IsEnabledMessageCompanion == -1) {
                return;
            }
            this.IsEnabledMessageCompanion = mediaPeriodId;
        }

        public final void IsEnabledMessageCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            if (this.ToggleMessage != -1 || i != this.FlutterError || mediaPeriodId == null || mediaPeriodId.ColorUtilsCompanion < DefaultPlaybackSessionManager.this.ColorUtilsCompanion()) {
                return;
            }
            this.ToggleMessage = mediaPeriodId.ColorUtilsCompanion;
        }

        public final boolean FlutterError(AnalyticsListener.EventTime eventTime) {
            if (eventTime.WakelockPlusApiCompanion == null) {
                return this.FlutterError != eventTime.ToggleMessage;
            }
            if (this.ToggleMessage == -1) {
                return false;
            }
            if (eventTime.WakelockPlusApiCompanion.ColorUtilsCompanion > this.ToggleMessage) {
                return true;
            }
            if (this.IsEnabledMessageCompanion == null) {
                return false;
            }
            int iColorUtils = eventTime.Messages_gKt.ColorUtils(eventTime.WakelockPlusApiCompanion.IsEnabledMessage);
            int iColorUtils2 = eventTime.Messages_gKt.ColorUtils(this.IsEnabledMessageCompanion.IsEnabledMessage);
            if (eventTime.WakelockPlusApiCompanion.ColorUtilsCompanion < this.IsEnabledMessageCompanion.ColorUtilsCompanion || iColorUtils < iColorUtils2) {
                return false;
            }
            if (iColorUtils > iColorUtils2) {
                return true;
            }
            if (eventTime.WakelockPlusApiCompanion.IsEnabledMessageCompanion == -1) {
                return eventTime.WakelockPlusApiCompanion.ColorUtils == -1 || eventTime.WakelockPlusApiCompanion.ColorUtils > this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
            }
            int i = eventTime.WakelockPlusApiCompanion.IsEnabledMessageCompanion;
            return i > this.IsEnabledMessageCompanion.IsEnabledMessageCompanion || (i == this.IsEnabledMessageCompanion.IsEnabledMessageCompanion && eventTime.WakelockPlusApiCompanion.FlutterError > this.IsEnabledMessageCompanion.FlutterError);
        }

        public final boolean IsEnabledMessage(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            return mediaPeriodId == null ? i == this.FlutterError : this.IsEnabledMessageCompanion == null ? mediaPeriodId.IsEnabledMessageCompanion == -1 && mediaPeriodId.ColorUtilsCompanion == this.ToggleMessage : mediaPeriodId.ColorUtilsCompanion == this.IsEnabledMessageCompanion.ColorUtilsCompanion && mediaPeriodId.IsEnabledMessageCompanion == this.IsEnabledMessageCompanion.IsEnabledMessageCompanion && mediaPeriodId.FlutterError == this.IsEnabledMessageCompanion.FlutterError;
        }
    }

    public static /* synthetic */ String FlutterError() {
        byte[] bArr = new byte[12];
        IsEnabledMessage.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    public final void ColorUtilsCompanion(PlaybackSessionManager.Listener listener) {
        this.ToggleMessageCompanion = listener;
    }
}
