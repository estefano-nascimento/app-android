package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: loaded from: classes2.dex */
final class EmojiKeyListener implements KeyListener {
    private final KeyListener ColorUtilsCompanion;
    private final EmojiCompatHandleKeyDownHelper IsEnabledMessage;

    EmojiKeyListener(KeyListener keyListener) {
        this(keyListener, new EmojiCompatHandleKeyDownHelper());
    }

    private EmojiKeyListener(KeyListener keyListener, EmojiCompatHandleKeyDownHelper emojiCompatHandleKeyDownHelper) {
        this.ColorUtilsCompanion = keyListener;
        this.IsEnabledMessage = emojiCompatHandleKeyDownHelper;
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.ColorUtilsCompanion.getInputType();
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i, KeyEvent keyEvent) {
        return this.IsEnabledMessage.FlutterError(editable, i, keyEvent) || this.ColorUtilsCompanion.onKeyDown(view, editable, i, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i, KeyEvent keyEvent) {
        return this.ColorUtilsCompanion.onKeyUp(view, editable, i, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.ColorUtilsCompanion.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i) {
        this.ColorUtilsCompanion.clearMetaKeyState(view, editable, i);
    }

    public static class EmojiCompatHandleKeyDownHelper {
        public boolean FlutterError(Editable editable, int i, KeyEvent keyEvent) {
            return EmojiCompat.ColorUtilsCompanion(editable, i, keyEvent);
        }
    }
}
