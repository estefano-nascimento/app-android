package androidx.work;

import android.app.Notification;

/* JADX INFO: loaded from: classes2.dex */
public final class ForegroundInfo {
    public final int ColorUtilsCompanion;
    public final int FlutterError;
    public final Notification IsEnabledMessage;

    public ForegroundInfo(int i, Notification notification, int i2) {
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessage = notification;
        this.FlutterError = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ForegroundInfo foregroundInfo = (ForegroundInfo) obj;
        if (this.ColorUtilsCompanion == foregroundInfo.ColorUtilsCompanion && this.FlutterError == foregroundInfo.FlutterError) {
            return this.IsEnabledMessage.equals(foregroundInfo.IsEnabledMessage);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.ColorUtilsCompanion;
        return (((i * 31) + this.FlutterError) * 31) + this.IsEnabledMessage.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ForegroundInfo{mNotificationId=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", mForegroundServiceType=");
        sb.append(this.FlutterError);
        sb.append(", mNotification=");
        sb.append(this.IsEnabledMessage);
        sb.append('}');
        return sb.toString();
    }
}
