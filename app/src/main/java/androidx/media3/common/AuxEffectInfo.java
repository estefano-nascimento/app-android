package androidx.media3.common;

/* JADX INFO: loaded from: classes6.dex */
public final class AuxEffectInfo {
    public final int FlutterError = 0;
    public final float IsEnabledMessage = 0.0f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AuxEffectInfo auxEffectInfo = (AuxEffectInfo) obj;
        return this.FlutterError == auxEffectInfo.FlutterError && Float.compare(auxEffectInfo.IsEnabledMessage, this.IsEnabledMessage) == 0;
    }

    public final int hashCode() {
        return ((this.FlutterError + 527) * 31) + Float.floatToIntBits(this.IsEnabledMessage);
    }
}
