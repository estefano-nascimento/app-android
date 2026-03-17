package com.dynatrace.android.agent;

import com.dynatrace.android.agent.comm.MonitoringDataPacket;
import com.dynatrace.android.agent.conf.InstrumentationFlavor;
import com.dynatrace.android.agent.conf.PrivacyRules;
import com.dynatrace.android.agent.conf.UserPrivacyOptions;
import com.dynatrace.android.agent.crash.CrashCatcher;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.metrics.AndroidMetrics;
import com.dynatrace.android.agent.metrics.AppVersion;
import com.dynatrace.android.agent.metrics.ConnectionType;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetrics;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class BasicSegment {
    private static final String CRASH_REP_LEVEL_CONFIRMED = "2";
    private static final String CRASH_REP_LEVEL_DISCONFIRMED = "1";
    private static final String CRASH_REP_LEVEL_OFF = "0";
    private static final String DEV_GENUINE = "g";
    private static final String DEV_ORIENT_L = "l";
    private static final String DEV_ORIENT_P = "p";
    private static final String DEV_ROOTED = "r";
    private static final int MAX_VERSION_NAME_LENGTH = 50;
    private static final long OCUPDT_STALE = 5000;
    private static final String TAG = Global.LOG_PREFIX + "BasicSegment";
    private final InstrumentationFlavor instrumentationFlavor;
    protected AndroidMetrics metrics = AndroidMetrics.getInstance();
    protected Long mtsOcUpdt = 0L;

    protected BasicSegment(InstrumentationFlavor instrumentationFlavor) {
        this.instrumentationFlavor = instrumentationFlavor;
    }

    public static boolean addNewVisitorInfoToDataChunk(MonitoringDataPacket monitoringDataPacket) {
        Iterator<String> it = monitoringDataPacket.events.iterator();
        while (it.hasNext()) {
            if (it.next().contains("&pa=0")) {
                monitoringDataPacket.basicData += "&nu=1";
                return true;
            }
        }
        return false;
    }

    public void update(boolean z) {
        if (z) {
            this.metrics.updateBasicMetrics();
        }
        if (Long.valueOf(TimeLineProvider.getSystemTime() - this.mtsOcUpdt.longValue()).longValue() <= 5000) {
            return;
        }
        this.mtsOcUpdt = Long.valueOf(TimeLineProvider.getSystemTime());
        this.metrics.updateCommonMetrics();
    }

    public StringBuilder createEventData(Session session) {
        String str;
        StringBuilder sb = new StringBuilder();
        ScreenMetrics screenMetrics = this.metrics.getScreenMetrics();
        sb.append("vv=3&va=");
        sb.append(Version.getFullVersion());
        sb.append("&ap=");
        sb.append(AdkSettings.appIdEncoded);
        sb.append("&an=");
        sb.append(Utility.urlEncode(AdkSettings.applName));
        sb.append("&ai=");
        sb.append(Utility.urlEncode(AdkSettings.applIdentifier));
        AppVersion appVersion = this.metrics.getAppVersion();
        if (appVersion == null) {
            sb.append("&vb=0");
        } else {
            sb.append("&vb=");
            sb.append(appVersion.getVersionCode());
            if (appVersion.getVersionName() != null) {
                String strTruncateString = Utility.truncateString(appVersion.getVersionName(), 50);
                sb.append("&vn=");
                sb.append(Utility.urlEncode(strTruncateString));
            }
        }
        sb.append("&vi=");
        sb.append(session.visitorId);
        sb.append("&sn=");
        sb.append(session.sessionId);
        sb.append("&ss=");
        sb.append(session.sequenceNumber);
        sb.append("&rm=");
        sb.append(this.metrics.deviceMemorySize);
        sb.append("&cp=");
        sb.append(Utility.urlEncode(this.metrics.cpuInformation));
        sb.append("&os=");
        sb.append(Utility.urlEncode(this.metrics.operatingSystem));
        sb.append("&mf=");
        sb.append(Utility.urlEncode(Utility.truncateString(this.metrics.manufacturer != null ? this.metrics.manufacturer : Global.UNKNOWN, 250)));
        sb.append("&md=");
        sb.append(Utility.urlEncode(this.metrics.modelId));
        sb.append("&rj=");
        sb.append(this.metrics.deviceRooted ? DEV_ROOTED : DEV_GENUINE);
        sb.append("&ul=");
        sb.append(this.metrics.userLang);
        if (screenMetrics != null) {
            if (screenMetrics.getScreenWidth() > screenMetrics.getScreenHeight()) {
                sb.append("&sw=");
                sb.append(screenMetrics.getScreenHeight());
                sb.append("&sh=");
                sb.append(screenMetrics.getScreenWidth());
            } else {
                sb.append("&sw=");
                sb.append(screenMetrics.getScreenWidth());
                sb.append("&sh=");
                sb.append(screenMetrics.getScreenHeight());
            }
            sb.append("&sd=");
            sb.append(screenMetrics.getScreenDensityDpi());
        }
        sb.append("&pt=0");
        if (this.metrics.deviceOrientation == 2) {
            str = DEV_ORIENT_L;
        } else {
            str = this.metrics.deviceOrientation == 1 ? "p" : null;
        }
        if (str != null) {
            sb.append("&so=");
            sb.append(str);
        }
        if (this.metrics.batteryLevel >= 0) {
            sb.append("&bl=");
            sb.append(this.metrics.batteryLevel);
        }
        if (this.metrics.deviceMemoryFree != null) {
            sb.append("&fm=");
            sb.append(this.metrics.deviceMemoryFree);
        }
        if (this.metrics.deviceCarrier != null) {
            sb.append("&cr=");
            sb.append(Utility.urlEncode(this.metrics.deviceCarrier));
        }
        if (this.metrics.connectionType != ConnectionType.OTHER) {
            sb.append("&ct=");
            sb.append(this.metrics.connectionType.getProtocolValue());
            if (this.metrics.networkProtocol != null && this.metrics.networkProtocol.length() > 0) {
                sb.append("&np=");
                sb.append(Utility.urlEncode(this.metrics.networkProtocol));
            }
        }
        PrivacyRules privacyRules = session.getPrivacyRules();
        if (this.metrics.mockDeviceLocation != null && privacyRules.allowLocationReporting()) {
            String str2 = String.format(Locale.US, "%3.3fx%3.3f", Double.valueOf(this.metrics.mockDeviceLocation.getLatitude()), Double.valueOf(this.metrics.mockDeviceLocation.getLongitude()));
            sb.append("&lx=");
            sb.append(Utility.urlEncode(str2));
        }
        sb.append("&tt=maandroid&dl=");
        sb.append(privacyRules.getPrivacySettings().getDataCollectionLevel().ordinal());
        sb.append("&cl=");
        sb.append(determineCrashReportingLevel(privacyRules.getPrivacySettings()));
        sb.append("&fv=");
        sb.append(this.instrumentationFlavor.getProtocolValue());
        return sb;
    }

    private String determineCrashReportingLevel(UserPrivacyOptions userPrivacyOptions) {
        return !CrashCatcher.registered ? "0" : userPrivacyOptions.isCrashReportingOptedIn() ? CRASH_REP_LEVEL_CONFIRMED : "1";
    }

    public static class UpdatableDataGenerator {
        public String generateUpdatableData(long j, int i, String str) {
            StringBuilder sb = new StringBuilder(SegmentConstants.B_TV);
            sb.append(j);
            sb.append("&tx=__tsNow__&mp=");
            if (i < 0) {
                i = 1;
            }
            sb.append(i);
            if (str != null) {
                sb.append("&sr=");
                sb.append(str);
            }
            return sb.toString();
        }
    }
}
