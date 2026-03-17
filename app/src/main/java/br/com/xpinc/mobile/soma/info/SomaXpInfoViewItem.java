package br.com.xpinc.mobile.soma.info;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpInfoItemBinding;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "you need to use the SomaInfoView inside Soma Core")
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0010\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R.\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R.\u0010\"\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R.\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u001b\u001a\u0004\u0018\u00010%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R.\u0010,\u001a\u0004\u0018\u00010\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u00102\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0016\u001a\u0004\b3\u00104\"\u0004\b5\u0010\u0014R*\u00106\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u0010\u0016\u001a\u0004\b7\u00104\"\u0004\b8\u0010\u0014R.\u00109\u001a\u0004\u0018\u00010\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010-\u001a\u0004\b:\u0010/\"\u0004\b;\u00101R*\u0010<\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010\u0016\u001a\u0004\b=\u00104\"\u0004\b>\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/soma/info/SomaXpInfoViewItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/drawable/Drawable;", "p0", "p1", "Lkotlin/Function0;", "", "p2", "IsEnabledMessageCompanion", "(Landroid/graphics/drawable/Drawable;ILkotlin/jvm/functions/Function0;)V", "IsEnabledMessage", "()V", "(I)V", "ColorUtilsCompanion", "I", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpInfoItemBinding;", "FlutterError", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpInfoItemBinding;", "", "value", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "message", "getMessage", "setMessage", "Landroid/text/Spannable;", "spannableMessage", "Landroid/text/Spannable;", "getSpannableMessage", "()Landroid/text/Spannable;", "setSpannableMessage", "(Landroid/text/Spannable;)V", "icon", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "iconRs", "getIconRs", "()I", "setIconRs", "image", "getImage", "setImage", "imageDrawable", "getImageDrawable", "setImageDrawable", "lineSpacingExtra", "getLineSpacingExtra", "setLineSpacingExtra"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpInfoViewItem extends ConstraintLayout {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;
    private ViewSomaXpInfoItemBinding FlutterError;
    private Drawable icon;
    private int iconRs;
    private int image;
    private Drawable imageDrawable;
    private int lineSpacingExtra;
    private String message;
    private Spannable spannableMessage;
    private String title;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpInfoViewItem(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i4 = IsEnabledMessageCompanion + 101;
            int i5 = i4 % 128;
            ColorUtils = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 113;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaXpInfoViewItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = i;
        ViewSomaXpInfoItemBinding viewSomaXpInfoItemBindingColorUtilsCompanion = ViewSomaXpInfoItemBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpInfoItemBindingColorUtilsCompanion, "");
        this.FlutterError = viewSomaXpInfoItemBindingColorUtilsCompanion;
        this.title = ExtentionsKt.FlutterError(context);
        this.message = ExtentionsKt.FlutterError(context);
        ImageView imageView = this.FlutterError.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(imageView, false, true, getResources().getString(R.string.ColorUtilsCompanion), 1);
        TextView textView = this.FlutterError.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(textView, "");
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(textView, true, false, null, 6);
        TextView textView2 = this.FlutterError.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(textView2, "");
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(textView2, true, false, null, 6);
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.title = str;
        if (str == null || str.length() <= 0) {
            TextView textView = this.FlutterError.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(textView, "");
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(textView);
            int i4 = IsEnabledMessageCompanion + 15;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        int i6 = ColorUtils + 43;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        TextView textView2 = this.FlutterError.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(textView2, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{textView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.FlutterError.ToggleMessageCompanion.setText(this.title);
    }

    public final void setMessage(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.message = str;
            obj.hashCode();
            throw null;
        }
        this.message = str;
        if (str == null || str.length() <= 0) {
            TextView textView = this.FlutterError.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(textView, "");
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(textView);
            int i3 = ColorUtils + 31;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 49 / 0;
                return;
            }
            return;
        }
        int i5 = IsEnabledMessageCompanion + 123;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            TextView textView2 = this.FlutterError.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(textView2, "");
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{textView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            this.FlutterError.IsEnabledMessageCompanion.setText(this.message);
            return;
        }
        TextView textView3 = this.FlutterError.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(textView3, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{textView3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.FlutterError.IsEnabledMessageCompanion.setText(this.message);
        obj.hashCode();
        throw null;
    }

    public final void setSpannableMessage(Spannable spannable) {
        int i = 2 % 2;
        this.spannableMessage = spannable;
        if (spannable != null) {
            int i2 = IsEnabledMessageCompanion + 33;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            if (spannable.length() > 0) {
                int i4 = IsEnabledMessageCompanion + 21;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    TextView textView = this.FlutterError.IsEnabledMessageCompanion;
                    Intrinsics.checkNotNullExpressionValue(textView, "");
                    br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{textView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                    this.FlutterError.IsEnabledMessageCompanion.setText(this.spannableMessage);
                    return;
                }
                TextView textView2 = this.FlutterError.IsEnabledMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(textView2, "");
                br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{textView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.FlutterError.IsEnabledMessageCompanion.setText(this.spannableMessage);
                int i5 = 15 / 0;
                return;
            }
        }
        TextView textView3 = this.FlutterError.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(textView3, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(textView3);
        int i6 = IsEnabledMessageCompanion + 55;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setIcon(Drawable drawable) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.icon = drawable;
        this.FlutterError.ColorUtils.setImageDrawable(this.icon);
        int i4 = ColorUtils + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setIconRs(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 85;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            this.iconRs = i;
            int i4 = 90 / 0;
            if (i == 0) {
                return;
            }
        } else {
            this.iconRs = i;
            if (i == 0) {
                return;
            }
        }
        this.FlutterError.ColorUtils.setImageDrawable(ContextCompat.getDrawable(getContext(), i));
        int i5 = IsEnabledMessageCompanion + 1;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 5 % 5;
        }
    }

    public final void setImage(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 123;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            this.image = i;
            this.FlutterError.FlutterError.setImageDrawable(ContextCompat.getDrawable(getContext(), i));
            AppCompatImageView appCompatImageView = this.FlutterError.FlutterError;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ViewExtentionKt.FlutterError(appCompatImageView);
            throw null;
        }
        this.image = i;
        this.FlutterError.FlutterError.setImageDrawable(ContextCompat.getDrawable(getContext(), i));
        AppCompatImageView appCompatImageView2 = this.FlutterError.FlutterError;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
        ViewExtentionKt.FlutterError(appCompatImageView2);
        int i4 = IsEnabledMessageCompanion + 37;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setImageDrawable(Drawable drawable) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.imageDrawable = drawable;
        this.FlutterError.FlutterError.setImageDrawable(drawable);
        AppCompatImageView appCompatImageView = this.FlutterError.FlutterError;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ViewExtentionKt.FlutterError(appCompatImageView);
        int i4 = IsEnabledMessageCompanion + 1;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setLineSpacingExtra(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.lineSpacingExtra = i;
        this.FlutterError.IsEnabledMessageCompanion.setLineSpacing(TypedValue.applyDimension(2, i, getResources().getDisplayMetrics()), 1.0f);
        int i5 = ColorUtils + 85;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private static final void FlutterError(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        int i4 = ColorUtils + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion(Drawable p0, int p1, final Function0<Unit> p2) {
        Drawable drawable;
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p2, "");
        if (p0 == null) {
            IsEnabledMessage();
            return;
        }
        this.FlutterError.IsEnabledMessage.setImageDrawable(p0);
        if (p1 != 0 && (drawable = this.FlutterError.IsEnabledMessage.getDrawable()) != null) {
            int i4 = ColorUtils + 89;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            this.FlutterError.IsEnabledMessage.setImageDrawable(DrawableCompat.WakelockPlusApi(drawable.mutate()));
            DrawableCompat.ColorUtils(this.FlutterError.IsEnabledMessage.getDrawable(), p1);
        }
        this.FlutterError.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.info.SomaXpInfoViewItem$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 57;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                SomaXpInfoViewItem.IsEnabledMessage(p2, view);
                int i9 = ColorUtils + 5;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 57 / 0;
                }
            }
        });
        ImageView imageView = this.FlutterError.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{imageView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        int i6 = IsEnabledMessageCompanion + 87;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ImageView imageView = this.FlutterError.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(imageView, "");
            br.com.xpinc.mobile.soma.base.ExtentionsKt.IsEnabledMessageCompanion(imageView);
        } else {
            ImageView imageView2 = this.FlutterError.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(imageView2, "");
            br.com.xpinc.mobile.soma.base.ExtentionsKt.IsEnabledMessageCompanion(imageView2);
            throw null;
        }
    }

    public final void IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 29 / 0;
            if (p0 == 0) {
                return;
            }
        } else if (p0 == 0) {
            return;
        }
        Drawable drawable = this.FlutterError.ColorUtils.getDrawable();
        if (drawable != null) {
            int i4 = ColorUtils + 107;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                this.FlutterError.ColorUtils.setImageDrawable(DrawableCompat.WakelockPlusApi(drawable.mutate()));
                DrawableCompat.ColorUtils(this.FlutterError.ColorUtils.getDrawable(), p0);
            } else {
                this.FlutterError.ColorUtils.setImageDrawable(DrawableCompat.WakelockPlusApi(drawable.mutate()));
                DrawableCompat.ColorUtils(this.FlutterError.ColorUtils.getDrawable(), p0);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
    }

    private static final void IsEnabledMessage(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        int i3 = ColorUtils + 69;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Spannable getSpannableMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Spannable spannable = this.spannableMessage;
        int i5 = i3 + 111;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return spannable;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.message;
        int i5 = i2 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getLineSpacingExtra() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.lineSpacingExtra;
        }
        throw null;
    }

    public final Drawable getImageDrawable() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Drawable drawable = this.imageDrawable;
        int i5 = i2 + 31;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return drawable;
    }

    public final int getImage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.image;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getIconRs() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.iconRs;
            int i5 = 18 / 0;
        } else {
            i = this.iconRs;
        }
        int i6 = i3 + 87;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Drawable getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Drawable drawable = this.icon;
        int i4 = i2 + 93;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return drawable;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void ColorUtilsCompanion(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(function0);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 25;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void FlutterError(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(function0);
            Callback.onClick_exit();
            int i4 = ColorUtils + 19;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpInfoViewItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpInfoViewItem(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void IsEnabledMessage(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function0, view);
        if (i3 == 0) {
            int i4 = 78 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 57;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 30 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function0, view);
        int i4 = ColorUtils + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
