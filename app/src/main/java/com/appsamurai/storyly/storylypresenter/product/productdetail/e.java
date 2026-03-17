package com.appsamurai.storyly.storylypresenter.product.productdetail;

import com.appsamurai.storyly.data.managers.product.STRCartEventResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends Lambda implements Function1<STRCartEventResult, Unit> {
    public final /* synthetic */ b a;
    public final /* synthetic */ i b;

    public final void a(final STRCartEventResult sTRCartEventResult) {
        Intrinsics.checkNotNullParameter(sTRCartEventResult, "");
        b bVar = this.a;
        final i iVar = this.b;
        bVar.post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.product.productdetail.e$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                e.a(iVar, sTRCartEventResult);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(STRCartEventResult sTRCartEventResult) {
        a(sTRCartEventResult);
        return Unit.INSTANCE;
    }

    public static final void a(i iVar, STRCartEventResult sTRCartEventResult) {
        Intrinsics.checkNotNullParameter(iVar, "");
        Intrinsics.checkNotNullParameter(sTRCartEventResult, "");
        iVar.getVariantStackView().setSelectionState(true);
        iVar.getScrollView().IsEnabledMessageCompanion(33);
        iVar.getBottomIndicator().setState$storyly_release(c.Default);
        iVar.getMessageText().setText(sTRCartEventResult.getMessage());
        if (iVar.getMessageContainer().getVisibility() != 0) {
            i.a(iVar, new a(iVar));
        }
    }

    public static final class a extends Lambda implements Function0<Unit> {
        public final /* synthetic */ i a;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            this.a.getMessageContainer().setVisibility(0);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(i iVar) {
            super(0);
            this.a = iVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(b bVar, i iVar) {
        super(1);
        this.a = bVar;
        this.b = iVar;
    }
}
