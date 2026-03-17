package com.xpinc.soma.typography;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 ,2\u00020\u0001:\u0001,B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR'\u0010\u001f\u001a\u0013\u0012\t\u0012\u00070\u0011¢\u0006\u0002\b\u001c\u0012\u0004\u0012\u00020\u000e0\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001d\u001a\u0004\u0018\u00010 8CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0016\u0010!R*\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010)\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010("}, d2 = {"Lcom/xpinc/soma/typography/SomaBadgeNotification;", "Lcom/xpinc/soma/typography/SomaTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "text", "Landroid/widget/TextView$BufferType;", "type", "", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "Landroid/graphics/Canvas;", "p0", "onDraw", "(Landroid/graphics/Canvas;)V", "", "IsEnabledMessage", "(I)Z", "Landroid/graphics/Paint;", "IsEnabledMessageCompanion", "Landroid/graphics/Paint;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function1;", "FlutterError", "Landroid/graphics/drawable/Drawable;", "Lkotlin/Lazy;", "value", "badgeBackgroundColor", "I", "getBadgeBackgroundColor", "()I", "setBadgeBackgroundColor", "(I)V", "badgeTextColor", "getBadgeTextColor", "setBadgeTextColor", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class SomaBadgeNotification extends SomaTextView {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Function1<? super Canvas, Unit> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;
    private Paint IsEnabledMessageCompanion;
    private int badgeBackgroundColor;
    private int badgeTextColor;

    public /* synthetic */ SomaBadgeNotification(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaBadgeNotification(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.typography.SomaBadgeNotification$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaBadgeNotification.IsEnabledMessageCompanion(context);
            }
        });
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IMediaSession);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setBadgeBackgroundColor(typedArrayObtainStyledAttributes.getResourceId(R.styleable.IMediaControllerCallback_Parcel, R.color.ColorUtilsCompanion));
        setBadgeTextColor(typedArrayObtainStyledAttributes.getResourceId(R.styleable.IMediaSessionStub, R.color.FlutterError));
        typedArrayObtainStyledAttributes.recycle();
        setWidth(((int) getPaint().measureText(getText().toString())) + getPaddingLeft() + getPaddingRight());
    }

    public final void setBadgeTextColor(int i) {
        this.badgeTextColor = i;
        if (IsEnabledMessage(i)) {
            setTextColor(ContextCompat.getColor(getContext(), this.badgeTextColor));
        } else {
            setTextColor(this.badgeTextColor);
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        super.setText(text, type);
        this.FlutterError = getText().length() > 1 ? new SomaBadgeNotification$updateDrawLambda$2(this) : new SomaBadgeNotification$updateDrawLambda$1(this);
        setWidth(((int) getPaint().measureText(getText().toString())) + getPaddingLeft() + getPaddingRight());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Function1<? super Canvas, Unit> function1 = this.FlutterError;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            function1 = null;
        }
        function1.invoke(p0);
        super.onDraw(p0);
    }

    private final boolean IsEnabledMessage(int p0) {
        try {
            ResourcesCompat.FlutterError(getResources(), p0, null);
            return true;
        } catch (Resources.NotFoundException unused) {
            return false;
        }
    }

    public static /* synthetic */ Drawable IsEnabledMessageCompanion(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        return ResourcesCompat.ColorUtilsCompanion(context.getResources(), R.drawable.ColorUtilsCompanion, context.getTheme());
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(SomaBadgeNotification somaBadgeNotification, Canvas canvas) {
        int iMax = Math.max(somaBadgeNotification.getHeight(), somaBadgeNotification.getWidth());
        somaBadgeNotification.setHeight(iMax);
        somaBadgeNotification.setWidth(iMax);
        float f = iMax / 2;
        Paint paint = somaBadgeNotification.IsEnabledMessageCompanion;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            paint = null;
        }
        canvas.drawCircle(f, f, f, paint);
    }

    public static final /* synthetic */ Unit ColorUtilsCompanion(SomaBadgeNotification somaBadgeNotification, Canvas canvas) {
        Drawable drawableMutate;
        Drawable drawable = (Drawable) somaBadgeNotification.ColorUtilsCompanion.getValue();
        Paint paint = null;
        if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
            return null;
        }
        drawableMutate.setBounds(0, 0, somaBadgeNotification.getWidth(), somaBadgeNotification.getHeight());
        Paint paint2 = somaBadgeNotification.IsEnabledMessageCompanion;
        if (paint2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            paint = paint2;
        }
        drawableMutate.setTint(paint.getColor());
        drawableMutate.draw(canvas);
        return Unit.INSTANCE;
    }

    public final void setBadgeBackgroundColor(int i) {
        this.badgeBackgroundColor = i;
        Paint paint = new Paint();
        paint.setColor(IsEnabledMessage(this.badgeBackgroundColor) ? ContextCompat.getColor(getContext(), this.badgeBackgroundColor) : this.badgeBackgroundColor);
        paint.setFlags(1);
        this.IsEnabledMessageCompanion = paint;
        invalidate();
    }

    public final int getBadgeTextColor() {
        return this.badgeTextColor;
    }

    public final int getBadgeBackgroundColor() {
        return this.badgeBackgroundColor;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBadgeNotification(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBadgeNotification(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
