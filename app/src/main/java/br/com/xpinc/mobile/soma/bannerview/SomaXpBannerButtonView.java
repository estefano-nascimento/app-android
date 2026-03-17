package br.com.xpinc.mobile.soma.bannerview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerButtonBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R*\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR.\u0010\u001d\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR*\u0010 \u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR.\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u0016\u001a\u0004\u0018\u00010#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R.\u0010*\u001a\u0004\u0018\u00010#2\b\u0010\u0016\u001a\u0004\u0018\u00010#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R*\u0010-\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R*\u00103\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010.\u001a\u0004\b4\u00100\"\u0004\b5\u00102"}, d2 = {"Lbr/com/xpinc/mobile/soma/bannerview/SomaXpBannerButtonView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lkotlin/Function0;", "", "onClickListener", "setBannerOnClickListener", "(Lkotlin/jvm/functions/Function0;)V", "setBannerButtonOnClickListener", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpBannerButtonBinding;", "ColorUtils", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpBannerButtonBinding;", "ColorUtilsCompanion", "", "value", "text", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "title", "getTitle", "setTitle", "bannerText", "getBannerText", "setBannerText", "Landroid/graphics/drawable/Drawable;", "bannerBackground", "Landroid/graphics/drawable/Drawable;", "getBannerBackground", "()Landroid/graphics/drawable/Drawable;", "setBannerBackground", "(Landroid/graphics/drawable/Drawable;)V", "bannerIcon", "getBannerIcon", "setBannerIcon", "textColor", "I", "getTextColor", "()I", "setTextColor", "(I)V", "titleTextColor", "getTitleTextColor", "setTitleTextColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpBannerButtonView extends ConstraintLayout {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ViewSomaXpBannerButtonBinding ColorUtilsCompanion;
    private Drawable bannerBackground;
    private Drawable bannerIcon;
    private String bannerText;
    private String text;
    private int textColor;
    private String title;
    private int titleTextColor;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpBannerButtonView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = FlutterError + 105;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = R.attr.WakelockPlusApiCompanion;
            int i6 = IsEnabledMessage + 77;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 3 / 5;
            } else {
                int i8 = 2 % 2;
            }
        }
        if ((i3 & 8) != 0) {
            i2 = R.style.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i9 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpBannerButtonView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpBannerButtonBinding viewSomaXpBannerButtonBindingIsEnabledMessage = ViewSomaXpBannerButtonBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpBannerButtonBindingIsEnabledMessage, "");
        this.ColorUtilsCompanion = viewSomaXpBannerButtonBindingIsEnabledMessage;
        this.text = ExtentionsKt.FlutterError(context);
        this.bannerText = ExtentionsKt.FlutterError(context);
        this.bannerBackground = ContextCompat.getDrawable(context, R.drawable.ColorUtils);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.getFullyDrawnReporter, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.invalidateMenu);
        if (string != null) {
            setText(string);
            int i3 = IsEnabledMessage + 49;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.initializeViewTreeOwners);
        if (drawable != null) {
            setBannerIcon(drawable);
            int i6 = 2 % 2;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.onBackPressed);
        if (string2 != null) {
            int i7 = IsEnabledMessage + 65;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                setTitle(string2);
                throw null;
            }
            setTitle(string2);
            int i8 = IsEnabledMessage + 115;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
        }
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.getViewModelStore);
        if (string3 != null) {
            setBannerText(string3);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R.styleable.getLastCustomNonConfigurationInstance);
        if (drawable2 != null) {
            int i11 = IsEnabledMessage + 57;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
            setBannerBackground(drawable2);
        }
        setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.onActivityResult, 0));
        setTitleTextColor(typedArrayObtainStyledAttributes.getInt(R.styleable.onCreate, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setText(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.text = str;
        this.ColorUtilsCompanion.ColorUtils.setText(str);
        int i4 = IsEnabledMessage + 91;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (str == null) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion.setVisibility(8);
            int i5 = IsEnabledMessage + 25;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return;
        }
        int i7 = i3 + 97;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        this.title = str;
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setVisibility(0);
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setText(str);
    }

    public final void setBannerText(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.bannerText = str;
        this.ColorUtilsCompanion.ColorUtilsCompanion.setText(str);
        int i4 = FlutterError + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBannerBackground(Drawable drawable) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.bannerBackground = drawable;
            this.ColorUtilsCompanion.IsEnabledMessage.setBackground(drawable);
        } else {
            this.bannerBackground = drawable;
            this.ColorUtilsCompanion.IsEnabledMessage.setBackground(drawable);
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0012, code lost:
    
        if (r5 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0015, code lost:
    
        if (r5 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0017, code lost:
    
        r2 = r2 + 45;
        br.com.xpinc.mobile.soma.bannerview.SomaXpBannerButtonView.IsEnabledMessage = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x001e, code lost:
    
        if ((r2 % 2) != 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0020, code lost:
    
        r4.bannerIcon = r5;
        r0 = r4.ColorUtilsCompanion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0024, code lost:
    
        r0.FlutterError.setVisibility(0);
        r4.ColorUtilsCompanion.FlutterError.setImageDrawable(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0031, code lost:
    
        r4.bannerIcon = r5;
        r0 = r4.ColorUtilsCompanion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0036, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0037, code lost:
    
        r4.ColorUtilsCompanion.FlutterError.setVisibility(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0043, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setBannerIcon(android.graphics.drawable.Drawable r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.bannerview.SomaXpBannerButtonView.IsEnabledMessage
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.bannerview.SomaXpBannerButtonView.FlutterError = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 == 0) goto L15
            r1 = 89
            int r1 = r1 / r3
            if (r5 == 0) goto L37
            goto L17
        L15:
            if (r5 == 0) goto L37
        L17:
            int r2 = r2 + 45
            int r1 = r2 % 128
            br.com.xpinc.mobile.soma.bannerview.SomaXpBannerButtonView.IsEnabledMessage = r1
            int r2 = r2 % r0
            if (r2 != 0) goto L31
            r4.bannerIcon = r5
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerButtonBinding r0 = r4.ColorUtilsCompanion
        L24:
            android.widget.ImageView r0 = r0.FlutterError
            r0.setVisibility(r3)
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerButtonBinding r0 = r4.ColorUtilsCompanion
            android.widget.ImageView r0 = r0.FlutterError
            r0.setImageDrawable(r5)
            goto L36
        L31:
            r4.bannerIcon = r5
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerButtonBinding r0 = r4.ColorUtilsCompanion
            goto L24
        L36:
            return
        L37:
            r5 = r4
            br.com.xpinc.mobile.soma.bannerview.SomaXpBannerButtonView r5 = (br.com.xpinc.mobile.soma.bannerview.SomaXpBannerButtonView) r5
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerButtonBinding r5 = r4.ColorUtilsCompanion
            android.widget.ImageView r5 = r5.FlutterError
            r0 = 8
            r5.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.bannerview.SomaXpBannerButtonView.setBannerIcon(android.graphics.drawable.Drawable):void");
    }

    public final void setTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 81;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            this.textColor = i;
            this.ColorUtilsCompanion.ColorUtils.setTextColor(this.textColor);
        } else {
            this.textColor = i;
            this.ColorUtilsCompanion.ColorUtils.setTextColor(this.textColor);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setTitleTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.titleTextColor = i;
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setTextColor(this.titleTextColor);
        int i5 = FlutterError + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBannerOnClickListener(final Function0<Unit> onClickListener) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(onClickListener, "");
        this.ColorUtilsCompanion.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.bannerview.SomaXpBannerButtonView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 39;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SomaXpBannerButtonView.IsEnabledMessage(onClickListener, view);
                if (i4 != 0) {
                    throw null;
                }
            }
        });
        int i2 = IsEnabledMessage + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 44 / 0;
        }
    }

    private static final void ColorUtils(Function0 function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        int i4 = IsEnabledMessage + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setBannerButtonOnClickListener(final Function0<Unit> onClickListener) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(onClickListener, "");
        this.ColorUtilsCompanion.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.bannerview.SomaXpBannerButtonView$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 77;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    SomaXpBannerButtonView.FlutterError(onClickListener, view);
                    int i4 = 51 / 0;
                } else {
                    SomaXpBannerButtonView.FlutterError(onClickListener, view);
                }
                int i5 = IsEnabledMessageCompanion + 53;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final void ColorUtilsCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
        } else {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final int getTitleTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 51;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.titleTextColor;
        int i6 = i2 + 79;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 54 / 0;
        }
        return i5;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 9;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.textColor;
        }
        throw null;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getBannerText() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.bannerText;
        int i4 = i3 + 31;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Drawable getBannerIcon() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Drawable drawable = this.bannerIcon;
        int i5 = i3 + 81;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return drawable;
    }

    public final Drawable getBannerBackground() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bannerBackground;
        }
        throw null;
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(function0);
            Callback.onClick_exit();
            int i4 = FlutterError + 71;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(function0);
            Callback.onClick_exit();
            int i4 = FlutterError + 73;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpBannerButtonView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpBannerButtonView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpBannerButtonView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void IsEnabledMessage(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function0, view);
        int i4 = IsEnabledMessage + 85;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function0, view);
        if (i3 != 0) {
            int i4 = 87 / 0;
        }
    }
}
