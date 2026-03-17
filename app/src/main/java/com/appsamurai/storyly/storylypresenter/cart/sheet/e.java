package com.appsamurai.storyly.storylypresenter.cart.sheet;

import com.appsamurai.storyly.data.managers.product.STRCartEventResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends Lambda implements Function1<STRCartEventResult, Unit> {
    public final /* synthetic */ com.appsamurai.storyly.storylypresenter.cart.list.f a;
    public final /* synthetic */ d b;
    public final /* synthetic */ Function0<Unit> c;

    public final void a(final STRCartEventResult sTRCartEventResult) {
        Intrinsics.checkNotNullParameter(sTRCartEventResult, "");
        com.appsamurai.storyly.storylypresenter.cart.list.f fVar = this.a;
        final d dVar = this.b;
        final Function0<Unit> function0 = this.c;
        fVar.post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.cart.sheet.e$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                e.a(dVar, function0, sTRCartEventResult);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(STRCartEventResult sTRCartEventResult) {
        a(sTRCartEventResult);
        return Unit.INSTANCE;
    }

    public static final void a(d dVar, Function0 function0, STRCartEventResult sTRCartEventResult) {
        Intrinsics.checkNotNullParameter(dVar, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(sTRCartEventResult, "");
        dVar.getBottomIndicator().setState$storyly_release(com.appsamurai.storyly.storylypresenter.cart.sheet.a.Default);
        function0.invoke();
        dVar.getScrollView().IsEnabledMessageCompanion(33);
        dVar.getMessageText().setText(sTRCartEventResult.getMessage());
        if (dVar.getMessageContainer().getVisibility() != 0) {
            dVar.a(new a(dVar));
        }
    }

    public static final class a extends Lambda implements Function0<Unit> {
        public final /* synthetic */ d a;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            this.a.getMessageContainer().setVisibility(0);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar) {
            super(0);
            this.a = dVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(com.appsamurai.storyly.storylypresenter.cart.list.f fVar, d dVar, Function0<Unit> function0) {
        super(1);
        this.a = fVar;
        this.b = dVar;
        this.c = function0;
    }
}
