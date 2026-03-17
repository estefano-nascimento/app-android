package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.internal.migration.MigrationConstants;
import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.util.StringUtils;
import com.appsflyer.AppsFlyerProperties;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
final class LifecycleMetricsBuilder {
    private static final String SELF_LOG_TAG = "LifecycleMetricsBuilder";
    private final DeviceInforming deviceInfoService;
    private final NamedCollection lifecycleDataStore;
    private final long timestampInSeconds;
    private final DateFormat sdfDate = new SimpleDateFormat("M/d/yyyy", Locale.US);
    private final Map<String, String> lifecycleData = new HashMap();

    LifecycleMetricsBuilder(DeviceInforming deviceInforming, NamedCollection namedCollection, long j) {
        this.deviceInfoService = deviceInforming;
        this.lifecycleDataStore = namedCollection;
        this.timestampInSeconds = j;
        if (namedCollection == null) {
            Log.debug("Lifecycle", SELF_LOG_TAG, "%s (Data Store), while creating LifecycleExtension Metrics Builder.", Log.UNEXPECTED_NULL_VALUE);
        }
        if (deviceInforming == null) {
            Log.debug("Lifecycle", SELF_LOG_TAG, "%s (Device Info Services), while creating LifecycleExtension Metrics Builder", Log.UNEXPECTED_NULL_VALUE);
        }
    }

    final LifecycleMetricsBuilder addInstallData() {
        Log.trace("Lifecycle", SELF_LOG_TAG, "Adding install data to lifecycle data map", new Object[0]);
        this.lifecycleData.put("dailyenguserevent", "DailyEngUserEvent");
        this.lifecycleData.put("monthlyenguserevent", "MonthlyEngUserEvent");
        this.lifecycleData.put("installevent", "InstallEvent");
        this.lifecycleData.put("installdate", stringFromTimestamp(this.timestampInSeconds));
        return this;
    }

    final LifecycleMetricsBuilder addLaunchData() {
        Log.trace("Lifecycle", SELF_LOG_TAG, "Adding launch data to the lifecycle data map", new Object[0]);
        NamedCollection namedCollection = this.lifecycleDataStore;
        if (namedCollection == null) {
            return this;
        }
        long j = namedCollection.getLong(MigrationConstants.V5.Lifecycle.LAST_USED_DATE, 0L);
        long j2 = this.lifecycleDataStore.getLong(MigrationConstants.V5.Lifecycle.INSTALL_DATE, 0L);
        Calendar calendarCalendarFromTimestampInSeconds = calendarFromTimestampInSeconds(this.timestampInSeconds);
        Calendar calendarCalendarFromTimestampInSeconds2 = calendarFromTimestampInSeconds(j);
        int iCalculateDaysBetween = calculateDaysBetween(j, this.timestampInSeconds);
        int iCalculateDaysBetween2 = calculateDaysBetween(j2, this.timestampInSeconds);
        if (calendarCalendarFromTimestampInSeconds.get(2) != calendarCalendarFromTimestampInSeconds2.get(2) || calendarCalendarFromTimestampInSeconds.get(1) != calendarCalendarFromTimestampInSeconds2.get(1)) {
            this.lifecycleData.put("dailyenguserevent", "DailyEngUserEvent");
            this.lifecycleData.put("monthlyenguserevent", "MonthlyEngUserEvent");
        } else if (calendarCalendarFromTimestampInSeconds.get(5) != calendarCalendarFromTimestampInSeconds2.get(5)) {
            this.lifecycleData.put("dailyenguserevent", "DailyEngUserEvent");
        }
        if (iCalculateDaysBetween >= 0) {
            this.lifecycleData.put("dayssincelastuse", Integer.toString(iCalculateDaysBetween));
        }
        if (iCalculateDaysBetween2 >= 0) {
            this.lifecycleData.put("dayssincefirstuse", Integer.toString(iCalculateDaysBetween2));
        }
        return this;
    }

