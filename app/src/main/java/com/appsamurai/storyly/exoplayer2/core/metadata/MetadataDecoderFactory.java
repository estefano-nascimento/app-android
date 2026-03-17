package com.appsamurai.storyly.exoplayer2.core.metadata;

import com.appsamurai.storyly.exoplayer2.common.Format;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.appsamurai.storyly.exoplayer2.extractor.metadata.MetadataDecoder;

/* JADX INFO: loaded from: classes4.dex */
public interface MetadataDecoderFactory {
    public static final MetadataDecoderFactory DEFAULT = new MetadataDecoderFactory() { // from class: com.appsamurai.storyly.exoplayer2.core.metadata.MetadataDecoderFactory.1
        @Override // com.appsamurai.storyly.exoplayer2.core.metadata.MetadataDecoderFactory
        public boolean supportsFormat(Format format) {
            String str = format.sampleMimeType;
            return MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str) || MimeTypes.APPLICATION_ICY.equals(str) || MimeTypes.APPLICATION_AIT.equals(str);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
        @Override // com.appsamurai.storyly.exoplayer2.core.metadata.MetadataDecoderFactory
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.appsamurai.storyly.exoplayer2.extractor.metadata.MetadataDecoder createDecoder(com.appsamurai.storyly.exoplayer2.common.Format r6) {
            /*
                r5 = this;
                java.lang.String r6 = r6.sampleMimeType
                if (r6 == 0) goto L6e
                r6.hashCode()
                int r0 = r6.hashCode()
                r1 = 4
                r2 = 3
                r3 = 2
                r4 = 1
                switch(r0) {
                    case -1354451219: goto L3b;
                    case -1348231605: goto L31;
                    case -1248341703: goto L27;
                    case 1154383568: goto L1d;
                    case 1652648887: goto L13;
                    default: goto L12;
                }
            L12:
                goto L45
            L13:
                java.lang.String r0 = "application/x-scte35"
                boolean r0 = r6.equals(r0)
                if (r0 == 0) goto L45
                r0 = r1
                goto L46
            L1d:
                java.lang.String r0 = "application/x-emsg"
                boolean r0 = r6.equals(r0)
                if (r0 == 0) goto L45
                r0 = r2
                goto L46
            L27:
                java.lang.String r0 = "application/id3"
                boolean r0 = r6.equals(r0)
                if (r0 == 0) goto L45
                r0 = r3
                goto L46
            L31:
                java.lang.String r0 = "application/x-icy"
                boolean r0 = r6.equals(r0)
                if (r0 == 0) goto L45
                r0 = r4
                goto L46
            L3b:
                java.lang.String r0 = "application/vnd.dvb.ait"
                boolean r0 = r6.equals(r0)
                if (r0 == 0) goto L45
                r0 = 0
                goto L46
            L45:
                r0 = -1
            L46:
                if (r0 == 0) goto L68
                if (r0 == r4) goto L62
                if (r0 == r3) goto L5c
                if (r0 == r2) goto L56
                if (r0 != r1) goto L6e
                com.appsamurai.storyly.exoplayer2.extractor.metadata.scte35.SpliceInfoDecoder r6 = new com.appsamurai.storyly.exoplayer2.extractor.metadata.scte35.SpliceInfoDecoder
                r6.<init>()
                return r6
            L56:
                com.appsamurai.storyly.exoplayer2.extractor.metadata.emsg.EventMessageDecoder r6 = new com.appsamurai.storyly.exoplayer2.extractor.metadata.emsg.EventMessageDecoder
                r6.<init>()
                return r6
            L5c:
                com.appsamurai.storyly.exoplayer2.extractor.metadata.id3.Id3Decoder r6 = new com.appsamurai.storyly.exoplayer2.extractor.metadata.id3.Id3Decoder
                r6.<init>()
                return r6
            L62:
                com.appsamurai.storyly.exoplayer2.extractor.metadata.icy.IcyDecoder r6 = new com.appsamurai.storyly.exoplayer2.extractor.metadata.icy.IcyDecoder
                r6.<init>()
                return r6
            L68:
                com.appsamurai.storyly.exoplayer2.extractor.metadata.dvbsi.AppInfoTableDecoder r6 = new com.appsamurai.storyly.exoplayer2.extractor.metadata.dvbsi.AppInfoTableDecoder
                r6.<init>()
                return r6
            L6e:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Attempted to create decoder for unsupported MIME type: "
                r0.<init>(r1)
                r0.append(r6)
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.String r0 = r0.toString()
                r6.<init>(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.exoplayer2.core.metadata.MetadataDecoderFactory.AnonymousClass1.createDecoder(com.appsamurai.storyly.exoplayer2.common.Format):com.appsamurai.storyly.exoplayer2.extractor.metadata.MetadataDecoder");
        }
    };

    MetadataDecoder createDecoder(Format format);

    boolean supportsFormat(Format format);
}
