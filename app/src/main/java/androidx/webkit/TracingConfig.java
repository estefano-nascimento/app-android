package androidx.webkit;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TracingConfig {
    public final int ColorUtils;
    public final List<String> ColorUtilsCompanion;
    public final int FlutterError;

    public static class Builder {
        public int IsEnabledMessageCompanion = 0;
        public final List<String> IsEnabledMessage = new ArrayList();
        public int ColorUtils = 1;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface PredefinedCategories {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface TracingMode {
    }

    public TracingConfig(int i, List<String> list, int i2) {
        ArrayList arrayList = new ArrayList();
        this.ColorUtilsCompanion = arrayList;
        this.ColorUtils = i;
        arrayList.addAll(list);
        this.FlutterError = i2;
    }
}
