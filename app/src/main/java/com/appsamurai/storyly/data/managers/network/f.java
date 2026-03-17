package com.appsamurai.storyly.data.managers.network;

import com.appsamurai.storyly.StorylyDataSource;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes4.dex */
public enum f {
    Network("network"),
    Local(ImagesContract.LOCAL),
    ETag("etag"),
    Cache("cache");

    public final String a;

    f(String str) {
        this.a = str;
    }

    public final StorylyDataSource a() {
        int i = a.$EnumSwitchMapping$0[ordinal()];
        if (i != 1) {
            if (i == 2) {
                return StorylyDataSource.Local;
            }
            if (i == 3) {
                return StorylyDataSource.API;
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return StorylyDataSource.API;
    }

    /* JADX INFO: loaded from: classes9.dex */
    public final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[f.values().length];
            iArr[0] = 1;
            iArr[1] = 2;
            iArr[2] = 3;
            iArr[3] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
