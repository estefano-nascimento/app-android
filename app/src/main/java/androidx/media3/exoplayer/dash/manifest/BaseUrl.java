package androidx.media3.exoplayer.dash.manifest;

import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseUrl {
    public final int ColorUtils;
    public final String ColorUtilsCompanion;
    public final int IsEnabledMessage;
    public final String IsEnabledMessageCompanion;

    public BaseUrl(String str, String str2, int i, int i2) {
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessageCompanion = str2;
        this.IsEnabledMessage = i;
        this.ColorUtils = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseUrl)) {
            return false;
        }
        BaseUrl baseUrl = (BaseUrl) obj;
        return this.IsEnabledMessage == baseUrl.IsEnabledMessage && this.ColorUtils == baseUrl.ColorUtils && Objects.equal(this.ColorUtilsCompanion, baseUrl.ColorUtilsCompanion) && Objects.equal(this.IsEnabledMessageCompanion, baseUrl.IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        return Objects.hashCode(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, Integer.valueOf(this.IsEnabledMessage), Integer.valueOf(this.ColorUtils));
    }
}
