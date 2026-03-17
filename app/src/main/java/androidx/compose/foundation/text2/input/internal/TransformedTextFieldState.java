package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.text2.input.CodepointTransformation;
import androidx.compose.foundation.text2.input.CodepointTransformationKt;
import androidx.compose.foundation.text2.input.InputTransformation;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.foundation.text2.input.TextFieldCharSequenceKt;
import androidx.compose.foundation.text2.input.TextFieldState;
import androidx.compose.foundation.text2.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 (2\u00020\u0001:\u0002()B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u000f\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0017ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0017ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0011\u0010\u001e\u001a\u00020\"8G¢\u0006\u0006\u001a\u0004\b\u001e\u0010#R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010$R\u001e\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010%8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010'\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "", "Landroidx/compose/foundation/text2/input/TextFieldState;", "p0", "Landroidx/compose/foundation/text2/input/InputTransformation;", "p1", "Landroidx/compose/foundation/text2/input/CodepointTransformation;", "p2", "<init>", "(Landroidx/compose/foundation/text2/input/TextFieldState;Landroidx/compose/foundation/text2/input/InputTransformation;Landroidx/compose/foundation/text2/input/CodepointTransformation;)V", "", "IsEnabledMessage", "()V", "Landroidx/compose/foundation/text2/input/TextFieldState$NotifyImeListener;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/text2/input/TextFieldState$NotifyImeListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/text/TextRange;", "(J)J", "FlutterError", "(J)V", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Landroidx/compose/foundation/text2/input/CodepointTransformation;", "Landroidx/compose/foundation/text2/input/InputTransformation;", "ColorUtilsCompanion", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "()Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "Landroidx/compose/foundation/text2/input/TextFieldState;", "Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState$TransformedText;", "Landroidx/compose/runtime/State;", "Companion", "TransformedText"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TransformedTextFieldState {
    private static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CodepointTransformation IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final State<TransformedText> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final TextFieldState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final InputTransformation ColorUtilsCompanion;

    public TransformedTextFieldState(TextFieldState textFieldState, InputTransformation inputTransformation, final CodepointTransformation codepointTransformation) {
        this.IsEnabledMessageCompanion = textFieldState;
        this.ColorUtilsCompanion = inputTransformation;
        this.IsEnabledMessage = codepointTransformation;
        this.FlutterError = codepointTransformation != null ? SnapshotStateKt.IsEnabledMessageCompanion(new Function0<TransformedText>() { // from class: androidx.compose.foundation.text2.input.internal.TransformedTextFieldState$transformedText$1$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final TransformedTextFieldState.TransformedText invoke() {
                return TransformedTextFieldState.Companion.ColorUtils(TransformedTextFieldState.Companion, this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.FlutterError(), codepointTransformation);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        }) : null;
    }

    public final TextFieldCharSequence ColorUtils() {
        TransformedText transformedTextIsEnabledMessage;
        TextFieldCharSequence colorUtilsCompanion;
        State<TransformedText> state = this.FlutterError;
        return (state == null || (transformedTextIsEnabledMessage = state.getIsEnabledMessage()) == null || (colorUtilsCompanion = transformedTextIsEnabledMessage.getColorUtilsCompanion()) == null) ? this.IsEnabledMessageCompanion.FlutterError() : colorUtilsCompanion;
    }

    public final void IsEnabledMessageCompanion() {
        TextFieldState textFieldState = this.IsEnabledMessageCompanion;
        InputTransformation inputTransformation = this.ColorUtilsCompanion;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.NeverMerge;
        TextFieldCharSequence textFieldCharSequenceFlutterError = textFieldState.FlutterError();
        textFieldState.IsEnabledMessage.getFlutterError().IsEnabledMessage.FlutterError();
        EditingBuffer editingBuffer = textFieldState.IsEnabledMessage;
        editingBuffer.IsEnabledMessage(TextRange.ToggleMessageCompanion(TextRangeKt.FlutterError(editingBuffer.WakelockPlusApiCompanion, editingBuffer.Messages_gKt)), TextRange.ToggleMessage(TextRangeKt.FlutterError(editingBuffer.WakelockPlusApiCompanion, editingBuffer.Messages_gKt)));
        editingBuffer.ColorUtilsCompanion(TextRange.ToggleMessageCompanion(TextRangeKt.FlutterError(editingBuffer.WakelockPlusApiCompanion, editingBuffer.Messages_gKt)), TextRange.ToggleMessageCompanion(TextRangeKt.FlutterError(editingBuffer.WakelockPlusApiCompanion, editingBuffer.Messages_gKt)));
        if (textFieldState.IsEnabledMessage.getFlutterError().IsEnabledMessage.ColorUtils == 0) {
            long colorUtilsCompanion = textFieldCharSequenceFlutterError.getColorUtilsCompanion();
            EditingBuffer editingBuffer2 = textFieldState.IsEnabledMessage;
            if (TextRange.ColorUtils(colorUtilsCompanion, TextRangeKt.FlutterError(editingBuffer2.WakelockPlusApiCompanion, editingBuffer2.Messages_gKt)) && Intrinsics.areEqual(textFieldCharSequenceFlutterError.getIsEnabledMessageCompanion(), textFieldState.IsEnabledMessage.IsEnabledMessage())) {
                return;
            }
        }
        TextFieldState.IsEnabledMessage(textFieldState, textFieldCharSequenceFlutterError, inputTransformation, true, textFieldEditUndoBehavior);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(TransformedTextFieldState transformedTextFieldState, CharSequence charSequence, long j) {
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        TextFieldState textFieldState = transformedTextFieldState.IsEnabledMessageCompanion;
        InputTransformation inputTransformation = transformedTextFieldState.ColorUtilsCompanion;
        TextFieldCharSequence textFieldCharSequenceFlutterError = textFieldState.FlutterError();
        textFieldState.IsEnabledMessage.getFlutterError().IsEnabledMessage.FlutterError();
        EditingBuffer editingBuffer = textFieldState.IsEnabledMessage;
        long jIsEnabledMessageCompanion = transformedTextFieldState.IsEnabledMessageCompanion(j);
        editingBuffer.ColorUtils(TextRange.ToggleMessageCompanion(jIsEnabledMessageCompanion), TextRange.ToggleMessage(jIsEnabledMessageCompanion), charSequence);
        int iToggleMessageCompanion = TextRange.ToggleMessageCompanion(jIsEnabledMessageCompanion) + charSequence.length();
        editingBuffer.ColorUtilsCompanion(iToggleMessageCompanion, iToggleMessageCompanion);
        if (textFieldState.IsEnabledMessage.getFlutterError().IsEnabledMessage.ColorUtils == 0) {
            long colorUtilsCompanion = textFieldCharSequenceFlutterError.getColorUtilsCompanion();
            EditingBuffer editingBuffer2 = textFieldState.IsEnabledMessage;
            if (TextRange.ColorUtils(colorUtilsCompanion, TextRangeKt.FlutterError(editingBuffer2.WakelockPlusApiCompanion, editingBuffer2.Messages_gKt)) && Intrinsics.areEqual(textFieldCharSequenceFlutterError.getIsEnabledMessageCompanion(), textFieldState.IsEnabledMessage.IsEnabledMessage())) {
                return;
            }
        }
        TextFieldState.IsEnabledMessage(textFieldState, textFieldCharSequenceFlutterError, inputTransformation, true, textFieldEditUndoBehavior);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(TransformedTextFieldState transformedTextFieldState, CharSequence charSequence, boolean z, TextFieldEditUndoBehavior textFieldEditUndoBehavior, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        }
        TextFieldState textFieldState = transformedTextFieldState.IsEnabledMessageCompanion;
        InputTransformation inputTransformation = transformedTextFieldState.ColorUtilsCompanion;
        TextFieldCharSequence textFieldCharSequenceFlutterError = textFieldState.FlutterError();
        textFieldState.IsEnabledMessage.getFlutterError().IsEnabledMessage.FlutterError();
        EditingBuffer editingBuffer = textFieldState.IsEnabledMessage;
        if (z) {
            editingBuffer.IsEnabledMessage = -1;
            editingBuffer.ColorUtilsCompanion = -1;
        }
        long jFlutterError = TextRangeKt.FlutterError(editingBuffer.WakelockPlusApiCompanion, editingBuffer.Messages_gKt);
        editingBuffer.ColorUtils(TextRange.ToggleMessageCompanion(jFlutterError), TextRange.ToggleMessage(jFlutterError), charSequence);
        int iToggleMessageCompanion = TextRange.ToggleMessageCompanion(jFlutterError) + charSequence.length();
        editingBuffer.ColorUtilsCompanion(iToggleMessageCompanion, iToggleMessageCompanion);
        if (textFieldState.IsEnabledMessage.getFlutterError().IsEnabledMessage.ColorUtils == 0) {
            long colorUtilsCompanion = textFieldCharSequenceFlutterError.getColorUtilsCompanion();
            EditingBuffer editingBuffer2 = textFieldState.IsEnabledMessage;
            if (TextRange.ColorUtils(colorUtilsCompanion, TextRangeKt.FlutterError(editingBuffer2.WakelockPlusApiCompanion, editingBuffer2.Messages_gKt)) && Intrinsics.areEqual(textFieldCharSequenceFlutterError.getIsEnabledMessageCompanion(), textFieldState.IsEnabledMessage.IsEnabledMessage())) {
                return;
            }
        }
        TextFieldState.IsEnabledMessage(textFieldState, textFieldCharSequenceFlutterError, inputTransformation, true, textFieldEditUndoBehavior);
    }

    public final long IsEnabledMessageCompanion(long p0) {
        TransformedText transformedTextIsEnabledMessage;
        OffsetMappingCalculator colorUtils;
        State<TransformedText> state = this.FlutterError;
        return (state == null || (transformedTextIsEnabledMessage = state.getIsEnabledMessage()) == null || (colorUtils = transformedTextIsEnabledMessage.getColorUtils()) == null) ? p0 : Companion.IsEnabledMessage(p0, colorUtils);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(final androidx.compose.foundation.text2.input.TextFieldState.NotifyImeListener r5, kotlin.coroutines.Continuation<?> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.compose.foundation.text2.input.internal.TransformedTextFieldState$collectImeNotifications$1
            if (r0 == 0) goto L14
            r0 = r6
            androidx.compose.foundation.text2.input.internal.TransformedTextFieldState$collectImeNotifications$1 r0 = (androidx.compose.foundation.text2.input.internal.TransformedTextFieldState$collectImeNotifications$1) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.IsEnabledMessageCompanion
            int r6 = r6 + r2
            r0.IsEnabledMessageCompanion = r6
            goto L19
        L14:
            androidx.compose.foundation.text2.input.internal.TransformedTextFieldState$collectImeNotifications$1 r0 = new androidx.compose.foundation.text2.input.internal.TransformedTextFieldState$collectImeNotifications$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.FlutterError
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessageCompanion
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 == r3) goto L2e
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2e:
            java.lang.Object r5 = r0.ColorUtilsCompanion
            androidx.compose.foundation.text2.input.TextFieldState$NotifyImeListener r5 = (androidx.compose.foundation.text2.input.TextFieldState.NotifyImeListener) r5
            java.lang.Object r5 = r0.IsEnabledMessage
            androidx.compose.foundation.text2.input.internal.TransformedTextFieldState r5 = (androidx.compose.foundation.text2.input.internal.TransformedTextFieldState) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L75
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.IsEnabledMessage = r4
            r0.ColorUtilsCompanion = r5
            r0.IsEnabledMessageCompanion = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            kotlinx.coroutines.CancellableContinuationImpl r6 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
            r6.<init>(r2, r3)
            r6.WakelockPlusApi()
            r2 = r6
            kotlinx.coroutines.CancellableContinuation r2 = (kotlinx.coroutines.CancellableContinuation) r2
            androidx.compose.foundation.text2.input.TextFieldState r3 = r4.IsEnabledMessageCompanion
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text2.input.TextFieldState$NotifyImeListener> r3 = r3.ColorUtilsCompanion
            r3.FlutterError(r5)
            androidx.compose.foundation.text2.input.internal.TransformedTextFieldState$collectImeNotifications$2$1 r3 = new androidx.compose.foundation.text2.input.internal.TransformedTextFieldState$collectImeNotifications$2$1
            r3.<init>()
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r2.FlutterError(r3)
            java.lang.Object r5 = r6.ToggleMessageCompanion()
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r6) goto L72
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L72:
            if (r5 != r1) goto L75
            return r1
        L75:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.TransformedTextFieldState.IsEnabledMessageCompanion(androidx.compose.foundation.text2.input.TextFieldState$NotifyImeListener, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TransformedTextFieldState)) {
            return false;
        }
        TransformedTextFieldState transformedTextFieldState = (TransformedTextFieldState) p0;
        if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, transformedTextFieldState.IsEnabledMessageCompanion)) {
            return Intrinsics.areEqual(this.IsEnabledMessage, transformedTextFieldState.IsEnabledMessage);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        CodepointTransformation codepointTransformation = this.IsEnabledMessage;
        return (iHashCode * 31) + (codepointTransformation != null ? codepointTransformation.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransformedTextFieldState(textFieldState=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", codepointTransformation=");
        sb.append(this.IsEnabledMessage);
        sb.append(", transformedText=");
        sb.append(this.FlutterError);
        sb.append(", text=\"");
        sb.append((Object) ColorUtils());
        sb.append("\")");
        return sb.toString();
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState$TransformedText;", "", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "p0", "Landroidx/compose/foundation/text2/input/internal/OffsetMappingCalculator;", "p1", "<init>", "(Landroidx/compose/foundation/text2/input/TextFieldCharSequence;Landroidx/compose/foundation/text2/input/internal/OffsetMappingCalculator;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Landroidx/compose/foundation/text2/input/internal/OffsetMappingCalculator;", "ColorUtils", "()Landroidx/compose/foundation/text2/input/internal/OffsetMappingCalculator;", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "()Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final /* data */ class TransformedText {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final TextFieldCharSequence ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final OffsetMappingCalculator ColorUtils;

        public TransformedText(TextFieldCharSequence textFieldCharSequence, OffsetMappingCalculator offsetMappingCalculator) {
            this.ColorUtilsCompanion = textFieldCharSequence;
            this.ColorUtils = offsetMappingCalculator;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TransformedText(ColorUtilsCompanion=");
            sb.append((Object) this.ColorUtilsCompanion);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (this.ColorUtilsCompanion.hashCode() * 31) + this.ColorUtils.hashCode();
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final TextFieldCharSequence getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final OffsetMappingCalculator getColorUtils() {
            return this.ColorUtils;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof TransformedText)) {
                return false;
            }
            TransformedText transformedText = (TransformedText) p0;
            return Intrinsics.areEqual(this.ColorUtilsCompanion, transformedText.ColorUtilsCompanion) && Intrinsics.areEqual(this.ColorUtils, transformedText.ColorUtils);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/TextRange;", "p0", "Landroidx/compose/foundation/text2/input/internal/OffsetMappingCalculator;", "p1", "IsEnabledMessageCompanion", "(JLandroidx/compose/foundation/text2/input/internal/OffsetMappingCalculator;)J"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        @JvmStatic
        private static long IsEnabledMessageCompanion(long p0, OffsetMappingCalculator p1) {
            long jIsEnabledMessageCompanion = p1.IsEnabledMessageCompanion(TextRange.Messages_gKt(p0), true);
            long jIsEnabledMessageCompanion2 = TextRange.ColorUtils(p0) ? jIsEnabledMessageCompanion : p1.IsEnabledMessageCompanion(TextRange.IsEnabledMessage(p0), true);
            int iMin = Math.min(TextRange.ToggleMessageCompanion(jIsEnabledMessageCompanion), TextRange.ToggleMessageCompanion(jIsEnabledMessageCompanion2));
            int iMax = Math.max(TextRange.ToggleMessage(jIsEnabledMessageCompanion), TextRange.ToggleMessage(jIsEnabledMessageCompanion2));
            if (TextRange.WakelockPlusApi(p0)) {
                return TextRangeKt.FlutterError(iMax, iMin);
            }
            return TextRangeKt.FlutterError(iMin, iMax);
        }

        public static final /* synthetic */ TransformedText ColorUtils(Companion companion, TextFieldCharSequence textFieldCharSequence, CodepointTransformation codepointTransformation) {
            OffsetMappingCalculator offsetMappingCalculator = new OffsetMappingCalculator();
            CharSequence charSequenceIsEnabledMessageCompanion = CodepointTransformationKt.IsEnabledMessageCompanion(textFieldCharSequence, codepointTransformation, offsetMappingCalculator);
            TextRange textRangeColorUtilsCompanion = null;
            if (charSequenceIsEnabledMessageCompanion == textFieldCharSequence) {
                return null;
            }
            long jIsEnabledMessageCompanion = IsEnabledMessageCompanion(textFieldCharSequence.getColorUtilsCompanion(), offsetMappingCalculator);
            TextRange isEnabledMessageCompanion = textFieldCharSequence.getIsEnabledMessageCompanion();
            if (isEnabledMessageCompanion != null) {
                long j = isEnabledMessageCompanion.Messages_gKt;
                Companion unused = TransformedTextFieldState.Companion;
                textRangeColorUtilsCompanion = TextRange.ColorUtilsCompanion(IsEnabledMessageCompanion(j, offsetMappingCalculator));
            }
            return new TransformedText(TextFieldCharSequenceKt.IsEnabledMessageCompanion(charSequenceIsEnabledMessageCompanion, jIsEnabledMessageCompanion, textRangeColorUtilsCompanion), offsetMappingCalculator);
        }

        public static final /* synthetic */ long IsEnabledMessage(long j, OffsetMappingCalculator offsetMappingCalculator) {
            long jIsEnabledMessageCompanion = offsetMappingCalculator.IsEnabledMessageCompanion(TextRange.Messages_gKt(j), false);
            long jIsEnabledMessageCompanion2 = TextRange.ColorUtils(j) ? jIsEnabledMessageCompanion : offsetMappingCalculator.IsEnabledMessageCompanion(TextRange.IsEnabledMessage(j), false);
            int iMin = Math.min(TextRange.ToggleMessageCompanion(jIsEnabledMessageCompanion), TextRange.ToggleMessageCompanion(jIsEnabledMessageCompanion2));
            int iMax = Math.max(TextRange.ToggleMessage(jIsEnabledMessageCompanion), TextRange.ToggleMessage(jIsEnabledMessageCompanion2));
            if (TextRange.WakelockPlusApi(j)) {
                return TextRangeKt.FlutterError(iMax, iMin);
            }
            return TextRangeKt.FlutterError(iMin, iMax);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void FlutterError(long p0) {
        TextFieldState textFieldState = this.IsEnabledMessageCompanion;
        InputTransformation inputTransformation = this.ColorUtilsCompanion;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        TextFieldCharSequence textFieldCharSequenceFlutterError = textFieldState.FlutterError();
        textFieldState.IsEnabledMessage.getFlutterError().IsEnabledMessage.FlutterError();
        textFieldState.IsEnabledMessage.ColorUtilsCompanion(TextRange.Messages_gKt(p0), TextRange.IsEnabledMessage(p0));
        if (textFieldState.IsEnabledMessage.getFlutterError().IsEnabledMessage.ColorUtils == 0) {
            long colorUtilsCompanion = textFieldCharSequenceFlutterError.getColorUtilsCompanion();
            EditingBuffer editingBuffer = textFieldState.IsEnabledMessage;
            if (TextRange.ColorUtils(colorUtilsCompanion, TextRangeKt.FlutterError(editingBuffer.WakelockPlusApiCompanion, editingBuffer.Messages_gKt)) && Intrinsics.areEqual(textFieldCharSequenceFlutterError.getIsEnabledMessageCompanion(), textFieldState.IsEnabledMessage.IsEnabledMessage())) {
                return;
            }
        }
        TextFieldState.IsEnabledMessage(textFieldState, textFieldCharSequenceFlutterError, inputTransformation, true, textFieldEditUndoBehavior);
    }

    public final void IsEnabledMessage() {
        TextFieldState textFieldState = this.IsEnabledMessageCompanion;
        InputTransformation inputTransformation = this.ColorUtilsCompanion;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        TextFieldCharSequence textFieldCharSequenceFlutterError = textFieldState.FlutterError();
        textFieldState.IsEnabledMessage.getFlutterError().IsEnabledMessage.FlutterError();
        EditingBuffer editingBuffer = textFieldState.IsEnabledMessage;
        editingBuffer.ColorUtilsCompanion(TextRange.ToggleMessage(TextRangeKt.FlutterError(editingBuffer.WakelockPlusApiCompanion, editingBuffer.Messages_gKt)), TextRange.ToggleMessage(TextRangeKt.FlutterError(editingBuffer.WakelockPlusApiCompanion, editingBuffer.Messages_gKt)));
        if (textFieldState.IsEnabledMessage.getFlutterError().IsEnabledMessage.ColorUtils == 0) {
            long colorUtilsCompanion = textFieldCharSequenceFlutterError.getColorUtilsCompanion();
            EditingBuffer editingBuffer2 = textFieldState.IsEnabledMessage;
            if (TextRange.ColorUtils(colorUtilsCompanion, TextRangeKt.FlutterError(editingBuffer2.WakelockPlusApiCompanion, editingBuffer2.Messages_gKt)) && Intrinsics.areEqual(textFieldCharSequenceFlutterError.getIsEnabledMessageCompanion(), textFieldState.IsEnabledMessage.IsEnabledMessage())) {
                return;
            }
        }
        TextFieldState.IsEnabledMessage(textFieldState, textFieldCharSequenceFlutterError, inputTransformation, true, textFieldEditUndoBehavior);
    }
}
