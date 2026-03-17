package com.xpinc.soma.retry;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.color.MaterialColors;
import com.xpinc.soma.error.R;
import com.xpinc.soma.error.databinding.SomaComponentErrorBinding;
import com.xpinc.soma.retry.TextPosition;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R.\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010!\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020 8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R.\u0010(\u001a\u0004\u0018\u00010'2\b\u0010\u0013\u001a\u0004\u0018\u00010'8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010.\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001b\u001a\u0004\b/\u0010\u001d\"\u0004\b0\u0010\u001fR6\u00103\u001a\b\u0012\u0004\u0012\u000202012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u000202018\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108"}, d2 = {"Lcom/xpinc/soma/retry/SomaComponentError;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/error/databinding/SomaComponentErrorBinding;", "binding", "Lcom/xpinc/soma/error/databinding/SomaComponentErrorBinding;", "getBinding", "()Lcom/xpinc/soma/error/databinding/SomaComponentErrorBinding;", "setBinding", "(Lcom/xpinc/soma/error/databinding/SomaComponentErrorBinding;)V", "", "value", "text", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "textColor", "I", "getTextColor", "()I", "setTextColor", "(I)V", "Lcom/xpinc/soma/retry/TextPosition;", "textPosition", "Lcom/xpinc/soma/retry/TextPosition;", "getTextPosition", "()Lcom/xpinc/soma/retry/TextPosition;", "setTextPosition", "(Lcom/xpinc/soma/retry/TextPosition;)V", "Landroid/graphics/drawable/Drawable;", "icon", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", TtmlNode.ATTR_TTS_COLOR, "getColor", "setColor", "Lkotlin/Function0;", "", "onRefreshClick", "Lkotlin/jvm/functions/Function0;", "getOnRefreshClick", "()Lkotlin/jvm/functions/Function0;", "setOnRefreshClick", "(Lkotlin/jvm/functions/Function0;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaComponentError extends LinearLayout {
    private SomaComponentErrorBinding binding;
    private int color;
    private Drawable icon;
    private Function0<Unit> onRefreshClick;
    private String text;
    private int textColor;
    private TextPosition textPosition;

    public /* synthetic */ SomaComponentError(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessageCompanion : i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaComponentError(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.text = "";
        this.textPosition = TextPosition.IsEnabledMessage;
        this.onRefreshClick = new Function0() { // from class: com.xpinc.soma.retry.SomaComponentError$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.binding = SomaComponentErrorBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setGravity(17);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallbackStubProxy, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setText(typedArrayObtainStyledAttributes.getString(R.styleable.IMediaControllerCallbackDefault));
        setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.RatingCompatStyle, ContextCompat.getColor(context, R.color.FlutterError)));
        TextPosition.Companion companion = TextPosition.INSTANCE;
        setTextPosition(TextPosition.Companion.ColorUtils(typedArrayObtainStyledAttributes.getInt(R.styleable.IMediaSession, TextPosition.IsEnabledMessage.ordinal())));
        setIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.IMediaControllerCallbackStub));
        setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallback, MaterialColors.getColor(this, R.attr.IsEnabledMessage)));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setText(String str) {
        this.text = str;
        String str2 = str;
        this.binding.IsEnabledMessageCompanion.setText(str2);
        setContentDescription(str2);
    }

    public final void setTextColor(int i) {
        this.textColor = i;
        this.binding.IsEnabledMessageCompanion.setTextColor(i);
    }

    public final void setTextPosition(TextPosition textPosition) {
        Intrinsics.checkNotNullParameter(textPosition, "");
        this.textPosition = textPosition;
        SomaTextView somaTextView = this.binding.IsEnabledMessageCompanion;
        int i = WhenMappings.$EnumSwitchMapping$0[this.textPosition.ordinal()];
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i2 = 4;
            }
        }
        somaTextView.setTextAlignment(i2);
    }

    public final void setIcon(Drawable drawable) {
        this.icon = drawable;
        if (drawable != null) {
            this.binding.IsEnabledMessage.setImageDrawable(drawable);
        }
    }

    public final void setColor(int i) {
        this.color = i;
        this.binding.IsEnabledMessage.setColorFilter(i);
    }

    public final void setOnRefreshClick(final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.onRefreshClick = function0;
        setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.retry.SomaComponentError$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaComponentError.IsEnabledMessage(function0, view);
            }
        });
    }

    public static /* synthetic */ void IsEnabledMessage(Function0 function0, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setBinding(SomaComponentErrorBinding somaComponentErrorBinding) {
        Intrinsics.checkNotNullParameter(somaComponentErrorBinding, "");
        this.binding = somaComponentErrorBinding;
    }

    public final TextPosition getTextPosition() {
        return this.textPosition;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final String getText() {
        return this.text;
    }

    public final Function0<Unit> getOnRefreshClick() {
        return this.onRefreshClick;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final int getColor() {
        return this.color;
    }

    public final SomaComponentErrorBinding getBinding() {
        return this.binding;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaComponentError(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TextPosition.values().length];
            try {
                iArr[TextPosition.IsEnabledMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextPosition.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextPosition.FlutterError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaComponentError(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaComponentError(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
