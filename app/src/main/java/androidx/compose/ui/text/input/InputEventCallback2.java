package androidx.compose.ui.text.input;

import android.view.KeyEvent;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u000bH&ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u000eH&¢\u0006\u0004\b\f\u0010\u000fJ?\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H&¢\u0006\u0004\b\u0016\u0010\u0017ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/input/InputEventCallback2;", "", "Landroidx/compose/ui/text/input/RecordingInputConnection;", "p0", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/text/input/RecordingInputConnection;)V", "", "Landroidx/compose/ui/text/input/EditCommand;", "ColorUtils", "(Ljava/util/List;)V", "Landroidx/compose/ui/text/input/ImeAction;", "IsEnabledMessageCompanion", "(I)V", "Landroid/view/KeyEvent;", "(Landroid/view/KeyEvent;)V", "", "p1", "p2", "p3", "p4", "p5", "IsEnabledMessage", "(ZZZZZZ)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface InputEventCallback2 {
    void ColorUtils(List<? extends EditCommand> p0);

    void ColorUtilsCompanion(RecordingInputConnection p0);

    void IsEnabledMessage(boolean p0, boolean p1, boolean p2, boolean p3, boolean p4, boolean p5);

    void IsEnabledMessageCompanion(int p0);

    void IsEnabledMessageCompanion(KeyEvent p0);
}
