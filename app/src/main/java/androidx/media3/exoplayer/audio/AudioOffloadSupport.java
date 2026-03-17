package androidx.media3.exoplayer.audio;

/* JADX INFO: loaded from: classes6.dex */
public final class AudioOffloadSupport {
    public static final AudioOffloadSupport ColorUtilsCompanion = new Builder().IsEnabledMessage();
    public final boolean FlutterError;
    public final boolean IsEnabledMessage;
    public final boolean IsEnabledMessageCompanion;

    /* synthetic */ AudioOffloadSupport(Builder builder, byte b) {
        this(builder);
    }

    public static final class Builder {
        boolean FlutterError;
        boolean IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        public final AudioOffloadSupport IsEnabledMessage() {
            if (!this.IsEnabledMessage && (this.FlutterError || this.IsEnabledMessageCompanion)) {
                throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
            }
            return new AudioOffloadSupport(this, (byte) 0);
        }
    }

    private AudioOffloadSupport(Builder builder) {
        this.IsEnabledMessage = builder.IsEnabledMessage;
        this.IsEnabledMessageCompanion = builder.FlutterError;
        this.FlutterError = builder.IsEnabledMessageCompanion;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AudioOffloadSupport audioOffloadSupport = (AudioOffloadSupport) obj;
        return this.IsEnabledMessage == audioOffloadSupport.IsEnabledMessage && this.IsEnabledMessageCompanion == audioOffloadSupport.IsEnabledMessageCompanion && this.FlutterError == audioOffloadSupport.FlutterError;
    }

    public final int hashCode() {
        return ((this.IsEnabledMessage ? 1 : 0) << 2) + ((this.IsEnabledMessageCompanion ? 1 : 0) << 1) + (this.FlutterError ? 1 : 0);
    }
}
