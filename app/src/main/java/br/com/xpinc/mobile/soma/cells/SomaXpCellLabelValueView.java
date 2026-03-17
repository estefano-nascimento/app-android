package br.com.xpinc.mobile.soma.cells;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.util.Linkify;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.base.statecomponent.StateComponent;
import br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpCellLabelValueBinding;
import br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpCellLabelValueValueItemBinding;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\"\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J!\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\rR\u0016\u0010\u0011\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\"\u0010!\u001a\u00020 8\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010)\u001a\u00020'2\u0006\u0010(\u001a\u00020'8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u0010/\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R*\u00105\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u00100\u001a\u0004\b6\u00102\"\u0004\b7\u00104R*\u0010(\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u00100\u001a\u0004\b8\u00102\"\u0004\b9\u00104R6\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010\u0012R*\u0010?\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010\u0014R*\u0010D\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010@\u001a\u0004\bE\u0010B\"\u0004\bF\u0010\u0014R*\u0010G\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010@\u001a\u0004\bH\u0010B\"\u0004\bI\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/SomaXpCellLabelValueView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "setLinkClickable", "()V", "", "", "p0", "ColorUtilsCompanion", "(Ljava/util/List;)V", "FlutterError", "(I)V", "IsEnabledMessage", "ColorUtils", "Lcom/xpinc/soma/typography/SomaTextView;", "p1", "(Lcom/xpinc/soma/typography/SomaTextView;Ljava/lang/String;)V", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "Lbr/com/xpinc/mobile/soma/cells/databinding/ViewSomaXpCellLabelValueBinding;", "Lbr/com/xpinc/mobile/soma/cells/databinding/ViewSomaXpCellLabelValueBinding;", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "value", "currentState", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "getCurrentState", "()Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "setCurrentState", "(Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;)V", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "subtitle", "getSubtitle", "setSubtitle", "getValue", "setValue", "values", "Ljava/util/List;", "getValues", "()Ljava/util/List;", "setValues", "labelCustomColor", "I", "getLabelCustomColor", "()I", "setLabelCustomColor", "subtitleCustomColor", "getSubtitleCustomColor", "setSubtitleCustomColor", "valueCustomColor", "getValueCustomColor", "setValueCustomColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCellLabelValueView extends ConstraintLayout implements StateComponent {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private ViewSomaXpCellLabelValueBinding ColorUtilsCompanion;
    private StateComponent.State currentState;
    private View currentView;
    private String label;
    private int labelCustomColor;
    private String subtitle;
    private int subtitleCustomColor;
    private String value;
    private int valueCustomColor;
    private List<String> values;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCellLabelValueView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtils + 49;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = IsEnabledMessage + 11;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaXpCellLabelValueView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpCellLabelValueBinding viewSomaXpCellLabelValueBindingIsEnabledMessageCompanion = ViewSomaXpCellLabelValueBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpCellLabelValueBindingIsEnabledMessageCompanion, "");
        this.ColorUtilsCompanion = viewSomaXpCellLabelValueBindingIsEnabledMessageCompanion;
        ConstraintLayout constraintLayoutIsEnabledMessage = viewSomaXpCellLabelValueBindingIsEnabledMessageCompanion.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessage, "");
        this.currentView = constraintLayoutIsEnabledMessage;
        this.currentState = StateComponent.State.Normal.INSTANCE;
        this.label = "";
        this.subtitle = "";
        this.value = "";
        this.values = CollectionsKt.emptyList();
        setCurrentState(StateComponent.State.Normal.INSTANCE);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PlaybackStateCompatRepeatMode, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatState);
        if (string != null) {
            setLabel(string);
            int i2 = ColorUtils + 13;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatMediaKeyAction);
        if (string2 != null) {
            int i4 = IsEnabledMessage + 77;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            setSubtitle(string2);
            int i6 = 2 % 2;
        }
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.IResultReceiver);
        if (string3 != null) {
            setValue(string3);
            int i7 = 2 % 2;
        }
        typedArrayObtainStyledAttributes.recycle();
        int i8 = IsEnabledMessage + 71;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
    }

    @Override // br.com.xpinc.mobile.soma.base.statecomponent.StateComponent
    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            IsEnabledMessage();
        } else {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            IsEnabledMessage();
            throw null;
        }
    }

    public final void setLabel(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.label = str;
        ColorUtils(this.ColorUtilsCompanion.WakelockPlusApiCompanion, str);
        int i4 = ColorUtils + 37;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setSubtitle(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.subtitle = str;
        ColorUtils(this.ColorUtilsCompanion.ToggleMessage, str);
        int i4 = IsEnabledMessage + 29;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setValue(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.value = str;
            ColorUtilsCompanion(CollectionsKt.listOf(str));
            int i3 = 4 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            this.value = str;
            ColorUtilsCompanion(CollectionsKt.listOf(str));
        }
        int i4 = ColorUtils + 33;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
    }

    public final void setValues(List<String> list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.values = list;
        ColorUtilsCompanion(list);
        int i4 = IsEnabledMessage + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setLabelCustomColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 109;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.labelCustomColor = i;
        FlutterError(i);
        int i5 = ColorUtils + 77;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 55 / 0;
        }
    }

    public final void setSubtitleCustomColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.subtitleCustomColor = i;
        IsEnabledMessage(i);
        int i5 = ColorUtils + 125;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setValueCustomColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 89;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.valueCustomColor = i;
        ColorUtils(i);
        int i5 = ColorUtils + 91;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setLinkClickable() {
        int i = 2 % 2;
        LinearLayout linearLayout = this.ColorUtilsCompanion.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        Iterator<View> it = ViewGroupKt.IsEnabledMessageCompanion(linearLayout).iterator();
        while (it.hasNext()) {
            int i2 = IsEnabledMessage + 121;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            ViewSomaXpCellLabelValueValueItemBinding viewSomaXpCellLabelValueValueItemBindingColorUtilsCompanion = ViewSomaXpCellLabelValueValueItemBinding.ColorUtilsCompanion(it.next());
            Intrinsics.checkNotNullExpressionValue(viewSomaXpCellLabelValueValueItemBindingColorUtilsCompanion, "");
            Linkify.addLinks(viewSomaXpCellLabelValueValueItemBindingColorUtilsCompanion.IsEnabledMessage, 15);
            int i4 = ColorUtils + 95;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private final void ColorUtilsCompanion(List<String> p0) {
        int i = 2 % 2;
        if (p0.isEmpty()) {
            return;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        this.ColorUtilsCompanion.Messages_gKt.removeAllViews();
        for (String str : p0) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.ToggleMessageCompanion, (ViewGroup) this.ColorUtilsCompanion.Messages_gKt, false);
            ViewSomaXpCellLabelValueValueItemBinding viewSomaXpCellLabelValueValueItemBindingColorUtilsCompanion = ViewSomaXpCellLabelValueValueItemBinding.ColorUtilsCompanion(viewInflate);
            Intrinsics.checkNotNullExpressionValue(viewSomaXpCellLabelValueValueItemBindingColorUtilsCompanion, "");
            viewSomaXpCellLabelValueValueItemBindingColorUtilsCompanion.IsEnabledMessage.setText(str);
            if (this.valueCustomColor != 0) {
                int i2 = ColorUtils + 17;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                viewSomaXpCellLabelValueValueItemBindingColorUtilsCompanion.IsEnabledMessage.setTextColor(this.valueCustomColor);
            }
            this.ColorUtilsCompanion.Messages_gKt.addView(viewInflate);
        }
        int i4 = IsEnabledMessage + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.WakelockPlusApiCompanion.setTextColor(p0);
        } else {
            this.ColorUtilsCompanion.WakelockPlusApiCompanion.setTextColor(p0);
            throw null;
        }
    }

    private final void IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.ToggleMessage.setTextColor(p0);
        int i4 = IsEnabledMessage + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils(int p0) {
        int i = 2 % 2;
        LinearLayout linearLayout = this.ColorUtilsCompanion.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        Iterator<T> it = ViewExtentionKt.IsEnabledMessage((ViewGroup) linearLayout).iterator();
        while (it.hasNext()) {
            int i2 = ColorUtils + 5;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                boolean z = ((View) it.next()) instanceof SomaTextView;
                throw null;
            }
            View view = (View) it.next();
            if (view instanceof SomaTextView) {
                ((SomaTextView) view).setTextColor(p0);
                int i3 = ColorUtils + 47;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
            }
        }
    }

    private static void ColorUtils(SomaTextView p0, String p1) {
        int i = 2 % 2;
        String str = p1;
        if (str.length() > 0) {
            int i2 = ColorUtils + 1;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            if (p0 != null) {
                p0.setText(str);
            }
            if (p0 != null) {
                int i4 = ColorUtils + 29;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{p0}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                    return;
                } else {
                    ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{p0}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                    int i5 = 56 / 0;
                    return;
                }
            }
        } else if (p0 != null) {
            int i6 = IsEnabledMessage + 71;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            ExtentionsKt.FlutterError(p0);
        }
        int i8 = IsEnabledMessage + 79;
        ColorUtils = i8 % 128;
        if (i8 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener l) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{appCompatImageView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            super.setOnClickListener(l);
            return;
        }
        AppCompatImageView appCompatImageView2 = this.ColorUtilsCompanion.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{appCompatImageView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        super.setOnClickListener(l);
        int i3 = 36 / 0;
    }

    private void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        if (Intrinsics.areEqual(getCurrentState(), StateComponent.State.Normal.INSTANCE)) {
            int i4 = IsEnabledMessage + 95;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                setCurrentView(LayoutInflater.from(getContext()).inflate(R.layout.WakelockPlusApi, this));
                return;
            } else {
                setCurrentView(LayoutInflater.from(getContext()).inflate(R.layout.WakelockPlusApi, this));
                obj.hashCode();
                throw null;
            }
        }
        Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        int i5 = ColorUtils + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        int i4 = IsEnabledMessage + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final List<String> getValues() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.values;
        int i5 = i2 + 51;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final int getValueCustomColor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.valueCustomColor;
        int i6 = i3 + 101;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getSubtitleCustomColor() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.subtitleCustomColor;
        int i6 = i2 + 89;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.subtitle;
        int i5 = i2 + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getLabelCustomColor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.labelCustomColor;
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.label;
        int i4 = i2 + 117;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        View view = this.currentView;
        int i5 = i2 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return view;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 93;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        StateComponent.State state = this.currentState;
        int i4 = i2 + 121;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return state;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCellLabelValueView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCellLabelValueView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
