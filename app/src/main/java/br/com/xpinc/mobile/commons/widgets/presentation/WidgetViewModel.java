package br.com.xpinc.mobile.commons.widgets.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.widgets.domain.ClearWidgetCacheUseCase;
import br.com.xpinc.mobile.commons.widgets.domain.GetWidgetBoundsUseCase;
import br.com.xpinc.mobile.commons.widgets.presentation.model.WidgetBounds;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00118'@&X¦\f¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/presentation/WidgetViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/mobile/commons/widgets/domain/ClearWidgetCacheUseCase;", "p0", "Lbr/com/xpinc/mobile/commons/widgets/domain/GetWidgetBoundsUseCase;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/widgets/domain/ClearWidgetCacheUseCase;Lbr/com/xpinc/mobile/commons/widgets/domain/GetWidgetBoundsUseCase;)V", "", "Messages_gKt", "()V", "onCleared", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/widgets/domain/ClearWidgetCacheUseCase;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/widgets/domain/GetWidgetBoundsUseCase;", "", "()Ljava/lang/String;", "ColorUtils", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;", "FlutterError", "Landroidx/lifecycle/MutableLiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class WidgetViewModel extends BaseViewModel {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final MutableLiveData<WidgetBounds> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final GetWidgetBoundsUseCase IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ClearWidgetCacheUseCase ColorUtilsCompanion;

    public abstract String IsEnabledMessage();

    public WidgetViewModel(ClearWidgetCacheUseCase clearWidgetCacheUseCase, GetWidgetBoundsUseCase getWidgetBoundsUseCase) {
        Intrinsics.checkNotNullParameter(clearWidgetCacheUseCase, "");
        Intrinsics.checkNotNullParameter(getWidgetBoundsUseCase, "");
        this.ColorUtilsCompanion = clearWidgetCacheUseCase;
        this.IsEnabledMessageCompanion = getWidgetBoundsUseCase;
        this.FlutterError = new MutableLiveData<>();
    }

    public final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.setValue(this.IsEnabledMessageCompanion.ColorUtilsCompanion(IsEnabledMessage()));
        int i4 = ColorUtilsCompanion + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel, androidx.view.ViewModel
    public void onCleared() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            super.onCleared();
            int i3 = 8 / 0;
        } else {
            ColorUtilsCompanion();
            super.onCleared();
        }
        int i4 = ColorUtilsCompanion + 27;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.ColorUtils(IsEnabledMessage());
            return;
        }
        this.ColorUtilsCompanion.ColorUtils(IsEnabledMessage());
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
