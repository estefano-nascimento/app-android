package br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation;

import androidx.view.MutableLiveData;
import br.com.xp.push.shoppingCart.data.model.XPPushSignContent;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import io.reactivex.subjects.PublishSubject;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0011R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u000f\u0010\u0016R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/sign/presentation/PushSignViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;", "p0", "Lio/reactivex/subjects/PublishSubject;", "", "p1", "<init>", "(Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;Lio/reactivex/subjects/PublishSubject;)V", "", "onCreate", "()V", "ColorUtilsCompanion", "FlutterError", "Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;", "IsEnabledMessageCompanion", "Lio/reactivex/subjects/PublishSubject;", "Z", "IsEnabledMessage", "Landroidx/lifecycle/MutableLiveData;", "", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushSignViewModel extends BaseViewModel {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    private final MutableLiveData<Boolean> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean IsEnabledMessage;
    private final XPPushSignContent FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<String> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final PublishSubject<Boolean> ColorUtilsCompanion;

    @Inject
    public PushSignViewModel(XPPushSignContent xPPushSignContent, PublishSubject<Boolean> publishSubject) {
        Intrinsics.checkNotNullParameter(xPPushSignContent, "");
        Intrinsics.checkNotNullParameter(publishSubject, "");
        this.FlutterError = xPPushSignContent;
        this.ColorUtilsCompanion = publishSubject;
        this.IsEnabledMessageCompanion = new MutableLiveData<>();
        this.ColorUtils = new MutableLiveData<>();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            super.onCreate();
            this.IsEnabledMessageCompanion.setValue(this.FlutterError.getTitle());
        } else {
            super.onCreate();
            this.IsEnabledMessageCompanion.setValue(this.FlutterError.getTitle());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        boolean z = !this.IsEnabledMessage;
        this.IsEnabledMessage = z;
        this.ColorUtils.setValue(Boolean.valueOf(z));
        this.ColorUtilsCompanion.onNext(Boolean.valueOf(this.IsEnabledMessage));
        int i4 = WakelockPlusApi + 123;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final MutableLiveData<String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 67;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<String> mutableLiveData = this.IsEnabledMessageCompanion;
        int i5 = i2 + 39;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 96 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<Boolean> ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 65;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.ColorUtils;
        int i5 = i2 + 21;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }
}
