package br.com.topaz.b0;

/* JADX INFO: loaded from: classes6.dex */
public enum d {
    MISSING_CONFIGURATION(100),
    FEATURE_DISABLED(101),
    INVALID_PARAMS(102),
    MISSING_GPS_PERMISSION(103),
    MISSING_WIFI_PERMISSION(104),
    REACHED_TIMEOUT(105),
    LOCATION_SERVICE_DISABLED(106),
    PROCESSING_IN_PROGRESS(107),
    GPS_REQUEST_FAILURE(108),
    UNKNOWN_ERROR(199);

    private final int a;

    public final int a() {
        return this.a;
    }

    d(int i) {
        this.a = i;
    }
}
