package br.com.xp.dynamic.component;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import br.com.xp.components.XPCheckboxButton;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.SingleCheckVO;
import br.com.xp.shared.extensions.SpringAnimationType;
import br.com.xp.shared.extensions.ViewExtensionsKt;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013R;\u0010\u0018\u001a\u001b\u0012\u0017\u0012\u0015\u0012\t\u0012\u00070\u0016¢\u0006\u0002\b\u0017\u0012\u0004\u0012\u00020\b\u0018\u00010\u00150\u00148\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR;\u0010\u001e\u001a\u001b\u0012\u0017\u0012\u0015\u0012\t\u0012\u00070\u0016¢\u0006\u0002\b\u0017\u0012\u0004\u0012\u00020\b\u0018\u00010\u00150\u00148\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR.\u0010#\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020)8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicSingleCheckItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "", "isMulticheck", "<init>", "(Landroid/content/Context;Z)V", "", "callListeners", "()V", "callUncheckListeners", "doCheckAnimation", "doUncheckAnimation", "isChecked", "isEnabled", "setChecked", "(ZZ)V", "setOptionEnabled", "(Z)V", "", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "onCheckListener", "Ljava/util/List;", "getOnCheckListener", "()Ljava/util/List;", "setOnCheckListener", "(Ljava/util/List;)V", "onUncheckListener", "getOnUncheckListener", "setOnUncheckListener", "Lbr/com/xp/dynamic/data/model/SingleCheckVO;", "value", "singleCheckVO", "Lbr/com/xp/dynamic/data/model/SingleCheckVO;", "getSingleCheckVO", "()Lbr/com/xp/dynamic/data/model/SingleCheckVO;", "setSingleCheckVO", "(Lbr/com/xp/dynamic/data/model/SingleCheckVO;)V", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "checkListener$delegate", "Lkotlin/Lazy;", "getCheckListener", "()Landroid/widget/CompoundButton$OnCheckedChangeListener;", "checkListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class XPDynamicSingleCheckItemView extends LinearLayout {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: checkListener$delegate, reason: from kotlin metadata */
    private final Lazy checkListener;
    private List<Function1<String, Unit>> onCheckListener;
    private List<Function1<String, Unit>> onUncheckListener;
    private SingleCheckVO singleCheckVO;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPDynamicSingleCheckItemView(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 45;
            IsEnabledMessage = i3 % 128;
            boolean z2 = i3 % 2 == 0;
            int i4 = i2 + 99;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
            z = z2;
        }
        this(context, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicSingleCheckItemView(Context context, final boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.onCheckListener = new ArrayList();
        this.onUncheckListener = new ArrayList();
        this.checkListener = LazyKt.lazy(new Function0() { // from class: br.com.xp.dynamic.component.XPDynamicSingleCheckItemView$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 105;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    XPDynamicSingleCheckItemView.$r8$lambda$LgYqehCx2QrNJTuDOMmrn0wXsv8(this.f$0, z);
                    throw null;
                }
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener$r8$lambda$LgYqehCx2QrNJTuDOMmrn0wXsv8 = XPDynamicSingleCheckItemView.$r8$lambda$LgYqehCx2QrNJTuDOMmrn0wXsv8(this.f$0, z);
                int i3 = FlutterError + 121;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return onCheckedChangeListener$r8$lambda$LgYqehCx2QrNJTuDOMmrn0wXsv8;
            }
        });
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.MediaBrowserCompatMediaBrowserImplApi216, (ViewGroup) this, true);
        final XPCheckboxButton xPCheckboxButton = (XPCheckboxButton) findViewById(R.id.INotificationSideChannelStub);
        setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.component.XPDynamicSingleCheckItemView$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 117;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                XPDynamicSingleCheckItemView.$r8$lambda$Q3hgQuOYWm8l1us13R88KXL2WFM(xPCheckboxButton, this, z, view);
                int i4 = FlutterError + 51;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        xPCheckboxButton.setOnCheckedChangeListener(getCheckListener());
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setSingleCheckVO(br.com.xp.dynamic.data.model.SingleCheckVO r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.component.XPDynamicSingleCheckItemView.ColorUtilsCompanion
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xp.dynamic.component.XPDynamicSingleCheckItemView.IsEnabledMessage = r2
            int r1 = r1 % r0
            r6.singleCheckVO = r7
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplApi211
            android.view.View r1 = r6.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r2 = 0
            r3 = 0
            if (r7 == 0) goto L32
            int r4 = br.com.xp.dynamic.component.XPDynamicSingleCheckItemView.IsEnabledMessage
            int r4 = r4 + 29
            int r5 = r4 % 128
            br.com.xp.dynamic.component.XPDynamicSingleCheckItemView.ColorUtilsCompanion = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L2d
            java.lang.String r4 = r7.getTitle()
            r5 = 69
            int r5 = r5 / r2
            goto L33
        L2d:
            java.lang.String r4 = r7.getTitle()
            goto L33
        L32:
            r4 = r3
        L33:
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r1.setText(r4)
            if (r7 == 0) goto L57
            int r1 = br.com.xp.dynamic.component.XPDynamicSingleCheckItemView.ColorUtilsCompanion
            int r1 = r1 + 125
            int r4 = r1 % 128
            br.com.xp.dynamic.component.XPDynamicSingleCheckItemView.IsEnabledMessage = r4
            int r1 = r1 % r0
            if (r1 == 0) goto L50
            java.lang.Boolean r1 = r7.getEnabled()
            if (r1 == 0) goto L57
            boolean r1 = r1.booleanValue()
            goto L61
        L50:
            r7.getEnabled()
            r3.hashCode()
            throw r3
        L57:
            int r1 = br.com.xp.dynamic.component.XPDynamicSingleCheckItemView.IsEnabledMessage
            int r1 = r1 + 113
            int r3 = r1 % 128
            br.com.xp.dynamic.component.XPDynamicSingleCheckItemView.ColorUtilsCompanion = r3
            int r1 = r1 % r0
            r1 = 1
        L61:
            r6.setOptionEnabled(r1)
            if (r7 == 0) goto L7f
            java.lang.Boolean r7 = r7.getSelected()
            if (r7 == 0) goto L7f
            int r3 = br.com.xp.dynamic.component.XPDynamicSingleCheckItemView.ColorUtilsCompanion
            int r3 = r3 + 111
            int r4 = r3 % 128
            br.com.xp.dynamic.component.XPDynamicSingleCheckItemView.IsEnabledMessage = r4
            int r3 = r3 % r0
            boolean r7 = r7.booleanValue()
            if (r3 != 0) goto L7e
            r0 = 77
            int r0 = r0 / r2
        L7e:
            r2 = r7
        L7f:
            r6.setChecked(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.XPDynamicSingleCheckItemView.setSingleCheckVO(br.com.xp.dynamic.data.model.SingleCheckVO):void");
    }

    private final CompoundButton.OnCheckedChangeListener getCheckListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = (CompoundButton.OnCheckedChangeListener) this.checkListener.getValue();
        int i4 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return onCheckedChangeListener;
    }

    private static final CompoundButton.OnCheckedChangeListener checkListener_delegate$lambda$2(final XPDynamicSingleCheckItemView xPDynamicSingleCheckItemView, final boolean z) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicSingleCheckItemView, "");
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xp.dynamic.component.XPDynamicSingleCheckItemView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 3;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                XPDynamicSingleCheckItemView xPDynamicSingleCheckItemView2 = this.f$0;
                if (i4 != 0) {
                    XPDynamicSingleCheckItemView.$r8$lambda$9iQJ60rjlaZfnuiTT2z34KlLdoo(xPDynamicSingleCheckItemView2, z, compoundButton, z2);
                } else {
                    XPDynamicSingleCheckItemView.$r8$lambda$9iQJ60rjlaZfnuiTT2z34KlLdoo(xPDynamicSingleCheckItemView2, z, compoundButton, z2);
                    int i5 = 26 / 0;
                }
            }
        };
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return onCheckedChangeListener;
    }

    private static final void checkListener_delegate$lambda$2$lambda$1(XPDynamicSingleCheckItemView xPDynamicSingleCheckItemView, boolean z, CompoundButton compoundButton, boolean z2) {
        XPCheckboxButton xPCheckboxButton;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicSingleCheckItemView, "");
        if (z2) {
            xPDynamicSingleCheckItemView.doCheckAnimation();
            xPDynamicSingleCheckItemView.callListeners();
            return;
        }
        if (z) {
            xPDynamicSingleCheckItemView.doUncheckAnimation();
            xPDynamicSingleCheckItemView.callUncheckListeners();
            return;
        }
        int i4 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            xPCheckboxButton = (XPCheckboxButton) xPDynamicSingleCheckItemView.findViewById(R.id.INotificationSideChannelStub);
            xPCheckboxButton.ColorUtils();
            xPCheckboxButton.setButtonChecked(false);
        } else {
            xPCheckboxButton = (XPCheckboxButton) xPDynamicSingleCheckItemView.findViewById(R.id.INotificationSideChannelStub);
            xPCheckboxButton.ColorUtils();
            xPCheckboxButton.setButtonChecked(true);
        }
        xPCheckboxButton.setOnCheckedChangeListener(xPDynamicSingleCheckItemView.getCheckListener());
    }

    private static final void lambda$4$lambda$3(XPCheckboxButton xPCheckboxButton, XPDynamicSingleCheckItemView xPDynamicSingleCheckItemView, boolean z, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicSingleCheckItemView, "");
        xPCheckboxButton.ColorUtils();
        if (!xPCheckboxButton.ColorUtilsCompanion()) {
            xPCheckboxButton.setButtonChecked(true);
            xPDynamicSingleCheckItemView.doCheckAnimation();
            xPDynamicSingleCheckItemView.callListeners();
        } else if (z) {
            int i2 = ColorUtilsCompanion + 119;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            xPCheckboxButton.setButtonChecked(false);
            xPDynamicSingleCheckItemView.doUncheckAnimation();
            xPDynamicSingleCheckItemView.callUncheckListeners();
        }
        xPCheckboxButton.setOnCheckedChangeListener(xPDynamicSingleCheckItemView.getCheckListener());
        int i4 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 65 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x001b A[PHI: r1
      0x001b: PHI (r1v5 br.com.xp.dynamic.data.model.SingleCheckVO) = (r1v4 br.com.xp.dynamic.data.model.SingleCheckVO), (r1v9 br.com.xp.dynamic.data.model.SingleCheckVO) binds: [B:30:0x0019, B:27:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void callListeners() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.component.XPDynamicSingleCheckItemView.IsEnabledMessage
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xp.dynamic.component.XPDynamicSingleCheckItemView.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            br.com.xp.dynamic.data.model.SingleCheckVO r1 = r5.singleCheckVO
            r2 = 33
            int r2 = r2 / 0
            if (r1 == 0) goto L39
            goto L1b
        L17:
            br.com.xp.dynamic.data.model.SingleCheckVO r1 = r5.singleCheckVO
            if (r1 == 0) goto L39
        L1b:
            java.util.List<kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit>> r2 = r5.onCheckListener
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L23:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L39
            java.lang.Object r3 = r2.next()
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            if (r3 == 0) goto L23
            java.lang.String r4 = r1.getValue()
            r3.invoke(r4)
            goto L23
        L39:
            int r1 = br.com.xp.dynamic.component.XPDynamicSingleCheckItemView.IsEnabledMessage
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xp.dynamic.component.XPDynamicSingleCheckItemView.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.XPDynamicSingleCheckItemView.callListeners():void");
    }

    private final void callUncheckListeners() {
        int i = 2 % 2;
        SingleCheckVO singleCheckVO = this.singleCheckVO;
        if (singleCheckVO != null) {
            Iterator<T> it = this.onUncheckListener.iterator();
            int i2 = IsEnabledMessage + 95;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            while (it.hasNext()) {
                Function1 function1 = (Function1) it.next();
                if (function1 != null) {
                    int i4 = IsEnabledMessage + 123;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    function1.invoke(singleCheckVO.getValue());
                }
            }
        }
        int i6 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private final void doCheckAnimation() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TextView textView = (TextView) findViewById(R.id.MediaBrowserCompatMediaBrowserImplApi211);
        Object obj = null;
        textView.setTypeface(null, 1);
        Intrinsics.checkNotNull(textView);
        TextView textView2 = textView;
        ViewExtensionsKt.IsEnabledMessage(textView2, 1.0f, SpringAnimationType.IsEnabledMessageCompanion);
        ViewExtensionsKt.IsEnabledMessage(textView2, 1.0f, SpringAnimationType.ToggleMessageCompanion);
        int i4 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void doUncheckAnimation() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ((TextView) findViewById(R.id.MediaBrowserCompatMediaBrowserImplApi211)).setTypeface(null, 0);
        int i4 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void setChecked$default(XPDynamicSingleCheckItemView xPDynamicSingleCheckItemView, boolean z, boolean z2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 31;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setChecked");
        }
        if ((i & 2) != 0) {
            int i6 = i4 + 99;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            z2 = true;
        }
        xPDynamicSingleCheckItemView.setChecked(z, z2);
    }

    public final void setChecked(boolean isChecked, boolean isEnabled) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XPCheckboxButton xPCheckboxButton = (XPCheckboxButton) findViewById(R.id.INotificationSideChannelStub);
        if (xPCheckboxButton != null) {
            xPCheckboxButton.ColorUtils();
            xPCheckboxButton.setButtonChecked(isChecked);
            if (xPCheckboxButton.ColorUtilsCompanion()) {
                doCheckAnimation();
                callListeners();
            } else {
                doUncheckAnimation();
                callUncheckListeners();
            }
            if (!isEnabled) {
                xPCheckboxButton.ColorUtils();
                setOnClickListener(null);
                return;
            }
            int i4 = IsEnabledMessage + 111;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                xPCheckboxButton.setOnCheckedChangeListener(getCheckListener());
            } else {
                xPCheckboxButton.setOnCheckedChangeListener(getCheckListener());
                int i5 = 93 / 0;
            }
        }
    }

    public final void setOptionEnabled(boolean isEnabled) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ((XPCheckboxButton) findViewById(R.id.INotificationSideChannelStub)).setButtonEnabled(isEnabled);
        int i4 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setOnUncheckListener(List<Function1<String, Unit>> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.onUncheckListener = list;
        int i4 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setOnCheckListener(List<Function1<String, Unit>> list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.onCheckListener = list;
        int i4 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final SingleCheckVO getSingleCheckVO() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.singleCheckVO;
        }
        throw null;
    }

    public final List<Function1<String, Unit>> getOnUncheckListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<Function1<String, Unit>> list = this.onUncheckListener;
        int i5 = i3 + 3;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Function1<String, Unit>> getOnCheckListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<Function1<String, Unit>> list = this.onCheckListener;
        int i5 = i3 + 27;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX INFO: renamed from: instrumented$1$new$-Landroid-content-Context-Z-V */
    private static /* synthetic */ void m160instrumented$1$new$LandroidcontentContextZV(XPCheckboxButton xPCheckboxButton, XPDynamicSingleCheckItemView xPDynamicSingleCheckItemView, boolean z, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            lambda$4$lambda$3(xPCheckboxButton, xPDynamicSingleCheckItemView, z, view);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 47;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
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

    public static /* synthetic */ void $r8$lambda$Q3hgQuOYWm8l1us13R88KXL2WFM(XPCheckboxButton xPCheckboxButton, XPDynamicSingleCheckItemView xPDynamicSingleCheckItemView, boolean z, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        m160instrumented$1$new$LandroidcontentContextZV(xPCheckboxButton, xPDynamicSingleCheckItemView, z, view);
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ CompoundButton.OnCheckedChangeListener $r8$lambda$LgYqehCx2QrNJTuDOMmrn0wXsv8(XPDynamicSingleCheckItemView xPDynamicSingleCheckItemView, boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListenerCheckListener_delegate$lambda$2 = checkListener_delegate$lambda$2(xPDynamicSingleCheckItemView, z);
        int i4 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return onCheckedChangeListenerCheckListener_delegate$lambda$2;
    }

    public static /* synthetic */ void $r8$lambda$9iQJ60rjlaZfnuiTT2z34KlLdoo(XPDynamicSingleCheckItemView xPDynamicSingleCheckItemView, boolean z, CompoundButton compoundButton, boolean z2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        checkListener_delegate$lambda$2$lambda$1(xPDynamicSingleCheckItemView, z, compoundButton, z2);
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
