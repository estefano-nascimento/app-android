package androidx.media3.extractor.jpeg;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class MotionPhotoDescription {
    public final long FlutterError;
    public final List<ContainerItem> IsEnabledMessageCompanion;

    public static final class ContainerItem {
        public final long ColorUtils;
        public final String ColorUtilsCompanion;
        public final long FlutterError;
        public final String IsEnabledMessageCompanion;

        public ContainerItem(String str, String str2, long j, long j2) {
            this.ColorUtilsCompanion = str;
            this.IsEnabledMessageCompanion = str2;
            this.FlutterError = j;
            this.ColorUtils = j2;
        }
    }

    public MotionPhotoDescription(long j, List<ContainerItem> list) {
        this.FlutterError = j;
        this.IsEnabledMessageCompanion = list;
    }
}
