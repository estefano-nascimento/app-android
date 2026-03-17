package androidx.media3.extractor;

import android.net.Uri;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.text.SubtitleParser;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface ExtractorsFactory {
    public static final ExtractorsFactory ColorUtilsCompanion = new ExtractorsFactory() { // from class: androidx.media3.extractor.ExtractorsFactory$$ExternalSyntheticLambda0
        @Override // androidx.media3.extractor.ExtractorsFactory
        public final /* synthetic */ ExtractorsFactory ColorUtils(SubtitleParser.Factory factory) {
            return ExtractorsFactory.CC.ColorUtilsCompanion(this);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final /* synthetic */ ExtractorsFactory FlutterError(boolean z) {
            return ExtractorsFactory.CC.ColorUtils(this);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final /* synthetic */ Extractor[] FlutterError(Uri uri, Map map) {
            return ExtractorsFactory.CC.IsEnabledMessageCompanion(this);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] ColorUtils() {
            return ExtractorsFactory.CC.IsEnabledMessageCompanion();
        }
    };

    ExtractorsFactory ColorUtils(SubtitleParser.Factory factory);

    Extractor[] ColorUtils();

    @Deprecated
    ExtractorsFactory FlutterError(boolean z);

    Extractor[] FlutterError(Uri uri, Map<String, List<String>> map);

    /* JADX INFO: renamed from: androidx.media3.extractor.ExtractorsFactory$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @Deprecated
        public static ExtractorsFactory ColorUtils(ExtractorsFactory extractorsFactory) {
            return extractorsFactory;
        }

        public static ExtractorsFactory ColorUtilsCompanion(ExtractorsFactory extractorsFactory) {
            return extractorsFactory;
        }

        public static /* synthetic */ Extractor[] IsEnabledMessageCompanion() {
            return new Extractor[0];
        }

        public static Extractor[] IsEnabledMessageCompanion(ExtractorsFactory extractorsFactory) {
            return extractorsFactory.ColorUtils();
        }

        static {
            ExtractorsFactory extractorsFactory = ExtractorsFactory.ColorUtilsCompanion;
        }
    }
}
