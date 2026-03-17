package androidx.core.view.accessibility;

import android.graphics.Rect;
import android.os.Build;
import android.os.LocaleList;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.core.os.LocaleListCompat;

/* JADX INFO: loaded from: classes6.dex */
public class AccessibilityWindowInfoCompat {
    private final Object IsEnabledMessageCompanion;

    static AccessibilityWindowInfoCompat FlutterError(Object obj) {
        if (obj != null) {
            return new AccessibilityWindowInfoCompat(obj);
        }
        return null;
    }

    public AccessibilityWindowInfoCompat() {
        this.IsEnabledMessageCompanion = Build.VERSION.SDK_INT >= 30 ? Api30Impl.FlutterError() : null;
    }

    private AccessibilityWindowInfoCompat(Object obj) {
        this.IsEnabledMessageCompanion = obj;
    }

    public int Messages_gKt() {
        return Api21Impl.ColorUtilsCompanion((AccessibilityWindowInfo) this.IsEnabledMessageCompanion);
    }

    public int ColorUtils() {
        return Api21Impl.ColorUtils((AccessibilityWindowInfo) this.IsEnabledMessageCompanion);
    }

    public AccessibilityWindowInfoCompat ColorUtilsCompanion() {
        return FlutterError(Api21Impl.IsEnabledMessage((AccessibilityWindowInfo) this.IsEnabledMessageCompanion));
    }

    public int IsEnabledMessage() {
        return Api21Impl.FlutterError((AccessibilityWindowInfo) this.IsEnabledMessageCompanion);
    }

    public void IsEnabledMessageCompanion(Rect rect) {
        Api21Impl.IsEnabledMessageCompanion((AccessibilityWindowInfo) this.IsEnabledMessageCompanion, rect);
    }

    public boolean ToggleMessageCompanion() {
        return Api21Impl.WakelockPlusApi((AccessibilityWindowInfo) this.IsEnabledMessageCompanion);
    }

    public boolean WakelockPlusApi() {
        return Api21Impl.ToggleMessage((AccessibilityWindowInfo) this.IsEnabledMessageCompanion);
    }

    public int IsEnabledMessageCompanion() {
        return Api21Impl.IsEnabledMessageCompanion((AccessibilityWindowInfo) this.IsEnabledMessageCompanion);
    }

    public long ToggleMessage() {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api34Impl.IsEnabledMessageCompanion((AccessibilityWindowInfo) this.IsEnabledMessageCompanion);
        }
        return 0L;
    }

    public LocaleListCompat FlutterError() {
        if (Build.VERSION.SDK_INT >= 34) {
            return LocaleListCompat.iF_(Api34Impl.ks_((AccessibilityWindowInfo) this.IsEnabledMessageCompanion));
        }
        return LocaleListCompat.IsEnabledMessage();
    }

    public int hashCode() {
        Object obj = this.IsEnabledMessageCompanion;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AccessibilityWindowInfoCompat)) {
            return false;
        }
        AccessibilityWindowInfoCompat accessibilityWindowInfoCompat = (AccessibilityWindowInfoCompat) obj;
        Object obj2 = this.IsEnabledMessageCompanion;
        if (obj2 == null) {
            return accessibilityWindowInfoCompat.IsEnabledMessageCompanion == null;
        }
        return obj2.equals(accessibilityWindowInfoCompat.IsEnabledMessageCompanion);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityWindowInfo[id=");
        Rect rect = new Rect();
        IsEnabledMessageCompanion(rect);
        sb.append(IsEnabledMessage());
        sb.append(", type=");
        sb.append(FlutterError(Messages_gKt()));
        sb.append(", layer=");
        sb.append(ColorUtils());
        sb.append(", bounds=");
        sb.append(rect);
        sb.append(", focused=");
        sb.append(WakelockPlusApi());
        sb.append(", active=");
        sb.append(ToggleMessageCompanion());
        sb.append(", hasParent=");
        sb.append(ColorUtilsCompanion() != null);
        sb.append(", hasChildren=");
        sb.append(IsEnabledMessageCompanion() > 0);
        sb.append(", transitionTime=");
        sb.append(ToggleMessage());
        sb.append(", locales=");
        sb.append(FlutterError());
        sb.append(']');
        return sb.toString();
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static void IsEnabledMessageCompanion(AccessibilityWindowInfo accessibilityWindowInfo, Rect rect) {
            accessibilityWindowInfo.getBoundsInScreen(rect);
        }

        static int IsEnabledMessageCompanion(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getChildCount();
        }

        static int FlutterError(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getId();
        }

        static int ColorUtils(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getLayer();
        }

        static AccessibilityWindowInfo IsEnabledMessage(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getParent();
        }

        static int ColorUtilsCompanion(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getType();
        }

        static boolean WakelockPlusApi(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isActive();
        }

        static boolean ToggleMessage(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isFocused();
        }
    }

    static class Api24Impl {
        private Api24Impl() {
        }
    }

    static class Api26Impl {
        private Api26Impl() {
        }
    }

    static class Api30Impl {
        private Api30Impl() {
        }

        static AccessibilityWindowInfo FlutterError() {
            return new AccessibilityWindowInfo();
        }
    }

    static class Api33Impl {
        private Api33Impl() {
        }
    }

    static class Api34Impl {
        private Api34Impl() {
        }

        public static long IsEnabledMessageCompanion(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getTransitionTimeMillis();
        }

        static LocaleList ks_(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getLocales();
        }
    }

    private static String FlutterError(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "<UNKNOWN>" : "TYPE_ACCESSIBILITY_OVERLAY" : "TYPE_SYSTEM" : "TYPE_INPUT_METHOD" : "TYPE_APPLICATION";
    }
}
