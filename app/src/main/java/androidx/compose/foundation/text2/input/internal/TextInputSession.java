package androidx.compose.foundation.text2.input.internal;

import android.view.KeyEvent;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\n\u001a\u00020\u00042\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0002\b\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\n\u001a\u00020\u000f8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0010ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextInputSession;", "", "Landroidx/compose/ui/text/input/ImeAction;", "p0", "", "ColorUtilsCompanion", "(I)V", "Lkotlin/Function1;", "Landroidx/compose/foundation/text2/input/internal/EditingBuffer;", "Lkotlin/ExtensionFunctionType;", "FlutterError", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/KeyEvent;", "IsEnabledMessage", "(Landroid/view/KeyEvent;)V", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "()Landroidx/compose/foundation/text2/input/TextFieldCharSequence;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface TextInputSession {
    void ColorUtilsCompanion(int p0);

    void FlutterError(Function1<? super EditingBuffer, Unit> p0);

    TextFieldCharSequence IsEnabledMessage();

    void IsEnabledMessage(KeyEvent p0);
}
