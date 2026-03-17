package androidx.compose.foundation.text;

import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text/DeadKeyCombiner;", "", "<init>", "()V", "Landroidx/compose/ui/input/key/KeyEvent;", "p0", "", "ColorUtilsCompanion", "(Landroid/view/KeyEvent;)Ljava/lang/Integer;", "IsEnabledMessageCompanion", "Ljava/lang/Integer;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DeadKeyCombiner {
    private Integer IsEnabledMessageCompanion;

    public final Integer ColorUtilsCompanion(KeyEvent p0) {
        int iFlutterError = KeyEvent_androidKt.FlutterError(p0);
        if ((Integer.MIN_VALUE & iFlutterError) != 0) {
            this.IsEnabledMessageCompanion = Integer.valueOf(iFlutterError & Integer.MAX_VALUE);
            return null;
        }
        Integer num = this.IsEnabledMessageCompanion;
        if (num != null) {
            this.IsEnabledMessageCompanion = null;
            Integer numValueOf = Integer.valueOf(KeyCharacterMap.getDeadChar(num.intValue(), iFlutterError));
            Integer num2 = numValueOf.intValue() != 0 ? numValueOf : null;
            return num2 == null ? Integer.valueOf(iFlutterError) : num2;
        }
        return Integer.valueOf(iFlutterError);
    }
}
