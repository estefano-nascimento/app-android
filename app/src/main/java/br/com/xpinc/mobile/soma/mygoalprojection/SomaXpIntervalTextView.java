package br.com.xpinc.mobile.soma.mygoalprojection;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.mygoalprojection.databinding.ViewSomaXpIntervalTextViewBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0016\u0010\u000e\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R*\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0010\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR*\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR*\u0010\"\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0010\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001bR*\u0010%\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0010\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR*\u0010)\u001a\u00020(2\u0006\u0010\u0016\u001a\u00020(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010."}, d2 = {"Lbr/com/xpinc/mobile/soma/mygoalprojection/SomaXpIntervalTextView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessage", "(Landroid/util/AttributeSet;)V", "ColorUtilsCompanion", "()V", "I", "IsEnabledMessageCompanion", "FlutterError", "ColorUtils", "Lbr/com/xpinc/mobile/soma/mygoalprojection/databinding/ViewSomaXpIntervalTextViewBinding;", "Lbr/com/xpinc/mobile/soma/mygoalprojection/databinding/ViewSomaXpIntervalTextViewBinding;", "value", "textBackgroundColor", "getTextBackgroundColor", "()I", "setTextBackgroundColor", "(I)V", "textColor", "getTextColor", "setTextColor", "textSize", "getTextSize", "setTextSize", "paddingHorizontal", "getPaddingHorizontal", "setPaddingHorizontal", "paddingVertical", "getPaddingVertical", "setPaddingVertical", "", "text", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpIntervalTextView extends ConstraintLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ViewSomaXpIntervalTextViewBinding ColorUtilsCompanion;
    private int paddingHorizontal;
    private int paddingVertical;
    private String text;
    private int textBackgroundColor;
    private int textColor;
    private int textSize;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpIntervalTextView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ColorUtils + 35;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = R.attr.IsEnabledMessage;
            int i5 = ColorUtils + 23;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            int i8 = ColorUtilsCompanion + 117;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            i2 = R.style.FlutterError;
            int i10 = ColorUtilsCompanion + 1;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            int i12 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpIntervalTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = i;
        this.ColorUtils = i2;
        this.textBackgroundColor = ExtentionsKt.FlutterError(context, android.R.color.transparent);
        this.textColor = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.FlutterError);
        this.textSize = (int) ContextExtensionKt.ColorUtils(context, R.attr.Messages_gKt);
        this.paddingHorizontal = (int) ContextExtensionKt.ColorUtils(context, R.attr.WakelockPlusApiCompanion);
        this.paddingVertical = (int) ContextExtensionKt.ColorUtils(context, R.attr.ToggleMessage);
        this.text = ExtentionsKt.FlutterError(context);
        ColorUtilsCompanion();
        IsEnabledMessage(attributeSet);
    }

    public final void setTextBackgroundColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 43;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        this.textBackgroundColor = i;
        ViewSomaXpIntervalTextViewBinding viewSomaXpIntervalTextViewBinding = this.ColorUtilsCompanion;
        if (viewSomaXpIntervalTextViewBinding == null) {
            int i6 = i3 + 47;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            viewSomaXpIntervalTextViewBinding = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i7 == 0) {
                throw null;
            }
        }
        viewSomaXpIntervalTextViewBinding.IsEnabledMessage.setBackgroundColor(this.textBackgroundColor);
    }

    public final void setTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.textColor = i;
        ViewSomaXpIntervalTextViewBinding viewSomaXpIntervalTextViewBinding = this.ColorUtilsCompanion;
        Object obj = null;
        if (viewSomaXpIntervalTextViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpIntervalTextViewBinding = null;
        }
        viewSomaXpIntervalTextViewBinding.IsEnabledMessage.setTextColor(this.textColor);
        int i5 = ColorUtilsCompanion + 115;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setTextSize(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 45;
        ColorUtilsCompanion = i3 % 128;
        ViewSomaXpIntervalTextViewBinding viewSomaXpIntervalTextViewBinding = null;
        if (i3 % 2 == 0) {
            this.textSize = i;
            throw null;
        }
        this.textSize = i;
        ViewSomaXpIntervalTextViewBinding viewSomaXpIntervalTextViewBinding2 = this.ColorUtilsCompanion;
        if (viewSomaXpIntervalTextViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            viewSomaXpIntervalTextViewBinding = viewSomaXpIntervalTextViewBinding2;
        }
        viewSomaXpIntervalTextViewBinding.IsEnabledMessage.setTextSize(0, this.textSize);
        int i4 = ColorUtilsCompanion + 1;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setPaddingHorizontal(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        this.paddingHorizontal = i;
        ViewSomaXpIntervalTextViewBinding viewSomaXpIntervalTextViewBinding = this.ColorUtilsCompanion;
        if (viewSomaXpIntervalTextViewBinding == null) {
            int i6 = i3 + 77;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewSomaXpIntervalTextViewBinding = null;
        }
        SomaTextView somaTextView = viewSomaXpIntervalTextViewBinding.IsEnabledMessage;
        int i8 = this.paddingVertical;
        somaTextView.setPadding(i, i8, i, i8);
    }

    public final void setPaddingVertical(int i) {
        int i2 = 2 % 2;
        this.paddingVertical = i;
        ViewSomaXpIntervalTextViewBinding viewSomaXpIntervalTextViewBinding = this.ColorUtilsCompanion;
        if (viewSomaXpIntervalTextViewBinding == null) {
            int i3 = ColorUtils + 91;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            Object obj = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i4 == 0) {
                obj.hashCode();
                throw null;
            }
            viewSomaXpIntervalTextViewBinding = null;
        }
        SomaTextView somaTextView = viewSomaXpIntervalTextViewBinding.IsEnabledMessage;
        int i5 = this.paddingHorizontal;
        somaTextView.setPadding(i5, i, i5, i);
        int i6 = ColorUtilsCompanion + 7;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setText(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        ColorUtilsCompanion = i2 % 128;
        ViewSomaXpIntervalTextViewBinding viewSomaXpIntervalTextViewBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.text = str;
            viewSomaXpIntervalTextViewBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        this.text = str;
        ViewSomaXpIntervalTextViewBinding viewSomaXpIntervalTextViewBinding2 = this.ColorUtilsCompanion;
        if (viewSomaXpIntervalTextViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = ColorUtilsCompanion + 73;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        } else {
            viewSomaXpIntervalTextViewBinding = viewSomaXpIntervalTextViewBinding2;
        }
        viewSomaXpIntervalTextViewBinding.IsEnabledMessage.setText(str);
        int i5 = ColorUtils + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 95 / 0;
        }
    }

    private final void IsEnabledMessage(AttributeSet p0) {
        int i = 2 % 2;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.IResultReceiver, this.IsEnabledMessageCompanion, this.ColorUtils);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatRepeatMode);
        if (string != null) {
            int i2 = ColorUtilsCompanion + 73;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            setText(string);
            int i4 = ColorUtilsCompanion + 83;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        setTextBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatShuffleMode, this.textBackgroundColor));
        setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver2, this.textColor));
        setTextSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.PlaybackStateCompatMediaKeyAction, this.textSize));
        int i6 = R.styleable.IResultReceiverDefault;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        setPaddingVertical((int) typedArrayObtainStyledAttributes.getDimension(i6, ContextExtensionKt.ColorUtils(context, R.attr.ToggleMessage)));
        int i7 = R.styleable.PlaybackStateCompatState;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        setPaddingHorizontal((int) typedArrayObtainStyledAttributes.getDimension(i7, ContextExtensionKt.ColorUtils(context2, R.attr.WakelockPlusApiCompanion)));
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            this.ColorUtilsCompanion = ViewSomaXpIntervalTextViewBinding.ColorUtils(br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(context), this);
        } else {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            this.ColorUtilsCompanion = ViewSomaXpIntervalTextViewBinding.ColorUtils(br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(context2), this);
            int i3 = 59 / 0;
        }
    }

    public final int getTextSize() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.textSize;
        int i6 = i2 + 3;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getTextColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.textColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getTextBackgroundColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.textBackgroundColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.text;
        }
        throw null;
    }

    public final int getPaddingVertical() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.paddingVertical;
        int i6 = i3 + 5;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getPaddingHorizontal() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 81;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.paddingHorizontal;
        int i6 = i2 + 89;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpIntervalTextView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpIntervalTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpIntervalTextView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
