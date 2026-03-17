package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_Config_Option<T> extends Config.Option<T> {
    private final String ColorUtils;
    private final Class<T> ColorUtilsCompanion;
    private final Object IsEnabledMessageCompanion;

    AutoValue_Config_Option(String str, Class<T> cls, Object obj) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.ColorUtils = str;
        if (cls == null) {
            throw new NullPointerException("Null valueClass");
        }
        this.ColorUtilsCompanion = cls;
        this.IsEnabledMessageCompanion = obj;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Option{id=");
        sb.append(this.ColorUtils);
        sb.append(", valueClass=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", token=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Config.Option)) {
            return false;
        }
        Config.Option option = (Config.Option) obj;
        if (this.ColorUtils.equals(option.IsEnabledMessage()) && this.ColorUtilsCompanion.equals(option.ColorUtils())) {
            Object obj2 = this.IsEnabledMessageCompanion;
            if (obj2 == null) {
                if (option.FlutterError() == null) {
                    return true;
                }
            } else if (obj2.equals(option.FlutterError())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtils.hashCode();
        int iHashCode2 = this.ColorUtilsCompanion.hashCode();
        Object obj = this.IsEnabledMessageCompanion;
        return ((((iHashCode ^ 1000003) * 1000003) ^ iHashCode2) * 1000003) ^ (obj == null ? 0 : obj.hashCode());
    }

    @Override // androidx.camera.core.impl.Config.Option
    public final Class<T> ColorUtils() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.camera.core.impl.Config.Option
    public final Object FlutterError() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.camera.core.impl.Config.Option
    public final String IsEnabledMessage() {
        return this.ColorUtils;
    }
}
