package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes2.dex */
public class LazyFieldLite {
    private static final ExtensionRegistryLite IsEnabledMessageCompanion = ExtensionRegistryLite.IsEnabledMessage();
    private ByteString ColorUtils;
    protected volatile MessageLite ColorUtilsCompanion;
    private volatile ByteString FlutterError;
    private ExtensionRegistryLite IsEnabledMessage;

    public int hashCode() {
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyFieldLite)) {
            return false;
        }
        LazyFieldLite lazyFieldLite = (LazyFieldLite) obj;
        MessageLite messageLite = this.ColorUtilsCompanion;
        MessageLite messageLite2 = lazyFieldLite.ColorUtilsCompanion;
        if (messageLite == null && messageLite2 == null) {
            return ColorUtils().equals(lazyFieldLite.ColorUtils());
        }
        if (messageLite != null && messageLite2 != null) {
            return messageLite.equals(messageLite2);
        }
        if (messageLite != null) {
            return messageLite.equals(lazyFieldLite.IsEnabledMessageCompanion(messageLite.WakelockPlusApiCompanionExternalSyntheticLambda1()));
        }
        return IsEnabledMessageCompanion(messageLite2.WakelockPlusApiCompanionExternalSyntheticLambda1()).equals(messageLite2);
    }

    public final MessageLite IsEnabledMessageCompanion(MessageLite messageLite) {
        FlutterError(messageLite);
        return this.ColorUtilsCompanion;
    }

    public final int FlutterError() {
        if (this.FlutterError != null) {
            return this.FlutterError.Messages_gKt();
        }
        ByteString byteString = this.ColorUtils;
        if (byteString != null) {
            return byteString.Messages_gKt();
        }
        if (this.ColorUtilsCompanion != null) {
            return this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0();
        }
        return 0;
    }

    public final ByteString ColorUtils() {
        if (this.FlutterError != null) {
            return this.FlutterError;
        }
        ByteString byteString = this.ColorUtils;
        if (byteString != null) {
            return byteString;
        }
        synchronized (this) {
            if (this.FlutterError != null) {
                return this.FlutterError;
            }
            if (this.ColorUtilsCompanion == null) {
                this.FlutterError = ByteString.ColorUtils;
            } else {
                this.FlutterError = this.ColorUtilsCompanion.Messages_gKt();
            }
            return this.FlutterError;
        }
    }

    private void FlutterError(MessageLite messageLite) {
        if (this.ColorUtilsCompanion != null) {
            return;
        }
        synchronized (this) {
            if (this.ColorUtilsCompanion != null) {
                return;
            }
            try {
                if (this.ColorUtils != null) {
                    this.ColorUtilsCompanion = messageLite.WakelockPlusApiCodec().IsEnabledMessage(this.ColorUtils, this.IsEnabledMessage);
                    this.FlutterError = this.ColorUtils;
                } else {
                    this.ColorUtilsCompanion = messageLite;
                    this.FlutterError = ByteString.ColorUtils;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.ColorUtilsCompanion = messageLite;
                this.FlutterError = ByteString.ColorUtils;
            }
        }
    }

    public final MessageLite IsEnabledMessage(MessageLite messageLite) {
        MessageLite messageLite2 = this.ColorUtilsCompanion;
        this.ColorUtils = null;
        this.FlutterError = null;
        this.ColorUtilsCompanion = messageLite;
        return messageLite2;
    }
}
