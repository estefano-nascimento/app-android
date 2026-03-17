package br.com.xpinc.mobile.commons.adobe;

import android.app.Application;
import br.com.xpinc.mobile.commons.adobe.domain.AdobeTrackingEvent;
import br.com.xpinc.mobile.commons.adobe.repository.AdobeRepository;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Edge;
import com.adobe.marketing.mobile.ExperienceEvent;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.edge.identity.Identity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00168\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u000e\u001a\u00020\u00198\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0016\u0010\u0017\u001a\u00020\u00198\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001a"}, d2 = {"Lbr/com/xpinc/mobile/commons/adobe/AdobeImpl;", "Lbr/com/xpinc/mobile/commons/adobe/IAdobe;", "Lbr/com/xpinc/mobile/commons/adobe/repository/AdobeRepository;", "p0", "Landroid/app/Application;", "p1", "", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/adobe/repository/AdobeRepository;Landroid/app/Application;Ljava/lang/String;)V", "", "", "FlutterError", "()V", "IsEnabledMessage", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/adobe/repository/AdobeRepository;", "IsEnabledMessageCompanion", "ColorUtils", "Landroid/app/Application;", "Ljava/lang/String;", "", "ToggleMessageCompanion", "Ljava/util/List;", "", "Z", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AdobeImpl implements IAdobe {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Application ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AdobeRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final List<String> ColorUtils;

    @Inject
    public AdobeImpl(AdobeRepository adobeRepository, Application application, String str) {
        Intrinsics.checkNotNullParameter(adobeRepository, "");
        Intrinsics.checkNotNullParameter(application, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = adobeRepository;
        this.ColorUtilsCompanion = application;
        this.FlutterError = str;
        this.ColorUtils = new ArrayList();
        this.ToggleMessageCompanion = adobeRepository.IsEnabledMessage();
    }

    private static final void IsEnabledMessage(AdobeImpl adobeImpl) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(adobeImpl, "");
            adobeImpl.ColorUtils.iterator();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(adobeImpl, "");
        Iterator<T> it = adobeImpl.ColorUtils.iterator();
        while (!(!it.hasNext())) {
            FlutterError((String) it.next());
            int i3 = WakelockPlusApi + 27;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        adobeImpl.ColorUtils.clear();
        adobeImpl.IsEnabledMessage = true;
    }

    @Override // br.com.xpinc.mobile.commons.adobe.IAdobe
    public final void FlutterError() {
        int i = 2 % 2;
        if (this.ToggleMessageCompanion) {
            int i2 = WakelockPlusApi + 21;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (this.IsEnabledMessage) {
                return;
            }
            MobileCore.initialize(this.ColorUtilsCompanion, this.FlutterError, (AdobeCallback<?>) new AdobeCallback() { // from class: br.com.xpinc.mobile.commons.adobe.AdobeImpl$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // com.adobe.marketing.mobile.AdobeCallback
                public final void call(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 117;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    AdobeImpl.FlutterError(this.IsEnabledMessageCompanion);
                    if (i6 != 0) {
                        int i7 = 73 / 0;
                    }
                }
            });
            MobileCore.setSmallIconResourceID(br.com.rico.mobile.R.drawable.ic_notification);
            int i4 = WakelockPlusApiCompanion + 41;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // br.com.xpinc.mobile.commons.adobe.IAdobe
    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.ToggleMessageCompanion) {
            return;
        }
        int i2 = WakelockPlusApiCompanion + 3;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        MobileCore.setPushIdentifier(p0);
        int i4 = WakelockPlusApiCompanion + 77;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.adobe.IAdobe
    public final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.ToggleMessageCompanion) {
            int i2 = WakelockPlusApiCompanion + 17;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this.IsEnabledMessage) {
                FlutterError(p0);
                return;
            }
            this.ColorUtils.add(p0);
            int i3 = WakelockPlusApi + 79;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private static void FlutterError(final String p0) {
        int i = 2 % 2;
        Identity.getExperienceCloudId(new AdobeCallback() { // from class: br.com.xpinc.mobile.commons.adobe.AdobeImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void call(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 71;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    AdobeImpl.IsEnabledMessage(p0, (String) obj);
                    int i4 = 72 / 0;
                } else {
                    AdobeImpl.IsEnabledMessage(p0, (String) obj);
                }
                int i5 = ColorUtils + 109;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = WakelockPlusApiCompanion + 31;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 29 / 0;
        }
    }

    private static final void ColorUtils(String str, String str2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNull(str2);
        if (str2.length() > 0) {
            AdobeTrackingEvent adobeTrackingEvent = new AdobeTrackingEvent(str2, str);
            Edge.sendEvent(new ExperienceEvent.Builder().setXdmSchema(adobeTrackingEvent.ColorUtilsCompanion()).build(), null);
            adobeTrackingEvent.ColorUtilsCompanion();
            int i4 = WakelockPlusApiCompanion + 101;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/adobe/AdobeImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = Messages_gKt + 71;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 98 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(String str, String str2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(str, str2);
        int i4 = WakelockPlusApiCompanion + 83;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(AdobeImpl adobeImpl) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(adobeImpl);
        int i4 = WakelockPlusApi + 87;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
