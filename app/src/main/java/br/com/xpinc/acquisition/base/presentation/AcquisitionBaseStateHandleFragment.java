package br.com.xpinc.acquisition.base.presentation;

import android.view.View;
import android.widget.LinearLayout;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.acquisition.commons.state.AcquisitionSaveStateHandle;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.inputs.SomaTransactions;
import com.xpinc.soma.inputs.SomaUnits;
import com.xpinc.soma.inputs.listener.MinMaxQuantityListener;
import com.xpinc.soma.inputs.vo.SomaUnitsVO;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.toggles.SomaRadioButton;
import java.util.HashMap;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u001bJ'\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u001dJ'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\t\u0010\u001eJ\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\t\u0010 J\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\r\u0010!J\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\r\u0010\"J\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u0012\u0010#"}, d2 = {"Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseStateHandleFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseStateHandleViewModel;", "p0", "Landroid/widget/LinearLayout;", "p1", "", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseStateHandleViewModel;Landroid/widget/LinearLayout;)V", "Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "Lbr/com/xpinc/acquisition/commons/state/AcquisitionSaveStateHandle;", "FlutterError", "(Landroid/widget/LinearLayout;)Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "", "Landroid/view/View;", "p2", "IsEnabledMessageCompanion", "(Ljava/lang/String;Landroid/view/View;Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseStateHandleViewModel;)V", "Lcom/xpinc/soma/inputs/SomaUnits;", "ColorUtils", "(Ljava/lang/String;Lcom/xpinc/soma/inputs/SomaUnits;Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseStateHandleViewModel;)V", "Lcom/xpinc/soma/inputs/SomaTransactions;", "ColorUtilsCompanion", "(Ljava/lang/String;Lcom/xpinc/soma/inputs/SomaTransactions;Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseStateHandleViewModel;)V", "Lcom/xpinc/soma/toggles/SomaCheckBox;", "(Ljava/lang/String;Lcom/xpinc/soma/toggles/SomaCheckBox;Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseStateHandleViewModel;)V", "Lcom/xpinc/soma/toggles/SomaRadioButton;", "(Ljava/lang/String;Lcom/xpinc/soma/toggles/SomaRadioButton;Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseStateHandleViewModel;)V", "(Lbr/com/xpinc/acquisition/commons/state/AcquisitionSaveStateHandle;Ljava/lang/String;Landroid/view/View;)V", "", "(Ljava/lang/Object;Lcom/xpinc/soma/inputs/SomaUnits;)V", "(Ljava/lang/Object;Lcom/xpinc/soma/inputs/SomaTransactions;)V", "(Ljava/lang/Object;Lcom/xpinc/soma/toggles/SomaCheckBox;)V", "(Ljava/lang/Object;Lcom/xpinc/soma/toggles/SomaRadioButton;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class AcquisitionBaseStateHandleFragment extends BaseMvvmFragment {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = ~i;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i3 | i2);
        int i12 = i | i11;
        int i13 = (~(i | i2)) | (~(i7 | i8 | i9)) | i11 | (~(i3 | i));
        int i14 = i3 + i2 + i5 + (1272450877 * i6) + ((-51365948) * i4);
        int i15 = i14 * i14;
        int i16 = ((-261444822) * i3) + 922746880 + ((-1437248296) * i2) + ((-1175803474) * i10) + (i12 * 587901737) + (587901737 * i13) + ((-849346560) * i5) + ((-1881145344) * i6) + ((-578813952) * i4) + ((-124846080) * i15);
        int i17 = (i3 * 1187242746) + 1002376400 + (i2 * 1187242392) + (i10 * (-354)) + (i12 * 177) + (i13 * 177) + (i5 * 1187242569) + (i6 * (-1484311963)) + (i4 * 1141305060) + (i15 * 516358144);
        return i16 + ((i17 * i17) * (-861863936)) != 1 ? ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public AcquisitionBaseStateHandleFragment() {
    }

    public final void IsEnabledMessage(AcquisitionBaseStateHandleViewModel p0, LinearLayout p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.IsEnabledMessageCompanion().observe(getViewLifecycleOwner(), FlutterError(p1));
        int i4 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final SafeObserver<AcquisitionSaveStateHandle> FlutterError(final LinearLayout p0) {
        int i = 2 % 2;
        SafeObserver<AcquisitionSaveStateHandle> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.acquisition.base.presentation.AcquisitionBaseStateHandleFragment$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 17;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                LinearLayout linearLayout = p0;
                if (i4 == 0) {
                    return AcquisitionBaseStateHandleFragment.ColorUtilsCompanion(linearLayout, this, (AcquisitionSaveStateHandle) obj);
                }
                AcquisitionBaseStateHandleFragment.ColorUtilsCompanion(linearLayout, this, (AcquisitionSaveStateHandle) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return safeObserver;
    }

    private static final Unit IsEnabledMessageCompanion(LinearLayout linearLayout, AcquisitionBaseStateHandleFragment acquisitionBaseStateHandleFragment, AcquisitionSaveStateHandle acquisitionSaveStateHandle) {
        View viewFindViewWithTag;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionBaseStateHandleFragment, "");
        Intrinsics.checkNotNullParameter(acquisitionSaveStateHandle, "");
        Iterator<T> it = acquisitionSaveStateHandle.IsEnabledMessageCompanion().iterator();
        while (it.hasNext()) {
            int i2 = IsEnabledMessage + 125;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            String str = (String) it.next();
            if (linearLayout != null && (viewFindViewWithTag = linearLayout.findViewWithTag(str)) != null) {
                IsEnabledMessage(acquisitionSaveStateHandle, str, viewFindViewWithTag);
                int i3 = IsEnabledMessage + 99;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
        }
        return Unit.INSTANCE;
    }

    public static void IsEnabledMessageCompanion(String p0, View p1, AcquisitionBaseStateHandleViewModel p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (p1 instanceof SomaUnits) {
            ColorUtils(p0, (SomaUnits) p1, p2);
            return;
        }
        if (p1 instanceof SomaTransactions) {
            ColorUtilsCompanion(p0, (SomaTransactions) p1, p2);
            return;
        }
        if (p1 instanceof SomaCheckBox) {
            int i2 = ColorUtilsCompanion + 13;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            FlutterError(p0, (SomaCheckBox) p1, p2);
            return;
        }
        if (p1 instanceof SomaRadioButton) {
            IsEnabledMessageCompanion(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 35636828, -35636828, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{p0, (SomaRadioButton) p1, p2}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils());
        }
        int i4 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void ColorUtils(String p0, SomaUnits p1, AcquisitionBaseStateHandleViewModel p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        p2.FlutterError(p0, MapsKt.hashMapOf(TuplesKt.to("selectedQuantity", String.valueOf(p1.getViewObject().WakelockPlusApi))));
        int i4 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static void ColorUtilsCompanion(String p0, SomaTransactions p1, AcquisitionBaseStateHandleViewModel p2) {
        HashMap mapHashMapOf;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            double value = p1.getValue();
            Pair[] pairArr = new Pair[1];
            pairArr[1] = TuplesKt.to("selectedValue", Double.valueOf(value));
            mapHashMapOf = MapsKt.hashMapOf(pairArr);
        } else {
            mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("selectedValue", Double.valueOf(p1.getValue())));
        }
        p2.FlutterError(p0, mapHashMapOf);
        int i3 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 90 / 0;
        }
    }

    private static void FlutterError(String p0, SomaCheckBox p1, AcquisitionBaseStateHandleViewModel p2) {
        HashMap mapHashMapOf;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("IS_CHECKED", String.valueOf(p1.isChecked())));
        } else {
            Pair[] pairArr = new Pair[0];
            pairArr[0] = TuplesKt.to("IS_CHECKED", String.valueOf(p1.isChecked()));
            mapHashMapOf = MapsKt.hashMapOf(pairArr);
        }
        p2.FlutterError(p0, mapHashMapOf);
        int i3 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        HashMap mapHashMapOf;
        String str = (String) objArr[0];
        SomaRadioButton somaRadioButton = (SomaRadioButton) objArr[1];
        AcquisitionBaseStateHandleViewModel acquisitionBaseStateHandleViewModel = (AcquisitionBaseStateHandleViewModel) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("IS_CHECKED", String.valueOf(somaRadioButton.isChecked())));
        } else {
            Pair[] pairArr = new Pair[0];
            pairArr[1] = TuplesKt.to("IS_CHECKED", String.valueOf(somaRadioButton.isChecked()));
            mapHashMapOf = MapsKt.hashMapOf(pairArr);
        }
        acquisitionBaseStateHandleViewModel.FlutterError(str, mapHashMapOf);
        return null;
    }

    private static void IsEnabledMessage(AcquisitionSaveStateHandle p0, String p1, View p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            p0.FlutterError(p1);
            throw null;
        }
        Object objFlutterError = p0.FlutterError(p1);
        if (objFlutterError != null) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 49;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (p2 instanceof SomaUnits) {
                IsEnabledMessage(objFlutterError, (SomaUnits) p2);
                return;
            }
            if (p2 instanceof SomaTransactions) {
                int i6 = i3 + 43;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                FlutterError(objFlutterError, (SomaTransactions) p2);
                int i8 = ColorUtilsCompanion + 105;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                return;
            }
            if (!(p2 instanceof SomaCheckBox)) {
                if (p2 instanceof SomaRadioButton) {
                    IsEnabledMessageCompanion(objFlutterError, (SomaRadioButton) p2);
                }
            } else {
                IsEnabledMessageCompanion(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1405964297, 1405964298, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{objFlutterError, (SomaCheckBox) p2}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils());
                int i10 = ColorUtilsCompanion + 81;
                IsEnabledMessage = i10 % 128;
                int i11 = i10 % 2;
            }
        }
    }

    private static void IsEnabledMessage(Object p0, SomaUnits p1) {
        double d;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            if (p0 instanceof HashMap) {
                String str = (String) ((HashMap) p0).get("selectedQuantity");
                if (str != null) {
                    int i3 = IsEnabledMessage + 75;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    d = Double.parseDouble(str);
                } else {
                    d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                }
                p1.setViewObject(SomaUnitsVO.IsEnabledMessageCompanion(p1.getViewObject(), d));
                MinMaxQuantityListener minMaxListener = p1.getMinMaxListener();
                if (minMaxListener != null) {
                    minMaxListener.ColorUtils(d);
                    return;
                }
                return;
            }
            return;
        }
        boolean z = p0 instanceof HashMap;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void FlutterError(Object p0, SomaTransactions p1) {
        double dDoubleValue;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (p0 instanceof HashMap) {
            int i5 = i2 + 75;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            Double d = (Double) ((HashMap) p0).get("selectedValue");
            if (d != null) {
                int i7 = IsEnabledMessage + 39;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    d.doubleValue();
                    throw null;
                }
                dDoubleValue = d.doubleValue();
            } else {
                dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            }
            p1.setValue(dDoubleValue);
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        boolean z = false;
        Object obj = objArr[0];
        SomaCheckBox somaCheckBox = (SomaCheckBox) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 99 / 0;
            if (!(obj instanceof HashMap)) {
                return null;
            }
        } else if (!(obj instanceof HashMap)) {
            return null;
        }
        String str = (String) ((HashMap) obj).get("IS_CHECKED");
        if (str != null) {
            int i4 = IsEnabledMessage + 85;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            z = Boolean.parseBoolean(str);
        }
        somaCheckBox.setChecked(z);
        return null;
    }

    private static void IsEnabledMessageCompanion(Object p0, SomaRadioButton p1) {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            boolean z2 = p0 instanceof HashMap;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 instanceof HashMap) {
            String str = (String) ((HashMap) p0).get("IS_CHECKED");
            if (str != null) {
                int i3 = ColorUtilsCompanion + 95;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                z = Boolean.parseBoolean(str);
            } else {
                z = false;
            }
            p1.setChecked(z);
        }
        int i5 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    private static void ColorUtilsCompanion(String p0, SomaRadioButton p1, AcquisitionBaseStateHandleViewModel p2) {
        IsEnabledMessageCompanion(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 35636828, -35636828, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{p0, p1, p2}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils());
    }

    private static void FlutterError(Object p0, SomaCheckBox p1) {
        IsEnabledMessageCompanion(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1405964297, 1405964298, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{p0, p1}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(LinearLayout linearLayout, AcquisitionBaseStateHandleFragment acquisitionBaseStateHandleFragment, AcquisitionSaveStateHandle acquisitionSaveStateHandle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(linearLayout, acquisitionBaseStateHandleFragment, acquisitionSaveStateHandle);
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        int i5 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
