package com.appsamurai.storyly.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class h {
    public static g a;

    static {
        Intrinsics.checkNotNullParameter("http://192.168.88.37:8000/base_demo_data_with_long_video.json", "");
        Intrinsics.checkNotNullParameter("http://192.168.1.3:9099/traffic/{token}", "");
        Intrinsics.checkNotNullParameter("https://192.168.1.7:8000/product.json", "");
        Intrinsics.checkNotNullParameter("http://open.qa.storyly.io/share/v2/{story_id}", "");
        Intrinsics.checkNotNullParameter("https://api.qa.storyly.io/sdk/v4.1/stories/{token}", "");
        Intrinsics.checkNotNullParameter("https://trk.qa.storyly.io/traffic/{token}", "");
        Intrinsics.checkNotNullParameter("https://api.qa.storyly.io/products/sdk/v4.1/{token}", "");
        Intrinsics.checkNotNullParameter("https://open.qa.storyly.io/share/v2/{story_id}", "");
        a = new g("https://api.storyly.io/sdk/v4.1/stories/{token}", "https://trk.storyly.io/traffic/{token}", "https://api.storyly.io/products/sdk/v4.1/{token}", "https://open.storyly.io/share/v2/{story_id}");
    }

    public static final g a() {
        return a;
    }
}
