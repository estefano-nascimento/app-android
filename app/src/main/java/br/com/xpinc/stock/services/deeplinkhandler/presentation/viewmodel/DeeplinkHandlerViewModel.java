package br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel;

import android.net.Uri;
import androidx.view.LiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel.DeeplinkHandlerNavigationAction;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0013\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\f\u0010\u000bR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00128\u0007¢\u0006\f\n\u0004\b\f\u0010\u0013\u001a\u0004\b\r\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Landroid/net/Uri;", "p0", "<init>", "(Landroid/net/Uri;)V", "", "IsEnabledMessageCompanion", "()V", "Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerNavigationAction;", "ColorUtils", "()Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerNavigationAction;", "FlutterError", "ColorUtilsCompanion", "Landroid/net/Uri;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DeeplinkHandlerViewModel extends BaseViewModel {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Uri IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final LiveData<DeeplinkHandlerNavigationAction> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SingleLiveEvent<DeeplinkHandlerNavigationAction> ColorUtilsCompanion;

    @Inject
    public DeeplinkHandlerViewModel(Uri uri) {
        this.IsEnabledMessage = uri;
        SingleLiveEvent<DeeplinkHandlerNavigationAction> singleLiveEvent = new SingleLiveEvent<>();
        this.ColorUtilsCompanion = singleLiveEvent;
        this.ColorUtils = singleLiveEvent;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DeeplinkHandlerNavigationAction.ServicesTab servicesTabColorUtils = ColorUtils();
        SingleLiveEvent<DeeplinkHandlerNavigationAction> singleLiveEvent = this.ColorUtilsCompanion;
        if (servicesTabColorUtils == null) {
            int i2 = ToggleMessageCompanion + 69;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                DeeplinkHandlerNavigationAction.ServicesTab servicesTab = DeeplinkHandlerNavigationAction.ServicesTab.INSTANCE;
                throw null;
            }
            servicesTabColorUtils = DeeplinkHandlerNavigationAction.ServicesTab.INSTANCE;
            int i3 = ToggleMessageCompanion + 39;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
        }
        singleLiveEvent.setValue(servicesTabColorUtils);
    }

    private DeeplinkHandlerNavigationAction ColorUtils() {
        String authority;
        int i;
        int i2 = 2 % 2;
        Uri uri = this.IsEnabledMessage;
        DeeplinkHandlerNavigationAction deeplinkHandlerNavigationActionFlutterError = null;
        if (uri != null) {
            int i3 = Messages_gKt + 25;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            authority = uri.getAuthority();
        } else {
            int i5 = ToggleMessageCompanion + 125;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            authority = null;
        }
        if (authority != null) {
            int i7 = Messages_gKt + 119;
            ToggleMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            if (authority.hashCode() != -1370373854) {
                int i9 = Messages_gKt + 3;
                ToggleMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    i = 47;
                    int i10 = i / 0;
                }
            } else if (!(!authority.equals("financial-services"))) {
                int i11 = Messages_gKt + 55;
                ToggleMessageCompanion = i11 % 128;
                int i12 = i11 % 2;
                deeplinkHandlerNavigationActionFlutterError = FlutterError();
                if (i12 == 0) {
                    i = 72;
                    int i102 = i / 0;
                }
            }
        }
        int i13 = ToggleMessageCompanion + 107;
        Messages_gKt = i13 % 128;
        int i14 = i13 % 2;
        return deeplinkHandlerNavigationActionFlutterError;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004d A[PHI: r0
      0x004d: PHI (r0v3 java.lang.String) = (r0v2 java.lang.String), (r0v8 java.lang.String) binds: [B:18:0x004b, B:15:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel.DeeplinkHandlerNavigationAction FlutterError() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            android.net.Uri r1 = r5.IsEnabledMessage
            r2 = 0
            if (r1 == 0) goto Ld
            java.lang.String r1 = r1.getPath()
            goto Le
        Ld:
            r1 = r2
        Le:
            if (r1 == 0) goto L6a
            int r3 = br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel.DeeplinkHandlerViewModel.Messages_gKt
            int r3 = r3 + 83
            int r4 = r3 % 128
            br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel.DeeplinkHandlerViewModel.ToggleMessageCompanion = r4
            int r3 = r3 % r0
            int r3 = r1.hashCode()
            r4 = -545790745(0xffffffffdf77e4e7, float:-1.7862656E19)
            if (r3 == r4) goto L23
            goto L6a
        L23:
            java.lang.String r3 = "/carteira-automatizada"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L6a
            int r1 = br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel.DeeplinkHandlerViewModel.ToggleMessageCompanion
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel.DeeplinkHandlerViewModel.Messages_gKt = r2
            int r1 = r1 % r0
            java.lang.String r0 = "carteira"
            if (r1 == 0) goto L45
            android.net.Uri r1 = r5.IsEnabledMessage
            java.lang.String r0 = r1.getQueryParameter(r0)
            r1 = 85
            int r1 = r1 / 0
            if (r0 == 0) goto L60
            goto L4d
        L45:
            android.net.Uri r1 = r5.IsEnabledMessage
            java.lang.String r0 = r1.getQueryParameter(r0)
            if (r0 == 0) goto L60
        L4d:
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "appxpinvestimentos://flutter/webview?url=https://experiencia.xpi.com.br/renda-variavel/carteira-automatizada-webview?carteira="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            goto L62
        L60:
            java.lang.String r0 = "appxpinvestimentos://flutter/webview?url=https://experiencia.xpi.com.br/renda-variavel/carteira-automatizada-webview"
        L62:
            br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel.DeeplinkHandlerNavigationAction$Deeplink r1 = new br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel.DeeplinkHandlerNavigationAction$Deeplink
            r1.<init>(r0)
            r2 = r1
            br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel.DeeplinkHandlerNavigationAction r2 = (br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel.DeeplinkHandlerNavigationAction) r2
        L6a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel.DeeplinkHandlerViewModel.FlutterError():br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel.DeeplinkHandlerNavigationAction");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final LiveData<DeeplinkHandlerNavigationAction> ColorUtilsCompanion() {
        LiveData<DeeplinkHandlerNavigationAction> liveData;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 65;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            liveData = this.ColorUtils;
            int i4 = 22 / 0;
        } else {
            liveData = this.ColorUtils;
        }
        int i5 = i2 + 53;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return liveData;
        }
        throw null;
    }

    static {
        int i = ColorUtils + 43;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
