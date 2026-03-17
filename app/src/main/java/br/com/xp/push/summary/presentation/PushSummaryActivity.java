package br.com.xp.push.summary.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import br.com.rico.mobile.R;
import br.com.xp.base.BaseActivity;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.notificationcenter.domain.model.XPNotificationContent;
import br.com.xp.push.databinding.ActivityPushSummaryBinding;
import br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity;
import br.com.xp.push.summary.domain.PushSummaryContract;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xp.push.summary.presentation.adapter.PendingItemAdapter;
import br.com.xp.signature.screen.presentation.ElectronicSignatureActivity;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.timepicker.TimeModel;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.buttons.SomaButton;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeKt;
import kotlin.text.StringsKt;
import o.ICustomTabsCallback;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u001d\u0010\u0018\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u0004J'\u0010\u001d\u001a\u00020\u00072\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u0019\u0010\u001d\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\u001d\u0010!J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u001d\u0010\u001d\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u0017J\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020 H\u0016¢\u0006\u0004\b\u001f\u0010!R\u0014\u0010\u0018\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010#R\"\u0010%\u001a\u00020$8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u0010\u0016\u001a\u00020 8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0018\u00102R\u001b\u0010\r\u001a\u0002038CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u00104\u001a\u0004\b\u0018\u00105"}, d2 = {"Lbr/com/xp/push/summary/presentation/PushSummaryActivity;", "Lbr/com/xp/push/summary/domain/PushSummaryContract$IView;", "Lbr/com/xp/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "showLoading", "hideLoadingNow", "", "ColorUtilsCompanion", "(I)V", "p1", "Landroid/content/Intent;", "p2", "onActivityResult", "(IILandroid/content/Intent;)V", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "IsEnabledMessageCompanion", "(Ljava/util/List;)V", "ColorUtils", "ToggleMessage", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "Lkotlin/collections/ColorUtilsCompanion;", "IsEnabledMessage", "(Ljava/util/ArrayList;)V", "FlutterError", "", "(Ljava/lang/String;)V", "Lbr/com/xp/push/summary/presentation/adapter/PendingItemAdapter;", "Lbr/com/xp/push/summary/presentation/adapter/PendingItemAdapter;", "Lbr/com/xp/push/summary/domain/PushSummaryContract$IPresenter;", "presenter", "Lbr/com/xp/push/summary/domain/PushSummaryContract$IPresenter;", "getPresenter", "()Lbr/com/xp/push/summary/domain/PushSummaryContract$IPresenter;", "setPresenter", "(Lbr/com/xp/push/summary/domain/PushSummaryContract$IPresenter;)V", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Ljava/lang/String;", "Lbr/com/xp/push/databinding/ActivityPushSummaryBinding;", "Lkotlin/Lazy;", "()Lbr/com/xp/push/databinding/ActivityPushSummaryBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushSummaryActivity extends BaseActivity implements PushSummaryContract.IView {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int[] FlutterError;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    @Inject
    public PushSummaryContract.IPresenter presenter;

    @Inject
    public IReporter reporter;
    private static final byte[] $$c = {97, 91, 47, 88};
    private static final int $$d = 182;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {83, -15, 105, -44, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 47;
    private static int WakelockPlusApi = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PendingItemAdapter ColorUtils = new PendingItemAdapter();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private String IsEnabledMessageCompanion = "";

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r6, short r7, short r8) {
        /*
            int r7 = r7 * 2
            int r7 = 3 - r7
            int r6 = r6 * 8
            int r6 = 111 - r6
            byte[] r0 = br.com.xp.push.summary.presentation.PushSummaryActivity.$$c
            int r8 = r8 * 2
            int r8 = r8 + 1
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r8
            r5 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L26:
            r3 = r0[r7]
        L28:
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.summary.presentation.PushSummaryActivity.$$e(short, short, short):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i4;
        int i9 = (~(i7 | i8)) | (~(i5 | i4)) | (~(i | i4));
        int i10 = ~i;
        int i11 = (~(i10 | i4)) | i5;
        int i12 = (~(i4 | i5 | i)) | (~(i8 | i10));
        int i13 = i5 + i + i2 + ((-373584967) * i6) + ((-1711780345) * i3);
        int i14 = i13 * i13;
        int i15 = (i5 * 1075882953) + 1902575616 + (1075882953 * i) + ((-462509112) * i9) + (925018224 * i11) + (462509112 * i12) + (1538392064 * i2) + ((-375259136) * i6) + ((-1109524480) * i3) + (585564160 * i14);
        int i16 = ((i5 * 235012993) - 778813113) + (i * 235012993) + (i9 * (-632)) + (i11 * 1264) + (i12 * 632) + (i2 * 235013625) + (i6 * 915899377) + (i3 * (-1709701169)) + (i14 * 1974403072);
        switch (i15 + (i16 * i16 * (-848756736))) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                PushSummaryActivity pushSummaryActivity = (PushSummaryActivity) objArr[0];
                int i17 = 2 % 2;
                int i18 = IsEnabledMessageCompanion + 69;
                Messages_gKt = i18 % 128;
                int i19 = i18 % 2;
                pushSummaryActivity.ColorUtils().IsEnabledMessage.setVisibility(0);
                int i20 = Messages_gKt + 91;
                IsEnabledMessageCompanion = i20 % 128;
                int i21 = i20 % 2;
                return null;
            case 5:
                return ColorUtilsCompanion(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    private static void a(byte b, byte b2, byte b3, Object[] objArr) {
        int i = (b2 * 3) + 4;
        int i2 = 73 - (b3 * 3);
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[b + 10];
        int i3 = b + 9;
        int i4 = -1;
        if (bArr == null) {
            i2 = i3 + i2;
            i++;
        }
        while (true) {
            i4++;
            bArr2[i4] = (byte) i2;
            if (i4 == i3) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i2 += bArr[i];
                i++;
            }
        }
    }

    public PushSummaryActivity() {
        final PushSummaryActivity pushSummaryActivity = this;
        this.ColorUtilsCompanion = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ActivityPushSummaryBinding>() { // from class: br.com.xp.push.summary.presentation.PushSummaryActivity$special$$inlined$viewBinding$1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            /* JADX WARN: Type inference failed for: r0v2, types: [androidx.viewbinding.ViewBinding, br.com.xp.push.databinding.ActivityPushSummaryBinding] */
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ActivityPushSummaryBinding invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 91;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return IsEnabledMessage();
                }
                IsEnabledMessage();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private ActivityPushSummaryBinding IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 47;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                LayoutInflater layoutInflater = pushSummaryActivity.getLayoutInflater();
                Intrinsics.checkNotNullExpressionValue(layoutInflater, "");
                ActivityPushSummaryBinding activityPushSummaryBindingIsEnabledMessageCompanion = ActivityPushSummaryBinding.IsEnabledMessageCompanion(layoutInflater);
                int i4 = IsEnabledMessageCompanion + 9;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 7 / 0;
                }
                return activityPushSummaryBindingIsEnabledMessageCompanion;
            }
        });
    }

    /* JADX INFO: renamed from: br.com.xp.push.summary.presentation.PushSummaryActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/summary/presentation/PushSummaryActivity$Companion_;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final PushSummaryContract.IPresenter getPresenter() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        PushSummaryContract.IPresenter iPresenter = this.presenter;
        if (iPresenter != null) {
            return iPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = IsEnabledMessageCompanion + 53;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public final IReporter getReporter() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        IReporter iReporter = this.reporter;
        if (iReporter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i3 + 101;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iReporter;
        }
        throw null;
    }

    private final ActivityPushSummaryBinding ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ActivityPushSummaryBinding activityPushSummaryBinding = (ActivityPushSummaryBinding) this.ColorUtilsCompanion.getValue();
        int i3 = Messages_gKt + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return activityPushSummaryBinding;
    }

    private static void b(int i, int[] iArr, Object[] objArr) throws Throwable {
        int length;
        int[] iArr2;
        int i2;
        int i3 = 2;
        int i4 = 2 % 2;
        ICustomTabsCallback iCustomTabsCallback = new ICustomTabsCallback();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = FlutterError;
        int i5 = 503835884;
        int i6 = 1;
        int i7 = 0;
        if (iArr3 != null) {
            int i8 = $11 + 89;
            $10 = i8 % 128;
            if (i8 % 2 != 0) {
                length = iArr3.length;
                iArr2 = new int[length];
                i2 = 1;
            } else {
                length = iArr3.length;
                iArr2 = new int[length];
                i2 = 0;
            }
            while (i2 < length) {
                int i9 = $11 + 101;
                $10 = i9 % 128;
                int i10 = i9 % i3;
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr3[i2])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(i5);
                    if (objColorUtils == null) {
                        byte b = (byte) 1;
                        byte b2 = (byte) (b - 1);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) View.resolveSize(0, 0), Gravity.getAbsoluteGravity(0, 0) + 2885, (Process.myPid() >> 22) + 41, -441159384, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    iArr2[i2] = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                    i2++;
                    i3 = 2;
                    i5 = 503835884;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            int i11 = $10 + 25;
            $11 = i11 % 128;
            int i12 = i11 % 2;
            iArr3 = iArr2;
        }
        int length2 = iArr3.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = FlutterError;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i13 = 0;
            while (i13 < length3) {
                int i14 = $11 + 15;
                $10 = i14 % 128;
                int i15 = i14 % 2;
                Object[] objArr3 = new Object[i6];
                objArr3[i7] = Integer.valueOf(iArr5[i13]);
                Object objColorUtils2 = ICustomTabsService.ColorUtils(503835884);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) i6;
                    byte b4 = (byte) (b3 - 1);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) View.MeasureSpec.makeMeasureSpec(i7, i7), 2885 - View.getDefaultSize(i7, i7), 42 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), -441159384, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE});
                }
                iArr6[i13] = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                i13++;
                i6 = 1;
                i7 = 0;
            }
            iArr5 = iArr6;
        }
        int i16 = i7;
        System.arraycopy(iArr5, i16, iArr4, i16, length2);
        iCustomTabsCallback.ColorUtilsCompanion = i16;
        while (iCustomTabsCallback.ColorUtilsCompanion < iArr.length) {
            cArr[i16] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion] >> 16);
            cArr[1] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion];
            cArr[2] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion + 1] >> 16);
            cArr[3] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion + 1];
            iCustomTabsCallback.FlutterError = (cArr[0] << 16) + cArr[1];
            iCustomTabsCallback.IsEnabledMessageCompanion = (cArr[2] << 16) + cArr[3];
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr4);
            int i17 = 0;
            for (int i18 = 16; i17 < i18; i18 = 16) {
                int i19 = $10 + 107;
                $11 = i19 % 128;
                int i20 = i19 % 2;
                iCustomTabsCallback.FlutterError ^= iArr4[i17];
                try {
                    Object[] objArr4 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1963206936);
                    if (objColorUtils3 == null) {
                        byte b5 = (byte) 0;
                        byte b6 = b5;
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) View.combineMeasuredStates(0, 0), KeyEvent.getDeadChar(0, 0) + 3547, 21 - (ViewConfiguration.getTouchSlop() >> 8), -1900563236, false, $$e(b5, b6, b6), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
                    iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                    iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue;
                    i17++;
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            }
            int i21 = iCustomTabsCallback.FlutterError;
            iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
            iCustomTabsCallback.IsEnabledMessageCompanion = i21;
            iCustomTabsCallback.IsEnabledMessageCompanion ^= iArr4[16];
            iCustomTabsCallback.FlutterError ^= iArr4[17];
            int i22 = iCustomTabsCallback.FlutterError;
            int i23 = iCustomTabsCallback.IsEnabledMessageCompanion;
            cArr[0] = (char) (iCustomTabsCallback.FlutterError >>> 16);
            cArr[1] = (char) iCustomTabsCallback.FlutterError;
            cArr[2] = (char) (iCustomTabsCallback.IsEnabledMessageCompanion >>> 16);
            cArr[3] = (char) iCustomTabsCallback.IsEnabledMessageCompanion;
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr4);
            cArr2[iCustomTabsCallback.ColorUtilsCompanion * 2] = cArr[0];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 1] = cArr[1];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 2] = cArr[2];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 3] = cArr[3];
            Object[] objArr5 = {iCustomTabsCallback, iCustomTabsCallback};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(-1478229478);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.alpha(0), 132 - Color.red(0), View.resolveSize(0, 0) + 24, 1549246430, false, "n", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
            i16 = 0;
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    private static final void ColorUtils(PushSummaryActivity pushSummaryActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pushSummaryActivity, "");
            pushSummaryActivity.finish();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pushSummaryActivity, "");
        pushSummaryActivity.finish();
        int i3 = IsEnabledMessageCompanion + 119;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 41;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtils(PushSummaryActivity pushSummaryActivity, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pushSummaryActivity, "");
        IReporter reporter = pushSummaryActivity.getReporter();
        Intrinsics.checkNotNull(th);
        reporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(PushSummaryActivity pushSummaryActivity, Boolean bool) {
        Unit unit;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pushSummaryActivity, "");
            pushSummaryActivity.ColorUtils().ColorUtils.setEnabled(bool.booleanValue());
            unit = Unit.INSTANCE;
            int i3 = 77 / 0;
        } else {
            Intrinsics.checkNotNullParameter(pushSummaryActivity, "");
            pushSummaryActivity.ColorUtils().ColorUtils.setEnabled(bool.booleanValue());
            unit = Unit.INSTANCE;
        }
        int i4 = Messages_gKt + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = Messages_gKt + 105;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 71 / 0;
        }
        return null;
    }

    private static final Unit ColorUtils(PushSummaryActivity pushSummaryActivity, Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pushSummaryActivity, "");
            Intrinsics.checkNotNull(num);
            pushSummaryActivity.ColorUtilsCompanion(num.intValue());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(pushSummaryActivity, "");
        Intrinsics.checkNotNull(num);
        pushSummaryActivity.ColorUtilsCompanion(num.intValue());
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final Unit FlutterError(PushSummaryActivity pushSummaryActivity, Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pushSummaryActivity, "");
        IReporter reporter = pushSummaryActivity.getReporter();
        Intrinsics.checkNotNull(th);
        reporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 117;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 27;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 27;
        IsEnabledMessageCompanion = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) throws Throwable {
        XPNotificationContent xPNotificationContent;
        Object[] objArr2;
        char c;
        Bundle extras;
        final PushSummaryActivity pushSummaryActivity = (PushSummaryActivity) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(bundle);
        pushSummaryActivity.setContentView(pushSummaryActivity.ColorUtils().IsEnabledMessage());
        Intent intent = pushSummaryActivity.getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            xPNotificationContent = null;
        } else {
            int i4 = Messages_gKt + 105;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            xPNotificationContent = (XPNotificationContent) extras.getParcelable("content");
        }
        pushSummaryActivity.getPresenter().ColorUtils(xPNotificationContent);
        pushSummaryActivity.ColorUtils().ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.push.summary.presentation.PushSummaryActivity$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 113;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                PushSummaryActivity.m392$r8$lambda$VIB9PVHRejrxYHnUB4cmpacZYE(this.ColorUtilsCompanion, view);
                int i9 = IsEnabledMessageCompanion + 19;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
            }
        });
        PublishSubject<Boolean> publishSubjectColorUtils = pushSummaryActivity.ColorUtils.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.summary.presentation.PushSummaryActivity$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 97;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    PushSummaryActivity.$r8$lambda$KAzv6lyhWpWwD7nMmS3JFmxF78U(this.FlutterError, (Boolean) obj);
                    throw null;
                }
                Unit unit$r8$lambda$KAzv6lyhWpWwD7nMmS3JFmxF78U = PushSummaryActivity.$r8$lambda$KAzv6lyhWpWwD7nMmS3JFmxF78U(this.FlutterError, (Boolean) obj);
                int i8 = IsEnabledMessageCompanion + 21;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    return unit$r8$lambda$KAzv6lyhWpWwD7nMmS3JFmxF78U;
                }
                throw null;
            }
        };
        Consumer<? super Boolean> consumer = new Consumer() { // from class: br.com.xp.push.summary.presentation.PushSummaryActivity$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 39;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                PushSummaryActivity.m394$r8$lambda$q4UN_qbklmu_g8ZzlINp_6BL3g(function1, obj);
                int i9 = ColorUtilsCompanion + 9;
                IsEnabledMessage = i9 % 128;
                if (i9 % 2 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.push.summary.presentation.PushSummaryActivity$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 61;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                Unit unit$r8$lambda$2Vue3a06u5CdF2jppSq9yXteRd8 = PushSummaryActivity.$r8$lambda$2Vue3a06u5CdF2jppSq9yXteRd8(this.IsEnabledMessage, (Throwable) obj);
                int i9 = IsEnabledMessageCompanion + 85;
                ColorUtils = i9 % 128;
                if (i9 % 2 != 0) {
                    return unit$r8$lambda$2Vue3a06u5CdF2jppSq9yXteRd8;
                }
                throw null;
            }
        };
        publishSubjectColorUtils.subscribe(consumer, new Consumer() { // from class: br.com.xp.push.summary.presentation.PushSummaryActivity$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 15;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                PushSummaryActivity.m389$r8$lambda$crVg2dzapWuxXnCp0kR7w2cX3o(function12, obj);
                if (i8 == 0) {
                    int i9 = 23 / 0;
                }
            }
        });
        PendingItemAdapter pendingItemAdapter = pushSummaryActivity.ColorUtils;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char offsetAfter = (char) TextUtils.getOffsetAfter("", 0);
            int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 872;
            int packedPositionGroup = 35 - ExpandableListView.getPackedPositionGroup(0L);
            byte[] bArr = $$a;
            byte b = (byte) (-bArr[1]);
            byte b2 = bArr[15];
            Object[] objArr3 = new Object[1];
            a(b, b2, b2, objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(offsetAfter, iResolveSizeAndState, packedPositionGroup, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, new int[]{-632408139, -2075571074, -1057845329, -1062084051, 37082205, -1345130189, 696371381, -589183931, 2085792943, -2086023800, -1580990590, 1543876468}, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_function_shortcut_label).substring(0, 9).codePointAt(6) - 96, new int[]{1423812927, 983298634, 1747422248, -1857136085, -1503329388, 1356546746, -1263298717, 1357870244}, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
            int i6 = 873 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
            int i7 = 36 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
            byte[] bArr2 = $$a;
            byte b3 = bArr2[15];
            Object[] objArr6 = new Object[1];
            a(b3, (byte) (b3 | 8), (byte) (-bArr2[18]), objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, i6, i7, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c2 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                int iIndexOf = 871 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                int i8 = 34 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                byte[] bArr3 = $$a;
                Object[] objArr7 = new Object[1];
                a((byte) (-bArr3[18]), (byte) (-bArr3[34]), bArr3[8], objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c2, iIndexOf, i8, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i9 = ((int[]) objArr8[2])[0];
            int i10 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i11 = ~((-24326573) | iMaxMemory);
            int i12 = ~iMaxMemory;
            int i13 = 1211571748 + ((i11 | (~(1131263960 | i12))) * (-1808)) + (((~((-23146889) | iMaxMemory)) | (~(i12 | 1132443644))) * 904) + (((~(iMaxMemory | (-1131263961))) | 1179684 | (~(24326572 | i12))) * 904) + 198537674;
            int i14 = (i13 << 13) ^ i13;
            int i15 = i14 ^ (i14 >>> 17);
            ((int[]) objArr2[0])[0] = i15 ^ (i15 << 5);
            c = 3;
        } else {
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_poll_after_selection).substring(0, 6).length() + 10, new int[]{-1559236411, 303919801, 1028988862, -639280445, -585175686, 593931148, 1057932572, 519024519}, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, new int[]{-1604295696, -1208048425, 377785962, 2078118492, -316760930, -512051889, -896295159, 1766746349}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, pushSummaryActivity)).intValue();
            try {
                Object[] objArr11 = {2003283935};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), 1188 - View.getDefaultSize(0, 0), TextUtils.indexOf((CharSequence) "", '0') + 34, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, 198537674, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cRed = (char) Color.red(0);
                    int defaultSize = View.getDefaultSize(0, 0) + 872;
                    int modifierMetaStateMask = 34 - ((byte) KeyEvent.getModifierMetaStateMask());
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a((byte) (-bArr4[18]), (byte) (-bArr4[34]), bArr4[8], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cRed, defaultSize, modifierMetaStateMask, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (TextUtils.indexOf((CharSequence) "", '0') + 1), 1138 - AndroidCharacter.getMirror('0'), 53 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), Boolean.TYPE});
                }
                Object[] objArr14 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int i16 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 871;
                    int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 35;
                    byte[] bArr5 = $$a;
                    Object[] objArr15 = new Object[1];
                    a((byte) (-bArr5[18]), (byte) (-bArr5[34]), bArr5[8], objArr15);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatTimeout, i16, maxKeyCode, 1224434860, false, (String) objArr15[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr14);
                try {
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_imagecta).substring(5, 6).codePointAt(0) - 10, new int[]{-632408139, -2075571074, -1057845329, -1062084051, 37082205, -1345130189, 696371381, -589183931, 2085792943, -2086023800, -1580990590, 1543876468}, objArr16);
                    Class<?> cls3 = Class.forName((String) objArr16[0]);
                    Object[] objArr17 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, new int[]{1423812927, 983298634, 1747422248, -1857136085, -1503329388, 1356546746, -1263298717, 1357870244}, objArr17);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr17[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c3 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1);
                        int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0', 0, 0);
                        int i17 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 34;
                        byte[] bArr6 = $$a;
                        byte b4 = bArr6[15];
                        Object[] objArr18 = new Object[1];
                        a(b4, (byte) (b4 | 8), (byte) (-bArr6[18]), objArr18);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c3, iLastIndexOf, i17, -1719256914, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                        int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 872;
                        int deadChar = KeyEvent.getDeadChar(0, 0) + 35;
                        byte[] bArr7 = $$a;
                        byte b5 = (byte) (-bArr7[1]);
                        byte b6 = bArr7[15];
                        Object[] objArr19 = new Object[1];
                        a(b5, b6, b6, objArr19);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, jumpTapTimeout, deadChar, 573025130, false, (String) objArr19[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr2 = objArr14;
                    c = 3;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        int i18 = ((int[]) objArr2[c])[0];
        int i19 = ((int[]) objArr2[2])[0];
        if (i19 == i18) {
            Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i20 = ((int[]) objArr2[0])[0];
            int i21 = ((int[]) objArr2[2])[0];
            int i22 = ((int[]) objArr2[3])[0];
            String[] strArr2 = (String[]) objArr2[1];
            int iNextInt = new Random().nextInt(337764312);
            int i23 = ~((-536933377) | iNextInt);
            int i24 = ~iNextInt;
            int i25 = i20 + (-1374337984) + ((i23 | (~((-1900929) | i24))) * 497) + (((~(iNextInt | (-1900929))) | (~((-616756229) | i24)) | 79822852) * 497);
            int i26 = (i25 << 13) ^ i25;
            int i27 = i26 ^ (i26 >>> 17);
            ((int[]) objArr20[0])[0] = i27 ^ (i27 << 5);
            int i28 = IsEnabledMessageCompanion + 21;
            Messages_gKt = i28 % 128;
            if (i28 % 2 == 0) {
                int i29 = 4 / 3;
            }
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr2[1];
            if (strArr3 != null) {
                for (String str : strArr3) {
                    arrayList.add(str);
                }
            }
            int[] iArr = new int[i19];
            int i30 = i19 - 1;
            iArr[i30] = 1;
            Toast.makeText((Context) null, iArr[((i19 * i30) % 2) - 1], 1).show();
            Object[] objArr21 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i31 = ((int[]) objArr2[0])[0];
            int i32 = ((int[]) objArr2[2])[0];
            int i33 = ((int[]) objArr2[3])[0];
            String[] strArr4 = (String[]) objArr2[1];
            int i34 = (int) Runtime.getRuntime().totalMemory();
            int i35 = i31 + (((((~((-773853844) | r4)) | (~((-381736690) | i34))) | (~(r4 | 381736689))) * 959) - 895786988) + (((~(i34 | 381736689)) | (~((~i34) | (-381736690))) | (~((-773853844) | i34))) * 959);
            int i36 = (i35 << 13) ^ i35;
            int i37 = i36 ^ (i36 >>> 17);
            ((int[]) objArr21[0])[0] = i37 ^ (i37 << 5);
        }
        PublishSubject<Integer> publishSubjectColorUtilsCompanion = pendingItemAdapter.ColorUtilsCompanion();
        final Function1 function13 = new Function1() { // from class: br.com.xp.push.summary.presentation.PushSummaryActivity$$ExternalSyntheticLambda14
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i38 = 2 % 2;
                int i39 = IsEnabledMessage + 39;
                ColorUtils = i39 % 128;
                int i40 = i39 % 2;
                PushSummaryActivity pushSummaryActivity2 = this.FlutterError;
                Integer num = (Integer) obj;
                if (i40 != 0) {
                    return PushSummaryActivity.$r8$lambda$EozWaGtLrWfmCg6IS3iJrPiXXPk(pushSummaryActivity2, num);
                }
                PushSummaryActivity.$r8$lambda$EozWaGtLrWfmCg6IS3iJrPiXXPk(pushSummaryActivity2, num);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super Integer> consumer2 = new Consumer() { // from class: br.com.xp.push.summary.presentation.PushSummaryActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i38 = 2 % 2;
                int i39 = IsEnabledMessageCompanion + 55;
                ColorUtilsCompanion = i39 % 128;
                if (i39 % 2 == 0) {
                    PushSummaryActivity.m395$r8$lambda$yZQUh2Fk7ENfXRBV0BxBXVsrU(function13, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                PushSummaryActivity.m395$r8$lambda$yZQUh2Fk7ENfXRBV0BxBXVsrU(function13, obj);
                int i40 = ColorUtilsCompanion + 39;
                IsEnabledMessageCompanion = i40 % 128;
                int i41 = i40 % 2;
            }
        };
        final Function1 function14 = new Function1() { // from class: br.com.xp.push.summary.presentation.PushSummaryActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i38 = 2 % 2;
                int i39 = IsEnabledMessageCompanion + 101;
                ColorUtils = i39 % 128;
                if (i39 % 2 == 0) {
                    PushSummaryActivity.$r8$lambda$vqOw2uWm6Gmh7ksNNVP5rimkQxU(this.IsEnabledMessage, (Throwable) obj);
                    throw null;
                }
                Unit unit$r8$lambda$vqOw2uWm6Gmh7ksNNVP5rimkQxU = PushSummaryActivity.$r8$lambda$vqOw2uWm6Gmh7ksNNVP5rimkQxU(this.IsEnabledMessage, (Throwable) obj);
                int i40 = IsEnabledMessageCompanion + 97;
                ColorUtils = i40 % 128;
                if (i40 % 2 == 0) {
                    int i41 = 21 / 0;
                }
                return unit$r8$lambda$vqOw2uWm6Gmh7ksNNVP5rimkQxU;
            }
        };
        publishSubjectColorUtilsCompanion.subscribe(consumer2, new Consumer() { // from class: br.com.xp.push.summary.presentation.PushSummaryActivity$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i38 = 2 % 2;
                int i39 = ColorUtils + 1;
                ColorUtilsCompanion = i39 % 128;
                int i40 = i39 % 2;
                PushSummaryActivity.m393$r8$lambda$cQXdxonVCG7iIbjiWgyJoxowOs(function14, obj);
                if (i40 != 0) {
                    throw null;
                }
            }
        });
        PublishSubject<PendingItem> publishSubjectIsEnabledMessage = pushSummaryActivity.ColorUtils.IsEnabledMessage();
        final Function1 function15 = new Function1() { // from class: br.com.xp.push.summary.presentation.PushSummaryActivity$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i38 = 2 % 2;
                int i39 = IsEnabledMessageCompanion + 87;
                IsEnabledMessage = i39 % 128;
                int i40 = i39 % 2;
                Unit unitM391$r8$lambda$7u13eqbni5DZvjLkFMdQCngrK0 = PushSummaryActivity.m391$r8$lambda$7u13eqbni5DZvjLkFMdQCngrK0(this.ColorUtilsCompanion, (PendingItem) obj);
                int i41 = IsEnabledMessageCompanion + 109;
                IsEnabledMessage = i41 % 128;
                int i42 = i41 % 2;
                return unitM391$r8$lambda$7u13eqbni5DZvjLkFMdQCngrK0;
            }
        };
        Consumer<? super PendingItem> consumer3 = new Consumer() { // from class: br.com.xp.push.summary.presentation.PushSummaryActivity$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i38 = 2 % 2;
                int i39 = ColorUtils + 79;
                IsEnabledMessage = i39 % 128;
                if (i39 % 2 != 0) {
                    PushSummaryActivity.m396$r8$lambda$zwJ2pCzgJvXkS4Z1pp0rgXoBrk(function15, obj);
                    int i40 = 67 / 0;
                } else {
                    PushSummaryActivity.m396$r8$lambda$zwJ2pCzgJvXkS4Z1pp0rgXoBrk(function15, obj);
                }
                int i41 = IsEnabledMessage + 71;
                ColorUtils = i41 % 128;
                int i42 = i41 % 2;
            }
        };
        final Function1 function16 = new Function1() { // from class: br.com.xp.push.summary.presentation.PushSummaryActivity$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i38 = 2 % 2;
                int i39 = ColorUtilsCompanion + 93;
                IsEnabledMessageCompanion = i39 % 128;
                int i40 = i39 % 2;
                Unit unit$r8$lambda$yGwBKiK8LulciyRg4Mo72IgraDY = PushSummaryActivity.$r8$lambda$yGwBKiK8LulciyRg4Mo72IgraDY(this.FlutterError, (Throwable) obj);
                int i41 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i41 % 128;
                int i42 = i41 % 2;
                return unit$r8$lambda$yGwBKiK8LulciyRg4Mo72IgraDY;
            }
        };
        publishSubjectIsEnabledMessage.subscribe(consumer3, new Consumer() { // from class: br.com.xp.push.summary.presentation.PushSummaryActivity$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i38 = 2 % 2;
                int i39 = ColorUtilsCompanion + 89;
                IsEnabledMessageCompanion = i39 % 128;
                if (i39 % 2 != 0) {
                    PushSummaryActivity.m390$r8$lambda$0aTOB5wlH2fOnYatKiG351qFM(function16, obj);
                    throw null;
                }
                PushSummaryActivity.m390$r8$lambda$0aTOB5wlH2fOnYatKiG351qFM(function16, obj);
                int i40 = ColorUtilsCompanion + 21;
                IsEnabledMessageCompanion = i40 % 128;
                if (i40 % 2 != 0) {
                    throw null;
                }
            }
        });
        return null;
    }

    private static final Unit ColorUtils(PushSummaryActivity pushSummaryActivity, PendingItem pendingItem) {
        PushSummaryActivity pushSummaryActivity2;
        ArrayList arrayListArrayListOf;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pushSummaryActivity, "");
            PendingItemsViewActivity.Companion companion = PendingItemsViewActivity.INSTANCE;
            pushSummaryActivity2 = pushSummaryActivity;
            PendingItem[] pendingItemArr = new PendingItem[1];
            pendingItemArr[1] = pendingItem;
            arrayListArrayListOf = CollectionsKt.arrayListOf(pendingItemArr);
        } else {
            Intrinsics.checkNotNullParameter(pushSummaryActivity, "");
            PendingItemsViewActivity.Companion companion2 = PendingItemsViewActivity.INSTANCE;
            pushSummaryActivity2 = pushSummaryActivity;
            arrayListArrayListOf = CollectionsKt.arrayListOf(pendingItem);
        }
        pushSummaryActivity.startActivityForResult(PendingItemsViewActivity.Companion.ColorUtilsCompanion(pushSummaryActivity2, arrayListArrayListOf), 63782);
        Unit unit = Unit.INSTANCE;
        int i3 = Messages_gKt + 95;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 41 / 0;
        }
        return unit;
    }

    private static final Unit ColorUtilsCompanion(PushSummaryActivity pushSummaryActivity, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pushSummaryActivity, "");
            IReporter reporter = pushSummaryActivity.getReporter();
            Intrinsics.checkNotNull(th);
            reporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(pushSummaryActivity, "");
        IReporter reporter2 = pushSummaryActivity.getReporter();
        Intrinsics.checkNotNull(th);
        reporter2.FlutterError(th);
        int i3 = 55 / 0;
        return Unit.INSTANCE;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.base.BaseActivity, br.com.xp.base.BaseMvpView
    public final void hideLoadingNow() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        IsEnabledMessageCompanion = i2 % 128;
        ColorUtils().IsEnabledMessage.setVisibility(i2 % 2 != 0 ? 116 : 8);
    }

    private void ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils().ToggleMessage.setText(StringsKt.replace$default(this.IsEnabledMessageCompanion, TimeModel.NUMBER_FORMAT, String.valueOf(p0), false, 4, (Object) null));
        int i4 = Messages_gKt + 97;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onActivityResult(int p0, int p1, Intent p2) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            super.onActivityResult(p0, p1, p2);
            getPresenter().IsEnabledMessageCompanion(p0, p1, p2);
        } else {
            super.onActivityResult(p0, p1, p2);
            getPresenter().IsEnabledMessageCompanion(p0, p1, p2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static final void ColorUtilsCompanion(PushSummaryActivity pushSummaryActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pushSummaryActivity, "");
            pushSummaryActivity.getPresenter().ColorUtilsCompanion((List) PendingItemAdapter.ColorUtils(new Object[]{pushSummaryActivity.ColorUtils}, 1371378284, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1371378284));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pushSummaryActivity, "");
        pushSummaryActivity.getPresenter().ColorUtilsCompanion((List) PendingItemAdapter.ColorUtils(new Object[]{pushSummaryActivity.ColorUtils}, 1371378284, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1371378284));
        int i3 = IsEnabledMessageCompanion + 93;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final PushSummaryActivity pushSummaryActivity = (PushSummaryActivity) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        ActivityPushSummaryBinding activityPushSummaryBindingColorUtils = pushSummaryActivity.ColorUtils();
        activityPushSummaryBindingColorUtils.FlutterError.setLayoutManager(new LinearLayoutManager(pushSummaryActivity));
        activityPushSummaryBindingColorUtils.FlutterError.setAdapter(pushSummaryActivity.ColorUtils);
        pushSummaryActivity.ColorUtils.ColorUtilsCompanion(CollectionsKt.toMutableList((Collection) list));
        activityPushSummaryBindingColorUtils.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.push.summary.presentation.PushSummaryActivity$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 101;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                PushSummaryActivity.$r8$lambda$DgqR2wqkRTCVvfpSp8uYU9Iwz3k(this.ColorUtils, view);
                int i5 = IsEnabledMessage + 43;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 16 / 0;
                }
            }
        });
        pushSummaryActivity.ColorUtilsCompanion(((Integer) PendingItemAdapter.ColorUtils(new Object[]{pushSummaryActivity.ColorUtils}, 141022910, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -141022909)).intValue());
        int i2 = IsEnabledMessageCompanion + 37;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.push.summary.domain.PushSummaryContract.IView
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        ActivityPushSummaryBinding activityPushSummaryBindingColorUtils = ColorUtils();
        activityPushSummaryBindingColorUtils.ColorUtils.setEnabled(true);
        activityPushSummaryBindingColorUtils.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.push.summary.presentation.PushSummaryActivity$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 83;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                PushSummaryActivity.$r8$lambda$dJW2D7_XGkMQhBC2z8WCUX4mmJ0(this.IsEnabledMessageCompanion, view);
                int i5 = ColorUtils + 17;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 72 / 0;
                }
            }
        });
        int i2 = IsEnabledMessageCompanion + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessageCompanion(PushSummaryActivity pushSummaryActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pushSummaryActivity, "");
            int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.zxing_msg_camera_framework_bug).substring(18, 19).length() + 2107815702;
            IsEnabledMessageCompanion(419803758, NewCapturedTypeKt.IsEnabledMessage(), new Object[]{pushSummaryActivity}, NewCapturedTypeKt.IsEnabledMessage(), length, -419803752, NewCapturedTypeKt.IsEnabledMessage());
            throw null;
        }
        Intrinsics.checkNotNullParameter(pushSummaryActivity, "");
        int length2 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.zxing_msg_camera_framework_bug).substring(18, 19).length() + 2107815702;
        IsEnabledMessageCompanion(419803758, NewCapturedTypeKt.IsEnabledMessage(), new Object[]{pushSummaryActivity}, NewCapturedTypeKt.IsEnabledMessage(), length2, -419803752, NewCapturedTypeKt.IsEnabledMessage());
        int i3 = IsEnabledMessageCompanion + 65;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xp.push.summary.domain.PushSummaryContract.IView
    public final void ColorUtils(List<PendingItem> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        PendingItemsViewActivity.Companion companion = PendingItemsViewActivity.INSTANCE;
        startActivityForResult(PendingItemsViewActivity.Companion.ColorUtilsCompanion(this, new ArrayList(p0)), 63782);
        int i2 = Messages_gKt + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        PushSummaryActivity pushSummaryActivity = (PushSummaryActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        pushSummaryActivity.startActivityForResult(ElectronicSignatureActivity.Companion.newInstance$default(ElectronicSignatureActivity.INSTANCE, pushSummaryActivity, null, 2, null), 987);
        pushSummaryActivity.overridePendingTransition(br.com.xp.push.R.anim.IsEnabledMessage, br.com.xp.push.R.anim.FlutterError);
        int i4 = Messages_gKt + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xp.push.summary.domain.PushSummaryContract.IView
    public final void IsEnabledMessage(ArrayList<Key> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        getPresenter().ColorUtilsCompanion((List) PendingItemAdapter.ColorUtils(new Object[]{this.ColorUtils}, 1371378284, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1371378284), p0);
        int i4 = Messages_gKt + 25;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.push.summary.domain.PushSummaryContract.IView
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Toast.makeText(this, "Ação concluída com sucesso. Acesse a sua área de perfil para visualizar suas aprovações", 1).show();
        finish();
        int i4 = Messages_gKt + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PushSummaryActivity pushSummaryActivity = (PushSummaryActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            SomaButton somaButton = pushSummaryActivity.ColorUtils().ColorUtils;
            throw null;
        }
        SomaButton somaButton2 = pushSummaryActivity.ColorUtils().ColorUtils;
        if (str == null) {
            str = "";
        }
        Snackbar.make(somaButton2, str, 0).show();
        int i3 = Messages_gKt + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    @Override // br.com.xp.push.summary.domain.PushSummaryContract.IView
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 107;
        IsEnabledMessageCompanion = i2 % 128;
        ColorUtils().ColorUtils.setEnabled(i2 % 2 != 0);
    }

    @Override // br.com.xp.push.summary.domain.PushSummaryContract.IView
    public final void IsEnabledMessage(List<PendingItem> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.ColorUtils(p0);
        ColorUtilsCompanion(((Integer) PendingItemAdapter.ColorUtils(new Object[]{this.ColorUtils}, 141022910, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -141022909)).intValue());
        int i4 = Messages_gKt + 71;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 36 / 0;
        }
    }

    @Override // br.com.xp.push.summary.domain.PushSummaryContract.IView
    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = p0;
        ColorUtilsCompanion(((Integer) PendingItemAdapter.ColorUtils(new Object[]{this.ColorUtils}, 141022910, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -141022909)).intValue());
        int i4 = Messages_gKt + 7;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
            int scrollDefaultDelay = 872 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
            int maximumDrawingCacheSize = 35 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
            byte[] bArr = $$a;
            byte b = (byte) (-bArr[1]);
            byte b2 = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize, scrollDefaultDelay, maximumDrawingCacheSize, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, new int[]{-632408139, -2075571074, -1057845329, -1062084051, 37082205, -1345130189, 696371381, -589183931, 2085792943, -2086023800, -1580990590, 1543876468}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_no_input_description).substring(0, 1).codePointAt(0) - 63, new int[]{1423812927, 983298634, 1747422248, -1857136085, -1503329388, 1356546746, -1263298717, 1357870244}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
            int deadChar = 872 - KeyEvent.getDeadChar(0, 0);
            int iMyTid = 35 - (Process.myTid() >> 22);
            byte[] bArr2 = $$a;
            byte b3 = bArr2[15];
            Object[] objArr5 = new Object[1];
            a(b3, (byte) (b3 | 8), (byte) (-bArr2[18]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, deadChar, iMyTid, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i2 = IsEnabledMessageCompanion + 65;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
                int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 872;
                int iRgb = Color.rgb(0, 0, 0) + 16777251;
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a((byte) (-bArr3[18]), (byte) (-bArr3[34]), bArr3[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, edgeSlop, iRgb, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i6 = ~iIdentityHashCode;
            int i7 = ((((-1438754388) + (((~((-1089740164) | i6)) | (~((-65850370) | iIdentityHashCode))) * 1900)) + (((~(i6 | 65850369)) | (~(iIdentityHashCode | 1089740163))) * (-950))) + (((~(iIdentityHashCode | 65850369)) | (~(i6 | 1089740163))) * 950)) - 834111743;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(1) - 98, new int[]{-1559236411, 303919801, 1028988862, -639280445, -585175686, 593931148, 1057932572, 519024519}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(15) - 89, new int[]{-1604295696, -1208048425, 377785962, 2078118492, -316760930, -512051889, -896295159, 1766746349}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1531497556};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1187, 33 - ExpandableListView.getPackedPositionType(0L), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -834111743, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c2 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1);
                    int i10 = 872 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                    int gidForName = Process.getGidForName("") + 36;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a((byte) (-bArr4[18]), (byte) (-bArr4[34]), bArr4[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c2, i10, gidForName, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ('0' - AndroidCharacter.getMirror('0')), 1091 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (ViewConfiguration.getWindowTouchSlop() >> 8) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0'));
                    int jumpTapTimeout = 872 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 36;
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a((byte) (-bArr5[18]), (byte) (-bArr5[34]), bArr5[8], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, jumpTapTimeout, iIndexOf, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(Color.alpha(0) + 22, new int[]{-632408139, -2075571074, -1057845329, -1062084051, 37082205, -1345130189, 696371381, -589183931, 2085792943, -2086023800, -1580990590, 1543876468}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_action_bar_up_description).substring(0, 3).length() + 12, new int[]{1423812927, 983298634, 1747422248, -1857136085, -1503329388, 1356546746, -1263298717, 1357870244}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
                        int i11 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 872;
                        int mirror = 'S' - AndroidCharacter.getMirror('0');
                        byte[] bArr6 = $$a;
                        byte b4 = bArr6[15];
                        Object[] objArr17 = new Object[1];
                        a(b4, (byte) (b4 | 8), (byte) (-bArr6[18]), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, i11, mirror, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char packedPositionChild = (char) (ExpandableListView.getPackedPositionChild(0L) + 1);
                        int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 873;
                        int maximumFlingVelocity = 35 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                        byte[] bArr7 = $$a;
                        byte b5 = (byte) (-bArr7[1]);
                        byte b6 = bArr7[15];
                        Object[] objArr18 = new Object[1];
                        a(b5, b6, b6, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, iIndexOf2, maximumFlingVelocity, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
                    c = 3;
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
        int i12 = ((int[]) objArr[c])[0];
        int i13 = ((int[]) objArr[2])[0];
        if (i13 != i12) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i13));
        }
        int i14 = Messages_gKt + 109;
        IsEnabledMessageCompanion = i14 % 128;
        int i15 = i14 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i16 = ((int[]) objArr[0])[0];
        int i17 = ((int[]) objArr[2])[0];
        int i18 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iNextInt = new Random().nextInt(1883620030);
        int i19 = i16 + 251074996 + ((~((~iNextInt) | 1004527483)) * PaymentManager.ERROR_SPAY_RESET) + ((155426603 | iNextInt) * 116) + (((~(iNextInt | (-1000163930))) | 151063049) * 116);
        int i20 = (i19 << 13) ^ i19;
        int i21 = i20 ^ (i20 >>> 17);
        ((int[]) objArr19[0])[0] = i21 ^ (i21 << 5);
    }

    static void IsEnabledMessage() {
        FlutterError = new int[]{1442568170, -1430967869, 2574558, 781795633, -1881350366, 1628201900, 535010838, -1345457089, -1337928026, -34356098, -1796976341, -500316481, 886046607, 1355333289, 516865529, -1785574663, -2132948487, 334553252};
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = IsEnabledMessageCompanion + 101;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = Messages_gKt + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.base.BaseActivity, br.com.xp.base.BaseMvpView
    public final void showLoading() {
        IsEnabledMessageCompanion(319697362, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_switch_to_day_selection).substring(23, 24).length() - 1752029212, new Object[]{this}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -319697358, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    @Override // br.com.xp.push.summary.domain.PushSummaryContract.IView
    public final void IsEnabledMessageCompanion(List<PendingItem> p0) {
        int iIsEnabledMessage = NewCapturedTypeKt.IsEnabledMessage();
        IsEnabledMessageCompanion(-550016717, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this, p0}, NewCapturedTypeKt.IsEnabledMessage(), iIsEnabledMessage, 550016719, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    private void ToggleMessage() {
        int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.zxing_msg_camera_framework_bug).substring(18, 19).length() + 2107815702;
        IsEnabledMessageCompanion(419803758, NewCapturedTypeKt.IsEnabledMessage(), new Object[]{this}, NewCapturedTypeKt.IsEnabledMessage(), length, -419803752, NewCapturedTypeKt.IsEnabledMessage());
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        if (i3 == 0) {
            int i4 = 16 / 0;
        }
    }

    public final void setPresenter(PushSummaryContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iPresenter, "");
        this.presenter = iPresenter;
        if (i3 != 0) {
            throw null;
        }
        int i4 = Messages_gKt + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.push.summary.domain.PushSummaryContract.IView
    public final void IsEnabledMessage(String p0) {
        IsEnabledMessageCompanion(1402343507, 1131173690 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.summary_collapsed_preference_list).substring(0, 10).codePointAt(6), new Object[]{this, p0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 2002889364, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1402343502, NewCapturedTypeKt.IsEnabledMessage());
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int iIsEnabledMessage = NewCapturedTypeKt.IsEnabledMessage();
        IsEnabledMessageCompanion(-1329434595, NewCapturedTypeKt.IsEnabledMessage(), new Object[]{this, p0}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), iIsEnabledMessage, 1329434595, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int iColorUtils = ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils();
        IsEnabledMessageCompanion(-147225151, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{function1, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), iColorUtils, 147225152, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int iColorUtils = ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils();
        IsEnabledMessageCompanion(395410833, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{function1, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), iColorUtils, -395410830, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    private static /* synthetic */ void IsEnabledMessage(PushSummaryActivity pushSummaryActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(pushSummaryActivity);
                throw null;
            }
            ColorUtilsCompanion(pushSummaryActivity);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 33;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    private static /* synthetic */ void FlutterError(PushSummaryActivity pushSummaryActivity, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(pushSummaryActivity);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 101;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(PushSummaryActivity pushSummaryActivity, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(pushSummaryActivity);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 3;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 64 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        ToggleMessage = 0;
        IsEnabledMessage();
        INSTANCE = new Companion(null);
        int i = WakelockPlusApi + 73;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$zwJ2pCzgJvXkS4Z1pp0rgXo-Brk, reason: not valid java name */
    public static /* synthetic */ void m396$r8$lambda$zwJ2pCzgJvXkS4Z1pp0rgXoBrk(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        IsEnabledMessageCompanion = i2 % 128;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = function1;
            objArr[1] = obj;
            int iColorUtils = ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils();
            IsEnabledMessageCompanion(395410833, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), objArr, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), iColorUtils, -395410830, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
            int i3 = 62 / 0;
        } else {
            objArr[0] = function1;
            objArr[1] = obj;
            int iColorUtils2 = ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils();
            IsEnabledMessageCompanion(395410833, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), objArr, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), iColorUtils2, -395410830, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
        }
        int i4 = IsEnabledMessageCompanion + 39;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 72 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$yZQUh2Fk7ENf--XRBV0BxBXVsrU, reason: not valid java name */
    public static /* synthetic */ void m395$r8$lambda$yZQUh2Fk7ENfXRBV0BxBXVsrU(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils();
        IsEnabledMessageCompanion(-147225151, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{function1, obj}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), iColorUtils, 147225152, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
        int i4 = IsEnabledMessageCompanion + 77;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$yGwBKiK8LulciyRg4Mo72IgraDY(PushSummaryActivity pushSummaryActivity, Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(pushSummaryActivity, th);
        }
        ColorUtilsCompanion(pushSummaryActivity, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$vqOw2uWm6Gmh7ksNNVP5rimkQxU(PushSummaryActivity pushSummaryActivity, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(pushSummaryActivity, th);
        }
        FlutterError(pushSummaryActivity, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$q4UN_qbklmu_-g8ZzlINp_6BL3g, reason: not valid java name */
    public static /* synthetic */ void m394$r8$lambda$q4UN_qbklmu_g8ZzlINp_6BL3g(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            int i4 = 55 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$dJW2D7_XGkMQhBC2z8WCUX4mmJ0(PushSummaryActivity pushSummaryActivity, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(pushSummaryActivity, view);
        if (i3 == 0) {
            int i4 = 1 / 0;
        }
        int i5 = Messages_gKt + 67;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$cQXdx-onVCG7iIbjiWgyJoxowOs, reason: not valid java name */
    public static /* synthetic */ void m393$r8$lambda$cQXdxonVCG7iIbjiWgyJoxowOs(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$VIB9PVHRejrxYHnUB4cm-pacZYE, reason: not valid java name */
    public static /* synthetic */ void m392$r8$lambda$VIB9PVHRejrxYHnUB4cmpacZYE(PushSummaryActivity pushSummaryActivity, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(pushSummaryActivity, view);
        int i4 = IsEnabledMessageCompanion + 19;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$KAzv6lyhWpWwD7nMmS3JFmxF78U(PushSummaryActivity pushSummaryActivity, Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(pushSummaryActivity, bool);
        int i4 = IsEnabledMessageCompanion + 95;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$EozWaGtLrWfmCg6IS3iJrPiXXPk(PushSummaryActivity pushSummaryActivity, Integer num) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(pushSummaryActivity, num);
        int i4 = Messages_gKt + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void $r8$lambda$DgqR2wqkRTCVvfpSp8uYU9Iwz3k(PushSummaryActivity pushSummaryActivity, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(pushSummaryActivity, view);
        int i4 = Messages_gKt + 99;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$7u13eqbni5DZvjLk-FMdQCngrK0, reason: not valid java name */
    public static /* synthetic */ Unit m391$r8$lambda$7u13eqbni5DZvjLkFMdQCngrK0(PushSummaryActivity pushSummaryActivity, PendingItem pendingItem) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(pushSummaryActivity, pendingItem);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(pushSummaryActivity, pendingItem);
        int i3 = Messages_gKt + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit $r8$lambda$2Vue3a06u5CdF2jppSq9yXteRd8(PushSummaryActivity pushSummaryActivity, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(pushSummaryActivity, th);
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(pushSummaryActivity, th);
        int i3 = IsEnabledMessageCompanion + 57;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return unitColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$0aTOB5wlH2fOn-YatKiG351qF-M, reason: not valid java name */
    public static /* synthetic */ void m390$r8$lambda$0aTOB5wlH2fOnYatKiG351qFM(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = Messages_gKt + 71;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$-crVg2dzapWuxXnCp0kR7w2cX3o, reason: not valid java name */
    public static /* synthetic */ void m389$r8$lambda$crVg2dzapWuxXnCp0kR7w2cX3o(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        int i4 = Messages_gKt + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 89 / 0;
        }
    }
}
