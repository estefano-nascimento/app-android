package com.appsamurai.storyly.exoplayer2.core.source;

import com.appsamurai.storyly.exoplayer2.common.util.Assertions;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.Extractor;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorsFactory;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.PositionHolder;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.mp3.Mp3Extractor;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class BundledExtractorsAdapter implements ProgressiveMediaExtractor {
    private Extractor extractor;
    private ExtractorInput extractorInput;
    private final ExtractorsFactory extractorsFactory;

    public BundledExtractorsAdapter(ExtractorsFactory extractorsFactory) {
        this.extractorsFactory = extractorsFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    @Override // com.appsamurai.storyly.exoplayer2.core.source.ProgressiveMediaExtractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void init(com.appsamurai.storyly.exoplayer2.common.upstream.DataReader r8, android.net.Uri r9, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10, long r11, long r13, com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorOutput r15) throws java.io.IOException {
        /*
            r7 = this;
            com.appsamurai.storyly.exoplayer2.extractor.extractor.DefaultExtractorInput r6 = new com.appsamurai.storyly.exoplayer2.extractor.extractor.DefaultExtractorInput
            r0 = r6
            r1 = r8
            r2 = r11
            r4 = r13
            r0.<init>(r1, r2, r4)
            r7.extractorInput = r6
            com.appsamurai.storyly.exoplayer2.extractor.extractor.Extractor r8 = r7.extractor
            if (r8 == 0) goto L10
            return
        L10:
            com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorsFactory r8 = r7.extractorsFactory
            com.appsamurai.storyly.exoplayer2.extractor.extractor.Extractor[] r8 = r8.createExtractors(r9, r10)
            int r10 = r8.length
            r13 = 0
            r14 = 1
            if (r10 != r14) goto L20
            r8 = r8[r13]
            r7.extractor = r8
            goto L7e
        L20:
            int r10 = r8.length
            r0 = r13
        L22:
            if (r0 >= r10) goto L7a
            r1 = r8[r0]
            boolean r2 = r1.sniff(r6)     // Catch: java.lang.Throwable -> L4d java.io.EOFException -> L62
            if (r2 == 0) goto L40
            r7.extractor = r1     // Catch: java.lang.Throwable -> L4d java.io.EOFException -> L62
            if (r1 != 0) goto L38
            long r0 = r6.getPosition()
            int r10 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r10 != 0) goto L39
        L38:
            r13 = r14
        L39:
            com.appsamurai.storyly.exoplayer2.common.util.Assertions.checkState(r13)
            r6.resetPeekPosition()
            goto L7a
        L40:
            com.appsamurai.storyly.exoplayer2.extractor.extractor.Extractor r1 = r7.extractor
            if (r1 != 0) goto L70
            long r1 = r6.getPosition()
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 != 0) goto L6e
            goto L70
        L4d:
            r8 = move-exception
            com.appsamurai.storyly.exoplayer2.extractor.extractor.Extractor r9 = r7.extractor
            if (r9 != 0) goto L5a
            long r9 = r6.getPosition()
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L5b
        L5a:
            r13 = r14
        L5b:
            com.appsamurai.storyly.exoplayer2.common.util.Assertions.checkState(r13)
            r6.resetPeekPosition()
            throw r8
        L62:
            com.appsamurai.storyly.exoplayer2.extractor.extractor.Extractor r1 = r7.extractor
            if (r1 != 0) goto L70
            long r1 = r6.getPosition()
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 == 0) goto L70
        L6e:
            r1 = r13
            goto L71
        L70:
            r1 = r14
        L71:
            com.appsamurai.storyly.exoplayer2.common.util.Assertions.checkState(r1)
            r6.resetPeekPosition()
            int r0 = r0 + 1
            goto L22
        L7a:
            com.appsamurai.storyly.exoplayer2.extractor.extractor.Extractor r10 = r7.extractor
            if (r10 == 0) goto L84
        L7e:
            com.appsamurai.storyly.exoplayer2.extractor.extractor.Extractor r8 = r7.extractor
            r8.init(r15)
            return
        L84:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "None of the available extractors ("
            r10.<init>(r11)
            java.lang.String r8 = com.appsamurai.storyly.exoplayer2.common.util.Util.getCommaDelimitedSimpleClassNames(r8)
            r10.append(r8)
            java.lang.String r8 = ") could read the stream."
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            com.appsamurai.storyly.exoplayer2.core.source.UnrecognizedInputFormatException r10 = new com.appsamurai.storyly.exoplayer2.core.source.UnrecognizedInputFormatException
            java.lang.Object r9 = com.appsamurai.storyly.exoplayer2.common.util.Assertions.checkNotNull(r9)
            android.net.Uri r9 = (android.net.Uri) r9
            r10.<init>(r8, r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.exoplayer2.core.source.BundledExtractorsAdapter.init(com.appsamurai.storyly.exoplayer2.common.upstream.DataReader, android.net.Uri, java.util.Map, long, long, com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorOutput):void");
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.source.ProgressiveMediaExtractor
    public final void release() {
        Extractor extractor = this.extractor;
        if (extractor != null) {
            extractor.release();
            this.extractor = null;
        }
        this.extractorInput = null;
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.source.ProgressiveMediaExtractor
    public final void disableSeekingOnMp3Streams() {
        Extractor extractor = this.extractor;
        if (extractor instanceof Mp3Extractor) {
            ((Mp3Extractor) extractor).disableSeeking();
        }
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.source.ProgressiveMediaExtractor
    public final long getCurrentInputPosition() {
        ExtractorInput extractorInput = this.extractorInput;
        if (extractorInput != null) {
            return extractorInput.getPosition();
        }
        return -1L;
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.source.ProgressiveMediaExtractor
    public final void seek(long j, long j2) {
        ((Extractor) Assertions.checkNotNull(this.extractor)).seek(j, j2);
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.source.ProgressiveMediaExtractor
    public final int read(PositionHolder positionHolder) throws IOException {
        return ((Extractor) Assertions.checkNotNull(this.extractor)).read((ExtractorInput) Assertions.checkNotNull(this.extractorInput), positionHolder);
    }
}
