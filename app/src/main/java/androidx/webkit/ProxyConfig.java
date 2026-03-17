package androidx.webkit;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ProxyConfig {
    public final boolean ColorUtils;
    public final List<ProxyRule> IsEnabledMessage;
    public final List<String> IsEnabledMessageCompanion;

    public static final class Builder {
        public boolean ColorUtils = false;
        public final List<ProxyRule> IsEnabledMessage = new ArrayList();
        public final List<String> ColorUtilsCompanion = new ArrayList();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ProxyScheme {
    }

    public ProxyConfig(List<ProxyRule> list, List<String> list2, boolean z) {
        this.IsEnabledMessage = list;
        this.IsEnabledMessageCompanion = list2;
        this.ColorUtils = z;
    }

    public static final class ProxyRule {
        public final String FlutterError;
        public final String IsEnabledMessageCompanion;

        public ProxyRule(String str, String str2) {
            this.IsEnabledMessageCompanion = str;
            this.FlutterError = str2;
        }

        public ProxyRule(String str) {
            this("*", str);
        }
    }
}
