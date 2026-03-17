package br.com.xpinc.mobile.soma.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0011\u001a\u00020\u000e8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u000f\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/soma/textfield/SomaXpContactInfosListView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "", "ColorUtilsCompanion", "Lkotlin/Lazy;", "FlutterError", "()F", "contactInfoDividerHeight", "I", "getContactInfoDividerHeight", "()I", "setContactInfoDividerHeight", "(I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpContactInfosListView extends LinearLayout {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError;
    private int contactInfoDividerHeight;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpContactInfosListView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i5 = IsEnabledMessageCompanion;
            int i6 = i5 + 81;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 113;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 2 % 2;
            }
            i = 0;
        }
        this(context, attributeSet, i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpContactInfosListView(final Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.soma.textfield.SomaXpContactInfosListView$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 123;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Float fValueOf = Float.valueOf(SomaXpContactInfosListView.ColorUtilsCompanion(context));
                int i6 = IsEnabledMessageCompanion + 95;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return fValueOf;
            }
        });
        this.contactInfoDividerHeight = (int) FlutterError();
        this.ColorUtilsCompanion = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatToken1, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.contactInfoDividerHeight = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatResultReceiverWrapper, FlutterError());
        this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getInteger(R.styleable.MediaSessionCompatResultReceiverWrapper1, 1);
        typedArrayObtainStyledAttributes.recycle();
        ColorUtils();
    }

    private final float FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        float fFloatValue = ((Number) this.FlutterError.getValue()).floatValue();
        int i4 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return fFloatValue;
    }

    private static final float FlutterError(Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(context, "");
            return ContextExtensionKt.ColorUtils(context, R.attr.IsEnabledMessage);
        }
        Intrinsics.checkNotNullParameter(context, "");
        int i3 = 38 / 0;
        return ContextExtensionKt.ColorUtils(context, R.attr.IsEnabledMessage);
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        setOrientation(1);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setIntrinsicHeight(this.contactInfoDividerHeight);
        shapeDrawable.setAlpha(0);
        setDividerDrawable(shapeDrawable);
        setShowDividers(2);
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setContactInfoDividerHeight(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.contactInfoDividerHeight = i;
        if (i4 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getContactInfoDividerHeight() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.contactInfoDividerHeight;
        int i6 = i2 + 71;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpContactInfosListView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpContactInfosListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpContactInfosListView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ float ColorUtilsCompanion(Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(context);
        }
        FlutterError(context);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
