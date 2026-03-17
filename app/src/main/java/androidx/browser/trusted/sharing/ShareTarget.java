package androidx.browser.trusted.sharing;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ShareTarget {
    public final String ColorUtils;
    public final Params FlutterError;
    public final String IsEnabledMessage;
    public final String IsEnabledMessageCompanion;

    @Retention(RetentionPolicy.SOURCE)
    public @interface EncodingType {
    }

    public static final class FileFormField {
        public final String FlutterError;
        public final List<String> IsEnabledMessage;
    }

    public static class Params {
        public final String ColorUtils;
        public final String ColorUtilsCompanion;
        public final List<FileFormField> FlutterError;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RequestMethod {
    }
}
