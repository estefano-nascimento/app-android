package br.com.xpinc.mobile.commons.deeplink.presentation;

import android.net.Uri;
import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.deeplink.di.BaseDeeplinkQualifier;
import br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkUseCase;
import br.com.xpinc.mobile.commons.deeplink.presentation.BaseDeeplinkViewState;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\rR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000b\u0010\u0015"}, d2 = {"Lbr/com/xpinc/mobile/commons/deeplink/presentation/BaseDeeplinkViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/mobile/commons/deeplink/domain/BaseDeeplinkUseCase;", "p0", "Landroid/net/Uri;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/deeplink/domain/BaseDeeplinkUseCase;Landroid/net/Uri;)V", "", "IsEnabledMessageCompanion", "()V", "FlutterError", "Lbr/com/xpinc/mobile/commons/deeplink/domain/BaseDeeplinkUseCase;", "Landroid/net/Uri;", "ColorUtils", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/mobile/commons/deeplink/presentation/BaseDeeplinkViewState;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "ColorUtilsCompanion", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BaseDeeplinkViewModel extends BaseViewModel {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<BaseDeeplinkViewState> FlutterError;
    private final LiveData<BaseDeeplinkViewState> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final BaseDeeplinkUseCase IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Uri ColorUtils;

    @Inject
    public BaseDeeplinkViewModel(BaseDeeplinkUseCase baseDeeplinkUseCase, @BaseDeeplinkQualifier Uri uri) {
        Intrinsics.checkNotNullParameter(baseDeeplinkUseCase, "");
        Intrinsics.checkNotNullParameter(uri, "");
        this.IsEnabledMessageCompanion = baseDeeplinkUseCase;
        this.ColorUtils = uri;
        MutableLiveData<BaseDeeplinkViewState> mutableLiveData = new MutableLiveData<>();
        this.FlutterError = mutableLiveData;
        this.ColorUtilsCompanion = mutableLiveData;
        IsEnabledMessageCompanion();
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        this.FlutterError.setValue(new BaseDeeplinkViewState.OpenDeeplink(this.IsEnabledMessageCompanion.FlutterError(this.ColorUtils)));
        int i2 = IsEnabledMessage + 9;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    public final LiveData<BaseDeeplinkViewState> FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
