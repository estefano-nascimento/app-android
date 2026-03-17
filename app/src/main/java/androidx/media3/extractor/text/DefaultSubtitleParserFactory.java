package androidx.media3.extractor.text;

import androidx.media3.common.Format;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultSubtitleParserFactory implements SubtitleParser.Factory {
    @Override // androidx.media3.extractor.text.SubtitleParser.Factory
    public final boolean ColorUtils(Format format) {
        String str = format.MediaBrowserCompatApi21Impl;
        return Objects.equals(str, MimeTypes.TEXT_SSA) || Objects.equals(str, MimeTypes.TEXT_VTT) || Objects.equals(str, MimeTypes.APPLICATION_MP4VTT) || Objects.equals(str, MimeTypes.APPLICATION_SUBRIP) || Objects.equals(str, MimeTypes.APPLICATION_TX3G) || Objects.equals(str, MimeTypes.APPLICATION_PGS) || Objects.equals(str, MimeTypes.APPLICATION_DVBSUBS) || Objects.equals(str, MimeTypes.APPLICATION_TTML);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    @Override // androidx.media3.extractor.text.SubtitleParser.Factory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int ColorUtilsCompanion(androidx.media3.common.Format r4) {
        /*
            r3 = this;
            java.lang.String r4 = r4.MediaBrowserCompatApi21Impl
            if (r4 == 0) goto L6a
            r4.hashCode()
            int r0 = r4.hashCode()
            r1 = 2
            r2 = 1
            switch(r0) {
                case -1351681404: goto L57;
                case -1248334819: goto L4d;
                case -1026075066: goto L43;
                case -1004728940: goto L39;
                case 691401887: goto L2f;
                case 822864842: goto L25;
                case 1668750253: goto L1b;
                case 1693976202: goto L11;
                default: goto L10;
            }
        L10:
            goto L61
        L11:
            java.lang.String r0 = "application/ttml+xml"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L61
            r0 = 7
            goto L62
        L1b:
            java.lang.String r0 = "application/x-subrip"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L61
            r0 = 6
            goto L62
        L25:
            java.lang.String r0 = "text/x-ssa"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L61
            r0 = 5
            goto L62
        L2f:
            java.lang.String r0 = "application/x-quicktime-tx3g"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L61
            r0 = 4
            goto L62
        L39:
            java.lang.String r0 = "text/vtt"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L61
            r0 = 3
            goto L62
        L43:
            java.lang.String r0 = "application/x-mp4-vtt"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L61
            r0 = r1
            goto L62
        L4d:
            java.lang.String r0 = "application/pgs"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L61
            r0 = r2
            goto L62
        L57:
            java.lang.String r0 = "application/dvbsubs"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L61
            r0 = 0
            goto L62
        L61:
            r0 = -1
        L62:
            switch(r0) {
                case 0: goto L69;
                case 1: goto L69;
                case 2: goto L69;
                case 3: goto L68;
                case 4: goto L67;
                case 5: goto L66;
                case 6: goto L66;
                case 7: goto L66;
                default: goto L65;
            }
        L65:
            goto L6a
        L66:
            return r2
        L67:
            return r1
        L68:
            return r2
        L69:
            return r1
        L6a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported MIME type: "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.DefaultSubtitleParserFactory.ColorUtilsCompanion(androidx.media3.common.Format):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005f  */
    @Override // androidx.media3.extractor.text.SubtitleParser.Factory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.media3.extractor.text.SubtitleParser IsEnabledMessage(androidx.media3.common.Format r3) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.DefaultSubtitleParserFactory.IsEnabledMessage(androidx.media3.common.Format):androidx.media3.extractor.text.SubtitleParser");
    }
}
