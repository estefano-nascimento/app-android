package androidx.media3.decoder;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DecoderOutputBuffer extends Buffer {
    public int ColorUtils;
    public long FlutterError;
    public boolean IsEnabledMessageCompanion;

    public interface Owner<S extends DecoderOutputBuffer> {
        void IsEnabledMessage(S s);
    }

    public abstract void ColorUtilsCompanion();

    @Override // androidx.media3.decoder.Buffer
    public void FlutterError() {
        super.FlutterError();
        this.FlutterError = 0L;
        this.ColorUtils = 0;
        this.IsEnabledMessageCompanion = false;
    }
}
