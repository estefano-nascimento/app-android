package com.appsamurai.storyly;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\t"}, d2 = {"Lcom/appsamurai/storyly/StorylyLayoutDirection;", "", "<init>", "(Ljava/lang/String;I)V", "", "getLayoutDirection$storyly_release", "()I", "layoutDirection", "LTR", "RTL"}, k = 1, mv = {1, 5, 1})
public enum StorylyLayoutDirection {
    LTR,
    RTL;

    public final int getLayoutDirection$storyly_release() {
        int i = a.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StorylyLayoutDirection.values().length];
            iArr[StorylyLayoutDirection.LTR.ordinal()] = 1;
            iArr[StorylyLayoutDirection.RTL.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
