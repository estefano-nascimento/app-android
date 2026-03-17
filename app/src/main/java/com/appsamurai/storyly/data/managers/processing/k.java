package com.appsamurai.storyly.data.managers.processing;

import android.graphics.Typeface;
import com.appsamurai.storyly.data.b1;
import com.appsamurai.storyly.data.f0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "StorylyDataManager.kt", FlutterError = "com.appsamurai.storyly.data.managers.processing.StorylyDataManager$resolveFont$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
public final class k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ g a;
    public final /* synthetic */ Typeface b;
    public final /* synthetic */ Function0<Unit> c;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return new k(this.a, this.b, this.c, continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        f0 f0VarA = this.a.k.a();
        b1 b1Var = f0VarA == null ? null : f0VarA.e;
        if (b1Var != null) {
            b1Var.U = this.b;
        }
        this.c.invoke();
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new k(this.a, this.b, this.c, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(g gVar, Typeface typeface, Function0<Unit> function0, Continuation<? super k> continuation) {
        super(2, continuation);
        this.a = gVar;
        this.b = typeface;
        this.c = function0;
    }
}
