package br.com.xpinc.termspolicy.ui.detail;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import androidx.view.Transformations;
import br.com.xpinc.termspolicy.ui.base.TermsPolicyBaseViewModel;
import br.com.xpinc.termspolicy.ui.data.TermsPolicyRepository;
import br.com.xpinc.termspolicy.ui.lgpd.dialog.TermAccordanceState;
import br.com.xpinc.termspolicy.ui.lgpd.dialog.TermDetailContentState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0007¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\t\u0010\u0015R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00160\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/detail/TermsPolicyDetailViewModel;", "Lbr/com/xpinc/termspolicy/ui/base/TermsPolicyBaseViewModel;", "Lbr/com/xpinc/termspolicy/ui/data/TermsPolicyRepository;", "p0", "<init>", "(Lbr/com/xpinc/termspolicy/ui/data/TermsPolicyRepository;)V", "", "ColorUtilsCompanion", "()V", "FlutterError", "Lbr/com/xpinc/termspolicy/ui/data/TermsPolicyRepository;", "ColorUtils", "Landroidx/lifecycle/MutableLiveData;", "", "Landroidx/lifecycle/MutableLiveData;", "IsEnabledMessageCompanion", "()Landroidx/lifecycle/MutableLiveData;", "IsEnabledMessage", "Landroidx/lifecycle/LiveData;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermDetailContentState;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermAccordanceState;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsPolicyDetailViewModel extends TermsPolicyBaseViewModel {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LiveData<TermAccordanceState> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Integer> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TermsPolicyRepository ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<Integer> FlutterError;
    private final LiveData<TermDetailContentState> IsEnabledMessageCompanion;

    public static final /* synthetic */ TermsPolicyRepository FlutterError(TermsPolicyDetailViewModel termsPolicyDetailViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 41;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyRepository termsPolicyRepository = termsPolicyDetailViewModel.ColorUtils;
        if (i3 == 0) {
            return termsPolicyRepository;
        }
        throw null;
    }

    public TermsPolicyDetailViewModel(TermsPolicyRepository termsPolicyRepository) {
        Intrinsics.checkNotNullParameter(termsPolicyRepository, "");
        this.ColorUtils = termsPolicyRepository;
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.IsEnabledMessage = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this.FlutterError = mutableLiveData2;
        this.IsEnabledMessageCompanion = Transformations.switchMap(mutableLiveData, new Function1() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 91;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                TermsPolicyDetailViewModel termsPolicyDetailViewModel = this.ColorUtils;
                Integer num = (Integer) obj;
                if (i3 == 0) {
                    return TermsPolicyDetailViewModel.IsEnabledMessageCompanion(termsPolicyDetailViewModel, num);
                }
                LiveData liveDataIsEnabledMessageCompanion = TermsPolicyDetailViewModel.IsEnabledMessageCompanion(termsPolicyDetailViewModel, num);
                int i4 = 34 / 0;
                return liveDataIsEnabledMessageCompanion;
            }
        });
        this.ColorUtilsCompanion = Transformations.switchMap(mutableLiveData2, new Function1() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 9;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    TermsPolicyDetailViewModel.ColorUtilsCompanion(this.ColorUtils, (Integer) obj);
                    throw null;
                }
                LiveData liveDataColorUtilsCompanion = TermsPolicyDetailViewModel.ColorUtilsCompanion(this.ColorUtils, (Integer) obj);
                int i3 = IsEnabledMessageCompanion + 75;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 61 / 0;
                }
                return liveDataColorUtilsCompanion;
            }
        });
    }

    private static final LiveData ColorUtils(TermsPolicyDetailViewModel termsPolicyDetailViewModel, Integer num) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(termsPolicyDetailViewModel, "");
        LiveData liveDataIsEnabledMessageCompanion = TermsPolicyBaseViewModel.IsEnabledMessageCompanion(new TermsPolicyDetailViewModel$contentState$1$1(termsPolicyDetailViewModel, num, null), new TermsPolicyDetailViewModel$contentState$1$2(null));
        int i2 = WakelockPlusApiCompanion + 47;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return liveDataIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static final LiveData FlutterError(TermsPolicyDetailViewModel termsPolicyDetailViewModel, Integer num) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(termsPolicyDetailViewModel, "");
        LiveData liveDataIsEnabledMessageCompanion = TermsPolicyBaseViewModel.IsEnabledMessageCompanion(new TermsPolicyDetailViewModel$accordanceState$1$1(num, termsPolicyDetailViewModel, null), new TermsPolicyDetailViewModel$accordanceState$1$2(null));
        int i2 = ToggleMessageCompanion + 41;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return liveDataIsEnabledMessageCompanion;
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer value = this.IsEnabledMessage.getValue();
        if (value != null) {
            int i4 = ToggleMessageCompanion + 21;
            WakelockPlusApiCompanion = i4 % 128;
            Integer num = value;
            if (i4 % 2 != 0) {
                this.FlutterError.setValue(Integer.valueOf(num.intValue()));
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            this.FlutterError.setValue(Integer.valueOf(num.intValue()));
            int i5 = ToggleMessageCompanion + 83;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    public final MutableLiveData<Integer> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        MutableLiveData<Integer> mutableLiveData = this.IsEnabledMessage;
        int i4 = i3 + 115;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    public final LiveData<TermDetailContentState> FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 49;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        LiveData<TermDetailContentState> liveData = this.IsEnabledMessageCompanion;
        int i4 = i2 + 63;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return liveData;
        }
        throw null;
    }

    public final LiveData<TermAccordanceState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        LiveData<TermAccordanceState> liveData = this.ColorUtilsCompanion;
        int i5 = i3 + 91;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return liveData;
    }

    public static /* synthetic */ LiveData IsEnabledMessageCompanion(TermsPolicyDetailViewModel termsPolicyDetailViewModel, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LiveData liveDataColorUtils = ColorUtils(termsPolicyDetailViewModel, num);
        int i4 = WakelockPlusApiCompanion + 33;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return liveDataColorUtils;
    }

    public static /* synthetic */ LiveData ColorUtilsCompanion(TermsPolicyDetailViewModel termsPolicyDetailViewModel, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LiveData liveDataFlutterError = FlutterError(termsPolicyDetailViewModel, num);
        int i4 = ToggleMessageCompanion + 13;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return liveDataFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
