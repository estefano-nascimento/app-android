package kotlinx.serialization.json.internal;

import kotlin.DeepRecursiveScope;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0002*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\u008a@"}, d2 = {"Lkotlin/DeepRecursiveScope;", "", "Lkotlinx/serialization/json/JsonElement;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "JsonTreeReader.kt", FlutterError = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {112}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class JsonTreeReader$readDeepRecursive$1 extends RestrictedSuspendLambda implements Function3<DeepRecursiveScope<Unit, JsonElement>, Unit, Continuation<? super JsonElement>, Object> {
    private /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ JsonTreeReader FlutterError;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessageCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DeepRecursiveScope deepRecursiveScope = (DeepRecursiveScope) this.ColorUtilsCompanion;
            byte bWakelockPlusApiCompanioncodec2 = this.FlutterError.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2();
            if (bWakelockPlusApiCompanioncodec2 == 1) {
                return this.FlutterError.ColorUtilsCompanion(true);
            }
            if (bWakelockPlusApiCompanioncodec2 == 0) {
                return this.FlutterError.ColorUtilsCompanion(false);
            }
            if (bWakelockPlusApiCompanioncodec2 != 6) {
                if (bWakelockPlusApiCompanioncodec2 == 8) {
                    return this.FlutterError.IsEnabledMessage();
                }
                AbstractJsonLexer.FlutterError(this.FlutterError.ColorUtilsCompanion, "Can't begin reading element, unexpected token", 0, null, 6);
                throw new KotlinNothingValueException();
            }
            this.IsEnabledMessageCompanion = 1;
            obj = JsonTreeReader.FlutterError(this.FlutterError, deepRecursiveScope, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (JsonElement) obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(DeepRecursiveScope<Unit, JsonElement> deepRecursiveScope, Unit unit, Continuation<? super JsonElement> continuation) {
        JsonTreeReader$readDeepRecursive$1 jsonTreeReader$readDeepRecursive$1 = new JsonTreeReader$readDeepRecursive$1(this.FlutterError, continuation);
        jsonTreeReader$readDeepRecursive$1.ColorUtilsCompanion = deepRecursiveScope;
        return jsonTreeReader$readDeepRecursive$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JsonTreeReader$readDeepRecursive$1(JsonTreeReader jsonTreeReader, Continuation<? super JsonTreeReader$readDeepRecursive$1> continuation) {
        super(3, continuation);
        this.FlutterError = jsonTreeReader;
    }
}
