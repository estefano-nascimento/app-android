package br.com.xpinc.stock.widget.xpviewcomponents.banner;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.ServiceDialogBinding;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR.\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R.\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R.\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R.\u0010\u001a\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u000f\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R:\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R:\u0010%\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/banner/ServiceDialog;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/stock/widget/databinding/ServiceDialogBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/widget/databinding/ServiceDialogBinding;", "FlutterError", "", "value", "section", "Ljava/lang/String;", "getSection", "()Ljava/lang/String;", "setSection", "(Ljava/lang/String;)V", "title", "getTitle", "setTitle", "description", "getDescription", "setDescription", "linkText", "getLinkText", "setLinkText", "Lkotlin/Function0;", "", "linkAction", "Lkotlin/jvm/functions/Function0;", "getLinkAction", "()Lkotlin/jvm/functions/Function0;", "setLinkAction", "(Lkotlin/jvm/functions/Function0;)V", "dismissAction", "getDismissAction", "setDismissAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ServiceDialog extends LinearLayoutCompat {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ServiceDialogBinding FlutterError;
    private String description;
    private Function0<Unit> dismissAction;
    private Function0<Unit> linkAction;
    private String linkText;
    private String section;
    private String title;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ServiceDialog(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 125;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 41;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceDialog(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.section = "";
        this.title = "";
        this.description = "";
        this.linkText = "";
        this.FlutterError = ServiceDialogBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.r8lambdarJQNM1M7Vkmb7bGfu3UBP50ggDI);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        try {
            setSection(typedArrayObtainStyledAttributes.getString(R.styleable.r8lambdaO2bz0ZEuUtwXm7DlWI3o8br_Srs));
            setTitle(typedArrayObtainStyledAttributes.getString(R.styleable._init_lambda4));
            setDescription(typedArrayObtainStyledAttributes.getString(R.styleable._init_lambda2));
            setLinkText(typedArrayObtainStyledAttributes.getString(R.styleable._init_lambda3));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void setSection(String str) {
        int i = 2 % 2;
        this.section = str;
        String str2 = str;
        String str3 = "";
        if (str2 == null || str2.length() == 0) {
            SomaTextView somaTextView = this.FlutterError.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            return;
        }
        SomaTextView somaTextView2 = this.FlutterError.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        SomaTextView somaTextView3 = this.FlutterError.IsEnabledMessageCompanion;
        String str4 = this.section;
        if (str4 == null) {
            int i2 = IsEnabledMessage + 9;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 44 / 0;
            }
        } else {
            str3 = str4;
        }
        somaTextView3.setText(str3);
        int i4 = FlutterError + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        this.title = str;
        SomaTextView somaTextView = this.FlutterError.IsEnabledMessage;
        String str2 = this.title;
        if (str2 == null) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 43;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 107;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str2 = "";
        }
        somaTextView.setText(str2);
    }

    public final void setDescription(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.description = str;
        SomaTextView somaTextView = this.FlutterError.FlutterError;
        String str2 = this.description;
        if (str2 == null) {
            int i4 = IsEnabledMessage + 15;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            str2 = "";
        }
        somaTextView.setText(str2);
    }

    public final void setLinkText(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.linkText = str;
            throw null;
        }
        this.linkText = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            LinkText linkText = this.FlutterError.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(linkText, "");
            KotlinExtensionsKt.IsEnabledMessageCompanion((View) linkText);
            return;
        }
        int i3 = FlutterError + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        LinkText linkText2 = this.FlutterError.ColorUtilsCompanion;
        String str3 = this.linkText;
        if (str3 == null) {
            int i5 = IsEnabledMessage + 59;
            int i6 = i5 % 128;
            FlutterError = i6;
            if (i5 % 2 != 0) {
                throw null;
            }
            int i7 = i6 + 89;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str3 = "";
        }
        linkText2.setText(str3);
        LinkText linkText3 = this.FlutterError.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(linkText3, "");
        KotlinExtensionsKt.ColorUtilsCompanion(linkText3);
    }

    private static final void FlutterError(ServiceDialog serviceDialog) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(serviceDialog, "");
        Function0<Unit> function0 = serviceDialog.linkAction;
        if (function0 != null) {
            int i4 = FlutterError + 15;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            function0.invoke();
            if (i5 == 0) {
                int i6 = 39 / 0;
            }
        }
    }

    public final void setLinkAction(Function0<Unit> function0) {
        int i = 2 % 2;
        this.linkAction = function0;
        this.FlutterError.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.banner.ServiceDialog$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 43;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                ServiceDialog.ColorUtils(this.ColorUtils, view);
                if (i4 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(ServiceDialog serviceDialog) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(serviceDialog, "");
        Function0<Unit> function0 = serviceDialog.dismissAction;
        if (function0 != null) {
            function0.invoke();
            int i4 = FlutterError + 107;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void setDismissAction(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.dismissAction = function0;
        if (function0 != null) {
            AppCompatImageView appCompatImageView = this.FlutterError.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{appCompatImageView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            this.FlutterError.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.banner.ServiceDialog$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 117;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    ServiceDialog.IsEnabledMessage(this.ColorUtils, view);
                    int i7 = ColorUtilsCompanion + 119;
                    FlutterError = i7 % 128;
                    if (i7 % 2 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            return;
        }
        AppCompatImageView appCompatImageView2 = this.FlutterError.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
        ExtentionsKt.FlutterError(appCompatImageView2);
        int i4 = FlutterError + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSection() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 45;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.section;
        int i5 = i2 + 47;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getLinkText() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.linkText;
        int i5 = i2 + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function0<Unit> getLinkAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Function0<Unit> function0 = this.linkAction;
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
        return function0;
    }

    public final Function0<Unit> getDismissAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.dismissAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    private static /* synthetic */ void ColorUtilsCompanion(ServiceDialog serviceDialog, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(serviceDialog);
                Callback.onClick_exit();
                int i4 = 90 / 0;
            } else {
                FlutterError(serviceDialog);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(ServiceDialog serviceDialog, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(serviceDialog);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 43;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ServiceDialog(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void ColorUtils(ServiceDialog serviceDialog, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(serviceDialog, view);
        int i4 = FlutterError + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 95 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(ServiceDialog serviceDialog, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(serviceDialog, view);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
