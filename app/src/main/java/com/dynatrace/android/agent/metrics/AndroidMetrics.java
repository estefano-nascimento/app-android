package com.dynatrace.android.agent.metrics;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.Display;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.RootDetector;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.util.SdkVersionProviderImpl;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetrics;
import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetricsUtility;
import com.google.firebase.messaging.Constants;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class AndroidMetrics {
    private static final String LOGTAG = Global.LOG_PREFIX + "AndroidMetrics";
    private static volatile AndroidMetrics theInstance = null;
    private AppVersion appVersion;
    private final AppVersionTracker appVersionTracker;
    private final BatteryTracker batteryTracker;
    private final Context context;
    public String cpuInformation;
    private String currentActivityName;
    public String deviceCarrier;
    public Long deviceMemoryFree;
    public Long deviceMemorySize;
    public boolean deviceRooted;
    public String manufacturer;
    public String modelId;
    public String operatingSystem;
    public String osVersion;
    public String userLang;
    public volatile ConnectionType connectionType = ConnectionType.OFFLINE;
    public String networkProtocol = null;
    public int deviceOrientation = 0;
    public int batteryLevel = Integer.MIN_VALUE;
    public Location mockDeviceLocation = null;
    ScreenMetrics screenMetrics = null;

    public AppVersion getAppVersion() {
        return this.appVersion;
    }

    public String getCurrentActivityName() {
        return this.currentActivityName;
    }

    public ScreenMetrics getScreenMetrics() {
        return this.screenMetrics;
    }

    public void setAppVersion(AppVersion appVersion) {
        this.appVersion = appVersion;
    }

    public void setCurrentActivityName(String str) {
        this.currentActivityName = str;
    }

    public AndroidMetrics(Context context) {
        this.context = context;
        if (context == null) {
            this.appVersionTracker = null;
            this.batteryTracker = null;
        } else {
            this.appVersionTracker = new AppVersionTracker(context, new SdkVersionProviderImpl());
            this.batteryTracker = BatteryTracker.generateBatteryTracker(context);
        }
    }

    public static AndroidMetrics getInstance() {
        if (theInstance == null) {
            synchronized (AndroidMetrics.class) {
                if (theInstance == null) {
                    theInstance = new AndroidMetrics(AdkSettings.getInstance().getContext());
                    theInstance.init();
                }
            }
        }
        return theInstance;
    }

    public static String formatUserLanguage(Locale locale) {
        String language = locale.getLanguage();
        if (locale.getCountry().length() <= 0) {
            return language;
        }
        return language + Global.UNDERSCORE + locale.getCountry();
    }

    private void init() throws Throwable {
        this.manufacturer = Build.MANUFACTURER;
        this.deviceRooted = RootDetector.isDeviceRooted();
        this.osVersion = Build.VERSION.RELEASE;
        this.operatingSystem = "Android " + this.osVersion;
        this.cpuInformation = Utility.getCPUInfo();
        this.modelId = Build.MODEL;
        this.userLang = formatUserLanguage(Locale.getDefault());
        updateVerboseMetrics();
        updateBasicMetrics();
        updateCommonMetrics();
        this.screenMetrics = getInitialScreenMetrics();
    }

    ScreenMetrics getInitialScreenMetrics() {
        Context context = this.context;
        if (context == null) {
            return null;
        }
        Display display = ((DisplayManager) context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION)).getDisplay(0);
        if (display == null) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "Could not find a default Display");
            }
            return null;
        }
        ScreenMetrics.Builder builder = new ScreenMetrics.Builder();
        DisplayMetrics displayMetricsFromDisplay = ScreenMetricsUtility.getDisplayMetricsFromDisplay(display);
        builder.withScreenDensityFactor(displayMetricsFromDisplay.density);
        builder.withScreenDensityDpi(displayMetricsFromDisplay.densityDpi);
        Point dimensionsFromDisplay = ScreenMetricsUtility.getDimensionsFromDisplay(display);
        builder.withScreenWidth(dimensionsFromDisplay.x);
        builder.withScreenHeight(dimensionsFromDisplay.y);
        return builder.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0096 A[PHI: r1 r4
      0x0096: PHI (r1v10 long) = (r1v8 long), (r1v17 long) binds: [B:146:0x0094, B:116:0x0057] A[DONT_GENERATE, DONT_INLINE]
      0x0096: PHI (r4v7 'e' java.io.IOException) = (r4v6 'e' java.io.IOException), (r4v17 'e' java.io.IOException) binds: [B:146:0x0094, B:116:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void updateVerboseMetrics() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dynatrace.android.agent.metrics.AndroidMetrics.updateVerboseMetrics():void");
    }

    public void updateBasicMetrics() {
        Long lValueOf = 0L;
        if (Global.DEBUG) {
            lValueOf = Long.valueOf(TimeLineProvider.getSystemTime());
        }
        updateCarrier();
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("Basic metrics updated in %s ms", Long.valueOf(TimeLineProvider.getSystemTime() - lValueOf.longValue())));
        }
    }

    public void updateCommonMetrics() {
        Long lValueOf = 0L;
        if (Global.DEBUG) {
            lValueOf = Long.valueOf(TimeLineProvider.getSystemTime());
        }
        updateConnInfo();
        Context context = this.context;
        if (context != null) {
            this.deviceOrientation = context.getResources().getConfiguration().orientation;
        }
        updateBatteryStrength();
        updateMemoryInfo();
        AppVersionTracker appVersionTracker = this.appVersionTracker;
        if (appVersionTracker != null) {
            this.appVersion = appVersionTracker.determineAppVersion();
        }
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("Common metrics updated in %s ms", Long.valueOf(TimeLineProvider.getSystemTime() - lValueOf.longValue())));
        }
    }

    private void updateCarrier() {
        Context context = this.context;
        if (context == null) {
            return;
        }
        this.deviceCarrier = null;
        try {
            String networkOperatorName = ((TelephonyManager) context.getSystemService("phone")).getNetworkOperatorName();
            if (networkOperatorName != null) {
                if (networkOperatorName == null) {
                    networkOperatorName = Global.UNKNOWN;
                }
                this.deviceCarrier = Utility.truncateString(networkOperatorName, 250);
            }
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogW(LOGTAG, e.toString());
            }
        }
    }

    private void updateConnInfo() {
        String mobileNetworkProtocol;
        NetworkInfo networkInfo = getNetworkInfo();
        this.connectionType = getConnType(networkInfo);
        int i = AnonymousClass1.$SwitchMap$com$dynatrace$android$agent$metrics$ConnectionType[this.connectionType.ordinal()];
        if (i == 1) {
            mobileNetworkProtocol = "802.11x";
        } else {
            if (i != 2) {
                this.networkProtocol = i != 3 ? null : "Ethernet";
                return;
            }
            mobileNetworkProtocol = getMobileNetworkProtocol(networkInfo);
        }
        this.networkProtocol = mobileNetworkProtocol;
    }

    /* JADX INFO: renamed from: com.dynatrace.android.agent.metrics.AndroidMetrics$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dynatrace$android$agent$metrics$ConnectionType;

        static {
            int[] iArr = new int[ConnectionType.values().length];
            $SwitchMap$com$dynatrace$android$agent$metrics$ConnectionType = iArr;
            try {
                iArr[ConnectionType.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$metrics$ConnectionType[ConnectionType.MOBILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$metrics$ConnectionType[ConnectionType.LAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private String getMobileNetworkProtocol(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return "3G";
            case 13:
            case 18:
            case 19:
                return "4G";
            case 20:
                return "5G";
            default:
                return networkInfo.getSubtypeName();
        }
    }

    private void updateBatteryStrength() {
        BatteryTracker batteryTracker = this.batteryTracker;
        if (batteryTracker != null) {
            this.batteryLevel = batteryTracker.captureBatteryLevel();
        }
    }

    private void updateMemoryInfo() {
        ActivityManager activityMgr = getActivityMgr();
        if (activityMgr == null) {
            this.deviceMemoryFree = null;
            return;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityMgr.getMemoryInfo(memoryInfo);
        this.deviceMemoryFree = Long.valueOf(memoryInfo.availMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
    }

    private ActivityManager getActivityMgr() {
        try {
            return (ActivityManager) this.context.getSystemService("activity");
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogW(LOGTAG, e.toString());
            }
            return null;
        }
    }

    private NetworkInfo getNetworkInfo() {
        Context context = this.context;
        if (context == null) {
            return null;
        }
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e) {
            if (!Global.DEBUG) {
                return null;
            }
            Utility.zlogW(LOGTAG, e.toString());
            return null;
        }
    }

    public boolean isNetworkAvailable() {
        NetworkInfo networkInfo = getNetworkInfo();
        boolean z = networkInfo != null && (networkInfo.isAvailable() || networkInfo.isConnected());
        if (!z && Global.DEBUG) {
            Utility.zlogI(LOGTAG, "Network connection is not available");
        }
        return z;
    }

    public ConnectionType getConnType() {
        return getConnType(getNetworkInfo());
    }

    public ConnectionType getConnType(NetworkInfo networkInfo) {
        if (networkInfo == null || !networkInfo.isAvailable() || !networkInfo.isConnected()) {
            return ConnectionType.OFFLINE;
        }
        switch (networkInfo.getType()) {
            case 0:
            case 2:
            case 3:
            case 4:
            case 5:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
                return ConnectionType.MOBILE;
            case 1:
            case 13:
                return ConnectionType.WIFI;
            case 6:
            case 7:
            case 8:
            default:
                return ConnectionType.OTHER;
            case 9:
                return ConnectionType.LAN;
        }
    }

    public void updateScreenMetrics(ScreenMetrics screenMetrics) {
        if (!screenMetricsAreValid(screenMetrics)) {
            if (Global.DEBUG) {
                Utility.zlogW(LOGTAG, "Rejecting invalid screen metrics: " + screenMetrics);
            }
            screenMetrics = null;
        }
        this.screenMetrics = screenMetrics;
    }

    boolean screenMetricsAreValid(ScreenMetrics screenMetrics) {
        return screenMetrics != null && screenMetrics.getScreenHeight() > 0 && screenMetrics.getScreenWidth() > 0 && screenMetrics.getScreenDensityDpi() > 0 && screenMetrics.getScreenDensityFactor() != Float.POSITIVE_INFINITY && screenMetrics.getScreenDensityFactor() > 0.0f;
    }

    public void setGpsLocation(Location location) {
        this.mockDeviceLocation = location;
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "GPS/Network getLastKnownLocation mockDeviceLocation:" + this.mockDeviceLocation);
        }
    }
}
