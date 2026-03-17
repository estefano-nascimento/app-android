package com.dynatrace.android.agent.measurement;

/* JADX INFO: loaded from: classes.dex */
public class MeasurementPoint {
    private final int sequenceNumber;
    private final long timestamp;

    public int getSequenceNumber() {
        return this.sequenceNumber;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int i = this.sequenceNumber;
        long j = this.timestamp;
        return (i * 31) + ((int) (j ^ (j >>> 32)));
    }

    public MeasurementPoint(long j, int i) {
        this.timestamp = j;
        this.sequenceNumber = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MeasurementPoint measurementPoint = (MeasurementPoint) obj;
        return this.sequenceNumber == measurementPoint.sequenceNumber && this.timestamp == measurementPoint.timestamp;
    }

    public String toString() {
        return "MeasurementPoint{sequenceNumber=" + this.sequenceNumber + ", timestamp=" + this.timestamp + '}';
    }
}
