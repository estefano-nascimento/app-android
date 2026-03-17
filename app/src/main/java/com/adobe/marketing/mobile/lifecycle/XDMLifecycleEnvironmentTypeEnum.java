package com.adobe.marketing.mobile.lifecycle;

import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;

/* JADX INFO: loaded from: classes9.dex */
enum XDMLifecycleEnvironmentTypeEnum {
    APPLICATION(MimeTypes.BASE_TYPE_APPLICATION);

    private final String value;

    XDMLifecycleEnvironmentTypeEnum(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.value;
    }
}
