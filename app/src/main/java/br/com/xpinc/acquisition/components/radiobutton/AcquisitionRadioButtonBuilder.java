package br.com.xpinc.acquisition.components.radiobutton;

import android.content.Context;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonButtonsVO;
import br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonVO;
import br.com.xpinc.acquisition.components.utils.ComponentDependencyListener;
import br.com.xpinc.acquisition.components.utils.NotifyChangeListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\r\u001a\u00020\u00002$\u0010\u0003\u001a \u0012\t\u0012\u00070\t¢\u0006\u0002\b\n\u0012\u000b\u0012\t\u0018\u00010\u000b¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\f0\b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0011\u0010\u0014J*\u0010\r\u001a\u00020\f2\u0019\u0010\u0003\u001a\u0015\u0012\t\u0012\u00070\u0013¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\r\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR6\u0010\u001c\u001a\"\u0012\t\u0012\u00070\t¢\u0006\u0002\b\n\u0012\u000b\u0012\t\u0018\u00010\u000b¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001eR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001f8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b\u0017\u0010!"}, d2 = {"Lbr/com/xpinc/acquisition/components/radiobutton/AcquisitionRadioButtonBuilder;", "Lbr/com/xpinc/acquisition/components/utils/ComponentDependencyListener;", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;", "p1", "<init>", "(Landroid/content/Context;Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;)V", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "", "", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function2;)Lbr/com/xpinc/acquisition/components/radiobutton/AcquisitionRadioButtonBuilder;", "Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonVO;", "Landroid/widget/RadioGroup;", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonVO;)Landroid/widget/RadioGroup;", "", "(DLjava/lang/Double;)V", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;", "FlutterError", "Landroid/widget/RadioGroup;", "Landroid/widget/CompoundButton;", "ColorUtils", "Landroid/widget/CompoundButton;", "Lkotlin/jvm/functions/Function2;", "", "Ljava/util/List;", "()Ljava/util/List;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionRadioButtonBuilder implements ComponentDependencyListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private CompoundButton IsEnabledMessageCompanion;
    private final RadioGroup ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final List<String> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Function2<? super Integer, ? super String, Unit> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final NotifyChangeListener FlutterError;

    public AcquisitionRadioButtonBuilder(Context context, NotifyChangeListener notifyChangeListener) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(notifyChangeListener, "");
        this.FlutterError = notifyChangeListener;
        this.ColorUtilsCompanion = new RadioGroup(context);
        this.IsEnabledMessage = new ArrayList();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/components/radiobutton/AcquisitionRadioButtonBuilder$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final AcquisitionRadioButtonBuilder IsEnabledMessage(Function2<? super Integer, ? super String, Unit> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils = p0;
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = p0;
        int i3 = ToggleMessageCompanion + 37;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return this;
    }

    private static final void ColorUtils(AcquisitionRadioButtonBuilder acquisitionRadioButtonBuilder, AcquisitionRadioButtonButtonsVO acquisitionRadioButtonButtonsVO, int i, AcquisitionRadioButtonVO acquisitionRadioButtonVO, CompoundButton compoundButton, boolean z) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 1;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(acquisitionRadioButtonBuilder, "");
        Intrinsics.checkNotNullParameter(acquisitionRadioButtonButtonsVO, "");
        Intrinsics.checkNotNullParameter(acquisitionRadioButtonVO, "");
        CompoundButton compoundButton2 = acquisitionRadioButtonBuilder.IsEnabledMessageCompanion;
        if (compoundButton2 != null) {
            compoundButton2.setChecked(!z);
        }
        compoundButton.setChecked(z);
        acquisitionRadioButtonBuilder.IsEnabledMessageCompanion = compoundButton;
        if (z) {
            if (!StringsKt.isBlank(acquisitionRadioButtonButtonsVO.getOptionId())) {
                i = Integer.parseInt(acquisitionRadioButtonButtonsVO.getOptionId());
            }
            String sendableData = StringsKt.isBlank(acquisitionRadioButtonVO.getSendableData()) ^ true ? acquisitionRadioButtonVO.getSendableData() : null;
            Function2<? super Integer, ? super String, Unit> function2 = acquisitionRadioButtonBuilder.ColorUtils;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(i), sendableData);
            }
        }
        acquisitionRadioButtonBuilder.FlutterError.IsEnabledMessageCompanion(false, acquisitionRadioButtonVO.getUniqueId());
        if (!acquisitionRadioButtonButtonsVO.getNotifyIds().isEmpty()) {
            for (String str : acquisitionRadioButtonButtonsVO.getNotifyIds()) {
                int i5 = ToggleMessageCompanion + 17;
                Messages_gKt = i5 % 128;
                int i6 = i5 % 2;
                acquisitionRadioButtonBuilder.FlutterError.ColorUtils(acquisitionRadioButtonButtonsVO.getUniqueId(), z);
                int i7 = ToggleMessageCompanion + 7;
                Messages_gKt = i7 % 128;
                int i8 = i7 % 2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.widget.RadioGroup ColorUtilsCompanion(final br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonVO r32) {
        /*
            Method dump skipped, instruction units count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.radiobutton.AcquisitionRadioButtonBuilder.ColorUtilsCompanion(br.com.xpinc.acquisition.components.radiobutton.model.AcquisitionRadioButtonVO):android.widget.RadioGroup");
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final void ColorUtilsCompanion(double p0, Double p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final void IsEnabledMessage(Function1<? super Double, Unit> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final List<String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        List<String> list = this.IsEnabledMessage;
        int i5 = i3 + 25;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = WakelockPlusApiCompanion + 95;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            int i2 = 76 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(AcquisitionRadioButtonBuilder acquisitionRadioButtonBuilder, AcquisitionRadioButtonButtonsVO acquisitionRadioButtonButtonsVO, int i, AcquisitionRadioButtonVO acquisitionRadioButtonVO, CompoundButton compoundButton, boolean z) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 45;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils(acquisitionRadioButtonBuilder, acquisitionRadioButtonButtonsVO, i, acquisitionRadioButtonVO, compoundButton, z);
        int i5 = ToggleMessageCompanion + 123;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }
}
