package br.com.xpinc.preferencecenter.channels.presentation;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.appcompat.app.ActionBar;
import androidx.core.app.NotificationManagerCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda37;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.preferencecenter.R;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO;
import br.com.xpinc.preferencecenter.channels.presentation.ChannelsActions;
import br.com.xpinc.preferencecenter.channels.presentation.decoration.PreferenceCenterChannelsDecoration;
import br.com.xpinc.preferencecenter.channels.presentation.viewholders.ChannelsViewHolderHelper;
import br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterModal;
import br.com.xpinc.preferencecenter.databinding.ActivityPreferenceCenterChannelsBinding;
import br.com.xpinc.widgets.shared.extensions.ContextExtensionKt;
import com.google.apphosting.datastore.testing.DatastoreTestTrace;
import com.google.common.base.Ascii;
import com.google.crypto.tink.util.SecretBytes;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.modals.SomaModalDialog;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda0;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda13;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda23;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda27;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda29;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda38;
import com.xpinc.soma.modals.databinding.SomaModalDialogBinding;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsCallbackDefault;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\t\u0010\u0017J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0012\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020 2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\u0012\u0010#J\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020$2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\u0012\u0010%R\u001b\u0010\u0010\u001a\u00020&8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010'\u001a\u0004\b\u0010\u0010(R\u0016\u0010\t\u001a\u00020)8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0012\u0010*"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ColorUtilsCompanion", "Messages_gKt", "IsEnabledMessageCompanion", "WakelockPlusApi", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "FlutterError", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;)V", "ColorUtils", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;", "IsEnabledMessage", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;)V", "Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions;", "(Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions;)V", "Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;", "(Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;)V", "onBackPressed", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "p1", "(ILcom/xpinc/soma/alerts/SomaAlert$Mode$Type;)V", "", "(Ljava/lang/String;Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;)V", "Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsViewModel;", "Lbr/com/xpinc/preferencecenter/databinding/ActivityPreferenceCenterChannelsBinding;", "Lbr/com/xpinc/preferencecenter/databinding/ActivityPreferenceCenterChannelsBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterChannelsActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError;
    private static long IsEnabledMessageCompanion;
    private static char ToggleMessage;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ActivityPreferenceCenterChannelsBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewModelDelegate FlutterError;
    private static final byte[] $$c = {83, 40, -126, -15};
    private static final int $$d = DatastoreTestTrace.FirestoreV1Action.MATCHING_DOCUMENTS_FIELD_NUMBER;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {Ascii.US, Ascii.DC4, -29, 90, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 216;
    private static int WakelockPlusApiCompanion = 1;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, int r7, byte r8) {
        /*
            int r7 = 68 - r7
            int r8 = r8 + 4
            int r6 = r6 * 2
            int r6 = 1 - r6
            byte[] r0 = br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsActivity.$$c
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r6
            r5 = r2
            goto L24
        L12:
            r3 = r2
        L13:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r6) goto L20
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L20:
            int r8 = r8 + 1
            r3 = r0[r8]
        L24:
            int r7 = r7 + r3
            r3 = r5
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsActivity.$$e(byte, int, byte):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = ~i5;
        int i9 = ~((~i6) | i8);
        int i10 = i6 | i8;
        int i11 = i5 + i2 + i4 + ((-189913888) * i) + ((-1809372279) * i3);
        int i12 = i11 * i11;
        int i13 = (((-554582804) * i5) - 1671495680) + (10634006 * i2) + (i7 * 282608405) + (282608405 * i9) + ((-282608405) * i10) + ((-271974400) * i4) + (952107008 * i) + (1092222976 * i3) + ((-70844416) * i12);
        int i14 = (i5 * 986545540) + 223666697 + (i2 * 986543778) + (i7 * (-881)) + (i9 * (-881)) + (i10 * 881) + (i4 * 986544659) + (i * 1843362976) + (i3 * (-1872984789)) + (i12 * (-2050686976));
        int i15 = i13 + (i14 * i14 * 1179713536);
        if (i15 == 1) {
            return FlutterError(objArr);
        }
        if (i15 != 2) {
            return i15 != 3 ? i15 != 4 ? i15 != 5 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr);
        }
        PreferenceCenterChannelsActivity preferenceCenterChannelsActivity = (PreferenceCenterChannelsActivity) objArr[0];
        int i16 = 2 % 2;
        int i17 = Messages_gKt + 13;
        ToggleMessageCompanion = i17 % 128;
        int i18 = i17 % 2;
        super.onPause();
        int i19 = ToggleMessageCompanion + 45;
        Messages_gKt = i19 % 128;
        int i20 = i19 % 2;
        return null;
    }

    private static void a(byte b, short s, byte b2, Object[] objArr) {
        int i = (s * 3) + 67;
        byte[] bArr = $$a;
        int i2 = b2 + 4;
        byte[] bArr2 = new byte[b + 10];
        int i3 = b + 9;
        int i4 = -1;
        if (bArr == null) {
            i += i3;
        }
        while (true) {
            i4++;
            bArr2[i4] = (byte) i;
            if (i4 == i3) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i2++;
                i += bArr[i2];
            }
        }
    }

    public PreferenceCenterChannelsActivity() {
        final PreferenceCenterChannelsActivity preferenceCenterChannelsActivity = this;
        this.FlutterError = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(PreferenceCenterChannelsViewModel.class), preferenceCenterChannelsActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 15;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    return preferenceCenterChannelsActivity.getVmFactory();
                }
                preferenceCenterChannelsActivity.getVmFactory();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 35;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    IsEnabledMessageCompanion();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i3 = ColorUtils + 15;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    return daggerViewModelFactoryIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
    }

    public static final /* synthetic */ void ColorUtils(PreferenceCenterChannelsActivity preferenceCenterChannelsActivity, PreferenceCenterDataVO preferenceCenterDataVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        preferenceCenterChannelsActivity.FlutterError(preferenceCenterDataVO);
        int i4 = Messages_gKt + 83;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void ColorUtilsCompanion(PreferenceCenterChannelsActivity preferenceCenterChannelsActivity, PreferenceCenterChannelsVO preferenceCenterChannelsVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        preferenceCenterChannelsActivity.IsEnabledMessage(preferenceCenterChannelsVO);
        int i4 = ToggleMessageCompanion + 49;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void FlutterError(PreferenceCenterChannelsActivity preferenceCenterChannelsActivity, ChannelsActions channelsActions) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        preferenceCenterChannelsActivity.ColorUtilsCompanion(channelsActions);
        int i4 = Messages_gKt + 101;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        WakelockPlusApi = 0;
        IsEnabledMessage();
        ColorUtilsCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(PreferenceCenterChannelsActivity.class, "vm", "getVm()Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanion + 25;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public final PreferenceCenterChannelsViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel = (PreferenceCenterChannelsViewModel) this.FlutterError.FlutterError(this, ColorUtilsCompanion[0]);
        int i4 = Messages_gKt + 113;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return preferenceCenterChannelsViewModel;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        getLifecycle().addObserver(FlutterError());
        ActivityPreferenceCenterChannelsBinding activityPreferenceCenterChannelsBinding = (ActivityPreferenceCenterChannelsBinding) DataBindingUtil.setContentView(this, R.layout.ColorUtilsCompanion);
        this.ColorUtilsCompanion = activityPreferenceCenterChannelsBinding;
        Object obj = null;
        if (activityPreferenceCenterChannelsBinding == null) {
            int i2 = ToggleMessageCompanion + 57;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityPreferenceCenterChannelsBinding = null;
        }
        activityPreferenceCenterChannelsBinding.setLifecycleOwner(this);
        ActivityPreferenceCenterChannelsBinding activityPreferenceCenterChannelsBinding2 = this.ColorUtilsCompanion;
        if (activityPreferenceCenterChannelsBinding2 == null) {
            int i3 = Messages_gKt + 95;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = Messages_gKt + 27;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            activityPreferenceCenterChannelsBinding2 = null;
        }
        activityPreferenceCenterChannelsBinding2.ColorUtilsCompanion(FlutterError());
        int iFlutterError = AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError();
        FlutterError(AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), -1035114865, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 938514848, AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), 1035114870, new Object[]{this}, iFlutterError);
        int i6 = Messages_gKt + 83;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PreferenceCenterChannelsActivity preferenceCenterChannelsActivity = (PreferenceCenterChannelsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            preferenceCenterChannelsActivity.WakelockPlusApi();
            int iColorUtils = SecretBytes.ColorUtils();
            FlutterError(SecretBytes.ColorUtils(), -1940770279, AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), SecretBytes.ColorUtils(), 1940770282, new Object[]{preferenceCenterChannelsActivity}, iColorUtils);
            preferenceCenterChannelsActivity.ToggleMessageCompanion();
            preferenceCenterChannelsActivity.ColorUtils();
            int i3 = ToggleMessageCompanion + 83;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        }
        preferenceCenterChannelsActivity.WakelockPlusApi();
        int iColorUtils2 = SecretBytes.ColorUtils();
        FlutterError(SecretBytes.ColorUtils(), -1940770279, AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), SecretBytes.ColorUtils(), 1940770282, new Object[]{preferenceCenterChannelsActivity}, iColorUtils2);
        preferenceCenterChannelsActivity.ToggleMessageCompanion();
        preferenceCenterChannelsActivity.ColorUtils();
        obj.hashCode();
        throw null;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            if (NotificationManagerCompat.FlutterError(this).ColorUtils()) {
                return;
            }
            FlutterError(AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), 480873967, AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), -480873963, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_searchview_description_search).substring(1, 2).length() - 2000642007);
            int i3 = Messages_gKt + 101;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        NotificationManagerCompat.FlutterError(this).ColorUtils();
        throw null;
    }

    private static final void ColorUtilsCompanion(PreferenceCenterChannelsActivity preferenceCenterChannelsActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(preferenceCenterChannelsActivity, "");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        String packageName = preferenceCenterChannelsActivity.getPackageName();
        StringBuilder sb = new StringBuilder("package:");
        sb.append(packageName);
        intent.setData(Uri.parse(sb.toString()));
        preferenceCenterChannelsActivity.startActivity(intent);
        int i2 = ToggleMessageCompanion + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessage(DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        dialogInterface.dismiss();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final PreferenceCenterChannelsActivity preferenceCenterChannelsActivity = (PreferenceCenterChannelsActivity) objArr[0];
        int i = 2 % 2;
        AlertDialog.Builder builder = new AlertDialog.Builder(preferenceCenterChannelsActivity, R.style.ColorUtilsCompanion);
        builder.setTitle(R.string.WakelockPlusApiCompanion).setMessage(preferenceCenterChannelsActivity.getString(R.string.ToggleMessage)).setCancelable(true).setPositiveButton(preferenceCenterChannelsActivity.getString(R.string.IsEnabledMessageCompanion), new DialogInterface.OnClickListener() { // from class: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 83;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    PreferenceCenterChannelsActivity.IsEnabledMessageCompanion(this.IsEnabledMessage);
                    throw null;
                }
                PreferenceCenterChannelsActivity.IsEnabledMessageCompanion(this.IsEnabledMessage);
                int i5 = ColorUtils + 39;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }).setNegativeButton(preferenceCenterChannelsActivity.getString(R.string.Messages_gKt), new DialogInterface.OnClickListener() { // from class: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsActivity$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 91;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                PreferenceCenterChannelsActivity.ColorUtils(dialogInterface);
                int i6 = ColorUtilsCompanion + 111;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "");
        alertDialogCreate.show();
        int i2 = ToggleMessageCompanion + 97;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 60 / 0;
        }
        return null;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        ActivityPreferenceCenterChannelsBinding activityPreferenceCenterChannelsBinding = this.ColorUtilsCompanion;
        ActivityPreferenceCenterChannelsBinding activityPreferenceCenterChannelsBinding2 = null;
        if (activityPreferenceCenterChannelsBinding == null) {
            int i2 = Messages_gKt + 75;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityPreferenceCenterChannelsBinding = null;
        }
        setSupportActionBar(activityPreferenceCenterChannelsBinding.WakelockPlusApiCompanion);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            int i3 = ToggleMessageCompanion + 73;
            Messages_gKt = i3 % 128;
            if (i3 % 2 != 0) {
                supportActionBar.ColorUtilsCompanion(true);
            } else {
                supportActionBar.ColorUtilsCompanion(true);
            }
        }
        ActivityPreferenceCenterChannelsBinding activityPreferenceCenterChannelsBinding3 = this.ColorUtilsCompanion;
        if (activityPreferenceCenterChannelsBinding3 == null) {
            int i4 = Messages_gKt + 55;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityPreferenceCenterChannelsBinding2 = activityPreferenceCenterChannelsBinding3;
        }
        SomaToolbar.setBackEnabled$default(activityPreferenceCenterChannelsBinding2.WakelockPlusApiCompanion, this, true, null, 4, null);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final PreferenceCenterChannelsActivity preferenceCenterChannelsActivity = (PreferenceCenterChannelsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 49;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ActivityPreferenceCenterChannelsBinding activityPreferenceCenterChannelsBinding = preferenceCenterChannelsActivity.ColorUtilsCompanion;
        if (activityPreferenceCenterChannelsBinding == null) {
            int i5 = i2 + 37;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 != 0) {
                int i7 = 58 / 0;
            }
            activityPreferenceCenterChannelsBinding = null;
        }
        activityPreferenceCenterChannelsBinding.ColorUtilsCompanion.setRetryClickListener(new SomaXpErrorView.RetryClickListener() { // from class: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsActivity$setupErrorView$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // br.com.xpinc.mobile.soma.error.SomaXpErrorView.RetryClickListener
            public final void IsEnabledMessageCompanion() {
                int i8 = 2 % 2;
                int i9 = FlutterError + 89;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    this.ColorUtilsCompanion.FlutterError().ToggleMessageCompanion();
                } else {
                    this.ColorUtilsCompanion.FlutterError().ToggleMessageCompanion();
                    int i10 = 92 / 0;
                }
            }
        });
        return null;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        ActivityPreferenceCenterChannelsBinding activityPreferenceCenterChannelsBinding = this.ColorUtilsCompanion;
        if (activityPreferenceCenterChannelsBinding == null) {
            int i5 = i3 + 59;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityPreferenceCenterChannelsBinding = null;
        }
        RecyclerView recyclerView = activityPreferenceCenterChannelsBinding.IsEnabledMessage;
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        recyclerView.addItemDecoration(new PreferenceCenterChannelsDecoration(ContextExtensionKt.IsEnabledMessageCompanion(context, R.drawable.ColorUtils)));
        recyclerView.setAdapter(new PreferenceCenterChannelsAdapter(new ChannelsViewHolderHelper(), new PreferenceCenterChannelsActivity$setupRecyclerView$1$1(this)));
    }

    private final void FlutterError(PreferenceCenterDataVO p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterError().IsEnabledMessageCompanion(p0);
        Messages_gKt();
        int i4 = Messages_gKt + 45;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        PreferenceCenterChannelsActivity preferenceCenterChannelsActivity = this;
        FlutterError().FlutterError().observe(preferenceCenterChannelsActivity, new SafeObserver(new PreferenceCenterChannelsActivity$bindObservers$1(this)));
        FlutterError().ColorUtils().observe(preferenceCenterChannelsActivity, new SafeObserver(new PreferenceCenterChannelsActivity$bindObservers$2(this)));
        int i2 = Messages_gKt + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static void b(char c, char[] cArr, int i, char[] cArr2, char[] cArr3, Object[] objArr) throws Throwable {
        int i2 = 2;
        int i3 = 2 % 2;
        ICustomTabsCallbackDefault iCustomTabsCallbackDefault = new ICustomTabsCallbackDefault();
        int length = cArr2.length;
        char[] cArr4 = new char[length];
        int length2 = cArr.length;
        char[] cArr5 = new char[length2];
        int i4 = 0;
        System.arraycopy(cArr2, 0, cArr4, 0, length);
        System.arraycopy(cArr, 0, cArr5, 0, length2);
        cArr4[0] = (char) (cArr4[0] ^ c);
        cArr5[2] = (char) (cArr5[2] + ((char) i));
        int length3 = cArr3.length;
        char[] cArr6 = new char[length3];
        iCustomTabsCallbackDefault.FlutterError = 0;
        while (iCustomTabsCallbackDefault.FlutterError < length3) {
            int i5 = $11 + 115;
            $10 = i5 % 128;
            int i6 = i5 % i2;
            try {
                Object[] objArr2 = new Object[1];
                objArr2[i4] = iCustomTabsCallbackDefault;
                Object objColorUtils = ICustomTabsService.ColorUtils(977067508);
                if (objColorUtils == null) {
                    char c2 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    int i7 = 808 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0', i4);
                    byte b = (byte) i4;
                    byte b2 = (byte) (b + 1);
                    String str$$e = $$e(b, b2, (byte) (-b2));
                    Class[] clsArr = new Class[1];
                    clsArr[i4] = Object.class;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, i7, iIndexOf, -1047576528, false, str$$e, clsArr);
                }
                int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                Object[] objArr3 = new Object[1];
                objArr3[i4] = iCustomTabsCallbackDefault;
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1440359986);
                if (objColorUtils2 == null) {
                    char cNormalizeMetaState = (char) (KeyEvent.normalizeMetaState(i4) + 46053);
                    int i8 = (ExpandableListView.getPackedPositionForChild(i4, i4) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i4, i4) == 0L ? 0 : -1)) + 3121;
                    int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 63;
                    byte b3 = (byte) i4;
                    byte b4 = (byte) (b3 + 3);
                    String str$$e2 = $$e(b3, b4, (byte) (b4 - 4));
                    Class[] clsArr2 = new Class[1];
                    clsArr2[i4] = Object.class;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, i8, scrollBarSize, -1368802314, false, str$$e2, clsArr2);
                }
                int iIntValue2 = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                int i9 = cArr4[iCustomTabsCallbackDefault.FlutterError % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[2] = Integer.valueOf(cArr5[iIntValue]);
                objArr4[1] = Integer.valueOf(i9);
                objArr4[i4] = iCustomTabsCallbackDefault;
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-2132468917);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) i4;
                    byte b6 = b5;
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (27399 - (TypedValue.complexToFraction(i4, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i4, 0.0f, 0.0f) == 0.0f ? 0 : -1))), 1247 - Color.red(i4), 6 - ExpandableListView.getPackedPositionType(0L), 2069268111, false, $$e(b5, b6, (byte) (b6 - 1)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr4[iIntValue2] * 32718), Integer.valueOf(cArr5[iIntValue])};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1246256507);
                if (objColorUtils4 == null) {
                    byte b7 = (byte) 0;
                    byte b8 = (byte) (b7 + 2);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (64823 - (ViewConfiguration.getLongPressTimeout() >> 16)), TextUtils.lastIndexOf("", '0', 0) + 1222, 26 - Gravity.getAbsoluteGravity(0, 0), -1308901185, false, $$e(b7, b8, (byte) (b8 - 3)), new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr5[iIntValue2] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                cArr4[iIntValue2] = iCustomTabsCallbackDefault.ColorUtils;
                cArr6[iCustomTabsCallbackDefault.FlutterError] = (char) (((((long) (cArr4[iIntValue2] ^ cArr3[iCustomTabsCallbackDefault.FlutterError])) ^ (IsEnabledMessageCompanion ^ 4626249980785337113L)) ^ ((long) ((int) (((long) FlutterError) ^ 4626249980785337113L)))) ^ ((long) ((char) (((long) ToggleMessage) ^ 4626249980785337113L))));
                iCustomTabsCallbackDefault.FlutterError++;
                int i10 = $11 + 95;
                $10 = i10 % 128;
                int i11 = i10 % 2;
                i2 = 2;
                i4 = 0;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        String str = new String(cArr6);
        int i12 = $11 + 93;
        $10 = i12 % 128;
        int i13 = i12 % 2;
        objArr[0] = str;
    }

    private final void IsEnabledMessage(PreferenceCenterChannelsVO p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            setTitle(p0.getScreenTitle());
            throw null;
        }
        setTitle(p0.getScreenTitle());
        ActivityPreferenceCenterChannelsBinding activityPreferenceCenterChannelsBinding = this.ColorUtilsCompanion;
        if (activityPreferenceCenterChannelsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityPreferenceCenterChannelsBinding = null;
        }
        RecyclerView.Adapter adapter = activityPreferenceCenterChannelsBinding.IsEnabledMessage.getAdapter();
        PreferenceCenterChannelsAdapter preferenceCenterChannelsAdapter = adapter instanceof PreferenceCenterChannelsAdapter ? (PreferenceCenterChannelsAdapter) adapter : null;
        if (preferenceCenterChannelsAdapter != null) {
            int i3 = Messages_gKt + 37;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                preferenceCenterChannelsAdapter.ColorUtils(p0.getItems());
            } else {
                preferenceCenterChannelsAdapter.ColorUtils(p0.getItems());
                obj.hashCode();
                throw null;
            }
        }
    }

    private final void ColorUtilsCompanion(ChannelsActions p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 81;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        if (p0 instanceof ChannelsActions.ShowModal) {
            int i5 = i2 + 87;
            Messages_gKt = i5 % 128;
            if (i5 % 2 == 0) {
                ColorUtils(((ChannelsActions.ShowModal) p0).ColorUtils());
                return;
            } else {
                ColorUtils(((ChannelsActions.ShowModal) p0).ColorUtils());
                int i6 = 98 / 0;
                return;
            }
        }
        if (p0 instanceof ChannelsActions.NavigateTo) {
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(((ChannelsActions.NavigateTo) p0).ColorUtils())), this);
            return;
        }
        if (!(p0 instanceof ChannelsActions.ShowSuccessTooltip)) {
            if (p0 instanceof ChannelsActions.ShowErrorTooltip) {
                ColorUtils(R.string.ColorUtils, SomaAlert.Mode.Type.ColorUtilsCompanion);
                return;
            } else if (Intrinsics.areEqual(p0, ChannelsActions.FinishActivity.INSTANCE)) {
                finish();
                return;
            } else {
                Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
                return;
            }
        }
        if (NotificationManagerCompat.FlutterError(this).ColorUtils()) {
            ColorUtils(R.string.IsEnabledMessage, SomaAlert.Mode.Type.IsEnabledMessageCompanion);
            return;
        }
        int i7 = ToggleMessageCompanion + 109;
        Messages_gKt = i7 % 128;
        if (i7 % 2 == 0) {
            FlutterError(AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), 480873967, AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), -480873963, new Object[]{this}, (-2000642007) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_searchview_description_search).substring(1, 2).length());
            return;
        }
        FlutterError(AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), 480873967, AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), -480873963, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_searchview_description_search).substring(1, 2).length() - 2000642007);
        int i8 = 80 / 0;
    }

    private static final Unit IsEnabledMessageCompanion(PreferenceCenterChannelsActivity preferenceCenterChannelsActivity, SomaModalDialog somaModalDialog) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(preferenceCenterChannelsActivity, "");
            Intrinsics.checkNotNullParameter(somaModalDialog, "");
            preferenceCenterChannelsActivity.FlutterError().ToggleMessage();
            somaModalDialog.dismiss();
            unit = Unit.INSTANCE;
            int i3 = 43 / 0;
        } else {
            Intrinsics.checkNotNullParameter(preferenceCenterChannelsActivity, "");
            Intrinsics.checkNotNullParameter(somaModalDialog, "");
            preferenceCenterChannelsActivity.FlutterError().ToggleMessage();
            somaModalDialog.dismiss();
            unit = Unit.INSTANCE;
        }
        int i4 = ToggleMessageCompanion + 39;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtilsCompanion(PreferenceCenterChannelsActivity preferenceCenterChannelsActivity, SomaModalDialog somaModalDialog) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(preferenceCenterChannelsActivity, "");
        Intrinsics.checkNotNullParameter(somaModalDialog, "");
        preferenceCenterChannelsActivity.FlutterError().Messages_gKt();
        somaModalDialog.dismiss();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 49;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
        return unit;
    }

    private final void ColorUtils(PreferenceCenterModal p0) {
        int i = 2 % 2;
        final SomaModalDialog somaModalDialog = new SomaModalDialog(this, 0, 0, 6, null);
        String title = p0.getTitle();
        somaModalDialog.ICustomTabsService = title;
        SomaModalDialog$$ExternalSyntheticLambda0 somaModalDialog$$ExternalSyntheticLambda0 = new SomaModalDialog$$ExternalSyntheticLambda0(title);
        SomaModalDialogBinding somaModalDialogBinding = somaModalDialog.ColorUtilsCompanion;
        SomaModalDialogBinding somaModalDialogBinding2 = null;
        if (somaModalDialogBinding != null) {
            if (somaModalDialogBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding = null;
            }
            somaModalDialog$$ExternalSyntheticLambda0.invoke(somaModalDialogBinding);
        }
        String description = p0.getDescription();
        SpannableStringBuilder spannableStringBuilderIsEnabledMessage = description != null ? StyleTextExtensionKt.IsEnabledMessage(description, Style.FlutterError, Style.ColorUtilsCompanion) : null;
        somaModalDialog.IEngagementSignalsCallbackStub = spannableStringBuilderIsEnabledMessage;
        SomaModalDialog$$ExternalSyntheticLambda27 somaModalDialog$$ExternalSyntheticLambda27 = new SomaModalDialog$$ExternalSyntheticLambda27(somaModalDialog, spannableStringBuilderIsEnabledMessage);
        SomaModalDialogBinding somaModalDialogBinding3 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding3 != null) {
            if (somaModalDialogBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding3 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda27.invoke(somaModalDialogBinding3);
        }
        String confirmButtonTitle = p0.getConfirmButtonTitle();
        somaModalDialog.ICustomTabsServiceDefault = confirmButtonTitle;
        SomaModalDialog$$ExternalSyntheticLambda23 somaModalDialog$$ExternalSyntheticLambda23 = new SomaModalDialog$$ExternalSyntheticLambda23(confirmButtonTitle);
        SomaModalDialogBinding somaModalDialogBinding4 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding4 != null) {
            if (somaModalDialogBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding4 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda23.invoke(somaModalDialogBinding4);
        }
        Function0<Unit> function0 = new Function0() { // from class: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsActivity$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 43;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = PreferenceCenterChannelsActivity.IsEnabledMessage(this.ColorUtilsCompanion, somaModalDialog);
                int i5 = FlutterError + 17;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        somaModalDialog.ICustomTabsServiceStub = function0;
        SomaModalDialog$$ExternalSyntheticLambda29 somaModalDialog$$ExternalSyntheticLambda29 = new SomaModalDialog$$ExternalSyntheticLambda29(function0);
        SomaModalDialogBinding somaModalDialogBinding5 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding5 != null) {
            if (somaModalDialogBinding5 == null) {
                int i2 = Messages_gKt + 73;
                ToggleMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding2.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding5 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda29.invoke(somaModalDialogBinding5);
            int i3 = Messages_gKt + 83;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        String dismissButtonTitle = p0.getDismissButtonTitle();
        somaModalDialog.IEngagementSignalsCallbackDefault = dismissButtonTitle;
        SomaModalDialog$$ExternalSyntheticLambda38 somaModalDialog$$ExternalSyntheticLambda38 = new SomaModalDialog$$ExternalSyntheticLambda38(dismissButtonTitle);
        SomaModalDialogBinding somaModalDialogBinding6 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding6 != null) {
            int i5 = ToggleMessageCompanion + 101;
            Messages_gKt = i5 % 128;
            if (i5 % 2 != 0) {
                somaModalDialogBinding2.hashCode();
                throw null;
            }
            if (somaModalDialogBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding6 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda38.invoke(somaModalDialogBinding6);
        }
        Function0<Unit> function02 = new Function0() { // from class: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 33;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                PreferenceCenterChannelsActivity preferenceCenterChannelsActivity = this.IsEnabledMessage;
                if (i8 != 0) {
                    return PreferenceCenterChannelsActivity.ColorUtils(preferenceCenterChannelsActivity, somaModalDialog);
                }
                PreferenceCenterChannelsActivity.ColorUtils(preferenceCenterChannelsActivity, somaModalDialog);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
        somaModalDialog.ICustomTabsServiceStubProxy = function02;
        SomaModalDialog$$ExternalSyntheticLambda13 somaModalDialog$$ExternalSyntheticLambda13 = new SomaModalDialog$$ExternalSyntheticLambda13(function02);
        SomaModalDialogBinding somaModalDialogBinding7 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding7 != null) {
            if (somaModalDialogBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaModalDialogBinding2 = somaModalDialogBinding7;
            }
            somaModalDialog$$ExternalSyntheticLambda13.invoke(somaModalDialogBinding2);
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        Intrinsics.checkNotNullParameter(supportFragmentManager, "");
        somaModalDialog.show(supportFragmentManager, "SomaModalDialog");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PreferenceCenterChannelsActivity preferenceCenterChannelsActivity = (PreferenceCenterChannelsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        if (!preferenceCenterChannelsActivity.FlutterError().WakelockPlusApi()) {
            super.onBackPressed();
        }
        int i4 = Messages_gKt + 25;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            int i4 = Messages_gKt + 37;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                onBackPressed();
                int i5 = 3 / 0;
            } else {
                onBackPressed();
            }
        } else {
            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        }
        return super.onOptionsItemSelected(item);
    }

    private final void ColorUtils(int p0, SomaAlert.Mode.Type p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String string = getString(p0);
        Intrinsics.checkNotNullExpressionValue(string, "");
        if (i3 == 0) {
            ColorUtils(string, p1);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ColorUtils(string, p1);
        int i4 = ToggleMessageCompanion + 113;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils(String p0, SomaAlert.Mode.Type p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        SomaAlert.Companion.IsEnabledMessage(this, null, p0, p1, SomaAlert.Gravity.Type.ColorUtils, 4000L, false, 2).show();
        int i4 = Messages_gKt + 63;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
    }

    /* JADX INFO: renamed from: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsActivity$Companion_;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i2 = 0;
        if (objColorUtils == null) {
            int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 872;
            int iIndexOf = TextUtils.indexOf("", "", 0) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[23]), (byte) (-bArr[18]), bArr[11], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), iResolveSizeAndState, iIndexOf, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.in_progress).substring(2, 3).length() - 1), new char[]{45876, 52151, 31751, 27659}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.default_error_message).substring(7, 8).codePointAt(0) - 32, new char[]{56463, 25938, 46098, 41645}, new char[]{58723, 2706, 12079, 13397, 57037, 56064, 3369, 44689, 9732, 20844, 20137, 20092, 24590, 3843, 45889, 38490, 42058, 23088, 1806, 47764, 50241, 40862}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((char) (KeyEvent.keyCodeFromString("") + 62356), new char[]{45876, 52151, 31751, 27659}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_shareactionprovider_share_with_application).substring(7, 8).length() + 1473944487, new char[]{43192, 55963, 37975, 49907}, new char[]{50634, 12136, 19905, 19799, 42478, 45622, 7756, 11777, 2620, 8465, 41586, 18676, 46350, 47529, 11990}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cGreen = (char) Color.green(0);
            int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0', 0);
            int iMyPid = (Process.myPid() >> 22) + 35;
            byte[] bArr2 = $$a;
            byte b = bArr2[15];
            Object[] objArr5 = new Object[1];
            a(b, b, (byte) (-bArr2[12]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cGreen, iLastIndexOf, iMyPid, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = ToggleMessageCompanion + 65;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                int iIndexOf2 = 871 - TextUtils.indexOf((CharSequence) "", '0', 0);
                int packedPositionGroup = 35 - ExpandableListView.getPackedPositionGroup(0L);
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a((byte) (-bArr3[18]), bArr3[8], (byte) (bArr3[0] + 1), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, iIndexOf2, packedPositionGroup, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i7 = ~iIdentityHashCode;
            int i8 = (((1497279628 + ((((~((-677095656) | i7)) | (-478494878)) | (~(677095655 | iIdentityHashCode))) * (-564))) + ((~(iIdentityHashCode | (-344211481))) * 1128)) + (((~((-478494878) | i7)) | (-1021307136)) * 564)) - 948448690;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 54233), new char[]{45876, 52151, 31751, 27659}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(13) + PaymentManager.ERROR_TRANSACTION_TIMED_OUT, new char[]{33728, 10958, 55984, 58067}, new char[]{19886, 39220, 28040, 31377, 2169, 55381, 41678, '+', 33520, 50443, 45457, 23798, 46706, 13686, 54091, 52448}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 41858), new char[]{45876, 52151, 31751, 27659}, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1, new char[]{1683, 21701, 42297, 52643}, new char[]{15019, 12754, 27780, 52860, 42240, 52824, 48503, 37142, 8855, 30752, 43660, 58199, 35496, 32584, 55347, 61287}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1788116268};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getPressedStateDuration() >> 16), 1188 - ExpandableListView.getPackedPositionType(0L), 33 - ExpandableListView.getPackedPositionType(0L), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -948448690, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1);
                    int i11 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 873;
                    int i12 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 34;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a((byte) (-bArr4[18]), bArr4[8], (byte) (bArr4[0] + 1), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i11, i12, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), 1090 - (KeyEvent.getMaxKeyCode() >> 16), 51 - TextUtils.lastIndexOf("", '0', 0)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                    int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 872;
                    int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 35;
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a((byte) (-bArr5[18]), bArr5[8], (byte) (bArr5[0] + 1), objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, absoluteGravity, jumpTapTimeout, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b((char) View.MeasureSpec.getSize(0), new char[]{45876, 52151, 31751, 27659}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_headline_description).substring(2, 3).codePointAt(0) + PaymentManager.ERROR_SPAY_RESET, new char[]{56463, 25938, 46098, 41645}, new char[]{58723, 2706, 12079, 13397, 57037, 56064, 3369, 44689, 9732, 20844, 20137, 20092, 24590, 3843, 45889, 38490, 42058, 23088, 1806, 47764, 50241, 40862}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_dialog_icon_description).substring(4, 5).length() + 62355), new char[]{45876, 52151, 31751, 27659}, 1473944488 - View.MeasureSpec.makeMeasureSpec(0, 0), new char[]{43192, 55963, 37975, 49907}, new char[]{50634, 12136, 19905, 19799, 42478, 45622, 7756, 11777, 2620, 8465, 41586, 18676, 46350, 47529, 11990}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 872;
                        int threadPriority2 = ((Process.getThreadPriority(0) + 20) >> 6) + 35;
                        byte[] bArr6 = $$a;
                        byte b2 = bArr6[15];
                        Object[] objArr17 = new Object[1];
                        a(b2, b2, (byte) (-bArr6[12]), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatTimeout, doubleTapTimeout, threadPriority2, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                        int maxKeyCode = 872 - (KeyEvent.getMaxKeyCode() >> 16);
                        int iIndexOf3 = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 36;
                        byte[] bArr7 = $$a;
                        Object[] objArr18 = new Object[1];
                        a((byte) (-bArr7[23]), (byte) (-bArr7[18]), bArr7[11], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c, maxKeyCode, iIndexOf3, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        if (((int[]) objArr[2])[0] != ((int[]) objArr[3])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 == null) {
                throw null;
            }
            while (i2 < strArr2.length) {
                arrayList.add(strArr2[i2]);
                i2++;
                int i13 = Messages_gKt + 71;
                ToggleMessageCompanion = i13 % 128;
                int i14 = i13 % 2;
            }
            throw null;
        }
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i15 = ((int[]) objArr[0])[0];
        int i16 = ((int[]) objArr[2])[0];
        int i17 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iIdentityHashCode2 = System.identityHashCode(this);
        int i18 = i15 + 251074996 + ((~((~iIdentityHashCode2) | 1021241215)) * PaymentManager.ERROR_SPAY_RESET) + ((1006805813 | iIdentityHashCode2) * 116) + (((~(iIdentityHashCode2 | (-148784720))) | 134349317) * 116);
        int i19 = (i18 << 13) ^ i18;
        int i20 = i19 ^ (i19 >>> 17);
        ((int[]) objArr19[0])[0] = i20 ^ (i20 << 5);
        int i21 = Messages_gKt + 37;
        ToggleMessageCompanion = i21 % 128;
        int i22 = i21 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DialogInterface dialogInterface = (DialogInterface) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(dialogInterface);
        int i4 = Messages_gKt + 49;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    static void IsEnabledMessage() {
        IsEnabledMessageCompanion = 3186509901789237293L;
        FlutterError = -1159847143;
        ToggleMessage = (char) 8985;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int iColorUtils = SecretBytes.ColorUtils();
        FlutterError((-1259555677) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_input_invalid_range_input).substring(7, 8).length(), 544831542, AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), 871061169 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.call_notification_screening_text).substring(9, 10).codePointAt(0), -544831540, new Object[]{this}, iColorUtils);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = Messages_gKt + 5;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int iColorUtils = SecretBytes.ColorUtils();
        FlutterError(424666559 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_share_sheet_copied_text).substring(0, 4).codePointAt(2), 263778771, AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), -263778771, new Object[]{this}, iColorUtils);
    }

    private final void WakelockPlusApiCompanion() {
        int iColorUtils = SecretBytes.ColorUtils();
        FlutterError(SecretBytes.ColorUtils(), -1940770279, AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), SecretBytes.ColorUtils(), 1940770282, new Object[]{this}, iColorUtils);
    }

    private final void ColorUtilsCompanion() {
        int iFlutterError = AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError();
        FlutterError(AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), -1035114865, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 938514848, AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), 1035114870, new Object[]{this}, iFlutterError);
    }

    private final void IsEnabledMessageCompanion() {
        FlutterError(AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), 480873967, AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), AcquisitionFlowInteractor$$ExternalSyntheticLambda37.FlutterError(), -480873963, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_searchview_description_search).substring(1, 2).length() - 2000642007);
    }

    public static /* synthetic */ Unit IsEnabledMessage(PreferenceCenterChannelsActivity preferenceCenterChannelsActivity, SomaModalDialog somaModalDialog) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(preferenceCenterChannelsActivity, somaModalDialog);
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(PreferenceCenterChannelsActivity preferenceCenterChannelsActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(preferenceCenterChannelsActivity);
        int i4 = Messages_gKt + 67;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(PreferenceCenterChannelsActivity preferenceCenterChannelsActivity, SomaModalDialog somaModalDialog) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(preferenceCenterChannelsActivity, somaModalDialog);
        int i4 = ToggleMessageCompanion + 43;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void ColorUtils(DialogInterface dialogInterface) {
        int iColorUtils = SecretBytes.ColorUtils();
        FlutterError(SecretBytes.ColorUtils(), -154562429, SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), 154562430, new Object[]{dialogInterface}, iColorUtils);
    }
}
