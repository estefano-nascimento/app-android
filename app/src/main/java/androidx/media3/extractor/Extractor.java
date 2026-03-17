package androidx.media3.extractor;

import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes6.dex */
public interface Extractor {

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ReadResult {
    }

    @SideEffectFree
    Extractor ColorUtils();

    void ColorUtils(long j, long j2);

    boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException;

    void E_();

    int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException;

    List<SniffFailure> IsEnabledMessage();

    void IsEnabledMessageCompanion(ExtractorOutput extractorOutput);

    /* JADX INFO: renamed from: androidx.media3.extractor.Extractor$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @SideEffectFree
        public static Extractor ColorUtilsCompanion(Extractor extractor) {
            return extractor;
        }

        public static List FlutterError() {
            return ImmutableList.of();
        }
    }
}
