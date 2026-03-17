package com.appsamurai.storyly.exoplayer2.extractor.extractor;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class ForwardingExtractorInput implements ExtractorInput {
    private final ExtractorInput input;

    public ForwardingExtractorInput(ExtractorInput extractorInput) {
        this.input = extractorInput;
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput, com.appsamurai.storyly.exoplayer2.common.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return this.input.read(bArr, i, i2);
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput
    public boolean readFully(byte[] bArr, int i, int i2, boolean z) throws IOException {
        return this.input.readFully(bArr, i, i2, z);
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput
    public void readFully(byte[] bArr, int i, int i2) throws IOException {
        this.input.readFully(bArr, i, i2);
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput
    public int skip(int i) throws IOException {
        return this.input.skip(i);
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput
    public boolean skipFully(int i, boolean z) throws IOException {
        return this.input.skipFully(i, z);
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput
    public void skipFully(int i) throws IOException {
        this.input.skipFully(i);
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput
    public int peek(byte[] bArr, int i, int i2) throws IOException {
        return this.input.peek(bArr, i, i2);
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput
    public boolean peekFully(byte[] bArr, int i, int i2, boolean z) throws IOException {
        return this.input.peekFully(bArr, i, i2, z);
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput
    public void peekFully(byte[] bArr, int i, int i2) throws IOException {
        this.input.peekFully(bArr, i, i2);
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput
    public boolean advancePeekPosition(int i, boolean z) throws IOException {
        return this.input.advancePeekPosition(i, z);
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput
    public void advancePeekPosition(int i) throws IOException {
        this.input.advancePeekPosition(i);
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput
    public void resetPeekPosition() {
        this.input.resetPeekPosition();
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput
    public long getPeekPosition() {
        return this.input.getPeekPosition();
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput
    public long getPosition() {
        return this.input.getPosition();
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput
    public long getLength() {
        return this.input.getLength();
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorInput
    public <E extends Throwable> void setRetryPosition(long j, E e) throws Throwable {
        this.input.setRetryPosition(j, e);
    }
}
