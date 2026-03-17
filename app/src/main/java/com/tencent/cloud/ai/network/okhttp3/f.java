package com.tencent.cloud.ai.network.okhttp3;

import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f {
    public final String ColorUtilsCompanion;
    public final Map<String, String> IsEnabledMessageCompanion;

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.ColorUtilsCompanion.equals(this.ColorUtilsCompanion) && fVar.IsEnabledMessageCompanion.equals(this.IsEnabledMessageCompanion)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.ColorUtilsCompanion.hashCode() + 899) * 31) + this.IsEnabledMessageCompanion.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.ColorUtilsCompanion);
        sb.append(" authParams=");
        sb.append(this.IsEnabledMessageCompanion);
        return sb.toString();
    }
}
