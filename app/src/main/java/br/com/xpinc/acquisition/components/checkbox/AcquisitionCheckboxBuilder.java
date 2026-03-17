package br.com.xpinc.acquisition.components.checkbox;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.checkbox.model.AcquisitionCheckboxVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO;
import br.com.xpinc.acquisition.components.utils.AcquisitionViewUiUtilsKt;
import br.com.xpinc.acquisition.components.utils.ComponentDependencyListener;
import br.com.xpinc.acquisition.components.utils.NotifyChangeListener;
import com.xpinc.soma.toggles.SomaCheckBox;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\u0018\u0000  2\u00020\u0001:\u0001 B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\r\u001a\u00020\u00002&\u0010\u0003\u001a\"\u0012\t\u0012\u00070\t¢\u0006\u0002\b\n\u0012\u000b\u0012\t\u0018\u00010\u000b¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J*\u0010\u0011\u001a\u00020\f2\u0019\u0010\u0003\u001a\u0015\u0012\t\u0012\u00070\u0013¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0011\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\r\u001a\u00020\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR6\u0010\u001c\u001a\"\u0012\t\u0012\u00070\t¢\u0006\u0002\b\n\u0012\u000b\u0012\t\u0018\u00010\u000b¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001f"}, d2 = {"Lbr/com/xpinc/acquisition/components/checkbox/AcquisitionCheckboxBuilder;", "Lbr/com/xpinc/acquisition/components/utils/ComponentDependencyListener;", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;", "p1", "<init>", "(Landroid/content/Context;Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;)V", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "", "", "FlutterError", "(Lkotlin/jvm/functions/Function2;)Lbr/com/xpinc/acquisition/components/checkbox/AcquisitionCheckboxBuilder;", "Lbr/com/xpinc/acquisition/components/checkbox/model/AcquisitionCheckboxVO;", "Lcom/xpinc/soma/toggles/SomaCheckBox;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/components/checkbox/model/AcquisitionCheckboxVO;)Lcom/xpinc/soma/toggles/SomaCheckBox;", "", "ColorUtilsCompanion", "(DLjava/lang/Double;)V", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;", "ColorUtils", "", "Ljava/util/List;", "IsEnabledMessageCompanion", "()Ljava/util/List;", "Lcom/xpinc/soma/toggles/SomaCheckBox;", "Lkotlin/jvm/functions/Function2;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionCheckboxBuilder implements ComponentDependencyListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SomaCheckBox FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final NotifyChangeListener ColorUtils;
    private final List<String> IsEnabledMessage;
    private Function2<? super Boolean, ? super String, Unit> IsEnabledMessageCompanion;

    public AcquisitionCheckboxBuilder(Context context, NotifyChangeListener notifyChangeListener) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(notifyChangeListener, "");
        this.ColorUtils = notifyChangeListener;
        this.IsEnabledMessage = new ArrayList();
        this.FlutterError = new SomaCheckBox(new ContextThemeWrapper(context, R.style.ICustomTabsServiceStub), null, 0, 0, 14, null);
    }

    public final AcquisitionCheckboxBuilder FlutterError(Function2<? super Boolean, ? super String, Unit> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 31;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.IsEnabledMessageCompanion = p0;
        int i5 = i2 + 119;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return this;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/components/checkbox/AcquisitionCheckboxBuilder$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final void ColorUtilsCompanion(AcquisitionCheckboxVO acquisitionCheckboxVO, AcquisitionCheckboxBuilder acquisitionCheckboxBuilder, boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(acquisitionCheckboxVO, "");
            Intrinsics.checkNotNullParameter(acquisitionCheckboxBuilder, "");
            acquisitionCheckboxVO.getBlockScreen();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(acquisitionCheckboxVO, "");
        Intrinsics.checkNotNullParameter(acquisitionCheckboxBuilder, "");
        if (acquisitionCheckboxVO.getBlockScreen()) {
            int i3 = WakelockPlusApi + 121;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            acquisitionCheckboxBuilder.ColorUtils.IsEnabledMessageCompanion(!z, acquisitionCheckboxVO.getUniqueId());
            int i5 = WakelockPlusApi + 27;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        if (acquisitionCheckboxVO.getReplaceMaximumValue() && z) {
            int i7 = FlutterError + 11;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
            acquisitionCheckboxBuilder.ColorUtils.IsEnabledMessageCompanion(acquisitionCheckboxVO.getUniqueId());
        }
        Function2<? super Boolean, ? super String, Unit> function2 = acquisitionCheckboxBuilder.IsEnabledMessageCompanion;
        if (function2 != null) {
            int i9 = FlutterError + 71;
            WakelockPlusApi = i9 % 128;
            int i10 = i9 % 2;
            function2.invoke(Boolean.valueOf(z), acquisitionCheckboxVO.getSendableData());
        }
    }

    public final SomaCheckBox IsEnabledMessage(final AcquisitionCheckboxVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SomaCheckBox somaCheckBox = this.FlutterError;
        somaCheckBox.setTag(p0.getUniqueId());
        somaCheckBox.setText(p0.getLabel());
        somaCheckBox.setChecked(p0.isChecked());
        somaCheckBox.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        IsEnabledMessageCompanion().addAll(p0.getNotifyIds());
        somaCheckBox.setBoxPadding(somaCheckBox.getContext().getResources().getDimension(R.dimen.Messages_gKt));
        somaCheckBox.setChecked(p0.isChecked());
        Function2<? super Boolean, ? super String, Unit> function2 = this.IsEnabledMessageCompanion;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(p0.isChecked()), p0.getSendableData());
        }
        if (!(!somaCheckBox.isChecked())) {
            int i2 = WakelockPlusApi + 83;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                p0.getBlockScreen();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (!(!p0.getBlockScreen())) {
                this.ColorUtils.IsEnabledMessageCompanion(false, p0.getUniqueId());
                int i3 = WakelockPlusApi + 19;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
            }
        }
        somaCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.acquisition.components.checkbox.AcquisitionCheckboxBuilder$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 95;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                AcquisitionCheckboxBuilder.IsEnabledMessageCompanion(p0, this, z);
                int i8 = IsEnabledMessage + 3;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
            }
        });
        AcquisitionViewUiUtilsKt.IsEnabledMessageCompanion(somaCheckBox, new AcquisitionComponentSpacingVO(0, 0, R.dimen._CREATION, R.dimen._CREATION, 3, null));
        return somaCheckBox;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final void ColorUtilsCompanion(double p0, Double p1) {
        SomaCheckBox somaCheckBox;
        boolean z;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            somaCheckBox = this.FlutterError;
            z = true;
        } else {
            somaCheckBox = this.FlutterError;
            z = false;
        }
        somaCheckBox.setChecked(z);
        int i3 = FlutterError + 91;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final void IsEnabledMessage(Function1<? super Double, Unit> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 52 / 0;
        }
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final List<String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<String> list = this.IsEnabledMessage;
        int i5 = i3 + 93;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 52 / 0;
        }
        return list;
    }

    static {
        int i = WakelockPlusApiCompanion + 65;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(AcquisitionCheckboxVO acquisitionCheckboxVO, AcquisitionCheckboxBuilder acquisitionCheckboxBuilder, boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(acquisitionCheckboxVO, acquisitionCheckboxBuilder, z);
        if (i3 == 0) {
            throw null;
        }
    }
}
