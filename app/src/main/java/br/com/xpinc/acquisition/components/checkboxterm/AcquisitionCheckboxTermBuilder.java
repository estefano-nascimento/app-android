package br.com.xpinc.acquisition.components.checkboxterm;

import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xp.xpviewcomponents.databinding.ItemRadioBinding;
import br.com.xpinc.acquisition.components.checkboxterm.model.AcquisitionCheckboxTermVO;
import br.com.xpinc.acquisition.components.databinding.AcquisitionCheckboxTermViewBinding;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.utils.ComponentDependencyListener;
import br.com.xpinc.acquisition.components.utils.NotifyChangeListener;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.LinkText;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\f\u001a\u00020\u00002\u0019\u0010\u0003\u001a\u0015\u0012\u000b\u0012\t\u0018\u00010\t¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\f\u0010\rJ5\u0010\u0011\u001a\u00020\u00002&\u0010\u0003\u001a\"\u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\n\u0012\u000b\u0012\t\u0018\u00010\u0010¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00172\b\u0010\u0005\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0015\u0010\u0018J*\u0010\u0019\u001a\u00020\u000b2\u0019\u0010\u0003\u001a\u0015\u0012\t\u0012\u00070\u0017¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00100\u001c8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\f\u0010\u001eR\u0014\u0010\u0011\u001a\u00020\u00148\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R+\u0010\u001f\u001a\u0017\u0012\u000b\u0012\t\u0018\u00010\t¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010!R6\u0010\u0019\u001a\"\u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\n\u0012\u000b\u0012\t\u0018\u00010\u0010¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\""}, d2 = {"Lbr/com/xpinc/acquisition/components/checkboxterm/AcquisitionCheckboxTermBuilder;", "Lbr/com/xpinc/acquisition/components/utils/ComponentDependencyListener;", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;", "p1", "<init>", "(Landroid/content/Context;Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;)V", "Lkotlin/Function1;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "Lkotlin/ParameterName;", "", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/acquisition/components/checkboxterm/AcquisitionCheckboxTermBuilder;", "Lkotlin/Function2;", "", "", "FlutterError", "(Lkotlin/jvm/functions/Function2;)Lbr/com/xpinc/acquisition/components/checkboxterm/AcquisitionCheckboxTermBuilder;", "Lbr/com/xpinc/acquisition/components/checkboxterm/model/AcquisitionCheckboxTermVO;", "Lbr/com/xpinc/acquisition/components/checkboxterm/AcquisitionCheckboxTermView;", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/components/checkboxterm/model/AcquisitionCheckboxTermVO;)Lbr/com/xpinc/acquisition/components/checkboxterm/AcquisitionCheckboxTermView;", "", "(DLjava/lang/Double;)V", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;", "", "Ljava/util/List;", "()Ljava/util/List;", "ColorUtils", "Lbr/com/xpinc/acquisition/components/checkboxterm/AcquisitionCheckboxTermView;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionCheckboxTermBuilder implements ComponentDependencyListener {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AcquisitionCheckboxTermView FlutterError;
    private final NotifyChangeListener ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Function2<? super Boolean, ? super String, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<String> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Function1<? super AcquisitionActionVO, Unit> ColorUtils;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = i5 | i7 | (~i4);
        int i9 = ~i5;
        int i10 = (~(i4 | i7)) | (~(i7 | i9));
        int i11 = i6 + i5 + i3 + ((-92689393) * i2) + (1942122663 * i);
        int i12 = i11 * i11;
        int i13 = (((-665130586) * i6) - 357761024) + ((-674687396) * i5) + (4778405 * i8) + (i9 * (-4778405)) + ((-4778405) * i10) + ((-669908992) * i3) + ((-1056047104) * i2) + ((-742522880) * i) + ((-592117760) * i12);
        int i14 = (i6 * 1048061654) + 1366922925 + (i5 * 1048062268) + (i8 * (-307)) + (i9 * StatusLine.HTTP_TEMP_REDIRECT) + (i10 * StatusLine.HTTP_TEMP_REDIRECT) + (i3 * 1048061961) + (i2 * 439444615) + (i * (-1279783457)) + (i12 * 173867008);
        return i13 + ((i14 * i14) * (-1898250240)) != 1 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    public AcquisitionCheckboxTermBuilder(Context context, NotifyChangeListener notifyChangeListener) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(notifyChangeListener, "");
        this.ColorUtilsCompanion = notifyChangeListener;
        this.IsEnabledMessageCompanion = new ArrayList();
        this.FlutterError = new AcquisitionCheckboxTermView(context, null, 2, null);
    }

    public final AcquisitionCheckboxTermBuilder FlutterError(Function2<? super Boolean, ? super String, Unit> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 103;
        ToggleMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            this.IsEnabledMessage = p0;
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessage = p0;
        int i4 = i2 + 77;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return this;
        }
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(AcquisitionCheckboxTermBuilder acquisitionCheckboxTermBuilder, AcquisitionCheckboxTermVO acquisitionCheckboxTermVO) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(acquisitionCheckboxTermBuilder, "");
            Intrinsics.checkNotNullParameter(acquisitionCheckboxTermVO, "");
            Function1<? super AcquisitionActionVO, Unit> function1 = acquisitionCheckboxTermBuilder.ColorUtils;
            throw null;
        }
        Intrinsics.checkNotNullParameter(acquisitionCheckboxTermBuilder, "");
        Intrinsics.checkNotNullParameter(acquisitionCheckboxTermVO, "");
        Function1<? super AcquisitionActionVO, Unit> function12 = acquisitionCheckboxTermBuilder.ColorUtils;
        if (function12 != null) {
            function12.invoke(acquisitionCheckboxTermVO.getAction());
            int i3 = ToggleMessage + 81;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public final AcquisitionCheckboxTermView ColorUtilsCompanion(final AcquisitionCheckboxTermVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        AcquisitionCheckboxTermViewBinding binding = this.FlutterError.getBinding();
        binding.IsEnabledMessage().setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        this.FlutterError.setTag(p0.getUniqueId());
        binding.ColorUtilsCompanion.setText(p0.getLabel());
        LinkText linkText = binding.FlutterError;
        linkText.setText(p0.getLabelLinkText());
        linkText.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.acquisition.components.checkboxterm.AcquisitionCheckboxTermBuilder$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 73;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionCheckboxTermBuilder acquisitionCheckboxTermBuilder = this.IsEnabledMessage;
                if (i4 != 0) {
                    AcquisitionCheckboxTermBuilder.IsEnabledMessage(acquisitionCheckboxTermBuilder, p0, view);
                } else {
                    AcquisitionCheckboxTermBuilder.IsEnabledMessage(acquisitionCheckboxTermBuilder, p0, view);
                    throw null;
                }
            }
        });
        IsEnabledMessageCompanion().addAll(p0.getNotifyIds());
        Function2<? super Boolean, ? super String, Unit> function2 = this.IsEnabledMessage;
        if (function2 != null) {
            int i2 = ToggleMessage + 25;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                function2.invoke(Boolean.valueOf(p0.isChecked()), p0.getSendableData());
                throw null;
            }
            function2.invoke(Boolean.valueOf(p0.isChecked()), p0.getSendableData());
        }
        SomaCheckBox somaCheckBox = binding.IsEnabledMessageCompanion;
        somaCheckBox.setChecked(p0.isChecked());
        somaCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.acquisition.components.checkboxterm.AcquisitionCheckboxTermBuilder$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 87;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    Object[] objArr = {p0, this, Boolean.valueOf(z)};
                    int iIsEnabledMessage = ItemRadioBinding.IsEnabledMessage();
                    AcquisitionCheckboxTermBuilder.ColorUtils(ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), iIsEnabledMessage, 641468976, -641468976, objArr);
                    return;
                }
                Object[] objArr2 = {p0, this, Boolean.valueOf(z)};
                int iIsEnabledMessage2 = ItemRadioBinding.IsEnabledMessage();
                AcquisitionCheckboxTermBuilder.ColorUtils(ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), iIsEnabledMessage2, 641468976, -641468976, objArr2);
                throw null;
            }
        });
        AcquisitionCheckboxTermView acquisitionCheckboxTermView = this.FlutterError;
        int i3 = ToggleMessageCompanion + 77;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return acquisitionCheckboxTermView;
        }
        throw null;
    }

    private static final void IsEnabledMessage(AcquisitionCheckboxTermVO acquisitionCheckboxTermVO, AcquisitionCheckboxTermBuilder acquisitionCheckboxTermBuilder, boolean z) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionCheckboxTermVO, "");
        Intrinsics.checkNotNullParameter(acquisitionCheckboxTermBuilder, "");
        if (acquisitionCheckboxTermVO.getBlockScreen()) {
            int i2 = ToggleMessageCompanion + 27;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                acquisitionCheckboxTermBuilder.ColorUtilsCompanion.IsEnabledMessageCompanion(z, acquisitionCheckboxTermVO.getUniqueId());
            } else {
                acquisitionCheckboxTermBuilder.ColorUtilsCompanion.IsEnabledMessageCompanion(!z, acquisitionCheckboxTermVO.getUniqueId());
            }
        }
        if (acquisitionCheckboxTermVO.getReplaceMaximumValue()) {
            int i3 = ToggleMessage + 35;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (z) {
                acquisitionCheckboxTermBuilder.ColorUtilsCompanion.IsEnabledMessageCompanion(acquisitionCheckboxTermVO.getUniqueId());
            }
        }
        Function2<? super Boolean, ? super String, Unit> function2 = acquisitionCheckboxTermBuilder.IsEnabledMessage;
        if (function2 != null) {
            int i5 = ToggleMessage + 3;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            function2.invoke(Boolean.valueOf(z), acquisitionCheckboxTermVO.getSendableData());
            if (i6 != 0) {
                throw null;
            }
        }
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final void ColorUtilsCompanion(double p0, Double p1) {
        SomaCheckBox somaCheckBox;
        boolean z;
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            somaCheckBox = this.FlutterError.getBinding().IsEnabledMessageCompanion;
            z = true;
        } else {
            somaCheckBox = this.FlutterError.getBinding().IsEnabledMessageCompanion;
            z = false;
        }
        somaCheckBox.setChecked(z);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        AcquisitionCheckboxTermBuilder acquisitionCheckboxTermBuilder = (AcquisitionCheckboxTermBuilder) objArr[0];
        AcquisitionCheckboxTermVO acquisitionCheckboxTermVO = (AcquisitionCheckboxTermVO) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(acquisitionCheckboxTermBuilder, acquisitionCheckboxTermVO);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 15;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return null;
            }
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        AcquisitionCheckboxTermVO acquisitionCheckboxTermVO = (AcquisitionCheckboxTermVO) objArr[0];
        AcquisitionCheckboxTermBuilder acquisitionCheckboxTermBuilder = (AcquisitionCheckboxTermBuilder) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(acquisitionCheckboxTermVO, acquisitionCheckboxTermBuilder, zBooleanValue);
        int i4 = ToggleMessage + 3;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
        return null;
    }

    public final AcquisitionCheckboxTermBuilder IsEnabledMessageCompanion(Function1<? super AcquisitionActionVO, Unit> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = p0;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessageCompanion + 19;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return this;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final void IsEnabledMessage(Function1<? super Double, Unit> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final List<String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(AcquisitionCheckboxTermBuilder acquisitionCheckboxTermBuilder, AcquisitionCheckboxTermVO acquisitionCheckboxTermVO, View view) {
        int iIsEnabledMessage = ItemRadioBinding.IsEnabledMessage();
        int iIsEnabledMessage2 = ItemRadioBinding.IsEnabledMessage();
        ColorUtils(ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), iIsEnabledMessage2, iIsEnabledMessage, 1300821580, -1300821579, new Object[]{acquisitionCheckboxTermBuilder, acquisitionCheckboxTermVO, view});
    }

    public static /* synthetic */ void IsEnabledMessage(AcquisitionCheckboxTermBuilder acquisitionCheckboxTermBuilder, AcquisitionCheckboxTermVO acquisitionCheckboxTermVO, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessage = ItemRadioBinding.IsEnabledMessage();
            int iIsEnabledMessage2 = ItemRadioBinding.IsEnabledMessage();
            ColorUtils(ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), iIsEnabledMessage2, iIsEnabledMessage, 1300821580, -1300821579, new Object[]{acquisitionCheckboxTermBuilder, acquisitionCheckboxTermVO, view});
            return;
        }
        int iIsEnabledMessage3 = ItemRadioBinding.IsEnabledMessage();
        int iIsEnabledMessage4 = ItemRadioBinding.IsEnabledMessage();
        ColorUtils(ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), iIsEnabledMessage4, iIsEnabledMessage3, 1300821580, -1300821579, new Object[]{acquisitionCheckboxTermBuilder, acquisitionCheckboxTermVO, view});
        throw null;
    }

    public static /* synthetic */ void ColorUtils(AcquisitionCheckboxTermVO acquisitionCheckboxTermVO, AcquisitionCheckboxTermBuilder acquisitionCheckboxTermBuilder, boolean z) {
        Object[] objArr = {acquisitionCheckboxTermVO, acquisitionCheckboxTermBuilder, Boolean.valueOf(z)};
        int iIsEnabledMessage = ItemRadioBinding.IsEnabledMessage();
        ColorUtils(ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), iIsEnabledMessage, 641468976, -641468976, objArr);
    }
}
