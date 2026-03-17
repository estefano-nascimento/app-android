package com.xpinc.soma.typography;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.xpinc.soma.utils.AttrExtensionKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R*\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR*\u0010!\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR*\u0010$\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR\u0016\u0010\f\u001a\u00020'8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0017\u0010,\u001a\u0004\u0018\u00010*8CX\u0083\u0084\u0002¢\u0006\u0006\n\u0004\b\f\u0010+R*\u0010.\u001a\u00020-2\u0006\u0010\u0017\u001a\u00020-8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b.\u00100\"\u0004\b1\u00102"}, d2 = {"Lcom/xpinc/soma/typography/SomaBadgeLabel;", "Lcom/xpinc/soma/typography/SomaTextView;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "", "text", "Landroid/widget/TextView$BufferType;", "type", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "value", "badgeBackgroundColor", "I", "getBadgeBackgroundColor", "()I", "setBadgeBackgroundColor", "(I)V", "badgeBackgroundColorHighlight", "getBadgeBackgroundColorHighlight", "setBadgeBackgroundColorHighlight", "badgeTextColor", "getBadgeTextColor", "setBadgeTextColor", "horizontalPadding", "getHorizontalPadding", "setHorizontalPadding", "Landroid/graphics/Paint;", "IsEnabledMessage", "Landroid/graphics/Paint;", "Landroid/graphics/drawable/Drawable;", "Lkotlin/Lazy;", "ColorUtilsCompanion", "", "isBadgeHighlight", "Z", "()Z", "setBadgeHighlight", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBadgeLabel extends SomaTextView {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Paint ColorUtils;
    private int badgeBackgroundColor;
    private int badgeBackgroundColorHighlight;
    private int badgeTextColor;
    private int horizontalPadding;
    private boolean isBadgeHighlight;

    public /* synthetic */ SomaBadgeLabel(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? R.style.IsEnabledMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaBadgeLabel(final Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = new Paint();
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.typography.SomaBadgeLabel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaBadgeLabel.ColorUtilsCompanion(context);
            }
        });
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallbackDefault, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setBadgeBackgroundColor(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.IMediaControllerCallbackStubProxy));
        setBadgeBackgroundColorHighlight(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.IMediaControllerCallbackStub));
        setBadgeTextColor(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.IMediaSessionStubProxy));
        setHorizontalPadding(AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.IMediaSessionDefault));
        typedArrayObtainStyledAttributes.recycle();
        setWidth(((int) getPaint().measureText(getText().toString())) + getPaddingLeft() + getPaddingRight());
    }

    public final void setBadgeBackgroundColor(int i) {
        this.badgeBackgroundColor = i;
        ColorUtils();
    }

    public final void setBadgeBackgroundColorHighlight(int i) {
        this.badgeBackgroundColorHighlight = i;
        ColorUtils();
    }

    public final void setBadgeTextColor(int i) {
        this.badgeTextColor = i;
        setTextColor(i);
    }

    public final void setHorizontalPadding(int i) {
        this.horizontalPadding = i;
        setPadding(i, 0, i, 0);
    }

    public final void setBadgeHighlight(boolean z) {
        this.isBadgeHighlight = z;
        ColorUtils();
    }

    private final void ColorUtils() {
        int i = this.isBadgeHighlight ? this.badgeBackgroundColorHighlight : this.badgeBackgroundColor;
        Paint paint = this.ColorUtils;
        paint.setColor(i);
        paint.setFlags(1);
        invalidate();
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence text, TextView.BufferType type) {
        super.setText(text, type);
        setWidth(((int) getPaint().measureText(getText().toString())) + getPaddingLeft() + getPaddingRight());
    }

    public static /* synthetic */ Drawable ColorUtilsCompanion(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        return ResourcesCompat.ColorUtilsCompanion(context.getResources(), R.drawable.ColorUtilsCompanion, context.getTheme());
    }

    @Override // android.widget.TextView, android.view.View
    protected final void onDraw(Canvas p0) {
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(p0, "");
        Drawable drawable = (Drawable) this.ColorUtilsCompanion.getValue();
        if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
            drawableMutate.setBounds(0, 0, getWidth(), getHeight());
            drawableMutate.setTint(this.ColorUtils.getColor());
            drawableMutate.draw(p0);
            Unit unit = Unit.INSTANCE;
        }
        super.onDraw(p0);
    }

    /* JADX INFO: renamed from: isBadgeHighlight, reason: from getter */
    public final boolean getIsBadgeHighlight() {
        return this.isBadgeHighlight;
    }

    public final int getHorizontalPadding() {
        return this.horizontalPadding;
    }

    public final int getBadgeTextColor() {
        return this.badgeTextColor;
    }

    public final int getBadgeBackgroundColorHighlight() {
        return this.badgeBackgroundColorHighlight;
    }

    public final int getBadgeBackgroundColor() {
        return this.badgeBackgroundColor;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBadgeLabel(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBadgeLabel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBadgeLabel(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
