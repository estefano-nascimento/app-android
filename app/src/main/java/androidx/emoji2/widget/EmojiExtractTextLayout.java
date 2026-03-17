package androidx.emoji2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.inputmethodservice.InputMethodService;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes6.dex */
public class EmojiExtractTextLayout extends LinearLayout {
    private ExtractButtonCompat ColorUtils;
    private ViewGroup ColorUtilsCompanion;
    private EmojiExtractEditText FlutterError;
    private boolean IsEnabledMessage;

    public EmojiExtractTextLayout(Context context) {
        super(context);
        IsEnabledMessageCompanion(context, null, 0);
    }

    public EmojiExtractTextLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        IsEnabledMessageCompanion(context, attributeSet, 0);
    }

    public EmojiExtractTextLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        IsEnabledMessageCompanion(context, attributeSet, i);
    }

    private void IsEnabledMessageCompanion(Context context, AttributeSet attributeSet, int i) {
        if (this.IsEnabledMessage) {
            return;
        }
        this.IsEnabledMessage = true;
        setOrientation(0);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ColorUtils, (ViewGroup) this, true);
        this.ColorUtilsCompanion = (ViewGroup) viewInflate.findViewById(R.id.FlutterError);
        this.ColorUtils = (ExtractButtonCompat) viewInflate.findViewById(R.id.IsEnabledMessage);
        this.FlutterError = (EmojiExtractEditText) viewInflate.findViewById(android.R.id.inputExtractEditText);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ColorUtilsCompanion, i, 0);
            ViewCompat.IsEnabledMessage(this, context, R.styleable.ColorUtilsCompanion, attributeSet, typedArrayObtainStyledAttributes, i, 0);
            this.FlutterError.setEmojiReplaceStrategy(typedArrayObtainStyledAttributes.getInteger(R.styleable.ColorUtils, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setEmojiReplaceStrategy(int i) {
        this.FlutterError.setEmojiReplaceStrategy(i);
    }

    static final class ButtonOnclickListener implements View.OnClickListener {
        private final InputMethodService FlutterError;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                EditorInfo currentInputEditorInfo = this.FlutterError.getCurrentInputEditorInfo();
                InputConnection currentInputConnection = this.FlutterError.getCurrentInputConnection();
                if (currentInputEditorInfo != null && currentInputConnection != null) {
                    if (currentInputEditorInfo.actionId != 0) {
                        currentInputConnection.performEditorAction(currentInputEditorInfo.actionId);
                    } else if ((currentInputEditorInfo.imeOptions & 255) != 1) {
                        currentInputConnection.performEditorAction(currentInputEditorInfo.imeOptions & 255);
                    }
                }
            } finally {
                Callback.onClick_exit();
            }
        }
    }
}
