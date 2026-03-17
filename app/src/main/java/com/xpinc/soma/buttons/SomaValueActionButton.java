package com.xpinc.soma.buttons;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.buttons.model.Action;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR.\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011"}, d2 = {"Lcom/xpinc/soma/buttons/SomaValueActionButton;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/xpinc/soma/buttons/model/Action;", "value", "action", "Lcom/xpinc/soma/buttons/model/Action;", "getAction", "()Lcom/xpinc/soma/buttons/model/Action;", "setAction", "(Lcom/xpinc/soma/buttons/model/Action;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaValueActionButton extends AppCompatTextView {
    private Action action;

    public /* synthetic */ SomaValueActionButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaValueActionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        setEnabled(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.RatingCompatStyle, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setBackgroundResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.IMediaControllerCallbackDefault, R.drawable.ColorUtilsCompanion));
        setTextColor(ContextCompat.getColorStateList(context, R.color.ColorUtilsCompanion));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaValueActionButton somaValueActionButton, Function2 function2, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaValueActionButton, "");
            Intrinsics.checkNotNullParameter(function2, "");
            ViewExtentionKt.IsEnabledMessage(somaValueActionButton);
            Action action = somaValueActionButton.action;
            if (action != null) {
                somaValueActionButton.performHapticFeedback(3);
                Intrinsics.checkNotNull(view);
                function2.invoke(action, view);
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setAction(Action action) {
        this.action = action;
        if (action != null) {
            setText(action.getLabel());
            if (action.getValue() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                setEnabled(false);
            }
        }
    }

    public final Action getAction() {
        return this.action;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaValueActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaValueActionButton(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
