package br.com.xpinc.mobile.soma.cell;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellListWithIconTwoLineDefaultBinding;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellListWithIconTwoLineSkeletonBinding;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0016\u0018\u0000 K2\u00020\u00012\u00020\u0002:\u0001KB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R*\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168\u0017@WX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010&\u001a\u00020%2\u0006\u0010\u0017\u001a\u00020%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010\u0017\u001a\u00020%2\u0006\u0010\u0017\u001a\u00020%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010'\u001a\u0004\b,\u0010)\"\u0004\b-\u0010+R.\u0010/\u001a\u0004\u0018\u00010.2\b\u0010\u0017\u001a\u0004\u0018\u00010.8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R*\u00106\u001a\u0002052\u0006\u0010\u0017\u001a\u0002058\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R*\u0010<\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR*\u0010B\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010=\u001a\u0004\bC\u0010?\"\u0004\bD\u0010AR*\u0010E\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010=\u001a\u0004\bF\u0010?\"\u0004\bG\u0010AR*\u0010H\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010=\u001a\u0004\bI\u0010?\"\u0004\bJ\u0010A"}, d2 = {"Lbr/com/xpinc/mobile/soma/cell/SomaCellListWithIconTwoLineDefaultView;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessageCompanion", "()V", "ColorUtils", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCellListWithIconTwoLineDefaultBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCellListWithIconTwoLineDefaultBinding;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCellListWithIconTwoLineSkeletonBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCellListWithIconTwoLineSkeletonBinding;", "FlutterError", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "getValue", "setValue", "Landroid/graphics/drawable/Drawable;", "icon", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "", "showChevron", "Z", "getShowChevron", "()Z", "setShowChevron", "(Z)V", "chevronColor", "I", "getChevronColor", "()I", "setChevronColor", "(I)V", "iconColor", "getIconColor", "setIconColor", "tvLabelColor", "getTvLabelColor", "setTvLabelColor", "tvValueColor", "getTvValueColor", "setTvValueColor", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCellListWithIconTwoLineDefaultView extends LinearLayout implements StateComponent {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ViewSomaXpCellListWithIconTwoLineSkeletonBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ViewSomaXpCellListWithIconTwoLineDefaultBinding IsEnabledMessage;
    private int chevronColor;
    private StateComponent.State currentState;
    private View currentView;
    private Drawable icon;
    private int iconColor;
    private String label;
    private boolean showChevron;
    private int tvLabelColor;
    private int tvValueColor;
    private String value;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaCellListWithIconTwoLineDefaultView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = R.attr.ColorUtils;
            int i5 = ToggleMessage + 35;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 / 3;
            } else {
                int i7 = 2 % 2;
            }
        }
        if ((i3 & 8) != 0) {
            int i8 = ColorUtils + 81;
            ToggleMessage = i8 % 128;
            int i9 = i8 % 2;
            i2 = R.style.WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i10 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCellListWithIconTwoLineDefaultView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpCellListWithIconTwoLineDefaultBinding viewSomaXpCellListWithIconTwoLineDefaultBindingColorUtilsCompanion = ViewSomaXpCellListWithIconTwoLineDefaultBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpCellListWithIconTwoLineDefaultBindingColorUtilsCompanion, "");
        this.IsEnabledMessage = viewSomaXpCellListWithIconTwoLineDefaultBindingColorUtilsCompanion;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        ConstraintLayout constraintLayoutIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessage, "");
        this.currentView = constraintLayoutIsEnabledMessage;
        this.label = ExtentionsKt.FlutterError(context);
        this.value = ExtentionsKt.FlutterError(context);
        this.showChevron = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.PlaybackStateCompatRepeatMode, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatMediaKeyAction);
        if (string != null) {
            setLabel(string);
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.IResultReceiverStubProxy);
        if (string2 != null) {
            int i3 = ToggleMessage + 45;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                setValue(string2);
            } else {
                setValue(string2);
                throw null;
            }
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.IResultReceiver);
        if (drawable != null) {
            int i4 = ColorUtils + 79;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                setIcon(drawable);
                int i5 = 2 % 2;
            } else {
                setIcon(drawable);
                throw null;
            }
        }
        setChevronColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatShuffleMode, 0));
        setIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatState, 0));
        setTvValueColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiverStub, 0));
        setTvLabelColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiverDefault, 0));
        setShowChevron(typedArrayObtainStyledAttributes.getBoolean(R.styleable.IResultReceiver_Parcel, true));
        if (typedArrayObtainStyledAttributes.getInt(R.styleable.IResultReceiver2, 0) == 1) {
            int i6 = ColorUtils + 117;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
            setCurrentState(StateComponent.State.WakelockPlusApi);
            int i8 = 2 % 2;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            IsEnabledMessageCompanion();
        } else {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            IsEnabledMessageCompanion();
            int i3 = 16 / 0;
        }
    }

    private void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        ViewSomaXpCellListWithIconTwoLineSkeletonBinding viewSomaXpCellListWithIconTwoLineSkeletonBinding = null;
        if (i4 != 1) {
            if (i4 == 2) {
                removeAllViews();
                ViewSomaXpCellListWithIconTwoLineDefaultBinding viewSomaXpCellListWithIconTwoLineDefaultBindingColorUtilsCompanion = ViewSomaXpCellListWithIconTwoLineDefaultBinding.ColorUtilsCompanion(LayoutInflater.from(getContext()), this);
                this.IsEnabledMessage = viewSomaXpCellListWithIconTwoLineDefaultBindingColorUtilsCompanion;
                setCurrentView(viewSomaXpCellListWithIconTwoLineDefaultBindingColorUtilsCompanion.IsEnabledMessage());
                ColorUtils();
                return;
            }
            int i5 = ColorUtils + 125;
            ToggleMessage = i5 % 128;
            if (i5 % 2 != 0) {
                Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
                return;
            } else {
                Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
                viewSomaXpCellListWithIconTwoLineSkeletonBinding.hashCode();
                throw null;
            }
        }
        removeAllViews();
        ViewSomaXpCellListWithIconTwoLineSkeletonBinding viewSomaXpCellListWithIconTwoLineSkeletonBindingFlutterError = ViewSomaXpCellListWithIconTwoLineSkeletonBinding.FlutterError(LayoutInflater.from(getContext()), this);
        this.FlutterError = viewSomaXpCellListWithIconTwoLineSkeletonBindingFlutterError;
        if (viewSomaXpCellListWithIconTwoLineSkeletonBindingFlutterError == null) {
            int i6 = ToggleMessage + 23;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewSomaXpCellListWithIconTwoLineSkeletonBinding.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = ColorUtils + 99;
            ToggleMessage = i7 % 128;
            int i8 = i7 % 2;
        } else {
            viewSomaXpCellListWithIconTwoLineSkeletonBinding = viewSomaXpCellListWithIconTwoLineSkeletonBindingFlutterError;
        }
        setCurrentView(viewSomaXpCellListWithIconTwoLineSkeletonBinding.IsEnabledMessage());
    }

    public final void setLabel(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.label = str;
        this.IsEnabledMessage.ColorUtils.setText(this.label);
        int i4 = ToggleMessage + 85;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setValue(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.value = str;
        this.IsEnabledMessage.IsEnabledMessageCompanion.setText(str);
        int i4 = ToggleMessage + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setIcon(Drawable drawable) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.icon = drawable;
            this.IsEnabledMessage.IsEnabledMessage.setImageDrawable(drawable);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.icon = drawable;
        this.IsEnabledMessage.IsEnabledMessage.setImageDrawable(drawable);
        int i3 = ToggleMessage + 89;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        if ((r1 % 2) != 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        r6 = r5.IsEnabledMessage.FlutterError;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, "");
        com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
    
        r6 = r5.IsEnabledMessage.FlutterError;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, "");
        com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        if (r6 != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
    
        r1 = r1 + 61;
        br.com.xpinc.mobile.soma.cell.SomaCellListWithIconTwoLineDefaultView.ColorUtils = r1 % 128;
        r1 = r1 % 2;
        r6 = r5.IsEnabledMessage.FlutterError;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, "");
        com.xpinc.soma.utils.ViewExtentionKt.ColorUtilsCompanion(r6);
        r6 = br.com.xpinc.mobile.soma.cell.SomaCellListWithIconTwoLineDefaultView.ColorUtils + 21;
        br.com.xpinc.mobile.soma.cell.SomaCellListWithIconTwoLineDefaultView.ToggleMessage = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
    
        if ((r6 % 2) != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005e, code lost:
    
        r6 = 59 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == true) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        if (r6 == true) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        r1 = r1 + 85;
        br.com.xpinc.mobile.soma.cell.SomaCellListWithIconTwoLineDefaultView.ColorUtils = r1 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setShowChevron(boolean r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cell.SomaCellListWithIconTwoLineDefaultView.ToggleMessage
            int r2 = r1 + 117
            int r3 = r2 % 128
            br.com.xpinc.mobile.soma.cell.SomaCellListWithIconTwoLineDefaultView.ColorUtils = r3
            int r2 = r2 % r0
            r3 = 1
            java.lang.String r4 = ""
            if (r2 == 0) goto L16
            r5.showChevron = r6
            if (r6 != r3) goto L3e
            goto L1a
        L16:
            r5.showChevron = r6
            if (r6 != r3) goto L3e
        L1a:
            int r1 = r1 + 85
            int r6 = r1 % 128
            br.com.xpinc.mobile.soma.cell.SomaCellListWithIconTwoLineDefaultView.ColorUtils = r6
            int r1 = r1 % r0
            if (r1 != 0) goto L30
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellListWithIconTwoLineDefaultBinding r6 = r5.IsEnabledMessage
            androidx.appcompat.widget.AppCompatImageView r6 = r6.FlutterError
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            android.view.View r6 = (android.view.View) r6
            com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r6)
            return
        L30:
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellListWithIconTwoLineDefaultBinding r6 = r5.IsEnabledMessage
            androidx.appcompat.widget.AppCompatImageView r6 = r6.FlutterError
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            android.view.View r6 = (android.view.View) r6
            com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r6)
            r6 = 0
            throw r6
        L3e:
            if (r6 != 0) goto L63
            int r1 = r1 + 61
            int r6 = r1 % 128
            br.com.xpinc.mobile.soma.cell.SomaCellListWithIconTwoLineDefaultView.ColorUtils = r6
            int r1 = r1 % r0
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellListWithIconTwoLineDefaultBinding r6 = r5.IsEnabledMessage
            androidx.appcompat.widget.AppCompatImageView r6 = r6.FlutterError
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            android.view.View r6 = (android.view.View) r6
            com.xpinc.soma.utils.ViewExtentionKt.ColorUtilsCompanion(r6)
            int r6 = br.com.xpinc.mobile.soma.cell.SomaCellListWithIconTwoLineDefaultView.ColorUtils
            int r6 = r6 + 21
            int r1 = r6 % 128
            br.com.xpinc.mobile.soma.cell.SomaCellListWithIconTwoLineDefaultView.ToggleMessage = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L62
            r6 = 59
            int r6 = r6 / 0
        L62:
            return
        L63:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cell.SomaCellListWithIconTwoLineDefaultView.setShowChevron(boolean):void");
    }

    public final void setChevronColor(int i) {
        int i2 = 2 % 2;
        this.chevronColor = i;
        this.IsEnabledMessage.FlutterError.setColorFilter(new PorterDuffColorFilter(this.chevronColor, PorterDuff.Mode.SRC_IN));
        int i3 = ToggleMessage + 75;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setIconColor(int i) {
        int i2 = 2 % 2;
        this.iconColor = i;
        this.IsEnabledMessage.IsEnabledMessage.setColorFilter(new PorterDuffColorFilter(this.iconColor, PorterDuff.Mode.SRC_IN));
        int i3 = ColorUtils + 43;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setTvLabelColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 103;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        this.tvLabelColor = i;
        this.IsEnabledMessage.ColorUtils.setTextColor(this.tvLabelColor);
        int i5 = ColorUtils + 79;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 1 / 0;
        }
    }

    public final void setTvValueColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 95;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            this.tvValueColor = i;
            this.IsEnabledMessage.IsEnabledMessageCompanion.setTextColor(this.tvValueColor);
        } else {
            this.tvValueColor = i;
            this.IsEnabledMessage.IsEnabledMessageCompanion.setTextColor(this.tvValueColor);
            throw null;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        setLabel(this.label);
        setValue(this.value);
        setIcon(this.icon);
        setTvLabelColor(this.tvLabelColor);
        setTvValueColor(this.tvValueColor);
        setChevronColor(this.chevronColor);
        setIconColor(this.iconColor);
        setShowChevron(this.showChevron);
        int i4 = ToggleMessage + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/cell/SomaCellListWithIconTwoLineDefaultView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        int i4 = ToggleMessage + 91;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getTvValueColor() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.tvValueColor;
        if (i3 != 0) {
            int i5 = 98 / 0;
        }
        return i4;
    }

    public final int getTvLabelColor() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.tvLabelColor;
        int i6 = i2 + 49;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final boolean getShowChevron() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.showChevron;
        if (i3 != 0) {
            int i4 = 76 / 0;
        }
        return z;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 55;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getIconColor() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.iconColor;
        }
        throw null;
    }

    public final Drawable getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        Drawable drawable = this.icon;
        int i5 = i3 + 109;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return drawable;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.currentView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 125;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i2 + 97;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return state;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getChevronColor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.chevronColor;
        int i5 = i3 + 71;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellListWithIconTwoLineDefaultView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellListWithIconTwoLineDefaultView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 1;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 2;
                int i2 = FlutterError + 97;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 5 % 2;
                } else {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i5 = FlutterError + 99;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellListWithIconTwoLineDefaultView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = FlutterError + 117;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