    final LifecycleMetricsBuilder addGenericData() {
        int i;
        Log.trace("Lifecycle", SELF_LOG_TAG, "Adding generic data to the lifecycle data map", new Object[0]);
        NamedCollection namedCollection = this.lifecycleDataStore;
        if (namedCollection != null && (i = namedCollection.getInt(MigrationConstants.V5.Lifecycle.LAUNCHES, -1)) != -1) {
            this.lifecycleData.put("launches", Integer.toString(i));
        }
        Calendar calendarCalendarFromTimestampInSeconds = calendarFromTimestampInSeconds(this.timestampInSeconds);
        this.lifecycleData.put("dayofweek", Integer.toString(calendarCalendarFromTimestampInSeconds.get(7)));
        this.lifecycleData.put("hourofday", Integer.toString(calendarCalendarFromTimestampInSeconds.get(11)));
        this.lifecycleData.put("launchevent", "LaunchEvent");
        return this;
    }

    final LifecycleMetricsBuilder addUpgradeData(boolean z) {
        Log.trace("Lifecycle", SELF_LOG_TAG, "Adding upgrade data to lifecycle data map", new Object[0]);
        if (z) {
            this.lifecycleData.put("upgradeevent", "UpgradeEvent");
        }
        NamedCollection namedCollection = this.lifecycleDataStore;
        if (namedCollection == null) {
            return this;
        }
        long j = namedCollection.getLong(MigrationConstants.V5.Lifecycle.UPGRADE_DATE, 0L);
        if (z) {
            this.lifecycleDataStore.setLong(MigrationConstants.V5.Lifecycle.UPGRADE_DATE, this.timestampInSeconds);
            this.lifecycleDataStore.setInt(MigrationConstants.V5.Lifecycle.LAUNCHES_AFTER_UPGRADE, 0);
        } else if (j > 0) {
            int iCalculateDaysBetween = calculateDaysBetween(j, this.timestampInSeconds);
            int i = this.lifecycleDataStore.getInt(MigrationConstants.V5.Lifecycle.LAUNCHES_AFTER_UPGRADE, 0) + 1;
            this.lifecycleDataStore.setInt(MigrationConstants.V5.Lifecycle.LAUNCHES_AFTER_UPGRADE, i);
            this.lifecycleData.put("launchessinceupgrade", Integer.toString(i));
            if (iCalculateDaysBetween >= 0) {
                this.lifecycleData.put("dayssincelastupgrade", Integer.toString(iCalculateDaysBetween));
            }
        }
        return this;
    }

    final LifecycleMetricsBuilder addCrashData(boolean z) {
        Log.trace("Lifecycle", SELF_LOG_TAG, "Adding crash data to lifecycle data map", new Object[0]);
        if (z) {
            this.lifecycleData.put("crashevent", "CrashEvent");
        }
        return this;
    }

    final LifecycleMetricsBuilder addCoreData() {
        Log.trace("Lifecycle", SELF_LOG_TAG, "Adding core data to lifecycle data map", new Object[0]);
        DeviceInforming deviceInforming = this.deviceInfoService;
        if (deviceInforming == null) {
            return this;
        }
        String deviceName = deviceInforming.getDeviceName();
        if (!StringUtils.isNullOrEmpty(deviceName)) {
            this.lifecycleData.put("devicename", deviceName);
        }
        String mobileCarrierName = this.deviceInfoService.getMobileCarrierName();
        if (!StringUtils.isNullOrEmpty(mobileCarrierName)) {
            this.lifecycleData.put("carriername", mobileCarrierName);
        }
        String applicationIdentifier = getApplicationIdentifier();
        if (!StringUtils.isNullOrEmpty(applicationIdentifier)) {
            this.lifecycleData.put(AppsFlyerProperties.APP_ID, applicationIdentifier);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.deviceInfoService.getOperatingSystemName());
        sb.append(" ");
        sb.append(this.deviceInfoService.getOperatingSystemVersion());
        String string = sb.toString();
        if (!StringUtils.isNullOrEmpty(string)) {
            this.lifecycleData.put("osversion", string);
        }
        String resolution = getResolution();
        if (!StringUtils.isNullOrEmpty(resolution)) {
            this.lifecycleData.put("resolution", resolution);
        }
        String locale = LifecycleUtil.formatLocale(this.deviceInfoService.getActiveLocale());
        if (!StringUtils.isNullOrEmpty(locale)) {
            this.lifecycleData.put("locale", locale);
        }
        String locale2 = LifecycleUtil.formatLocale(this.deviceInfoService.getSystemLocale());
        if (!StringUtils.isNullOrEmpty(locale2)) {
            this.lifecycleData.put("systemlocale", locale2);
        }
        String runMode = this.deviceInfoService.getRunMode();
        if (!StringUtils.isNullOrEmpty(runMode)) {
            this.lifecycleData.put("runmode", runMode);
        }
        return this;
    }

