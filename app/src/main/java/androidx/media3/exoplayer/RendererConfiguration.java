package androidx.media3.exoplayer;

/* JADX INFO: loaded from: classes6.dex */
public final class RendererConfiguration {
    public static final RendererConfiguration ColorUtils = new RendererConfiguration(0, false);
    public final int FlutterError;
    public final boolean IsEnabledMessageCompanion;

    public RendererConfiguration(int i, boolean z) {
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RendererConfiguration rendererConfiguration = (RendererConfiguration) obj;
        return this.FlutterError == rendererConfiguration.FlutterError && this.IsEnabledMessageCompanion == rendererConfiguration.IsEnabledMessageCompanion;
    }

    public final int hashCode() {
        return (this.FlutterError << 1) + (this.IsEnabledMessageCompanion ? 1 : 0);
    }
}
