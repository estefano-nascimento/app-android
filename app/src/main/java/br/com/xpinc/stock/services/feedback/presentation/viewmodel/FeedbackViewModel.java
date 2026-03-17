package br.com.xpinc.stock.services.feedback.presentation.viewmodel;

import android.os.Bundle;
import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.services.feedback.domain.FeedbackAnalytics;
import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.feedback.domain.model.FeedbackType;
import br.com.xpinc.stock.services.feedback.domain.model.Link;
import br.com.xpinc.stock.services.feedback.presentation.viewmodel.FeedbackAction;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001c8\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u001f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010 R \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b\u0011\u0010\u001e"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/presentation/viewmodel/FeedbackViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p0", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "p1", "", "p2", "Lbr/com/xpinc/stock/services/feedback/domain/FeedbackAnalytics;", "p3", "<init>", "(Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;Ljava/lang/String;Lbr/com/xpinc/stock/services/feedback/domain/FeedbackAnalytics;)V", "", "ColorUtils", "(Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;)V", "FlutterError", "()V", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "WakelockPlusApi", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Ljava/lang/String;", "Lbr/com/xpinc/stock/services/feedback/domain/FeedbackAnalytics;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/stock/services/feedback/presentation/viewmodel/FeedbackAction;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApiCompanion", "Messages_gKt", "ToggleMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedbackViewModel extends BaseViewModel {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<Feedback> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SingleLiveEvent<FeedbackAction> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final LiveData<FeedbackAction> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FeedbackAnalytics FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final LiveData<Feedback> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final CrashReporter IsEnabledMessageCompanion;

    @Inject
    public FeedbackViewModel(CrashReporter crashReporter, Feedback feedback, String str, FeedbackAnalytics feedbackAnalytics) {
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(feedback, "");
        Intrinsics.checkNotNullParameter(feedbackAnalytics, "");
        this.IsEnabledMessageCompanion = crashReporter;
        this.ColorUtilsCompanion = str;
        this.FlutterError = feedbackAnalytics;
        SingleLiveEvent<FeedbackAction> singleLiveEvent = new SingleLiveEvent<>();
        this.IsEnabledMessage = singleLiveEvent;
        this.ColorUtils = singleLiveEvent;
        MutableLiveData<Feedback> mutableLiveData = new MutableLiveData<>();
        this.WakelockPlusApiCompanion = mutableLiveData;
        this.ToggleMessageCompanion = mutableLiveData;
        ColorUtils(feedback);
    }

    private void ColorUtils(Feedback p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.WakelockPlusApiCompanion.setValue(p0);
            int i3 = 62 / 0;
            if (p0.getType() != FeedbackType.SUITABILITY_ERROR) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.WakelockPlusApiCompanion.setValue(p0);
            if (p0.getType() != FeedbackType.SUITABILITY_ERROR) {
                return;
            }
        }
        int i4 = WakelockPlusApiCompanion;
        int i5 = i4 + 97;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        String str = this.ColorUtilsCompanion;
        if (str != null) {
            int i7 = i4 + 67;
            ToggleMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                this.FlutterError.FlutterError(str);
            } else {
                this.FlutterError.FlutterError(str);
                throw null;
            }
        }
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.setValue(FeedbackAction.Close.INSTANCE);
        int i4 = WakelockPlusApiCompanion + 33;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 13 / 0;
        }
    }

    public final void ColorUtilsCompanion(String p0) {
        String url;
        FeedbackType type;
        Link link;
        Link link2;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Feedback value = this.ToggleMessageCompanion.getValue();
        if (value == null || (link2 = value.getLink()) == null) {
            int i2 = ToggleMessageCompanion + 79;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            url = null;
        } else {
            int i4 = ToggleMessageCompanion + 7;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                link2.getUrl();
                throw null;
            }
            url = link2.getUrl();
        }
        String str = url;
        if (str == null || StringsKt.isBlank(str)) {
            this.IsEnabledMessage.setValue(FeedbackAction.ShowErrorSnackAlert.INSTANCE);
            return;
        }
        this.IsEnabledMessage.setValue(new FeedbackAction.NavigateLink(url));
        Feedback value2 = this.ToggleMessageCompanion.getValue();
        if (value2 != null) {
            int i5 = WakelockPlusApiCompanion + 87;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            type = value2.getType();
        } else {
            type = null;
        }
        if (type == FeedbackType.SUITABILITY_ERROR) {
            FeedbackAnalytics feedbackAnalytics = this.FlutterError;
            String str2 = this.ColorUtilsCompanion;
            if (str2 == null) {
                return;
            }
            feedbackAnalytics.ColorUtilsCompanion(str2, p0);
            return;
        }
        FeedbackAnalytics feedbackAnalytics2 = this.FlutterError;
        Feedback value3 = this.ToggleMessageCompanion.getValue();
        if (value3 == null || (link = value3.getLink()) == null) {
            return;
        }
        int i7 = ToggleMessageCompanion + 67;
        WakelockPlusApiCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            link.getLinkClickAnalyticsBundle();
            throw null;
        }
        Bundle linkClickAnalyticsBundle = link.getLinkClickAnalyticsBundle();
        if (linkClickAnalyticsBundle != null) {
            feedbackAnalytics2.IsEnabledMessage(linkClickAnalyticsBundle, p0);
        }
    }

    public final LiveData<Feedback> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        LiveData<Feedback> liveData = this.ToggleMessageCompanion;
        int i5 = i3 + 89;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return liveData;
    }

    public final LiveData<FeedbackAction> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LiveData<FeedbackAction> liveData = this.ColorUtils;
        if (i3 == 0) {
            int i4 = 98 / 0;
        }
        return liveData;
    }
}
