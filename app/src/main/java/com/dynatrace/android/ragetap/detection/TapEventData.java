package com.dynatrace.android.ragetap.detection;

/* JADX INFO: loaded from: classes.dex */
public class TapEventData {
    private final long eventTime;
    private final long timestamp;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float f122x;
    private final float y;

    public long getEventTime() {
        return this.eventTime;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public float getX() {
        return this.f122x;
    }

    public float getY() {
        return this.y;
    }

    public TapEventData(float f, float f2, long j, long j2) {
        this.f122x = f;
        this.y = f2;
        this.timestamp = j;
        this.eventTime = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TapEventData tapEventData = (TapEventData) obj;
        return Float.compare(tapEventData.f122x, this.f122x) == 0 && Float.compare(tapEventData.y, this.y) == 0 && this.timestamp == tapEventData.timestamp && this.eventTime == tapEventData.eventTime;
    }

    public int hashCode() {
        float f = this.f122x;
        int iFloatToIntBits = f != 0.0f ? Float.floatToIntBits(f) : 0;
        float f2 = this.y;
        int iFloatToIntBits2 = f2 != 0.0f ? Float.floatToIntBits(f2) : 0;
        long j = this.timestamp;
        int i = (int) (j ^ (j >>> 32));
        long j2 = this.eventTime;
        return (((((iFloatToIntBits * 31) + iFloatToIntBits2) * 31) + i) * 31) + ((int) ((j2 >>> 32) ^ j2));
    }

    public String toString() {
        return "TapEventData{x=" + this.f122x + ", y=" + this.y + ", timestamp=" + this.timestamp + ", eventTime=" + this.eventTime + '}';
    }
}
