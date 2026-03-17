package br.com.xpinc.mobile.commons.activitylifecycle;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/activitylifecycle/ActivityLifecycleListener;", "", "onActivityCreated", "", "activityLocalClassName", "", "onActivityStarted", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "onActivityDestroyed", "lifecycle_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ActivityLifecycleListener {
    void ColorUtils(String str);

    void ColorUtilsCompanion(String str);

    void FlutterError(String str);

    void IsEnabledMessage(String str);

    void IsEnabledMessageCompanion(String str);

    void Messages_gKt(String str);

    void WakelockPlusApiCompanion(String str);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        public static void ToggleMessageCompanion(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 5;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            int i4 = IsEnabledMessageCompanion + 37;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        public static void ColorUtils(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 87;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            int i4 = FlutterError + 99;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 11 / 0;
            }
        }

        public static void IsEnabledMessageCompanion(String str) {
            int i = 2 % 2;
            int i2 = FlutterError + 53;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            int i4 = FlutterError + 25;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        public static void FlutterError(String str) {
            int i = 2 % 2;
            int i2 = FlutterError + 103;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            int i4 = FlutterError + 107;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        public static void ColorUtilsCompanion(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 69;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            int i4 = FlutterError + 73;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        public static void IsEnabledMessage(String str) {
            int i = 2 % 2;
            int i2 = FlutterError + 39;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object obj = null;
            Intrinsics.checkNotNullParameter(str, "");
            if (i3 != 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = FlutterError + 123;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
    }
}
