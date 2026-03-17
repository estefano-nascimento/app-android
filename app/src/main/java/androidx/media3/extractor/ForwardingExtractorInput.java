package androidx.media3.extractor;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class ForwardingExtractorInput implements ExtractorInput {
    private final ExtractorInput IsEnabledMessage;

    public ForwardingExtractorInput(ExtractorInput extractorInput) {
        this.IsEnabledMessage = extractorInput;
    }

    @Override // androidx.media3.extractor.ExtractorInput, androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
        return this.IsEnabledMessage.ColorUtilsCompanion(bArr, i, i2);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final boolean ColorUtilsCompanion(byte[] bArr, int i, int i2, boolean z) throws IOException {
        return this.IsEnabledMessage.ColorUtilsCompanion(bArr, i, i2, z);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final void IsEnabledMessage(byte[] bArr, int i, int i2) throws IOException {
        this.IsEnabledMessage.IsEnabledMessage(bArr, i, i2);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final int FlutterError(int i) throws IOException {
        return this.IsEnabledMessage.FlutterError(i);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final void IsEnabledMessageCompanion(int i) throws IOException {
        this.IsEnabledMessage.IsEnabledMessageCompanion(i);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final int FlutterError(byte[] bArr, int i, int i2) throws IOException {
        return this.IsEnabledMessage.FlutterError(bArr, i, i2);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final boolean ColorUtils(byte[] bArr, int i, int i2, boolean z) throws IOException {
        return this.IsEnabledMessage.ColorUtils(bArr, i, i2, z);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final void IsEnabledMessageCompanion(byte[] bArr, int i, int i2) throws IOException {
        this.IsEnabledMessage.IsEnabledMessageCompanion(bArr, i, i2);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final boolean FlutterError(int i, boolean z) throws IOException {
        return this.IsEnabledMessage.FlutterError(i, z);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final void IsEnabledMessage(int i) throws IOException {
        this.IsEnabledMessage.IsEnabledMessage(i);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public final void IsEnabledMessageCompanion() {
        this.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long FlutterError() {
        return this.IsEnabledMessage.FlutterError();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long ColorUtilsCompanion() {
        return this.IsEnabledMessage.ColorUtilsCompanion();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long ColorUtils() {
        return this.IsEnabledMessage.ColorUtils();
    }
}
