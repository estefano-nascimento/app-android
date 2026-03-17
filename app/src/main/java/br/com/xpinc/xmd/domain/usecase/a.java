package br.com.xpinc.xmd.domain.usecase;

import android.app.Application;
import android.content.Context;
import androidx.view.ProcessLifecycleOwner;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import x.g;
import x.s2;

/* JADX INFO: loaded from: classes4.dex */
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "LifecycleUseCase.kt", FlutterError = "br.com.xpinc.xmd.domain.usecase.LifecycleUseCaseImpl$register$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
public final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final /* synthetic */ s2 IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = ColorUtilsCompanion + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return objInvokeSuspend;
        }
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(new XMDAppLifeCycle(this.IsEnabledMessageCompanion.ColorUtils));
        Context applicationContext = this.IsEnabledMessageCompanion.ColorUtilsCompanion.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new g(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion));
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 40 / 0;
        }
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        a aVar = new a(this.IsEnabledMessageCompanion, continuation);
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return aVar;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(s2 s2Var, Continuation<? super a> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = s2Var;
    }
}
