package androidx.media3.exoplayer.text;

import androidx.media3.common.Format;
import androidx.media3.extractor.text.DefaultSubtitleParserFactory;
import androidx.media3.extractor.text.SubtitleDecoder;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public interface SubtitleDecoderFactory {
    public static final SubtitleDecoderFactory ColorUtilsCompanion = new SubtitleDecoderFactory() { // from class: androidx.media3.exoplayer.text.SubtitleDecoderFactory.1
        private final DefaultSubtitleParserFactory ColorUtils = new DefaultSubtitleParserFactory();

        @Override // androidx.media3.exoplayer.text.SubtitleDecoderFactory
        public final boolean FlutterError(Format format) {
            String str = format.MediaBrowserCompatApi21Impl;
            return this.ColorUtils.ColorUtils(format) || Objects.equals(str, MimeTypes.APPLICATION_CEA608) || Objects.equals(str, MimeTypes.APPLICATION_MP4CEA608) || Objects.equals(str, MimeTypes.APPLICATION_CEA708);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x003e A[ADDED_TO_REGION] */
        @Override // androidx.media3.exoplayer.text.SubtitleDecoderFactory
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final androidx.media3.extractor.text.SubtitleDecoder ColorUtilsCompanion(androidx.media3.common.Format r6) {
            /*
                r5 = this;
                java.lang.String r0 = r6.MediaBrowserCompatApi21Impl
                if (r0 == 0) goto L55
                r0.hashCode()
                int r1 = r0.hashCode()
                r2 = 930165504(0x37713300, float:1.4376594E-5)
                r3 = 2
                r4 = 1
                if (r1 == r2) goto L31
                r2 = 1566015601(0x5d578071, float:9.705335E17)
                if (r1 == r2) goto L27
                r2 = 1566016562(0x5d578432, float:9.705995E17)
                if (r1 == r2) goto L1d
                goto L3b
            L1d:
                java.lang.String r1 = "application/cea-708"
                boolean r1 = r0.equals(r1)
                if (r1 == 0) goto L3b
                r1 = r3
                goto L3c
            L27:
                java.lang.String r1 = "application/cea-608"
                boolean r1 = r0.equals(r1)
                if (r1 == 0) goto L3b
                r1 = r4
                goto L3c
            L31:
                java.lang.String r1 = "application/x-mp4-cea-608"
                boolean r1 = r0.equals(r1)
                if (r1 == 0) goto L3b
                r1 = 0
                goto L3c
            L3b:
                r1 = -1
            L3c:
                if (r1 == 0) goto L4d
                if (r1 == r4) goto L4d
                if (r1 == r3) goto L43
                goto L55
            L43:
                androidx.media3.extractor.text.cea.Cea708Decoder r0 = new androidx.media3.extractor.text.cea.Cea708Decoder
                int r1 = r6.IPostMessageServiceDefault
                java.util.List<byte[]> r6 = r6.INotificationSideChannelDefault
                r0.<init>(r1, r6)
                return r0
            L4d:
                androidx.media3.extractor.text.cea.Cea608Decoder r1 = new androidx.media3.extractor.text.cea.Cea608Decoder
                int r6 = r6.IPostMessageServiceDefault
                r1.<init>(r0, r6)
                return r1
            L55:
                androidx.media3.extractor.text.DefaultSubtitleParserFactory r1 = r5.ColorUtils
                boolean r1 = r1.ColorUtils(r6)
                if (r1 == 0) goto L82
                androidx.media3.extractor.text.DefaultSubtitleParserFactory r0 = r5.ColorUtils
                androidx.media3.extractor.text.SubtitleParser r6 = r0.IsEnabledMessage(r6)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.Class r1 = r6.getClass()
                java.lang.String r1 = r1.getSimpleName()
                r0.append(r1)
                java.lang.String r1 = "Decoder"
                r0.append(r1)
                androidx.media3.exoplayer.text.DelegatingSubtitleDecoder r1 = new androidx.media3.exoplayer.text.DelegatingSubtitleDecoder
                java.lang.String r0 = r0.toString()
                r1.<init>(r0, r6)
                return r1
            L82:
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r1 = "Attempted to create decoder for unsupported MIME type: "
                r6.<init>(r1)
                r6.append(r0)
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r6 = r6.toString()
                r0.<init>(r6)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.text.SubtitleDecoderFactory.AnonymousClass1.ColorUtilsCompanion(androidx.media3.common.Format):androidx.media3.extractor.text.SubtitleDecoder");
        }
    };

    SubtitleDecoder ColorUtilsCompanion(Format format);

    boolean FlutterError(Format format);
}
