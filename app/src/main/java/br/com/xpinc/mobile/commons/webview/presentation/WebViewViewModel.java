package br.com.xpinc.mobile.commons.webview.presentation;

import android.net.Uri;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest;
import br.com.xpinc.mobile.commons.webview.domain.WebViewInteractor;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\tJ\u0019\u0010\n\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\n\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0007¢\u0006\f\n\u0004\b\f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u00128\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0011\u0010\u0016R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00180\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\b\u0010\u0016R\u0018\u0010\n\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0016\u0010\u000f\u001a\u00020\u001a8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001b"}, d2 = {"Lbr/com/xpinc/mobile/commons/webview/presentation/WebViewViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/mobile/commons/webview/domain/WebViewInteractor;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/webview/domain/WebViewInteractor;)V", "Landroid/net/Uri;", "", "IsEnabledMessageCompanion", "(Landroid/net/Uri;)V", "FlutterError", "()V", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewRequest;", "(Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewRequest;)V", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/webview/domain/WebViewInteractor;", "ColorUtils", "Landroidx/lifecycle/MutableLiveData;", "", "Landroidx/lifecycle/MutableLiveData;", "ColorUtilsCompanion", "()Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/webview/presentation/WebViewStatus;", "Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewRequest;", "", "Z", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WebViewViewModel extends BaseViewModel {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private boolean Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<WebViewStatus> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final WebViewInteractor ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<String> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private WebViewRequest FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableLiveData<WebViewRequest> ColorUtilsCompanion;

    @Inject
    public WebViewViewModel(WebViewInteractor webViewInteractor) {
        Intrinsics.checkNotNullParameter(webViewInteractor, "");
        this.ColorUtils = webViewInteractor;
        this.IsEnabledMessageCompanion = new MutableLiveData<>();
        this.ColorUtilsCompanion = new MutableLiveData<>();
        this.IsEnabledMessage = new MutableLiveData<>();
    }

    public final void IsEnabledMessageCompanion(Uri p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        if (p0 != null) {
            int i5 = i3 + 37;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            IsEnabledMessage(p0);
        }
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (this.Messages_gKt || this.ToggleMessage) {
            return;
        }
        this.ToggleMessage = true;
        this.IsEnabledMessage.setValue(WebViewStatus.ColorUtilsCompanion);
        int i3 = WakelockPlusApi + 13;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        this.Messages_gKt = true;
        if (!this.ToggleMessage) {
            this.IsEnabledMessage.setValue(WebViewStatus.IsEnabledMessageCompanion);
            return;
        }
        int i5 = i3 + 3;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private final void IsEnabledMessage(Uri p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WebViewRequest webViewRequestIsEnabledMessage = this.ColorUtils.IsEnabledMessage(p0);
        this.FlutterError = webViewRequestIsEnabledMessage;
        FlutterError(webViewRequestIsEnabledMessage);
        int i4 = WakelockPlusApi + 111;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError(WebViewRequest p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        if (p0 == null) {
            IsEnabledMessage();
            return;
        }
        int i5 = i3 + 107;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        this.FlutterError = p0;
        this.Messages_gKt = false;
        this.IsEnabledMessage.setValue(WebViewStatus.IsEnabledMessage);
        this.IsEnabledMessageCompanion.setValue(p0.getTitle());
        this.ColorUtilsCompanion.setValue(p0);
    }

    public final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(this.FlutterError);
        } else {
            FlutterError(this.FlutterError);
            throw null;
        }
    }

    public final MutableLiveData<WebViewRequest> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<String> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        MutableLiveData<String> mutableLiveData = this.IsEnabledMessageCompanion;
        int i5 = i3 + 9;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 91 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<WebViewStatus> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        MutableLiveData<WebViewStatus> mutableLiveData = this.IsEnabledMessage;
        int i5 = i3 + 113;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }
}
