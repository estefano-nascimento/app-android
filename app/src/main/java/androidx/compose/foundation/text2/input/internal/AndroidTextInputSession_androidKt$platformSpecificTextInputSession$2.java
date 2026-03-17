package androidx.compose.foundation.text2.input.internal;

import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.foundation.text2.input.InputTransformation;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.foundation.text2.input.TextFieldState;
import androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2;
import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.ui.platform.PlatformTextInputMethodRequest;
import androidx.compose.ui.platform.PlatformTextInputSession;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.KeyboardType;
import kotlin.KotlinNothingValueException;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AndroidTextInputSession.android.kt", FlutterError = "androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {73}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<?>, Object> {
    final /* synthetic */ ImeOptions ColorUtils;
    final /* synthetic */ ComposeInputMethodManager ColorUtilsCompanion;
    final /* synthetic */ PlatformTextInputSession FlutterError;
    final /* synthetic */ TransformedTextFieldState IsEnabledMessage;
    final /* synthetic */ Function1<ImeAction, Unit> IsEnabledMessageCompanion;
    int Messages_gKt;
    private /* synthetic */ Object WakelockPlusApi;

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AndroidTextInputSession.android.kt", FlutterError = "androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {52}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TransformedTextFieldState ColorUtilsCompanion;
        final /* synthetic */ ImeOptions FlutterError;
        int IsEnabledMessage;
        final /* synthetic */ ComposeInputMethodManager IsEnabledMessageCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.IsEnabledMessage;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TransformedTextFieldState transformedTextFieldState = this.ColorUtilsCompanion;
                final ComposeInputMethodManager composeInputMethodManager = this.IsEnabledMessageCompanion;
                final ImeOptions imeOptions = this.FlutterError;
                this.IsEnabledMessage = 1;
                if (transformedTextFieldState.IsEnabledMessageCompanion(new TextFieldState.NotifyImeListener() { // from class: androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$1$$ExternalSyntheticLambda0
                    @Override // androidx.compose.foundation.text2.input.TextFieldState.NotifyImeListener
                    public final void ColorUtilsCompanion(TextFieldCharSequence textFieldCharSequence, TextFieldCharSequence textFieldCharSequence2) {
                        AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2.AnonymousClass1.ColorUtilsCompanion(composeInputMethodManager, imeOptions, textFieldCharSequence, textFieldCharSequence2);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public static /* synthetic */ void ColorUtilsCompanion(ComposeInputMethodManager composeInputMethodManager, ImeOptions imeOptions, TextFieldCharSequence textFieldCharSequence, TextFieldCharSequence textFieldCharSequence2) {
            if (!TextRange.ColorUtils(textFieldCharSequence.getColorUtilsCompanion(), textFieldCharSequence2.getColorUtilsCompanion()) || !Intrinsics.areEqual(textFieldCharSequence.getIsEnabledMessageCompanion(), textFieldCharSequence2.getIsEnabledMessageCompanion())) {
                int iToggleMessageCompanion = TextRange.ToggleMessageCompanion(textFieldCharSequence2.getColorUtilsCompanion());
                int iToggleMessage = TextRange.ToggleMessage(textFieldCharSequence2.getColorUtilsCompanion());
                TextRange isEnabledMessageCompanion = textFieldCharSequence2.getIsEnabledMessageCompanion();
                int iToggleMessageCompanion2 = isEnabledMessageCompanion != null ? TextRange.ToggleMessageCompanion(isEnabledMessageCompanion.Messages_gKt) : -1;
                TextRange isEnabledMessageCompanion2 = textFieldCharSequence2.getIsEnabledMessageCompanion();
                composeInputMethodManager.ColorUtilsCompanion(iToggleMessageCompanion, iToggleMessage, iToggleMessageCompanion2, isEnabledMessageCompanion2 != null ? TextRange.ToggleMessage(isEnabledMessageCompanion2.Messages_gKt) : -1);
            }
            if (textFieldCharSequence.ColorUtilsCompanion(textFieldCharSequence2)) {
                return;
            }
            int colorUtils = imeOptions.getColorUtils();
            KeyboardType.Companion companion = KeyboardType.INSTANCE;
            if (KeyboardType.FlutterError(colorUtils, KeyboardType.Companion.Messages_gKt())) {
                return;
            }
            composeInputMethodManager.FlutterError();
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.FlutterError, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(TransformedTextFieldState transformedTextFieldState, ComposeInputMethodManager composeInputMethodManager, ImeOptions imeOptions, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.ColorUtilsCompanion = transformedTextFieldState;
            this.IsEnabledMessageCompanion = composeInputMethodManager;
            this.FlutterError = imeOptions;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.Messages_gKt;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default((CoroutineScope) this.WakelockPlusApi, null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(this.IsEnabledMessage, this.ColorUtilsCompanion, this.ColorUtils, null), 1, null);
            PlatformTextInputSession platformTextInputSession = this.FlutterError;
            final TransformedTextFieldState transformedTextFieldState = this.IsEnabledMessage;
            final ImeOptions imeOptions = this.ColorUtils;
            final ComposeInputMethodManager composeInputMethodManager = this.ColorUtilsCompanion;
            final Function1<ImeAction, Unit> function1 = this.IsEnabledMessageCompanion;
            this.Messages_gKt = 1;
            if (platformTextInputSession.IsEnabledMessageCompanion(new PlatformTextInputMethodRequest() { // from class: androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$$ExternalSyntheticLambda0
                @Override // androidx.compose.ui.platform.PlatformTextInputMethodRequest
                public final InputConnection ColorUtilsCompanion(EditorInfo editorInfo) {
                    return AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2.IsEnabledMessageCompanion(transformedTextFieldState, imeOptions, composeInputMethodManager, function1, editorInfo);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ InputConnection IsEnabledMessageCompanion(final TransformedTextFieldState transformedTextFieldState, ImeOptions imeOptions, final ComposeInputMethodManager composeInputMethodManager, final Function1 function1, EditorInfo editorInfo) {
        new Function0<String>() { // from class: androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$2$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                StringBuilder sb = new StringBuilder("createInputConnection(value=\"");
                sb.append((Object) transformedTextFieldState.ColorUtils());
                sb.append("\")");
                return sb.toString();
            }

            {
                super(0);
            }
        };
        AndroidTextInputSession_androidKt.IsEnabledMessage();
        TextInputSession textInputSession = new TextInputSession() { // from class: androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$2$textInputSession$1
            @Override // androidx.compose.foundation.text2.input.internal.TextInputSession
            public final TextFieldCharSequence IsEnabledMessage() {
                return transformedTextFieldState.ColorUtils();
            }

            @Override // androidx.compose.foundation.text2.input.internal.TextInputSession
            public final void IsEnabledMessage(KeyEvent p0) {
                composeInputMethodManager.IsEnabledMessageCompanion(p0);
            }

            @Override // androidx.compose.foundation.text2.input.internal.TextInputSession
            public final void ColorUtilsCompanion(int p0) {
                Function1<ImeAction, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(ImeAction.FlutterError(p0));
                }
            }

            @Override // androidx.compose.foundation.text2.input.internal.TextInputSession
            public final void FlutterError(Function1<? super EditingBuffer, Unit> p0) {
                TransformedTextFieldState transformedTextFieldState2 = transformedTextFieldState;
                TextFieldState textFieldState = transformedTextFieldState2.IsEnabledMessageCompanion;
                InputTransformation inputTransformation = transformedTextFieldState2.ColorUtilsCompanion;
                TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
                TextFieldCharSequence textFieldCharSequenceFlutterError = textFieldState.FlutterError();
                textFieldState.IsEnabledMessage.getFlutterError().IsEnabledMessage.FlutterError();
                p0.invoke(textFieldState.IsEnabledMessage);
                if (textFieldState.IsEnabledMessage.getFlutterError().IsEnabledMessage.ColorUtils == 0) {
                    long colorUtilsCompanion = textFieldCharSequenceFlutterError.getColorUtilsCompanion();
                    EditingBuffer editingBuffer = textFieldState.IsEnabledMessage;
                    if (TextRange.ColorUtils(colorUtilsCompanion, TextRangeKt.FlutterError(editingBuffer.WakelockPlusApiCompanion, editingBuffer.Messages_gKt)) && Intrinsics.areEqual(textFieldCharSequenceFlutterError.getIsEnabledMessageCompanion(), textFieldState.IsEnabledMessage.IsEnabledMessage())) {
                        return;
                    }
                }
                TextFieldState.IsEnabledMessage(textFieldState, textFieldCharSequenceFlutterError, inputTransformation, false, textFieldEditUndoBehavior);
            }
        };
        AndroidTextInputSession_androidKt.ColorUtilsCompanion(editorInfo, transformedTextFieldState.ColorUtils(), imeOptions);
        return new StatelessInputConnection(textInputSession);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<?> continuation) {
        return ((AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2 androidTextInputSession_androidKt$platformSpecificTextInputSession$2 = new AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2(this.FlutterError, this.IsEnabledMessage, this.ColorUtilsCompanion, this.ColorUtils, this.IsEnabledMessageCompanion, continuation);
        androidTextInputSession_androidKt$platformSpecificTextInputSession$2.WakelockPlusApi = obj;
        return androidTextInputSession_androidKt$platformSpecificTextInputSession$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2(PlatformTextInputSession platformTextInputSession, TransformedTextFieldState transformedTextFieldState, ComposeInputMethodManager composeInputMethodManager, ImeOptions imeOptions, Function1<? super ImeAction, Unit> function1, Continuation<? super AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2> continuation) {
        super(2, continuation);
        this.FlutterError = platformTextInputSession;
        this.IsEnabledMessage = transformedTextFieldState;
        this.ColorUtilsCompanion = composeInputMethodManager;
        this.ColorUtils = imeOptions;
        this.IsEnabledMessageCompanion = function1;
    }
}
