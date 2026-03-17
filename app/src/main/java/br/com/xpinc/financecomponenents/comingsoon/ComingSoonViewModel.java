package br.com.xpinc.financecomponenents.comingsoon;

import br.com.xpinc.financecomponenents.comingsoon.analytics.IComingSoonAnalytics;
import br.com.xpinc.financecomponenents.comingsoon.model.ComingSoon;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00118GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014"}, d2 = {"Lbr/com/xpinc/financecomponenents/comingsoon/ComingSoonViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/financecomponenents/comingsoon/analytics/IComingSoonAnalytics;", "p0", "Lbr/com/xpinc/financecomponenents/comingsoon/model/ComingSoon;", "p1", "<init>", "(Lbr/com/xpinc/financecomponenents/comingsoon/analytics/IComingSoonAnalytics;Lbr/com/xpinc/financecomponenents/comingsoon/model/ComingSoon;)V", "", "onCreate", "()V", "ColorUtilsCompanion", "ColorUtils", "Lbr/com/xpinc/financecomponenents/comingsoon/analytics/IComingSoonAnalytics;", "IsEnabledMessageCompanion", "FlutterError", "Lbr/com/xpinc/financecomponenents/comingsoon/model/ComingSoon;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "IsEnabledMessage", "Lkotlin/Lazy;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ComingSoonViewModel extends BaseViewModel {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IComingSoonAnalytics IsEnabledMessageCompanion;
    private final ComingSoon FlutterError;
    private final Lazy IsEnabledMessage;

    @Inject
    public ComingSoonViewModel(IComingSoonAnalytics iComingSoonAnalytics, ComingSoon comingSoon) {
        Intrinsics.checkNotNullParameter(iComingSoonAnalytics, "");
        Intrinsics.checkNotNullParameter(comingSoon, "");
        this.IsEnabledMessageCompanion = iComingSoonAnalytics;
        this.FlutterError = comingSoon;
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.comingsoon.ComingSoonViewModel$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 29;
                IsEnabledMessage = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    ComingSoonViewModel.ColorUtils();
                    obj.hashCode();
                    throw null;
                }
                SingleLiveEvent singleLiveEventColorUtils = ComingSoonViewModel.ColorUtils();
                int i3 = IsEnabledMessageCompanion + 97;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    return singleLiveEventColorUtils;
                }
                throw null;
            }
        });
    }

    private static final SingleLiveEvent FlutterError() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<ComingSoon> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        SingleLiveEvent<ComingSoon> singleLiveEvent = (SingleLiveEvent) this.IsEnabledMessage.getValue();
        int i3 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEvent;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate();
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            IsEnabledMessage().setValue(this.FlutterError);
            int i3 = 70 / 0;
            return;
        }
        super.onCreate();
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        IsEnabledMessage().setValue(this.FlutterError);
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            int i3 = 27 / 0;
        } else {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        }
        int i4 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }
}
