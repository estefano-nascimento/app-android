package br.com.xpinc.financecomponenents.warning;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.financecomponenents.databinding.WarningInfoViewBinding;
import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\u0018\u0000  2\u00020\u0001:\u0001 B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0019\u001a\u00020\u00158GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u001d8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/xpinc/financecomponenents/warning/WarningInfoView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "", "warningMessage", "", "setWarningMessages", "(Ljava/util/List;)V", "message", "setErrorMessage", "(Ljava/lang/String;)V", "", "p0", "IsEnabledMessage", "(Z)V", "Landroid/view/LayoutInflater;", "Lkotlin/Lazy;", "ColorUtilsCompanion", "()Landroid/view/LayoutInflater;", "ColorUtils", "Lbr/com/xpinc/financecomponenents/databinding/WarningInfoViewBinding;", "Lbr/com/xpinc/financecomponenents/databinding/WarningInfoViewBinding;", "IsEnabledMessageCompanion", "", "FlutterError", "Ljava/util/List;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WarningInfoView extends LinearLayout {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final WarningInfoViewBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private List<String> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WarningInfoView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.warning.WarningInfoView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 55;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                LayoutInflater layoutInflaterColorUtils = WarningInfoView.ColorUtils(context);
                if (i3 != 0) {
                    int i4 = 94 / 0;
                }
                return layoutInflaterColorUtils;
            }
        });
        WarningInfoViewBinding warningInfoViewBindingFlutterError = WarningInfoViewBinding.FlutterError(ColorUtilsCompanion(), this);
        Intrinsics.checkNotNullExpressionValue(warningInfoViewBindingFlutterError, "");
        this.IsEnabledMessageCompanion = warningInfoViewBindingFlutterError;
        this.ColorUtilsCompanion = new ArrayList();
    }

    private LayoutInflater ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        LayoutInflater layoutInflater = (LayoutInflater) this.ColorUtils.getValue();
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return layoutInflater;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final LayoutInflater IsEnabledMessageCompanion(Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        LayoutInflater layoutInflater = (LayoutInflater) systemService;
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return layoutInflater;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setWarningMessages$default(WarningInfoView warningInfoView, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i3 % 128;
        Object obj2 = null;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            list = null;
        }
        warningInfoView.setWarningMessages(list);
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public final void setWarningMessages(List<String> warningMessage) {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (warningMessage != null) {
            this.ColorUtilsCompanion.addAll(warningMessage);
        }
        List<String> list = warningMessage;
        if (list == null || list.isEmpty()) {
            z = true;
        } else {
            int i3 = IsEnabledMessageCompanion + 107;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            z = false;
        }
        IsEnabledMessage(z);
    }

    public final void setErrorMessage(String message) {
        boolean z;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(message, "");
        this.ColorUtilsCompanion.add(message);
        List<String> list = this.ColorUtilsCompanion;
        if (list == null || list.isEmpty()) {
            int i2 = IsEnabledMessageCompanion + 35;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 / 2;
            }
            z = true;
        } else {
            int i4 = ColorUtilsCompanion + 13;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            z = false;
        }
        IsEnabledMessage(z);
    }

    private final void IsEnabledMessage(boolean p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (p0) {
            int i5 = i2 + 119;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                setVisibility(38);
                return;
            } else {
                setVisibility(8);
                return;
            }
        }
        setVisibility(0);
        this.IsEnabledMessageCompanion.IsEnabledMessage.setText(CollectionsKt.joinToString$default(this.ColorUtilsCompanion, Global.NEWLINE, null, null, 0, null, null, 62, null));
        requestLayout();
        int i6 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/warning/WarningInfoView$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/warning/WarningInfoView;", "p0", "", "", "p1", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/warning/WarningInfoView;Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @BindingAdapter({"warningMessages"})
        @JvmStatic
        public static void ColorUtilsCompanion(WarningInfoView p0, List<String> p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 17;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                p0.setWarningMessages(p1);
            }
            int i4 = IsEnabledMessage + 95;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @BindingAdapter({"warningMessages"})
    @JvmStatic
    public static final void setDisplayedErrorMessages(WarningInfoView warningInfoView, List<String> list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtilsCompanion(warningInfoView, list);
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        int i = ToggleMessage + 3;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ LayoutInflater ColorUtils(Context context) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(context);
        }
        IsEnabledMessageCompanion(context);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
