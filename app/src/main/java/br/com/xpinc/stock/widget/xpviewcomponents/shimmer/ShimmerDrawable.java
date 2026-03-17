package br.com.xpinc.stock.widget.xpviewcomponents.shimmer;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl_Factory;
import br.com.xpinc.riskgenius.library.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0007\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u0007\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0003R\u0014\u0010\t\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010!R\u0014\u0010\u0007\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\u0014\u0010\u001e\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u001f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\n\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010)R$\u0010\u001d\u001a\u0004\u0018\u00010*8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010+\u001a\u0004\b\u0007\u0010,\"\u0004\b\n\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\n\u00101R\u0011\u0010%\u001a\u0002038G¢\u0006\u0006\u001a\u0004\b4\u00105"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/ShimmerDrawable;", "Landroid/graphics/drawable/Drawable;", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer;", "p0", "", "FlutterError", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer;)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Landroid/graphics/Rect;", "onBoundsChange", "(Landroid/graphics/Rect;)V", "Landroid/graphics/Canvas;", "draw", "(Landroid/graphics/Canvas;)V", "", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "", "p1", "p2", "(FFF)F", "Messages_gKt", "IsEnabledMessage", "ColorUtils", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/ShimmerDrawable$animatorEndListener$1;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/ShimmerDrawable$animatorEndListener$1;", "Landroid/graphics/Paint;", "ToggleMessageCompanion", "Landroid/graphics/Paint;", "Landroid/graphics/Rect;", "Landroid/graphics/Matrix;", "Landroid/graphics/Matrix;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/ShimmerDrawable$EndListener;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/ShimmerDrawable$EndListener;", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/ShimmerDrawable$EndListener;", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/ShimmerDrawable$EndListener;)V", "Landroid/animation/ValueAnimator;", "WakelockPlusApiCompanion", "Landroid/animation/ValueAnimator;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer;", "WakelockPlusApi", "", "ToggleMessage", "()Z", "EndListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShimmerDrawable extends Drawable {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private EndListener Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Rect ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Matrix IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public Shimmer WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Paint IsEnabledMessage;
    private ValueAnimator WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final ValueAnimator.AnimatorUpdateListener ColorUtilsCompanion = new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable$$ExternalSyntheticLambda0
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 51;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Object[] objArr = {this.ColorUtilsCompanion, valueAnimator};
                ShimmerDrawable.FlutterError(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1411674310, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), objArr, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1411674310);
                int i3 = 40 / 0;
            } else {
                Object[] objArr2 = {this.ColorUtilsCompanion, valueAnimator};
                ShimmerDrawable.FlutterError(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1411674310, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), objArr2, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1411674310);
            }
            int i4 = IsEnabledMessageCompanion + 123;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    };

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ShimmerDrawable$animatorEndListener$1 FlutterError = new Animator.AnimatorListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable$animatorEndListener$1
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 63;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object[] objArr = {this.IsEnabledMessageCompanion};
            int i4 = ColorUtils + 79;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 51;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object[] objArr = {this.IsEnabledMessageCompanion};
                int i3 = 17 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                Object[] objArr2 = {this.IsEnabledMessageCompanion};
            }
            int i4 = ColorUtilsCompanion + 25;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 109;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            int i4 = ColorUtilsCompanion + 93;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 99;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (i3 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = ColorUtils + 105;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    };

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/ShimmerDrawable$EndListener;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface EndListener {
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = (~(i7 | i8)) | i6;
        int i10 = i8 | i6;
        int i11 = (~((~i6) | i2)) | (~i10);
        int i12 = (~(i3 | i7 | i6)) | (~(i10 | i2));
        int i13 = i6 + i2 + i + (528639218 * i5) + ((-532493036) * i4);
        int i14 = i13 * i13;
        int i15 = ((i6 * 873666089) - 1460666368) + (873666089 * i2) + ((-875965520) * i9) + (437982760 * i11) + ((-437982760) * i12) + (435683328 * i) + (1819279360 * i5) + ((-1621098496) * i4) + (586088448 * i14);
        int i16 = (i6 * (-1573143961)) + 2078511484 + (i2 * (-1573143961)) + (i9 * 1872) + (i11 * (-936)) + (i12 * 936) + (i * (-1573143025)) + (i5 * 123045422) + (i4 * (-1548035028)) + (i14 * 1845559296);
        int i17 = i15 + (i16 * i16 * 1848705024);
        return i17 != 1 ? i17 != 2 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable$animatorEndListener$1] */
    public ShimmerDrawable() {
        Paint paint = new Paint();
        this.IsEnabledMessage = paint;
        this.ColorUtils = new Rect();
        this.IsEnabledMessageCompanion = new Matrix();
        paint.setAntiAlias(true);
    }

    private static final void IsEnabledMessage(ShimmerDrawable shimmerDrawable, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(shimmerDrawable, "");
            Intrinsics.checkNotNullParameter(valueAnimator, "");
            shimmerDrawable.invalidateSelf();
        } else {
            Intrinsics.checkNotNullParameter(shimmerDrawable, "");
            Intrinsics.checkNotNullParameter(valueAnimator, "");
            shimmerDrawable.invalidateSelf();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean ToggleMessage() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            android.animation.ValueAnimator r1 = r4.WakelockPlusApiCompanion
            if (r1 == 0) goto L1b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            boolean r1 = r1.isStarted()
            if (r1 == 0) goto L1b
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable.ToggleMessage
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable.WakelockPlusApi = r2
            int r1 = r1 % r0
            r1 = 1
            goto L1c
        L1b:
            r1 = 0
        L1c:
            int r2 = br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable.WakelockPlusApi
            int r2 = r2 + 25
            int r3 = r2 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable.ToggleMessage = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L28
            return r1
        L28:
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable.ToggleMessage():boolean");
    }

    public final void FlutterError(Shimmer p0) {
        PorterDuff.Mode mode;
        int i = 2 % 2;
        this.WakelockPlusApi = p0;
        if (p0 != null) {
            int i2 = ToggleMessage + 123;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNull(p0);
                p0.IsEnabledMessageCompanion();
                throw null;
            }
            Paint paint = this.IsEnabledMessage;
            Intrinsics.checkNotNull(p0);
            if (p0.IsEnabledMessageCompanion()) {
                mode = PorterDuff.Mode.DST_IN;
                int i3 = WakelockPlusApi + 119;
                ToggleMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 2 % 4;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
                int i5 = WakelockPlusApi + 3;
                ToggleMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 4 / 5;
                }
            }
            paint.setXfermode(new PorterDuffXfermode(mode));
        }
        ColorUtils();
        Messages_gKt();
        invalidateSelf();
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        if (this.WakelockPlusApiCompanion == null || ToggleMessage()) {
            return;
        }
        int i2 = WakelockPlusApi + 103;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        if (getCallback() != null) {
            ValueAnimator valueAnimator = this.WakelockPlusApiCompanion;
            Intrinsics.checkNotNull(valueAnimator);
            valueAnimator.start();
            int i4 = WakelockPlusApi + 123;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        if (this.WakelockPlusApiCompanion != null) {
            int i2 = ToggleMessage + 35;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            if (ToggleMessage()) {
                int i4 = WakelockPlusApi + 91;
                ToggleMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    ValueAnimator valueAnimator = this.WakelockPlusApiCompanion;
                    Intrinsics.checkNotNull(valueAnimator);
                    valueAnimator.cancel();
                    throw null;
                }
                ValueAnimator valueAnimator2 = this.WakelockPlusApiCompanion;
                Intrinsics.checkNotNull(valueAnimator2);
                valueAnimator2.cancel();
            }
        }
        int i5 = ToggleMessage + 109;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 97 / 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onBoundsChange(p0);
        this.ColorUtils.set(0, 0, p0.width(), p0.height());
        ColorUtils();
        int iIsEnabledMessage = DocumentFileRepositoryImpl_Factory.IsEnabledMessage();
        FlutterError(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1930429557, iIsEnabledMessage, new Object[]{this}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1930429558);
        int i4 = WakelockPlusApi + 61;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas p0) {
        float animatedFraction;
        float fFlutterError;
        float fFlutterError2;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.WakelockPlusApi == null || this.IsEnabledMessage.getShader() == null) {
            return;
        }
        int i2 = ToggleMessage + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNull(this.WakelockPlusApi);
        float fTan = (float) Math.tan(Math.toRadians(r1.CoroutineDebuggingKt()));
        float fHeight = this.ColorUtils.height() + (this.ColorUtils.width() * fTan);
        float fWidth = this.ColorUtils.width() + (fTan * this.ColorUtils.height());
        ValueAnimator valueAnimator = this.WakelockPlusApiCompanion;
        float f = 0.0f;
        if (valueAnimator != null) {
            Intrinsics.checkNotNull(valueAnimator);
            animatedFraction = valueAnimator.getAnimatedFraction();
        } else {
            animatedFraction = 0.0f;
        }
        Shimmer shimmer = this.WakelockPlusApi;
        Intrinsics.checkNotNull(shimmer);
        int iWakelockPlusApi = shimmer.WakelockPlusApi();
        if (iWakelockPlusApi == 0) {
            fFlutterError = FlutterError(-fWidth, fWidth, animatedFraction);
            int i4 = WakelockPlusApi + 51;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = ToggleMessage + 85;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            fFlutterError2 = 0.0f;
            f = fFlutterError;
        } else if (iWakelockPlusApi != 1) {
            int i8 = WakelockPlusApi + 51;
            int i9 = i8 % 128;
            ToggleMessage = i9;
            if (i8 % 2 == 0 ? iWakelockPlusApi == 2 : iWakelockPlusApi == 2) {
                fFlutterError = FlutterError(fWidth, -fWidth, animatedFraction);
                int i62 = ToggleMessage + 85;
                WakelockPlusApi = i62 % 128;
                int i72 = i62 % 2;
                fFlutterError2 = 0.0f;
                f = fFlutterError;
            } else {
                int i10 = i9 + 21;
                WakelockPlusApi = i10 % 128;
                if (i10 % 2 != 0 ? iWakelockPlusApi == 3 : iWakelockPlusApi == 5) {
                    fFlutterError2 = FlutterError(fHeight, -fHeight, animatedFraction);
                }
                fFlutterError = FlutterError(-fWidth, fWidth, animatedFraction);
                int i42 = WakelockPlusApi + 51;
                ToggleMessage = i42 % 128;
                int i52 = i42 % 2;
                int i622 = ToggleMessage + 85;
                WakelockPlusApi = i622 % 128;
                int i722 = i622 % 2;
                fFlutterError2 = 0.0f;
                f = fFlutterError;
            }
        } else {
            fFlutterError2 = FlutterError(-fHeight, fHeight, animatedFraction);
        }
        this.IsEnabledMessageCompanion.reset();
        Matrix matrix = this.IsEnabledMessageCompanion;
        Shimmer shimmer2 = this.WakelockPlusApi;
        Intrinsics.checkNotNull(shimmer2);
        matrix.setRotate(shimmer2.CoroutineDebuggingKt(), this.ColorUtils.width() / 2.0f, this.ColorUtils.height() / 2.0f);
        this.IsEnabledMessageCompanion.postTranslate(f, fFlutterError2);
        this.IsEnabledMessage.getShader().setLocalMatrix(this.IsEnabledMessageCompanion);
        p0.drawRect(this.ColorUtils, this.IsEnabledMessage);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 107;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        Shimmer shimmer = this.WakelockPlusApi;
        if (shimmer != null) {
            int i5 = i2 + 55;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.checkNotNull(shimmer);
            if (i6 == 0) {
                shimmer.IsEnabledMessage();
                throw null;
            }
            if (!shimmer.IsEnabledMessage()) {
                int i7 = ToggleMessage + 43;
                WakelockPlusApi = i7 % 128;
                int i8 = i7 % 2;
                Shimmer shimmer2 = this.WakelockPlusApi;
                Intrinsics.checkNotNull(shimmer2);
                if (shimmer2.IsEnabledMessageCompanion()) {
                }
            }
            return -3;
        }
        return -1;
    }

    private final void Messages_gKt() {
        boolean zIsStarted;
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 41;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this.WakelockPlusApi == null) {
            return;
        }
        ValueAnimator valueAnimator = this.WakelockPlusApiCompanion;
        if (valueAnimator != null) {
            int i5 = i2 + 105;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.checkNotNull(valueAnimator);
            zIsStarted = valueAnimator.isStarted();
            ValueAnimator valueAnimator2 = this.WakelockPlusApiCompanion;
            Intrinsics.checkNotNull(valueAnimator2);
            valueAnimator2.cancel();
            ValueAnimator valueAnimator3 = this.WakelockPlusApiCompanion;
            Intrinsics.checkNotNull(valueAnimator3);
            valueAnimator3.removeAllUpdateListeners();
            int i7 = ToggleMessage + 111;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
        } else {
            zIsStarted = false;
        }
        Shimmer shimmer = this.WakelockPlusApi;
        Intrinsics.checkNotNull(shimmer);
        long jLongValue = ((Long) Shimmer.IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{shimmer}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1456876226, -1456876226, R.drawable.ColorUtils())).longValue();
        Intrinsics.checkNotNull(this.WakelockPlusApi);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, (jLongValue / r3.FlutterError()) + 1.0f);
        this.WakelockPlusApiCompanion = valueAnimatorOfFloat;
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        Shimmer shimmer2 = this.WakelockPlusApi;
        Intrinsics.checkNotNull(shimmer2);
        valueAnimatorOfFloat.setRepeatMode(shimmer2.ICustomTabsCallbackDefault());
        ValueAnimator valueAnimator4 = this.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(valueAnimator4);
        Shimmer shimmer3 = this.WakelockPlusApi;
        Intrinsics.checkNotNull(shimmer3);
        valueAnimator4.setRepeatCount(shimmer3.ArtificialStackFrames());
        ValueAnimator valueAnimator5 = this.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(valueAnimator5);
        Shimmer shimmer4 = this.WakelockPlusApi;
        Intrinsics.checkNotNull(shimmer4);
        long jFlutterError = shimmer4.FlutterError();
        Shimmer shimmer5 = this.WakelockPlusApi;
        Intrinsics.checkNotNull(shimmer5);
        valueAnimator5.setDuration(jFlutterError + ((Long) Shimmer.IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{shimmer5}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1456876226, -1456876226, R.drawable.ColorUtils())).longValue());
        ValueAnimator valueAnimator6 = this.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(valueAnimator6);
        valueAnimator6.addUpdateListener(this.ColorUtilsCompanion);
        ValueAnimator valueAnimator7 = this.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(valueAnimator7);
        valueAnimator7.addListener(this.FlutterError);
        if (zIsStarted) {
            ValueAnimator valueAnimator8 = this.WakelockPlusApiCompanion;
            Intrinsics.checkNotNull(valueAnimator8);
            valueAnimator8.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r11) {
        /*
            r0 = 0
            r11 = r11[r0]
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable r11 = (br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable) r11
            r1 = 2
            int r2 = r1 % r1
            android.animation.ValueAnimator r2 = r11.WakelockPlusApiCompanion
            if (r2 == 0) goto L7b
            int r3 = br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable.WakelockPlusApi
            int r3 = r3 + 81
            int r4 = r3 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable.ToggleMessage = r4
            int r3 = r3 % r1
            if (r3 == 0) goto L24
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            boolean r2 = r2.isStarted()
            r3 = 89
            int r3 = r3 / r0
            if (r2 != 0) goto L7b
            goto L2d
        L24:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            boolean r2 = r2.isStarted()
            if (r2 != 0) goto L7b
        L2d:
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer r2 = r11.WakelockPlusApi
            if (r2 == 0) goto L7b
            int r3 = br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable.ToggleMessage
            int r3 = r3 + 81
            int r4 = r3 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable.WakelockPlusApi = r4
            int r3 = r3 % r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r3 = 1
            java.lang.Object[] r5 = new java.lang.Object[r3]
            r5[r0] = r2
            int r6 = br.com.xpinc.riskgenius.library.R.drawable.ColorUtils()
            int r10 = br.com.xpinc.riskgenius.library.R.drawable.ColorUtils()
            int r4 = br.com.xpinc.riskgenius.library.R.drawable.ColorUtils()
            int r7 = br.com.xpinc.riskgenius.library.R.drawable.ColorUtils()
            r9 = 712810406(0x2a7c9fa6, float:2.2437485E-13)
            r8 = -712810399(0xffffffffd5836061, float:-1.8056246E13)
            java.lang.Object r0 = br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.IsEnabledMessageCompanion(r4, r5, r6, r7, r8, r9, r10)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L7b
            android.graphics.drawable.Drawable$Callback r0 = r11.getCallback()
            if (r0 == 0) goto L7b
            android.animation.ValueAnimator r11 = r11.WakelockPlusApiCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            r11.start()
            int r11 = br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable.ToggleMessage
            int r11 = r11 + 119
            int r0 = r11 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable.WakelockPlusApi = r0
            int r11 = r11 % r1
        L7b:
            int r11 = br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable.ToggleMessage
            int r11 = r11 + 49
            int r0 = r11 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable.WakelockPlusApi = r0
            int r11 = r11 % r1
            r0 = 0
            if (r11 == 0) goto L88
            return r0
        L88:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006b A[PHI: r2 r3
      0x006b: PHI (r2v4 int) = (r2v3 int), (r2v15 int) binds: [B:15:0x0069, B:12:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x006b: PHI (r3v3 int) = (r3v2 int), (r3v8 int) binds: [B:15:0x0069, B:12:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0081 A[PHI: r2 r3
      0x0081: PHI (r2v14 int) = (r2v3 int), (r2v4 int), (r2v15 int) binds: [B:15:0x0069, B:17:0x0074, B:12:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x0081: PHI (r3v7 int) = (r3v2 int), (r3v3 int), (r3v8 int) binds: [B:15:0x0069, B:17:0x0074, B:12:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils() {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable.ColorUtils():void");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ShimmerDrawable shimmerDrawable = (ShimmerDrawable) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        EndListener endListener = shimmerDrawable.Messages_gKt;
        if (i4 == 0) {
            int i5 = 75 / 0;
        }
        int i6 = i3 + 89;
        ToggleMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return endListener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ShimmerDrawable shimmerDrawable = (ShimmerDrawable) objArr[0];
        ValueAnimator valueAnimator = (ValueAnimator) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(shimmerDrawable, valueAnimator);
        int i4 = WakelockPlusApi + 81;
        ToggleMessage = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion(EndListener endListener) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 125;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        this.Messages_gKt = endListener;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 81;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void IsEnabledMessage() {
        int iIsEnabledMessage = DocumentFileRepositoryImpl_Factory.IsEnabledMessage();
        FlutterError(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1930429557, iIsEnabledMessage, new Object[]{this}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1930429558);
    }

    public final EndListener FlutterError() {
        Object[] objArr = {this};
        return (EndListener) FlutterError(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1289275894, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), objArr, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1289275892);
    }

    private static float FlutterError(float p0, float p1, float p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 63;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        float f = p0 + ((p1 - p0) * p2);
        int i5 = i2 + 21;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(ShimmerDrawable shimmerDrawable, ValueAnimator valueAnimator) {
        int iIsEnabledMessage = DocumentFileRepositoryImpl_Factory.IsEnabledMessage();
        FlutterError(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1411674310, iIsEnabledMessage, new Object[]{shimmerDrawable, valueAnimator}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1411674310);
    }
}
