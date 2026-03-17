package androidx.media3.extractor.ts;

import android.util.SparseArray;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.extractor.ExtractorOutput;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface TsPayloadReader {

    public interface Factory {
        SparseArray<TsPayloadReader> FlutterError();

        TsPayloadReader FlutterError(int i, EsInfo esInfo);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    void ColorUtils();

    void ColorUtils(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TrackIdGenerator trackIdGenerator);

    void ColorUtilsCompanion(ParsableByteArray parsableByteArray, int i) throws ParserException;

    public static final class EsInfo {
        public final int ColorUtils;
        public final byte[] ColorUtilsCompanion;
        public final int FlutterError;
        public final List<DvbSubtitleInfo> IsEnabledMessage;
        public final String IsEnabledMessageCompanion;

        /* JADX INFO: loaded from: classes2.dex */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface AudioType {
        }

        public EsInfo(int i, String str, int i2, List<DvbSubtitleInfo> list, byte[] bArr) {
            List<DvbSubtitleInfo> listUnmodifiableList;
            this.ColorUtils = i;
            this.IsEnabledMessageCompanion = str;
            this.FlutterError = i2;
            if (list == null) {
                listUnmodifiableList = Collections.emptyList();
            } else {
                listUnmodifiableList = Collections.unmodifiableList(list);
            }
            this.IsEnabledMessage = listUnmodifiableList;
            this.ColorUtilsCompanion = bArr;
        }
    }

    public static final class DvbSubtitleInfo {
        public final byte[] ColorUtilsCompanion;
        public final String FlutterError;
        public final int IsEnabledMessageCompanion;

        public DvbSubtitleInfo(String str, int i, byte[] bArr) {
            this.FlutterError = str;
            this.IsEnabledMessageCompanion = i;
            this.ColorUtilsCompanion = bArr;
        }
    }

    public static final class TrackIdGenerator {
        int ColorUtils;
        private final String ColorUtilsCompanion;
        private final int FlutterError;
        String IsEnabledMessage;
        private final int IsEnabledMessageCompanion;

        public TrackIdGenerator(int i, int i2) {
            this(Integer.MIN_VALUE, i, i2);
        }

        public TrackIdGenerator(int i, int i2, int i3) {
            String string;
            if (i != Integer.MIN_VALUE) {
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                sb.append("/");
                string = sb.toString();
            } else {
                string = "";
            }
            this.ColorUtilsCompanion = string;
            this.IsEnabledMessageCompanion = i2;
            this.FlutterError = i3;
            this.ColorUtils = Integer.MIN_VALUE;
            this.IsEnabledMessage = "";
        }

        public final void FlutterError() {
            int i = this.ColorUtils;
            this.ColorUtils = i == Integer.MIN_VALUE ? this.IsEnabledMessageCompanion : i + this.FlutterError;
            StringBuilder sb = new StringBuilder();
            sb.append(this.ColorUtilsCompanion);
            sb.append(this.ColorUtils);
            this.IsEnabledMessage = sb.toString();
        }
    }
}
