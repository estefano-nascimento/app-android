package com.microsoft.appcenter.analytics.channel;

import android.os.SystemClock;
import com.appsamurai.storyly.exoplayer2.core.audio.SilenceSkippingAudioProcessor;
import com.microsoft.appcenter.SessionContext;
import com.microsoft.appcenter.analytics.ingestion.models.StartSessionLog;
import com.microsoft.appcenter.channel.AbstractChannelListener;
import com.microsoft.appcenter.channel.Channel;
import com.microsoft.appcenter.ingestion.models.Log;
import com.microsoft.appcenter.ingestion.models.StartServiceLog;
import com.microsoft.appcenter.utils.AppCenterLog;
import com.microsoft.appcenter.utils.UUIDUtils;
import com.microsoft.appcenter.utils.storage.StorageHelper;
import java.util.Date;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public class SessionTracker extends AbstractChannelListener {
    private long ColorUtils;
    public Long ColorUtilsCompanion;
    public Long FlutterError;
    private final Channel IsEnabledMessage;
    private final String IsEnabledMessageCompanion;
    private UUID ToggleMessageCompanion;

    public SessionTracker(Channel channel, String str) {
        this.IsEnabledMessage = channel;
        this.IsEnabledMessageCompanion = str;
    }

    @Override // com.microsoft.appcenter.channel.AbstractChannelListener, com.microsoft.appcenter.channel.Channel.Listener
    public final void ColorUtilsCompanion(Log log) {
        if ((log instanceof StartSessionLog) || (log instanceof StartServiceLog)) {
            return;
        }
        Date timestamp = log.getTimestamp();
        if (timestamp != null) {
            SessionContext.SessionInfo sessionInfoIsEnabledMessage = SessionContext.IsEnabledMessage().IsEnabledMessage(timestamp.getTime());
            if (sessionInfoIsEnabledMessage != null) {
                log.setSid(sessionInfoIsEnabledMessage.ColorUtilsCompanion);
                return;
            }
            return;
        }
        FlutterError();
        log.setSid(this.ToggleMessageCompanion);
        this.ColorUtils = SystemClock.elapsedRealtime();
    }

    public static void ColorUtils() {
        SessionContext sessionContextIsEnabledMessage = SessionContext.IsEnabledMessage();
        synchronized (sessionContextIsEnabledMessage) {
            sessionContextIsEnabledMessage.FlutterError.clear();
            StorageHelper.PreferencesStorage.IsEnabledMessageCompanion("sessions");
        }
    }

    public final void FlutterError() {
        if (this.ToggleMessageCompanion != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = jElapsedRealtime - this.ColorUtils >= SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US;
            Long l = this.FlutterError;
            if (l == null) {
                if (this.ColorUtilsCompanion != null || !z) {
                    return;
                }
            } else if (this.ColorUtilsCompanion != null) {
                boolean z2 = l.longValue() >= this.ColorUtilsCompanion.longValue() && jElapsedRealtime - this.FlutterError.longValue() >= SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US;
                boolean z3 = this.ColorUtilsCompanion.longValue() - Math.max(this.FlutterError.longValue(), this.ColorUtils) >= SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US;
                AppCenterLog.FlutterError();
                if (!z) {
                    return;
                }
                if (!z2 && !z3) {
                    return;
                }
            } else if (!z) {
                return;
            }
        }
        this.ToggleMessageCompanion = UUIDUtils.IsEnabledMessageCompanion();
        SessionContext.IsEnabledMessage().FlutterError(this.ToggleMessageCompanion);
        this.ColorUtils = SystemClock.elapsedRealtime();
        StartSessionLog startSessionLog = new StartSessionLog();
        startSessionLog.setSid(this.ToggleMessageCompanion);
        this.IsEnabledMessage.ColorUtilsCompanion(startSessionLog, this.IsEnabledMessageCompanion);
    }
}
