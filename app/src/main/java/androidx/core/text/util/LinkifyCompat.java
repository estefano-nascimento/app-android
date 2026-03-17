package androidx.core.text.util;

import androidx.core.text.util.LinkifyCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public final class LinkifyCompat {
    private static final String[] FlutterError = new String[0];
    private static final Comparator<LinkSpec> ColorUtilsCompanion = new Comparator() { // from class: androidx.core.text.util.LinkifyCompat$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return LinkifyCompat.IsEnabledMessage((LinkifyCompat.LinkSpec) obj, (LinkifyCompat.LinkSpec) obj2);
        }
    };

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface LinkifyMask {
    }

    static /* synthetic */ int IsEnabledMessage(LinkSpec linkSpec, LinkSpec linkSpec2) {
        if (linkSpec.IsEnabledMessage < linkSpec2.IsEnabledMessage) {
            return -1;
        }
        if (linkSpec.IsEnabledMessage > linkSpec2.IsEnabledMessage) {
            return 1;
        }
        return Integer.compare(linkSpec2.ColorUtils, linkSpec.ColorUtils);
    }

    private LinkifyCompat() {
    }

    static class LinkSpec {
        int ColorUtils;
        int IsEnabledMessage;

        LinkSpec() {
        }
    }

    static class Api24Impl {
        private Api24Impl() {
        }
    }
}
