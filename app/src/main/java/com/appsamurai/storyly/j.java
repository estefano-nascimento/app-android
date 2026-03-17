package com.appsamurai.storyly;

import android.os.Process;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends Lambda implements Function1<STRProductItem, Unit> {
    public static int ColorUtils;
    public static int IsEnabledMessage;
    public final /* synthetic */ StorylyView a;
    public final /* synthetic */ Function1<STRProductItem, Unit> b;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(STRProductItem sTRProductItem) {
        STRProductItem sTRProductItem2 = sTRProductItem;
        if (sTRProductItem2 == null || !Intrinsics.areEqual(sTRProductItem2.getWishlist(), Boolean.TRUE)) {
            this.a.getStorylyDataManager().b(sTRProductItem2);
        } else {
            this.a.getStorylyDataManager().a(sTRProductItem2);
        }
        Function1<STRProductItem, Unit> function1 = this.b;
        if (function1 != null) {
            function1.invoke(sTRProductItem2);
        }
        return Unit.INSTANCE;
    }

    public static int ColorUtils() {
        int i = IsEnabledMessage;
        int i2 = i % 8096297;
        IsEnabledMessage = i + 1;
        if (i2 != 0) {
            return ColorUtils;
        }
        int iMyPid = Process.myPid();
        ColorUtils = iMyPid;
        return iMyPid;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j(StorylyView storylyView, Function1<? super STRProductItem, Unit> function1) {
        super(1);
        this.a = storylyView;
        this.b = function1;
    }
}
