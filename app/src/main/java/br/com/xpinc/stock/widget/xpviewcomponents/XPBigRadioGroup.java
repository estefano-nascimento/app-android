package br.com.xpinc.stock.widget.xpviewcomponents;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.BindingAdapter;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.XpBigradioGroupBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioGroup;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0014B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPBigRadioGroup;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPBigRadioButtonListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPBigRadioButton;", "p0", "", "FlutterError", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPBigRadioButton;)V", "", "IsEnabledMessageCompanion", "()I", "Lbr/com/xpinc/stock/widget/databinding/XpBigradioGroupBinding;", "Lbr/com/xpinc/stock/widget/databinding/XpBigradioGroupBinding;", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPBigRadioGroup extends ConstraintLayout implements XPBigRadioButtonListener {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private XpBigradioGroupBinding IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPBigRadioGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        String str = "";
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActivityResultCaller, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityResultCallerLauncher);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityResultCallerKtExternalSyntheticLambda1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ActivityResultCallerKtExternalSyntheticLambda0, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ActivityResultCallerKt, false);
        typedArrayObtainStyledAttributes.recycle();
        XpBigradioGroupBinding xpBigradioGroupBindingColorUtils = XpBigradioGroupBinding.ColorUtils(ExtentionsKt.ColorUtils(context), this);
        this.IsEnabledMessage = xpBigradioGroupBindingColorUtils;
        XPBigRadioButton xPBigRadioButton = xpBigradioGroupBindingColorUtils.ColorUtils;
        if (string == null) {
            int i = IsEnabledMessage + 57;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 2 % 2;
            }
            string = "";
        }
        xPBigRadioButton.setText(string);
        this.IsEnabledMessage.ColorUtils.setIsChecked(z);
        XPBigRadioButton xPBigRadioButton2 = this.IsEnabledMessage.FlutterError;
        if (string2 == null) {
            int i3 = IsEnabledMessageCompanion + 123;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
        } else {
            str = string2;
        }
        xPBigRadioButton2.setText(str);
        this.IsEnabledMessage.FlutterError.setIsChecked(z2);
        XPBigRadioGroup xPBigRadioGroup = this;
        this.IsEnabledMessage.ColorUtils.setCustomListener(xPBigRadioGroup);
        this.IsEnabledMessage.FlutterError.setCustomListener(xPBigRadioGroup);
    }

    public static final /* synthetic */ int ColorUtils(XPBigRadioGroup xPBigRadioGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = xPBigRadioGroup.IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iIsEnabledMessageCompanion;
    }

    public static final /* synthetic */ XpBigradioGroupBinding IsEnabledMessageCompanion(XPBigRadioGroup xPBigRadioGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XpBigradioGroupBinding xpBigradioGroupBinding = xPBigRadioGroup.IsEnabledMessage;
        if (i3 == 0) {
            int i4 = 80 / 0;
        }
        return xpBigradioGroupBinding;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButtonListener
    public final void FlutterError(XPBigRadioButton p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (Intrinsics.areEqual(this.IsEnabledMessage.ColorUtils, p0)) {
            int i2 = IsEnabledMessage + 123;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            this.IsEnabledMessage.ColorUtils.setIsChecked(true);
            this.IsEnabledMessage.FlutterError.setIsChecked(false);
            int i4 = IsEnabledMessageCompanion + 69;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 4;
            }
        } else {
            this.IsEnabledMessage.ColorUtils.setIsChecked(false);
            this.IsEnabledMessage.FlutterError.setIsChecked(true);
        }
        callOnClick();
    }

    private final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        if (this.IsEnabledMessage.ColorUtils.FlutterError()) {
            int i2 = IsEnabledMessage + 93;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 != 0 ? 0 : 1;
        }
        int i3 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return 2;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPBigRadioGroup$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPBigRadioGroup;", "p0", "Landroidx/lifecycle/MutableLiveData;", "", "p1", "", "FlutterError", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPBigRadioGroup;Landroidx/lifecycle/MutableLiveData;)V", "IsEnabledMessage", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPBigRadioGroup;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @BindingAdapter({"onListenerRadio"})
        @JvmStatic
        public static void FlutterError(final XPBigRadioGroup p0, final MutableLiveData<Integer> p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioGroup$Companion$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 81;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    XPBigRadioGroup.Companion.FlutterError(p1, p0, view);
                    int i5 = IsEnabledMessage + 61;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            int i2 = IsEnabledMessageCompanion + 83;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final void IsEnabledMessageCompanion(MutableLiveData mutableLiveData, XPBigRadioGroup xPBigRadioGroup) {
            int i = 2 % 2;
            int i2 = ColorUtils + 53;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(xPBigRadioGroup, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(xPBigRadioGroup, "");
            if (mutableLiveData != null) {
                mutableLiveData.setValue(Integer.valueOf(XPBigRadioGroup.ColorUtils(xPBigRadioGroup)));
            }
            int i3 = ColorUtils + 31;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }

        @BindingAdapter({"initialSelected"})
        @JvmStatic
        public static void IsEnabledMessage(XPBigRadioGroup p0, int p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 77;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != 0) {
                if (p1 != 1) {
                    XPBigRadioGroup.IsEnabledMessageCompanion(p0).FlutterError.setIsChecked(true);
                    return;
                }
                XPBigRadioGroup.IsEnabledMessageCompanion(p0).ColorUtils.setIsChecked(true);
                int i3 = IsEnabledMessageCompanion + 5;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }
        }

        private static /* synthetic */ void ColorUtilsCompanion(MutableLiveData mutableLiveData, XPBigRadioGroup xPBigRadioGroup, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 111;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                IsEnabledMessageCompanion(mutableLiveData, xPBigRadioGroup);
                Callback.onClick_exit();
                int i4 = IsEnabledMessageCompanion + 1;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void FlutterError(MutableLiveData mutableLiveData, XPBigRadioGroup xPBigRadioGroup, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 87;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            ColorUtilsCompanion(mutableLiveData, xPBigRadioGroup, view);
            if (i3 == 0) {
                throw null;
            }
        }
    }

    @BindingAdapter({"onListenerRadio"})
    @JvmStatic
    public static final void setRadioChecked(XPBigRadioGroup xPBigRadioGroup, MutableLiveData<Integer> mutableLiveData) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(xPBigRadioGroup, mutableLiveData);
        int i4 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @BindingAdapter({"initialSelected"})
    @JvmStatic
    public static final void setInitialSelected(XPBigRadioGroup xPBigRadioGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Companion.IsEnabledMessage(xPBigRadioGroup, i);
        int i5 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 61 / 0;
        }
    }

    static {
        int i = ColorUtils + 45;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
