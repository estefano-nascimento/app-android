package androidx.webkit.internal;

import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ApiFeature implements ConditionallySupportedFeature {
    private static final Set<ApiFeature> FlutterError = new HashSet();
    private final String ColorUtilsCompanion;
    private final String IsEnabledMessageCompanion;

    public abstract boolean IsEnabledMessageCompanion();

    ApiFeature(String str, String str2) {
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessageCompanion = str2;
        FlutterError.add(this);
    }

    @Override // androidx.webkit.internal.ConditionallySupportedFeature
    public boolean ColorUtils() {
        return IsEnabledMessageCompanion() || ColorUtilsCompanion();
    }

    public boolean ColorUtilsCompanion() {
        return BoundaryInterfaceReflectionUtil.IsEnabledMessageCompanion(LAZY_HOLDER.FlutterError, this.IsEnabledMessageCompanion);
    }

    public static Set<ApiFeature> IsEnabledMessage() {
        return Collections.unmodifiableSet(FlutterError);
    }

    static class LAZY_HOLDER {
        static final Set<String> FlutterError = new HashSet(Arrays.asList(WebViewGlueCommunicator.ColorUtilsCompanion().ToggleMessage()));

        private LAZY_HOLDER() {
        }
    }

    public static class NoFramework extends ApiFeature {
        @Override // androidx.webkit.internal.ApiFeature
        public final boolean IsEnabledMessageCompanion() {
            return false;
        }

        NoFramework(String str, String str2) {
            super(str, str2);
        }
    }

    public static class M extends ApiFeature {
        @Override // androidx.webkit.internal.ApiFeature
        public final boolean IsEnabledMessageCompanion() {
            return true;
        }

        M(String str, String str2) {
            super(str, str2);
        }
    }

    public static class N extends ApiFeature {
        N(String str, String str2) {
            super(str, str2);
        }

        @Override // androidx.webkit.internal.ApiFeature
        public final boolean IsEnabledMessageCompanion() {
            return Build.VERSION.SDK_INT >= 24;
        }
    }

    public static class O extends ApiFeature {
        O(String str, String str2) {
            super(str, str2);
        }

        @Override // androidx.webkit.internal.ApiFeature
        public final boolean IsEnabledMessageCompanion() {
            return Build.VERSION.SDK_INT >= 26;
        }
    }

    public static class O_MR1 extends ApiFeature {
        O_MR1(String str, String str2) {
            super(str, str2);
        }

        @Override // androidx.webkit.internal.ApiFeature
        public final boolean IsEnabledMessageCompanion() {
            return Build.VERSION.SDK_INT >= 27;
        }
    }

    public static class P extends ApiFeature {
        P(String str, String str2) {
            super(str, str2);
        }

        @Override // androidx.webkit.internal.ApiFeature
        public final boolean IsEnabledMessageCompanion() {
            return Build.VERSION.SDK_INT >= 28;
        }
    }

    public static class Q extends ApiFeature {
        Q(String str, String str2) {
            super(str, str2);
        }

        @Override // androidx.webkit.internal.ApiFeature
        public final boolean IsEnabledMessageCompanion() {
            return Build.VERSION.SDK_INT >= 29;
        }
    }

    public static class T extends ApiFeature {
        T(String str, String str2) {
            super(str, str2);
        }

        @Override // androidx.webkit.internal.ApiFeature
        public final boolean IsEnabledMessageCompanion() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    @Override // androidx.webkit.internal.ConditionallySupportedFeature
    public String FlutterError() {
        return this.ColorUtilsCompanion;
    }
}
