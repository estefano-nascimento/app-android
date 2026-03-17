package x;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PlayIntegrity.kt", FlutterError = "br.com.xpinc.xmd.data.repository.extractor.PlayIntegrity$prepareToken$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
public final class q3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ p3 ColorUtils;
    public final /* synthetic */ Long ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((q3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Task<StandardIntegrityManager.StandardIntegrityTokenProvider> taskPrepareIntegrityToken = this.ColorUtils.IsEnabledMessage.prepareIntegrityToken(StandardIntegrityManager.PrepareIntegrityTokenRequest.builder().setCloudProjectNumber(this.ColorUtilsCompanion.longValue()).build());
        final Long l = this.ColorUtilsCompanion;
        final p3 p3Var = this.ColorUtils;
        Task<StandardIntegrityManager.StandardIntegrityTokenProvider> taskAddOnSuccessListener = taskPrepareIntegrityToken.addOnSuccessListener(new OnSuccessListener() { // from class: x.q3$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj2) {
                q3.ColorUtilsCompanion(p3Var, jCurrentTimeMillis, (StandardIntegrityManager.StandardIntegrityTokenProvider) obj2);
            }
        });
        final p3 p3Var2 = this.ColorUtils;
        taskAddOnSuccessListener.addOnFailureListener(new OnFailureListener() { // from class: x.q3$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                q3.ColorUtilsCompanion(p3Var2, jCurrentTimeMillis, exc);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new q3(this.ColorUtilsCompanion, this.ColorUtils, continuation);
    }

    public static final void ColorUtilsCompanion(p3 p3Var, long j, Exception exc) {
        p3Var.IsEnabledMessageCompanion = System.currentTimeMillis() - j;
        Intrinsics.checkNotNullExpressionValue(exc, "");
        p3Var.FlutterError = p3.FlutterError(exc, "p-");
    }

    public static final void ColorUtilsCompanion(p3 p3Var, long j, StandardIntegrityManager.StandardIntegrityTokenProvider standardIntegrityTokenProvider) {
        Intrinsics.checkNotNullExpressionValue(standardIntegrityTokenProvider, "");
        p3Var.ColorUtilsCompanion = standardIntegrityTokenProvider;
        p3Var.IsEnabledMessageCompanion = System.currentTimeMillis() - j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(Long l, p3 p3Var, Continuation<? super q3> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = l;
        this.ColorUtils = p3Var;
    }
}
