package androidx.compose.ui.text.input;

import android.os.Build;
import android.view.inputmethod.InputConnection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/inputmethod/InputConnection;", "p0", "Lkotlin/Function0;", "", "p1", "Landroidx/compose/ui/text/input/NullableInputConnectionWrapper;", "IsEnabledMessageCompanion", "(Landroid/view/inputmethod/InputConnection;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/text/input/NullableInputConnectionWrapper;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NullableInputConnectionWrapper_androidKt {
    public static final NullableInputConnectionWrapper IsEnabledMessageCompanion(InputConnection inputConnection, Function0<Unit> function0) {
        if (Build.VERSION.SDK_INT >= 25) {
            return new NullableInputConnectionWrapperApi25(inputConnection, function0);
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return new NullableInputConnectionWrapperApi24(inputConnection, function0);
        }
        return new NullableInputConnectionWrapperApi21(inputConnection, function0);
    }
}
