package androidx.compose.ui.platform;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.text.input.NullableInputConnectionWrapper;
import androidx.compose.ui.text.input.NullableInputConnectionWrapper_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017"}, d2 = {"Landroidx/compose/ui/platform/InputMethodSession;", "", "Landroidx/compose/ui/platform/PlatformTextInputMethodRequest;", "p0", "Lkotlin/Function0;", "", "p1", "<init>", "(Landroidx/compose/ui/platform/PlatformTextInputMethodRequest;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/inputmethod/EditorInfo;", "Landroid/view/inputmethod/InputConnection;", "IsEnabledMessage", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "Landroidx/compose/ui/text/input/NullableInputConnectionWrapper;", "ColorUtils", "Landroidx/compose/ui/text/input/NullableInputConnectionWrapper;", "FlutterError", "", "Z", "ColorUtilsCompanion", "Ljava/lang/Object;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/ui/platform/PlatformTextInputMethodRequest;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class InputMethodSession {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    NullableInputConnectionWrapper FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PlatformTextInputMethodRequest ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    boolean ColorUtilsCompanion;
    final Object IsEnabledMessage = new Object();
    private final Function0<Unit> IsEnabledMessageCompanion;

    public InputMethodSession(PlatformTextInputMethodRequest platformTextInputMethodRequest, Function0<Unit> function0) {
        this.ColorUtils = platformTextInputMethodRequest;
        this.IsEnabledMessageCompanion = function0;
    }

    public final InputConnection IsEnabledMessage(EditorInfo p0) {
        synchronized (this.IsEnabledMessage) {
            if (this.ColorUtilsCompanion) {
                return null;
            }
            NullableInputConnectionWrapper nullableInputConnectionWrapper = this.FlutterError;
            if (nullableInputConnectionWrapper != null) {
                nullableInputConnectionWrapper.IsEnabledMessage();
            }
            NullableInputConnectionWrapper nullableInputConnectionWrapperIsEnabledMessageCompanion = NullableInputConnectionWrapper_androidKt.IsEnabledMessageCompanion(this.ColorUtils.ColorUtilsCompanion(p0), this.IsEnabledMessageCompanion);
            this.FlutterError = nullableInputConnectionWrapperIsEnabledMessageCompanion;
            return nullableInputConnectionWrapperIsEnabledMessageCompanion;
        }
    }
}
