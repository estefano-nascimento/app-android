package androidx.media3.extractor.text.ttml;

import com.google.common.collect.ImmutableSet;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
final class TextEmphasis {
    public final int ColorUtils;
    public final int ColorUtilsCompanion;
    public final int IsEnabledMessageCompanion;
    private static final Pattern WakelockPlusApi = Pattern.compile("\\s+");
    private static final ImmutableSet<String> Messages_gKt = ImmutableSet.of(com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode.TEXT_EMPHASIS_AUTO, "none");
    private static final ImmutableSet<String> FlutterError = ImmutableSet.of(com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode.TEXT_EMPHASIS_MARK_DOT, com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode.TEXT_EMPHASIS_MARK_SESAME, "circle");
    private static final ImmutableSet<String> IsEnabledMessage = ImmutableSet.of(com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode.TEXT_EMPHASIS_MARK_FILLED, com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode.TEXT_EMPHASIS_MARK_OPEN);
    private static final ImmutableSet<String> WakelockPlusApiCompanion = ImmutableSet.of(com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode.ANNOTATION_POSITION_AFTER, com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode.ANNOTATION_POSITION_BEFORE, com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode.ANNOTATION_POSITION_OUTSIDE);

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Position {
    }

    private TextEmphasis(int i, int i2, int i3) {
        this.IsEnabledMessageCompanion = i;
        this.ColorUtils = i2;
        this.ColorUtilsCompanion = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.media3.extractor.text.ttml.TextEmphasis ColorUtilsCompanion(java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.ttml.TextEmphasis.ColorUtilsCompanion(java.lang.String):androidx.media3.extractor.text.ttml.TextEmphasis");
    }
}
