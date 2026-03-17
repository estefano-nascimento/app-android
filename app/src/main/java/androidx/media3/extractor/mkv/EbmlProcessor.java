package androidx.media3.extractor.mkv;

import androidx.media3.common.ParserException;
import androidx.media3.extractor.ExtractorInput;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public interface EbmlProcessor {

    /* JADX INFO: loaded from: classes2.dex */
    @Target({java.lang.annotation.ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ElementType {
    }

    void ColorUtils(int i, int i2, ExtractorInput extractorInput) throws IOException;

    void ColorUtils(int i, long j, long j2) throws ParserException;

    boolean ColorUtils(int i);

    void ColorUtilsCompanion(int i, double d) throws ParserException;

    void ColorUtilsCompanion(int i, long j) throws ParserException;

    int FlutterError(int i);

    void IsEnabledMessageCompanion(int i) throws ParserException;

    void IsEnabledMessageCompanion(int i, String str) throws ParserException;
}
