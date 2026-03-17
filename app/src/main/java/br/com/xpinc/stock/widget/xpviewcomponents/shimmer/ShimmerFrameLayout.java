package br.com.xpinc.stock.widget.xpviewcomponents.shimmer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl_Factory;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0018J7\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u0018J\u000f\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010\u0018J\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020$H\u0014¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0017\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010(R\u0014\u0010\u0011\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001e\u0010-\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00198\u0006@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010,"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/ShimmerFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p0", "p1", "", "FlutterError", "Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer;)Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/ShimmerFrameLayout;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/ShimmerDrawable$EndListener;", "endListener", "setShimmerEndListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/ShimmerDrawable$EndListener;)V", "IsEnabledMessage", "()V", "", "p2", "p3", "p4", "onLayout", "(ZIIII)V", "onAttachedToWindow", "onDetachedFromWindow", "Landroid/graphics/Canvas;", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/drawable/Drawable;", "verifyDrawable", "(Landroid/graphics/drawable/Drawable;)Z", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/ShimmerDrawable;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/ShimmerDrawable;", "Z", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShimmerFrameLayout extends FrameLayout {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ShimmerDrawable IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Paint IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public boolean ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimmerFrameLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = new Paint();
        this.IsEnabledMessageCompanion = new ShimmerDrawable();
        this.ColorUtils = true;
        FlutterError(context, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.IsEnabledMessage = new Paint();
        this.IsEnabledMessageCompanion = new ShimmerDrawable();
        this.ColorUtils = true;
        FlutterError(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.IsEnabledMessage = new Paint();
        this.IsEnabledMessageCompanion = new ShimmerDrawable();
        this.ColorUtils = true;
        FlutterError(context, attributeSet);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
    
        r5 = r5.obtainStyledAttributes(r6, br.com.xpinc.stock.widget.R.styleable._init_lambda5, 0, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        if (r5.hasValue(br.com.xpinc.stock.widget.R.styleable.addObserverForBackInvokerlambda7) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        if (r5.getBoolean(br.com.xpinc.stock.widget.R.styleable.addObserverForBackInvokerlambda7, false) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        r6 = new br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.ColorHighlightBuilder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        r6 = new br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.AlphaHighlightBuilder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
    
        IsEnabledMessageCompanion(r6.IsEnabledMessageCompanion(r5).FlutterError());
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
    
        r5.recycle();
        r5 = br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout.ColorUtils + 55;
        br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout.IsEnabledMessageCompanion = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0079, code lost:
    
        if ((r5 % 2) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007e, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
    
        r5.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0082, code lost:
    
        throw r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001b, code lost:
    
        if (r6 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r6 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
    
        IsEnabledMessageCompanion(new br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.AlphaHighlightBuilder().FlutterError());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout.IsEnabledMessageCompanion
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L1e
            r1 = 1
            r4.setWillNotDraw(r1)
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable r1 = r4.IsEnabledMessageCompanion
            r3 = r4
            android.graphics.drawable.Drawable$Callback r3 = (android.graphics.drawable.Drawable.Callback) r3
            r1.setCallback(r3)
            if (r6 != 0) goto L38
            goto L2b
        L1e:
            r4.setWillNotDraw(r2)
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable r1 = r4.IsEnabledMessageCompanion
            r3 = r4
            android.graphics.drawable.Drawable$Callback r3 = (android.graphics.drawable.Drawable.Callback) r3
            r1.setCallback(r3)
            if (r6 != 0) goto L38
        L2b:
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer$AlphaHighlightBuilder r5 = new br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer$AlphaHighlightBuilder
            r5.<init>()
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer r5 = r5.FlutterError()
            r4.IsEnabledMessageCompanion(r5)
            return
        L38:
            int[] r1 = br.com.xpinc.stock.widget.R.styleable._init_lambda5
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r1, r2, r2)
            java.lang.String r6 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            int r6 = br.com.xpinc.stock.widget.R.styleable.addObserverForBackInvokerlambda7     // Catch: java.lang.Throwable -> L7e
            boolean r6 = r5.hasValue(r6)     // Catch: java.lang.Throwable -> L7e
            if (r6 == 0) goto L5b
            int r6 = br.com.xpinc.stock.widget.R.styleable.addObserverForBackInvokerlambda7     // Catch: java.lang.Throwable -> L7e
            boolean r6 = r5.getBoolean(r6, r2)     // Catch: java.lang.Throwable -> L7e
            if (r6 == 0) goto L5b
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer$ColorHighlightBuilder r6 = new br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer$ColorHighlightBuilder     // Catch: java.lang.Throwable -> L7e
            r6.<init>()     // Catch: java.lang.Throwable -> L7e
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer$Builder r6 = (br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.Builder) r6     // Catch: java.lang.Throwable -> L7e
            goto L62
        L5b:
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer$AlphaHighlightBuilder r6 = new br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer$AlphaHighlightBuilder     // Catch: java.lang.Throwable -> L7e
            r6.<init>()     // Catch: java.lang.Throwable -> L7e
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer$Builder r6 = (br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.Builder) r6     // Catch: java.lang.Throwable -> L7e
        L62:
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer$Builder r6 = r6.IsEnabledMessageCompanion(r5)     // Catch: java.lang.Throwable -> L7e
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer r6 = r6.FlutterError()     // Catch: java.lang.Throwable -> L7e
            r4.IsEnabledMessageCompanion(r6)     // Catch: java.lang.Throwable -> L7e
            r5.recycle()
            int r5 = br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout.ColorUtils
            int r5 = r5 + 55
            int r6 = r5 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout.IsEnabledMessageCompanion = r6
            int r5 = r5 % r0
            if (r5 == 0) goto L7c
            return
        L7c:
            r5 = 0
            throw r5
        L7e:
            r6 = move-exception
            r5.recycle()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout.FlutterError(android.content.Context, android.util.AttributeSet):void");
    }

    public final ShimmerFrameLayout IsEnabledMessageCompanion(Shimmer p0) {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.FlutterError(p0);
        if (p0 == null || !p0.IsEnabledMessage()) {
            setLayerType(0, null);
        } else {
            int i2 = ColorUtils + 1;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            setLayerType(2, this.IsEnabledMessage);
        }
        int i4 = IsEnabledMessageCompanion + 93;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return this;
        }
        throw null;
    }

    public final void setShimmerEndListener(ShimmerDrawable.EndListener endListener) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(endListener, "");
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(endListener);
        } else {
            Intrinsics.checkNotNullParameter(endListener, "");
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(endListener);
            int i3 = 39 / 0;
        }
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        int i4 = ColorUtils + 51;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 58 / 0;
        }
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 103;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            super.onLayout(p0, p1, p2, p3, p4);
            this.IsEnabledMessageCompanion.setBounds(0, 1, getWidth(), getHeight());
        } else {
            super.onLayout(p0, p1, p2, p3, p4);
            this.IsEnabledMessageCompanion.setBounds(0, 0, getWidth(), getHeight());
        }
        int i3 = ColorUtils + 99;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            super.onAttachedToWindow();
            Object[] objArr = {this.IsEnabledMessageCompanion};
            ShimmerDrawable.FlutterError(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1930429557, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), objArr, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1930429558);
            int i3 = 90 / 0;
            return;
        }
        super.onAttachedToWindow();
        Object[] objArr2 = {this.IsEnabledMessageCompanion};
        ShimmerDrawable.FlutterError(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1930429557, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), objArr2, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1930429558);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            super.onDetachedFromWindow();
            IsEnabledMessageCompanion();
        } else {
            super.onDetachedFromWindow();
            IsEnabledMessageCompanion();
            throw null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.dispatchDraw(p0);
        if (this.ColorUtils) {
            int i4 = ColorUtils + 51;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            this.IsEnabledMessageCompanion.draw(p0);
            int i6 = ColorUtils + 15;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    @Override // android.view.View
    protected final boolean verifyDrawable(Drawable p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.verifyDrawable(p0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (super.verifyDrawable(p0) || p0 == this.IsEnabledMessageCompanion) {
            return true;
        }
        int i3 = IsEnabledMessageCompanion + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }
}
