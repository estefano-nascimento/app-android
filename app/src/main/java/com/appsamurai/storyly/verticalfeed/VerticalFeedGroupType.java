package com.appsamurai.storyly.verticalfeed;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupType;", "", "", "customName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getCustomName", "()Ljava/lang/String;", "Default", "Ad", "Live", "Redirect", "AUTOMATED_SHOPPABLE"}, k = 1, mv = {1, 5, 1})
public enum VerticalFeedGroupType {
    Default("default"),
    Ad("ad"),
    Live("live"),
    Redirect("redirect"),
    AUTOMATED_SHOPPABLE("sdk_automated_shoppable");

    private final String customName;

    VerticalFeedGroupType(String str) {
        this.customName = str;
    }

    public final String getCustomName() {
        return this.customName;
    }
}
