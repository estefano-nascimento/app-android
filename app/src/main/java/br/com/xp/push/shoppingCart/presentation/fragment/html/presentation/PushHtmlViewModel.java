package br.com.xp.push.shoppingCart.presentation.fragment.html.presentation;

import androidx.view.MutableLiveData;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushPdf;
import br.com.xp.push.shoppingCart.presentation.fragment.html.domain.PushHtmlInteractor;
import br.com.xp.push.shoppingCart.presentation.fragment.html.presentation.PushHtmlViewModelState;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0013\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00150\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;", "p0", "Lbr/com/xp/push/shoppingCart/presentation/fragment/html/domain/PushHtmlInteractor;", "p1", "<init>", "(Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;Lbr/com/xp/push/shoppingCart/presentation/fragment/html/domain/PushHtmlInteractor;)V", "", "onCreate", "()V", "ColorUtilsCompanion", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;", "FlutterError", "ColorUtils", "Lbr/com/xp/push/shoppingCart/presentation/fragment/html/domain/PushHtmlInteractor;", "IsEnabledMessageCompanion", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlViewModelState;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushHtmlViewModel extends BaseViewModel {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PushHtmlInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final XPDynamicPushPdf FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<String> ColorUtilsCompanion;
    private final MutableLiveData<String> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<PushHtmlViewModelState> ColorUtils;

    @Inject
    public PushHtmlViewModel(XPDynamicPushPdf xPDynamicPushPdf, PushHtmlInteractor pushHtmlInteractor) {
        Intrinsics.checkNotNullParameter(pushHtmlInteractor, "");
        this.FlutterError = xPDynamicPushPdf;
        this.IsEnabledMessageCompanion = pushHtmlInteractor;
        this.ColorUtils = new MutableLiveData<>();
        this.ColorUtilsCompanion = new MutableLiveData<>();
        this.IsEnabledMessage = new MutableLiveData<>();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            super.onCreate();
            XPDynamicPushPdf xPDynamicPushPdf = this.FlutterError;
            if (xPDynamicPushPdf != null) {
                this.ColorUtilsCompanion.setValue(xPDynamicPushPdf.getTitle());
                this.IsEnabledMessage.setValue(xPDynamicPushPdf.getHeader());
                if (!StringsKt.isBlank(xPDynamicPushPdf.getUrl())) {
                    this.ColorUtils.setValue(new PushHtmlViewModelState.LoadWebView(xPDynamicPushPdf.getUrl(), this.IsEnabledMessageCompanion.IsEnabledMessageCompanion()));
                    return;
                }
                this.ColorUtils.setValue(PushHtmlViewModelState.Error.INSTANCE);
            }
            int i3 = ToggleMessageCompanion + 33;
            Messages_gKt = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        super.onCreate();
        throw null;
    }

    public final MutableLiveData<String> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        MutableLiveData<String> mutableLiveData = this.ColorUtilsCompanion;
        int i5 = i3 + 15;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<String> ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        MutableLiveData<String> mutableLiveData = this.IsEnabledMessage;
        int i4 = i3 + 39;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<PushHtmlViewModelState> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        MutableLiveData<PushHtmlViewModelState> mutableLiveData = this.ColorUtils;
        int i4 = i3 + 35;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }
}
