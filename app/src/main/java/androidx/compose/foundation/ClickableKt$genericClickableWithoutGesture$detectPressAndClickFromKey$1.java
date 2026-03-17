package androidx.compose.foundation;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/input/key/KeyEvent;", "p0", "", "ColorUtils", "(Landroid/view/KeyEvent;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class ClickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1 extends Lambda implements Function1<KeyEvent, Boolean> {
    final /* synthetic */ State<Offset> $ColorUtils;
    final /* synthetic */ boolean $ColorUtilsCompanion;
    final /* synthetic */ CoroutineScope $FlutterError;
    final /* synthetic */ MutableInteractionSource $IsEnabledMessage;
    final /* synthetic */ Map<Key, PressInteraction.Press> $IsEnabledMessageCompanion;
    final /* synthetic */ Function0<Unit> $WakelockPlusApiCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
        return ColorUtils(keyEvent.ColorUtils);
    }

    public final Boolean ColorUtils(android.view.KeyEvent keyEvent) {
        boolean z;
        if (this.$ColorUtilsCompanion && Clickable_androidKt.IsEnabledMessageCompanion(keyEvent)) {
            if (!this.$IsEnabledMessageCompanion.containsKey(Key.IsEnabledMessageCompanion(KeyEvent_androidKt.ColorUtils(keyEvent)))) {
                PressInteraction.Press press = new PressInteraction.Press(this.$ColorUtils.getIsEnabledMessage().ColorUtils, null);
                this.$IsEnabledMessageCompanion.put(Key.IsEnabledMessageCompanion(KeyEvent_androidKt.ColorUtils(keyEvent)), press);
                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.$FlutterError, null, null, new AnonymousClass1(this.$IsEnabledMessage, press, null), 3, null);
                z = true;
            }
            z = false;
        } else {
            if (this.$ColorUtilsCompanion && Clickable_androidKt.FlutterError(keyEvent)) {
                PressInteraction.Press pressRemove = this.$IsEnabledMessageCompanion.remove(Key.IsEnabledMessageCompanion(KeyEvent_androidKt.ColorUtils(keyEvent)));
                if (pressRemove != null) {
                    BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.$FlutterError, null, null, new ClickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1$2$1(this.$IsEnabledMessage, pressRemove, null), 3, null);
                }
                this.$WakelockPlusApiCompanion.invoke();
                z = true;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.ClickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Clickable.kt", FlutterError = "androidx.compose.foundation.ClickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {384}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PressInteraction.Press ColorUtils;
        final /* synthetic */ MutableInteractionSource IsEnabledMessage;
        int IsEnabledMessageCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.IsEnabledMessageCompanion;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.IsEnabledMessageCompanion = 1;
                if (this.IsEnabledMessage.IsEnabledMessage(this.ColorUtils, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.IsEnabledMessage, this.ColorUtils, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MutableInteractionSource mutableInteractionSource, PressInteraction.Press press, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.IsEnabledMessage = mutableInteractionSource;
            this.ColorUtils = press;
        }
    }
}
