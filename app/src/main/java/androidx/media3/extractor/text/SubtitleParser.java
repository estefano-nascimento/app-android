package androidx.media3.extractor.text;

import androidx.media3.common.Format;
import androidx.media3.common.util.Consumer;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableList;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public interface SubtitleParser {

    public interface Factory {
        public static final Factory ColorUtilsCompanion = new Factory() { // from class: androidx.media3.extractor.text.SubtitleParser.Factory.1
            @Override // androidx.media3.extractor.text.SubtitleParser.Factory
            public final boolean ColorUtils(Format format) {
                return false;
            }

            @Override // androidx.media3.extractor.text.SubtitleParser.Factory
            public final int ColorUtilsCompanion(Format format) {
                return 1;
            }

            @Override // androidx.media3.extractor.text.SubtitleParser.Factory
            public final SubtitleParser IsEnabledMessage(Format format) {
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
            }
        };

        boolean ColorUtils(Format format);

        int ColorUtilsCompanion(Format format);

        SubtitleParser IsEnabledMessage(Format format);
    }

    void ColorUtils();

    Subtitle FlutterError(byte[] bArr, int i, int i2);

    void IsEnabledMessage(byte[] bArr, int i, int i2, OutputOptions outputOptions, Consumer<CuesWithTiming> consumer);

    int IsEnabledMessageCompanion();

    public static class OutputOptions {
        private static final OutputOptions FlutterError = new OutputOptions(C.TIME_UNSET, false);
        public final long ColorUtils;
        public final boolean IsEnabledMessage;

        private OutputOptions(long j, boolean z) {
            this.ColorUtils = j;
            this.IsEnabledMessage = z;
        }

        public static OutputOptions ColorUtilsCompanion(long j) {
            return new OutputOptions(j, true);
        }

        public static OutputOptions ColorUtilsCompanion() {
            return FlutterError;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.extractor.text.SubtitleParser$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void IsEnabledMessageCompanion() {
        }

        public static Subtitle ColorUtilsCompanion(SubtitleParser subtitleParser, byte[] bArr, int i, int i2) {
            final ImmutableList.Builder builder = ImmutableList.builder();
            OutputOptions outputOptions = OutputOptions.FlutterError;
            Objects.requireNonNull(builder);
            subtitleParser.IsEnabledMessage(bArr, i, i2, outputOptions, new Consumer() { // from class: androidx.media3.extractor.text.SubtitleParser$$ExternalSyntheticLambda0
                @Override // androidx.media3.common.util.Consumer
                public final void FlutterError(Object obj) {
                    builder.add((CuesWithTiming) obj);
                }
            });
            return new CuesWithTimingSubtitle(builder.build());
        }
    }
}
