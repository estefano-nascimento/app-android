package org.slf4j.event;

/* JADX INFO: loaded from: classes5.dex */
public enum Level {
    ERROR(40, "ERROR"),
    WARN(30, "WARN"),
    INFO(20, "INFO"),
    DEBUG(10, "DEBUG"),
    TRACE(0, "TRACE");

    private int WakelockPlusApi;
    private String WakelockPlusApiCompanion;

    Level(int i, String str) {
        this.WakelockPlusApi = i;
        this.WakelockPlusApiCompanion = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.WakelockPlusApiCompanion;
    }
}