    private int calculateDaysBetween(long j, long j2) {
        int i = 0;
        if (j < LifecycleConstants.WRONG_EPOCH_MAX_LENGTH_SECONDS || j2 < LifecycleConstants.WRONG_EPOCH_MAX_LENGTH_SECONDS) {
            Log.debug("Lifecycle", SELF_LOG_TAG, "Invalid timestamp - startTimestampInSeconds (%d), endTimestampInSeconds (%d)", Long.valueOf(j), Long.valueOf(j2));
            return -1;
        }
        Calendar calendarCalendarFromTimestampInSeconds = calendarFromTimestampInSeconds(j);
        Calendar calendarCalendarFromTimestampInSeconds2 = calendarFromTimestampInSeconds(j2);
        int i2 = calendarCalendarFromTimestampInSeconds2.get(1);
        int i3 = calendarCalendarFromTimestampInSeconds.get(1);
        int i4 = calendarCalendarFromTimestampInSeconds2.get(6) - calendarCalendarFromTimestampInSeconds.get(6);
        int i5 = calendarCalendarFromTimestampInSeconds2.get(1);
        if (i2 - i3 == 0) {
            return i4;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        for (int i6 = calendarCalendarFromTimestampInSeconds.get(1); i6 < i5; i6++) {
            i = gregorianCalendar.isLeapYear(i6) ? i + 366 : i + 365;
        }
        return i4 + i;
    }

    private Calendar calendarFromTimestampInSeconds(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(TimeUnit.SECONDS.toMillis(j));
        return calendar;
    }

    private String stringFromTimestamp(long j) {
        String str;
        synchronized (this.sdfDate) {
            str = this.sdfDate.format(Long.valueOf(TimeUnit.SECONDS.toMillis(j)));
        }
        return str;
    }

    private String getApplicationIdentifier() {
        DeviceInforming deviceInforming = this.deviceInfoService;
        if (deviceInforming == null) {
            return null;
        }
        String applicationName = deviceInforming.getApplicationName();
        String applicationVersion = this.deviceInfoService.getApplicationVersion();
        String applicationVersionCode = this.deviceInfoService.getApplicationVersionCode();
        Object[] objArr = new Object[3];
        objArr[0] = applicationName;
        objArr[1] = !StringUtils.isNullOrEmpty(applicationVersion) ? String.format(" %s", applicationVersion) : "";
        objArr[2] = StringUtils.isNullOrEmpty(applicationVersionCode) ? "" : String.format(" (%s)", applicationVersionCode);
        return String.format("%s%s%s", objArr);
    }

    private String getResolution() {
        DeviceInforming deviceInforming = this.deviceInfoService;
        if (deviceInforming == null) {
            return null;
        }
        DeviceInforming.DisplayInformation displayInformation = deviceInforming.getDisplayInformation();
        if (displayInformation == null) {
            Log.debug("Lifecycle", SELF_LOG_TAG, "Failed to get resolution %s for DisplayInformation", Log.UNEXPECTED_NULL_VALUE);
            return null;
        }
        return String.format(Locale.US, "%dx%d", Integer.valueOf(displayInformation.getWidthPixels()), Integer.valueOf(displayInformation.getHeightPixels()));
    }

    final Map<String, String> build() {
        return this.lifecycleData;
    }
}
