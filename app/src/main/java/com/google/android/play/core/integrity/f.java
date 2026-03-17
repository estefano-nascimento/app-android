package com.google.android.play.core.integrity;

import com.google.android.play.core.integrity.StandardIntegrityManager;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends StandardIntegrityManager.StandardIntegrityTokenRequest.Builder {
    public static int ColorUtils;
    public static int IsEnabledMessage;
    private String a;
    private Set b;

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenRequest.Builder
    public final StandardIntegrityManager.StandardIntegrityTokenRequest build() {
        Set set = this.b;
        if (set != null) {
            return new h(this.a, set, null);
        }
        throw new IllegalStateException("Missing required properties: verdictOptOut");
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenRequest.Builder
    public final StandardIntegrityManager.StandardIntegrityTokenRequest.Builder setVerdictOptOut(Set<Integer> set) {
        if (set == null) {
            throw new NullPointerException("Null verdictOptOut");
        }
        this.b = set;
        return this;
    }

    public static int FlutterError() {
        int i = ColorUtils;
        int i2 = i % 8657095;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return IsEnabledMessage;
        }
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        IsEnabledMessage = iFreeMemory;
        return iFreeMemory;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenRequest.Builder
    public final StandardIntegrityManager.StandardIntegrityTokenRequest.Builder setRequestHash(String str) {
        this.a = str;
        return this;
    }

    f() {
    }
}
