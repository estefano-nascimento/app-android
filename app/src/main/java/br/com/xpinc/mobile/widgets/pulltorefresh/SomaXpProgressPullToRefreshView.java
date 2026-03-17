package br.com.xpinc.mobile.widgets.pulltorefresh;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.widgets.R;
import br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 -2\u00020\u0001:\u0001-B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0011\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R*\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0017@WX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR*\u0010 \u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u001f8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010&\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0017\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010\u001bR\u0014\u0010,\u001a\u00020)8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b*\u0010+"}, d2 = {"Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaXpProgressPullToRefreshView;", "Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaXpPullToRefreshView;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/view/ViewGroup;", "Landroid/view/View;", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Landroid/view/View;", "", "(II)V", "ColorUtils", "()V", "Lcom/xpinc/soma/progress/SomaProgressView;", "Lcom/xpinc/soma/progress/SomaProgressView;", "value", "pullToRefreshLineColor", "I", "getPullToRefreshLineColor", "()I", "setPullToRefreshLineColor", "(I)V", "pullToRefreshLineHeight", "getPullToRefreshLineHeight", "setPullToRefreshLineHeight", "", "pullToRefreshAutoStart", "Z", "getPullToRefreshAutoStart", "()Z", "setPullToRefreshAutoStart", "(Z)V", "pullToRefreshProgressSize", "getPullToRefreshProgressSize", "setPullToRefreshProgressSize", "Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaXpProgressPullToRefreshView$listener$1;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaXpProgressPullToRefreshView$listener$1;", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpProgressPullToRefreshView extends SomaXpPullToRefreshView {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private SomaProgressView ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SomaXpProgressPullToRefreshView$listener$1 FlutterError;
    private boolean pullToRefreshAutoStart;
    private int pullToRefreshLineColor;
    private int pullToRefreshLineHeight;
    private int pullToRefreshProgressSize;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpProgressPullToRefreshView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        attributeSet = (i3 & 2) != 0 ? null : attributeSet;
        if ((i3 & 4) != 0) {
            int i4 = Messages_gKt + 41;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
            i = 0;
        }
        if ((i3 & 8) != 0) {
            int i6 = FlutterError + 27;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
            i2 = R.style.ColorUtilsCompanion;
            int i8 = FlutterError + 111;
            Messages_gKt = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    public static final /* synthetic */ SomaProgressView ColorUtilsCompanion(SomaXpProgressPullToRefreshView somaXpProgressPullToRefreshView) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        SomaProgressView somaProgressView = somaXpProgressPullToRefreshView.ColorUtils;
        int i5 = i3 + 21;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return somaProgressView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v8, types: [br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpProgressPullToRefreshView$listener$1] */
    private SomaXpProgressPullToRefreshView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "");
        this.pullToRefreshLineColor = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ColorUtilsCompanion);
        this.pullToRefreshLineHeight = (int) ContextExtensionKt.ColorUtils(context, R.attr.ColorUtils);
        this.pullToRefreshProgressSize = (int) ExtentionsKt.FlutterError(context, R.dimen.FlutterError);
        ?? r1 = new SomaXpPullToRefreshView.OnRefreshListener() { // from class: br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpProgressPullToRefreshView$listener$1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView.OnRefreshListener
            public final void IsEnabledMessageCompanion() {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 95;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 10 / 0;
                    if (SomaXpProgressPullToRefreshView.ColorUtilsCompanion(this.IsEnabledMessageCompanion) == null) {
                        return;
                    }
                } else if (SomaXpProgressPullToRefreshView.ColorUtilsCompanion(this.IsEnabledMessageCompanion) == null) {
                    return;
                }
                int i6 = ColorUtilsCompanion + 35;
                FlutterError = i6 % 128;
                SomaProgressView somaProgressView = null;
                if (i6 % 2 != 0) {
                    SomaXpProgressPullToRefreshView.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                    somaProgressView.hashCode();
                    throw null;
                }
                SomaProgressView somaProgressViewColorUtilsCompanion = SomaXpProgressPullToRefreshView.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                if (somaProgressViewColorUtilsCompanion == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    somaProgressView = somaProgressViewColorUtilsCompanion;
                }
                somaProgressView.FlutterError();
                int i7 = ColorUtilsCompanion + 1;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
            }
        };
        this.FlutterError = r1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PlaybackStateCompatBuilder, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setPullToRefreshLineHeight((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompatRepeatMode, getPullToRefreshLineHeight()));
        setPullToRefreshLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver, getPullToRefreshLineColor()));
        setPullToRefreshAutoStart(typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlaybackStateCompatCustomActionBuilder, getPullToRefreshAutoStart()));
        setPullToRefreshProgressSize((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompatMediaKeyAction, ExtentionsKt.FlutterError(context, R.dimen.FlutterError)));
        typedArrayObtainStyledAttributes.recycle();
        SomaXpPullToRefreshView.FlutterError(-1308673843, 1308673843, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this, (SomaXpPullToRefreshView.OnRefreshListener) r1}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x001d  */
    @Override // br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setPullToRefreshLineColor(int r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            r4.pullToRefreshLineColor = r5
            com.xpinc.soma.progress.SomaProgressView r1 = r4.ColorUtils
            if (r1 == 0) goto L26
            int r2 = br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpProgressPullToRefreshView.Messages_gKt
            int r2 = r2 + 25
            int r3 = r2 % 128
            br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpProgressPullToRefreshView.FlutterError = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L1b
            r2 = 87
            int r2 = r2 / 0
            if (r1 != 0) goto L23
            goto L1d
        L1b:
            if (r1 != 0) goto L23
        L1d:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        L23:
            r1.setLineColor(r5)
        L26:
            int r5 = br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpProgressPullToRefreshView.FlutterError
            int r5 = r5 + 119
            int r1 = r5 % 128
            br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpProgressPullToRefreshView.Messages_gKt = r1
            int r5 = r5 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpProgressPullToRefreshView.setPullToRefreshLineColor(int):void");
    }

    @Override // br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView
    public final void setPullToRefreshLineHeight(int i) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 67;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.pullToRefreshLineHeight = i;
        SomaProgressView somaProgressView = this.ColorUtils;
        if (somaProgressView != null) {
            if (somaProgressView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = FlutterError + 113;
                Messages_gKt = i5 % 128;
                int i6 = i5 % 2;
                somaProgressView = null;
            }
            somaProgressView.setLineHeight(i);
        }
    }

    @Override // br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView
    public final void setPullToRefreshAutoStart(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 69;
        Messages_gKt = i3 % 128;
        SomaProgressView somaProgressView = null;
        if (i3 % 2 == 0) {
            this.pullToRefreshAutoStart = z;
            somaProgressView.hashCode();
            throw null;
        }
        this.pullToRefreshAutoStart = z;
        SomaProgressView somaProgressView2 = this.ColorUtils;
        if (somaProgressView2 != null) {
            int i4 = i2 + 45;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            if (somaProgressView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaProgressView = somaProgressView2;
            }
            somaProgressView.setAutoStart(z);
        }
        int i5 = Messages_gKt + 97;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView
    public final void setPullToRefreshProgressSize(int i) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt;
        int i4 = i3 + 55;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        this.pullToRefreshProgressSize = i;
        SomaProgressView somaProgressView = this.ColorUtils;
        if (somaProgressView != null) {
            int i6 = i3 + 115;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            if (somaProgressView == null) {
                int i8 = i3 + 1;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaProgressView = null;
            }
            somaProgressView.setLayoutParams(new ViewGroup.LayoutParams(i, i));
            int i10 = Messages_gKt + 19;
            FlutterError = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 2 / 5;
            }
        }
    }

    @Override // br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView
    public final View ColorUtilsCompanion(ViewGroup p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaProgressView somaProgressView = new SomaProgressView(context, null, 0, 0, 12, null);
        p0.removeAllViews();
        somaProgressView.setAutoStart(getPullToRefreshAutoStart());
        somaProgressView.setLineColor(getPullToRefreshLineColor());
        somaProgressView.setLineHeight(getPullToRefreshLineHeight());
        somaProgressView.setLayoutParams(new ViewGroup.LayoutParams(getPullToRefreshProgressSize(), getPullToRefreshProgressSize()));
        this.ColorUtils = somaProgressView;
        SomaProgressView somaProgressView2 = somaProgressView;
        p0.addView(somaProgressView2);
        int i2 = FlutterError + 43;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 67 / 0;
        }
        return somaProgressView2;
    }

    @Override // br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView
    public final void ColorUtilsCompanion(int p0, int p1) {
        int i = 2 % 2;
        SomaProgressView somaProgressView = this.ColorUtils;
        SomaProgressView somaProgressView2 = null;
        if (somaProgressView == null) {
            int i2 = FlutterError + 17;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaProgressView2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaProgressView = null;
        }
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaProgressView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        float f = p0 / p1;
        SomaProgressView somaProgressView3 = this.ColorUtils;
        if (somaProgressView3 == null) {
            int i3 = Messages_gKt + 63;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaProgressView2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            somaProgressView2 = somaProgressView3;
        }
        somaProgressView2.setProgressScaleX(f);
        int i4 = FlutterError + 73;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView
    public final void ColorUtils() {
        int i = 2 % 2;
        SomaProgressView somaProgressView = this.ColorUtils;
        SomaProgressView somaProgressView2 = null;
        if (somaProgressView == null) {
            int i2 = FlutterError + 85;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaProgressView = null;
        }
        ExtentionsKt.FlutterError(somaProgressView);
        SomaProgressView somaProgressView3 = this.ColorUtils;
        if (somaProgressView3 == null) {
            int i3 = Messages_gKt + 47;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = 91 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            somaProgressView3 = null;
        }
        somaProgressView3.IsEnabledMessage = true;
        SomaProgressView somaProgressView4 = this.ColorUtils;
        if (somaProgressView4 == null) {
            int i5 = FlutterError + 3;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            somaProgressView2 = somaProgressView4;
        }
        somaProgressView2.setProgressScaleX(0.0f);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaXpProgressPullToRefreshView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView
    public final int getPullToRefreshProgressSize() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 21;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.pullToRefreshProgressSize;
        int i6 = i2 + 7;
        Messages_gKt = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 82 / 0;
        }
        return i5;
    }

    @Override // br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView
    public final int getPullToRefreshLineHeight() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.pullToRefreshLineHeight;
        int i6 = i2 + 119;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView
    public final int getPullToRefreshLineColor() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.pullToRefreshLineColor;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView
    public final boolean getPullToRefreshAutoStart() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.pullToRefreshAutoStart;
        int i5 = i2 + 23;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpProgressPullToRefreshView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpProgressPullToRefreshView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpProgressPullToRefreshView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = IsEnabledMessage + 101;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
