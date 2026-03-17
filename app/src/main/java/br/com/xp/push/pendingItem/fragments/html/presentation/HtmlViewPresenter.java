package br.com.xp.push.pendingItem.fragments.html.presentation;

import android.content.res.Resources;
import br.com.xp.push.R;
import br.com.xp.push.pendingItem.fragments.html.domain.HtmlViewContract;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import java.util.HashMap;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0014\u0010\u0010\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001e"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/html/presentation/HtmlViewPresenter;", "Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IPresenter;", "Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IInteractor;", "p0", "Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IView;", "p1", "Landroid/content/res/Resources;", "p2", "", "p3", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p4", "<init>", "(Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IInteractor;Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IView;Landroid/content/res/Resources;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "", "IsEnabledMessageCompanion", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "detachView", "()V", "attachView", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "ColorUtils", "IsEnabledMessage", "Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IInteractor;", "Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IView;", "FlutterError", "Landroid/content/res/Resources;", "Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HtmlViewPresenter implements HtmlViewContract.IPresenter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final HtmlViewContract.IInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RemoteConfig IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Resources ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final HtmlViewContract.IView ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    @Inject
    public HtmlViewPresenter(HtmlViewContract.IInteractor iInteractor, HtmlViewContract.IView iView, Resources resources, @Named(IsEnabledMessage = "BaseUrl") String str, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.IsEnabledMessage = iInteractor;
        this.ColorUtils = iView;
        this.ColorUtilsCompanion = resources;
        this.FlutterError = str;
        this.IsEnabledMessageCompanion = remoteConfig;
    }

    public final void IsEnabledMessageCompanion(PendingItem p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessage(p0);
        int i4 = Messages_gKt + 73;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtilsCompanion(String p0) {
        Object objFromJson;
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(Boolean.class), Reflection.getOrCreateKotlinClass(Boolean.TYPE));
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        RemoteConfig remoteConfig = this.IsEnabledMessageCompanion;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            int i3 = WakelockPlusApi + 85;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("is_android_approvals_skip_chrome"));
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                int i5 = WakelockPlusApi + 105;
                Messages_gKt = i5 % 128;
                if (i5 % 2 != 0) {
                    remoteConfig.IsEnabledMessageCompanion().getLong("is_android_approvals_skip_chrome");
                    obj.hashCode();
                    throw null;
                }
                remoteConfig.IsEnabledMessageCompanion().getLong("is_android_approvals_skip_chrome");
                int i6 = WakelockPlusApi + 59;
                Messages_gKt = i6 % 128;
                int i7 = i6 % 2;
            } else if (!(!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE)))) {
                int i8 = Messages_gKt + 39;
                WakelockPlusApi = i8 % 128;
                int i9 = i8 % 2;
                remoteConfig.IsEnabledMessageCompanion().getDouble("is_android_approvals_skip_chrome");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                remoteConfig.IsEnabledMessageCompanion().getString("is_android_approvals_skip_chrome");
            } else {
                try {
                    String string = remoteConfig.IsEnabledMessageCompanion().getString("is_android_approvals_skip_chrome");
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                } catch (Exception unused) {
                    objFromJson = null;
                }
            }
            objFromJson = null;
        }
        Boolean bool = (Boolean) objFromJson;
        if (bool == null || bool.booleanValue()) {
            return;
        }
        int i10 = WakelockPlusApi + 51;
        Messages_gKt = i10 % 128;
        if (i10 % 2 == 0) {
            this.ColorUtils.IsEnabledMessageCompanion(p0);
        } else {
            this.ColorUtils.IsEnabledMessageCompanion(p0);
            obj.hashCode();
            throw null;
        }
    }

    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (p0 != null) {
            HashMap<String, String> mapHashMapOf = MapsKt.hashMapOf(this.IsEnabledMessage.IsEnabledMessageCompanion(), this.IsEnabledMessage.IsEnabledMessage());
            if (StringsKt.contains$default((CharSequence) p0, (CharSequence) ".xpi.com.br", false, 2, (Object) null)) {
                int i3 = WakelockPlusApi + 103;
                Messages_gKt = i3 % 128;
                if (i3 % 2 == 0) {
                    this.ColorUtils.ColorUtils(p0, mapHashMapOf);
                    return;
                } else {
                    this.ColorUtils.ColorUtils(p0, mapHashMapOf);
                    throw null;
                }
            }
            HtmlViewContract.IView iView = this.ColorUtils;
            String str = this.FlutterError;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(p0);
            iView.ColorUtils(sb.toString(), mapHashMapOf);
        }
    }

    private final void IsEnabledMessage(PendingItem p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        String string = this.ColorUtilsCompanion.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.ColorUtilsCompanion.getString(R.string.WakelockPlusApiCompanioncodec2);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String rightButtonTitle = p0.getContent().getRightButtonTitle();
        if (rightButtonTitle == null) {
            int i4 = WakelockPlusApi + 57;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            rightButtonTitle = "";
        }
        String leftButtonTitle = p0.getContent().getLeftButtonTitle();
        String str = leftButtonTitle != null ? leftButtonTitle : "";
        if (!StringsKt.isBlank(rightButtonTitle)) {
            string = rightButtonTitle;
        }
        if (!StringsKt.isBlank(str)) {
            string2 = str;
        }
        this.ColorUtils.IsEnabledMessageCompanion(string, string2);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/html/presentation/HtmlViewPresenter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void detachView() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void attachView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessage + 93;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
