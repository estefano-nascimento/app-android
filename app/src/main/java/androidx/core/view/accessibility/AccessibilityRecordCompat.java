package androidx.core.view.accessibility;

import android.view.View;
import android.view.accessibility.AccessibilityRecord;

/* JADX INFO: loaded from: classes2.dex */
public class AccessibilityRecordCompat {
    private final AccessibilityRecord IsEnabledMessage;

    @Deprecated
    public AccessibilityRecordCompat(Object obj) {
        this.IsEnabledMessage = (AccessibilityRecord) obj;
    }

    @Deprecated
    public static AccessibilityRecordCompat ColorUtilsCompanion() {
        return new AccessibilityRecordCompat(AccessibilityRecord.obtain());
    }

    public static void ColorUtils(AccessibilityRecord accessibilityRecord, View view, int i) {
        accessibilityRecord.setSource(view, i);
    }

    @Deprecated
    public void IsEnabledMessage(boolean z) {
        this.IsEnabledMessage.setScrollable(z);
    }

    @Deprecated
    public void FlutterError(int i) {
        this.IsEnabledMessage.setItemCount(i);
    }

    @Deprecated
    public void ColorUtilsCompanion(int i) {
        this.IsEnabledMessage.setFromIndex(i);
    }

    @Deprecated
    public void IsEnabledMessage(int i) {
        this.IsEnabledMessage.setToIndex(i);
    }

    public static void IsEnabledMessageCompanion(AccessibilityRecord accessibilityRecord, int i) {
        accessibilityRecord.setMaxScrollX(i);
    }

    public static void ColorUtilsCompanion(AccessibilityRecord accessibilityRecord, int i) {
        accessibilityRecord.setMaxScrollY(i);
    }

    @Deprecated
    public int hashCode() {
        AccessibilityRecord accessibilityRecord = this.IsEnabledMessage;
        if (accessibilityRecord == null) {
            return 0;
        }
        return accessibilityRecord.hashCode();
    }

    @Deprecated
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessibilityRecordCompat)) {
            return false;
        }
        AccessibilityRecordCompat accessibilityRecordCompat = (AccessibilityRecordCompat) obj;
        AccessibilityRecord accessibilityRecord = this.IsEnabledMessage;
        if (accessibilityRecord == null) {
            return accessibilityRecordCompat.IsEnabledMessage == null;
        }
        return accessibilityRecord.equals(accessibilityRecordCompat.IsEnabledMessage);
    }
}
