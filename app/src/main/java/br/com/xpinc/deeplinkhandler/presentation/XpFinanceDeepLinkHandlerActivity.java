package br.com.xpinc.deeplinkhandler.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.rico.mobile.R;
import br.com.xpinc.deeplinkhandler.viewmodel.DeepLinkHandlerCommand;
import br.com.xpinc.deeplinkhandler.viewmodel.DeeplinkHandlerViewModel;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.QuestionGroupDTO;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CancellableContinuationKt;
import o.ICustomTabsCallback;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\f\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001b\u0010\f\u001a\u00020\u00198CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\u000f\u0010\u001b"}, d2 = {"Lbr/com/xpinc/deeplinkhandler/presentation/XpFinanceDeepLinkHandlerActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "onNewIntent", "(Landroid/content/Intent;)V", "FlutterError", "IsEnabledMessageCompanion", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Landroid/content/Intent;", "(Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lbr/com/xpinc/deeplinkhandler/viewmodel/DeeplinkHandlerViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/deeplinkhandler/viewmodel/DeeplinkHandlerViewModel;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpFinanceDeepLinkHandlerActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] ColorUtils;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int[] IsEnabledMessage;
    private static int Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate FlutterError;

    @Inject
    public IReporter reporter;
    private static final byte[] $$c = {52, 62, 91, -7};
    private static final int $$d = 152;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {101, 111, 86, -102, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 102;
    private static int WakelockPlusApiCompanion = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int FlutterError = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r7, short r8, byte r9) {
        /*
            int r8 = r8 * 2
            int r8 = 3 - r8
            byte[] r0 = br.com.xpinc.deeplinkhandler.presentation.XpFinanceDeepLinkHandlerActivity.$$c
            int r7 = r7 * 3
            int r7 = 1 - r7
            int r9 = r9 * 8
            int r9 = r9 + 103
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r9
            r4 = r2
            r9 = r8
            goto L2d
        L17:
            r3 = r2
        L18:
            int r8 = r8 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r7) goto L27
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L27:
            r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r6
        L2d:
            int r8 = r8 + r3
            r3 = r4
            r6 = r9
            r9 = r8
            r8 = r6
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.deeplinkhandler.presentation.XpFinanceDeepLinkHandlerActivity.$$e(short, short, byte):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtilsCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = ~i5;
        int i11 = i9 | (~(i8 | i10));
        int i12 = ~(i5 | i6 | i4);
        int i13 = i11 | i12;
        int i14 = i10 | i6;
        int i15 = i6 + i4 + i + (112060874 * i3) + ((-1891258303) * i2);
        int i16 = i15 * i15;
        int i17 = (i6 * 1286644997) + 1783103488 + (1286644997 * i4) + (i13 * (-1821943044)) + ((-651081208) * i12) + ((-1821943044) * i14) + ((-535298048) * i) + ((-1427111936) * i3) + (1712848896 * i2) + (159514624 * i16);
        int i18 = ((i6 * (-1669307009)) - 1771304782) + (i4 * (-1669307009)) + (i13 * 564) + (i12 * (-1128)) + (i14 * 564) + (i * (-1669306445)) + (i3 * (-1582645698)) + (i2 * (-198941581)) + (i16 * (-203030528));
        return i17 + ((i18 * i18) * (-2008154112)) != 1 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    private static void a(short s, byte b, byte b2, Object[] objArr) {
        int i = 36 - (b * 3);
        int i2 = (b2 * 3) + 67;
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[25 - s];
        int i3 = 24 - s;
        int i4 = -1;
        if (bArr == null) {
            i2 = i + i2;
            i = i;
        }
        while (true) {
            i4++;
            int i5 = i + 1;
            bArr2[i4] = (byte) i2;
            if (i4 == i3) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i2 += bArr[i5];
                i = i5;
            }
        }
    }

    public XpFinanceDeepLinkHandlerActivity() {
        final XpFinanceDeepLinkHandlerActivity xpFinanceDeepLinkHandlerActivity = this;
        this.FlutterError = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(DeeplinkHandlerViewModel.class), xpFinanceDeepLinkHandlerActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.deeplinkhandler.presentation.XpFinanceDeepLinkHandlerActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                DaggerViewModelFactory vmFactory;
                int i = 2 % 2;
                int i2 = ColorUtils + 9;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    vmFactory = xpFinanceDeepLinkHandlerActivity.getVmFactory();
                    int i3 = 51 / 0;
                } else {
                    vmFactory = xpFinanceDeepLinkHandlerActivity.getVmFactory();
                }
                int i4 = FlutterError + 19;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 29;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    ColorUtilsCompanion();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i3 = ColorUtils + 59;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return daggerViewModelFactoryColorUtilsCompanion;
            }
        });
    }

    public final IReporter getReporter() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        IReporter iReporter = this.reporter;
        if (iReporter != null) {
            int i5 = i3 + 51;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return iReporter;
            }
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i6 = IsEnabledMessageCompanion + 93;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return null;
    }

    static {
        Messages_gKt = 1;
        FlutterError();
        ColorUtils = new KProperty[]{Reflection.property1(new PropertyReference1Impl(XpFinanceDeepLinkHandlerActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/deeplinkhandler/viewmodel/DeeplinkHandlerViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanion + 91;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    private final DeeplinkHandlerViewModel ColorUtilsCompanion() {
        ViewModelDelegate viewModelDelegate;
        XpFinanceDeepLinkHandlerActivity xpFinanceDeepLinkHandlerActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            viewModelDelegate = this.FlutterError;
            xpFinanceDeepLinkHandlerActivity = this;
            kProperty = ColorUtils[0];
        } else {
            viewModelDelegate = this.FlutterError;
            xpFinanceDeepLinkHandlerActivity = this;
            kProperty = ColorUtils[0];
        }
        return (DeeplinkHandlerViewModel) viewModelDelegate.FlutterError(xpFinanceDeepLinkHandlerActivity, kProperty);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        FlutterError(getIntent());
        IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 9;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onNewIntent(p0);
        FlutterError(p0);
        int i4 = FlutterError + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError(Intent p0) {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        FlutterError = i2 % 128;
        String queryParameter = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (p0 != null) {
            try {
                Uri data = p0.getData();
                if (data != null) {
                    int i3 = IsEnabledMessageCompanion + 83;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    queryParameter = data.getQueryParameter(FlutterDeeplinkHandlerImpl.ARG_IS_INTERNAL_DEEPLINK);
                }
                z = Boolean.parseBoolean(queryParameter);
            } catch (Exception unused) {
                getReporter().FlutterError(new IllegalArgumentException("Query parameter não é um boolean"));
                z = false;
            }
            Uri data2 = p0.getData();
            if (data2 != null) {
                ColorUtilsCompanion().IsEnabledMessageCompanion(data2, z);
            }
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ColorUtilsCompanion().ColorUtilsCompanion().observe(this, new XpFinanceDeepLinkHandlerActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.deeplinkhandler.presentation.XpFinanceDeepLinkHandlerActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 29;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = XpFinanceDeepLinkHandlerActivity.IsEnabledMessage(this.IsEnabledMessage, (DeepLinkHandlerCommand) obj);
                int i5 = IsEnabledMessageCompanion + 91;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = FlutterError + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(XpFinanceDeepLinkHandlerActivity xpFinanceDeepLinkHandlerActivity, DeepLinkHandlerCommand deepLinkHandlerCommand) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xpFinanceDeepLinkHandlerActivity, "");
        Intrinsics.checkNotNullParameter(deepLinkHandlerCommand, "");
        if (deepLinkHandlerCommand instanceof DeepLinkHandlerCommand.OpenMainActivity) {
            int i2 = IsEnabledMessageCompanion + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            DeeplinkExtensionsKt.IsEnabledMessage(ColorUtilsCompanion(((DeepLinkHandlerCommand.OpenMainActivity) deepLinkHandlerCommand).ColorUtils()), xpFinanceDeepLinkHandlerActivity);
        } else {
            Object obj = null;
            if (deepLinkHandlerCommand instanceof DeepLinkHandlerCommand.OpenSplash) {
                Object[] objArr = {xpFinanceDeepLinkHandlerActivity, ((DeepLinkHandlerCommand.OpenSplash) deepLinkHandlerCommand).ColorUtils()};
                ColorUtilsCompanion(CancellableContinuationKt.ColorUtilsCompanion(), objArr, QuestionGroupDTO.ColorUtilsCompanion(), QuestionGroupDTO.ColorUtilsCompanion(), 1059851729, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_shareactionprovider_share_with).substring(7, 8).codePointAt(0) - 1081835589, -1059851729);
            } else if (!(!(deepLinkHandlerCommand instanceof DeepLinkHandlerCommand.OpenDeepLink))) {
                int i4 = IsEnabledMessageCompanion + 29;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    DeepLinkHandlerCommand.OpenDeepLink openDeepLink = (DeepLinkHandlerCommand.OpenDeepLink) deepLinkHandlerCommand;
                    openDeepLink.ColorUtilsCompanion().IsEnabledMessageCompanion(xpFinanceDeepLinkHandlerActivity, openDeepLink.IsEnabledMessage());
                    obj.hashCode();
                    throw null;
                }
                DeepLinkHandlerCommand.OpenDeepLink openDeepLink2 = (DeepLinkHandlerCommand.OpenDeepLink) deepLinkHandlerCommand;
                XpFinanceDeepLinkHandlerActivity xpFinanceDeepLinkHandlerActivity2 = xpFinanceDeepLinkHandlerActivity;
                Intent intentIsEnabledMessageCompanion = openDeepLink2.ColorUtilsCompanion().IsEnabledMessageCompanion(xpFinanceDeepLinkHandlerActivity2, openDeepLink2.IsEnabledMessage());
                if (intentIsEnabledMessageCompanion != null) {
                    DeeplinkExtensionsKt.IsEnabledMessage(intentIsEnabledMessageCompanion, xpFinanceDeepLinkHandlerActivity2);
                }
                xpFinanceDeepLinkHandlerActivity.finish();
                int i5 = IsEnabledMessageCompanion + 91;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            } else {
                if (!(deepLinkHandlerCommand instanceof DeepLinkHandlerCommand.OpenDeepLinkWithMainActivity)) {
                    throw new NoWhenBranchMatchedException();
                }
                DeepLinkHandlerCommand.OpenDeepLinkWithMainActivity openDeepLinkWithMainActivity = (DeepLinkHandlerCommand.OpenDeepLinkWithMainActivity) deepLinkHandlerCommand;
                xpFinanceDeepLinkHandlerActivity.startActivities(new Intent[]{ColorUtilsCompanion(openDeepLinkWithMainActivity.IsEnabledMessageCompanion()), openDeepLinkWithMainActivity.ColorUtilsCompanion().IsEnabledMessageCompanion(xpFinanceDeepLinkHandlerActivity, openDeepLinkWithMainActivity.IsEnabledMessage())});
                xpFinanceDeepLinkHandlerActivity.finish();
            }
        }
        return Unit.INSTANCE;
    }

    private static Intent ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(p0));
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return intent;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        XpFinanceDeepLinkHandlerActivity xpFinanceDeepLinkHandlerActivity = (XpFinanceDeepLinkHandlerActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        xpFinanceDeepLinkHandlerActivity.startActivity(intent);
        xpFinanceDeepLinkHandlerActivity.finish();
        int i2 = IsEnabledMessageCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    /* JADX INFO: renamed from: br.com.xpinc.deeplinkhandler.presentation.XpFinanceDeepLinkHandlerActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/deeplinkhandler/presentation/XpFinanceDeepLinkHandlerActivity$Companion_;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static void b(int i, int[] iArr, Object[] objArr) throws Throwable {
        int[] iArr2;
        int i2 = 2;
        int i3 = 2 % 2;
        ICustomTabsCallback iCustomTabsCallback = new ICustomTabsCallback();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = IsEnabledMessage;
        int i4 = 503835884;
        int i5 = 1;
        int i6 = 0;
        if (iArr3 != null) {
            int length = iArr3.length;
            int[] iArr4 = new int[length];
            int i7 = 0;
            while (i7 < length) {
                int i8 = $11 + 79;
                $10 = i8 % 128;
                if (i8 % i2 != 0) {
                    try {
                        Object[] objArr2 = new Object[1];
                        objArr2[i6] = Integer.valueOf(iArr3[i7]);
                        Object objColorUtils = ICustomTabsService.ColorUtils(i4);
                        if (objColorUtils == null) {
                            byte b = (byte) i6;
                            byte b2 = b;
                            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), View.MeasureSpec.makeMeasureSpec(i6, i6) + 2885, (ViewConfiguration.getEdgeSlop() >> 16) + 41, -441159384, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                        }
                        iArr4[i7] = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                        i7 >>>= 1;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr3 = {Integer.valueOf(iArr3[i7])};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(503835884);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getJumpTapTimeout() >> 16), 2885 - (ViewConfiguration.getJumpTapTimeout() >> 16), 40 - Process.getGidForName(""), -441159384, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE});
                    }
                    iArr4[i7] = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                    i7++;
                }
                i2 = 2;
                i4 = 503835884;
                i6 = 0;
            }
            int i9 = $11 + 79;
            $10 = i9 % 128;
            int i10 = i9 % 2;
            iArr3 = iArr4;
        }
        int length2 = iArr3.length;
        int[] iArr5 = new int[length2];
        int[] iArr6 = IsEnabledMessage;
        if (iArr6 != null) {
            int i11 = $10 + 61;
            $11 = i11 % 128;
            int i12 = i11 % 2;
            int length3 = iArr6.length;
            int[] iArr7 = new int[length3];
            int i13 = 0;
            while (i13 < length3) {
                Object[] objArr4 = new Object[i5];
                objArr4[0] = Integer.valueOf(iArr6[i13]);
                Object objColorUtils3 = ICustomTabsService.ColorUtils(503835884);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    iArr2 = iArr6;
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) Drawable.resolveOpacity(0, 0), 2885 - (ViewConfiguration.getTapTimeout() >> 16), KeyEvent.getDeadChar(0, 0) + 41, -441159384, false, $$e(b5, b6, b6), new Class[]{Integer.TYPE});
                } else {
                    iArr2 = iArr6;
                }
                iArr7[i13] = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
                i13++;
                iArr6 = iArr2;
                i5 = 1;
            }
            iArr6 = iArr7;
        }
        System.arraycopy(iArr6, 0, iArr5, 0, length2);
        iCustomTabsCallback.ColorUtilsCompanion = 0;
        while (iCustomTabsCallback.ColorUtilsCompanion < iArr.length) {
            int i14 = $11 + 115;
            $10 = i14 % 128;
            int i15 = i14 % 2;
            cArr[0] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion] >> 16);
            cArr[1] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion];
            cArr[2] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion + 1] >> 16);
            cArr[3] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion + 1];
            iCustomTabsCallback.FlutterError = (cArr[0] << 16) + cArr[1];
            iCustomTabsCallback.IsEnabledMessageCompanion = (cArr[2] << 16) + cArr[3];
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            int i16 = 0;
            for (int i17 = 16; i16 < i17; i17 = 16) {
                iCustomTabsCallback.FlutterError ^= iArr5[i16];
                try {
                    Object[] objArr5 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(1963206936);
                    if (objColorUtils4 == null) {
                        byte b7 = (byte) 0;
                        byte b8 = b7;
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), 3547 - ((Process.getThreadPriority(0) + 20) >> 6), 21 - TextUtils.getCapsMode("", 0, 0), -1900563236, false, $$e(b7, b8, (byte) (b8 + 1)), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                    iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                    iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue;
                    i16++;
                    int i18 = $10 + 119;
                    $11 = i18 % 128;
                    if (i18 % 2 == 0) {
                        int i19 = 2 / 5;
                    }
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            }
            int i20 = iCustomTabsCallback.FlutterError;
            iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
            iCustomTabsCallback.IsEnabledMessageCompanion = i20;
            iCustomTabsCallback.IsEnabledMessageCompanion ^= iArr5[16];
            iCustomTabsCallback.FlutterError ^= iArr5[17];
            int i21 = iCustomTabsCallback.FlutterError;
            int i22 = iCustomTabsCallback.IsEnabledMessageCompanion;
            cArr[0] = (char) (iCustomTabsCallback.FlutterError >>> 16);
            cArr[1] = (char) iCustomTabsCallback.FlutterError;
            cArr[2] = (char) (iCustomTabsCallback.IsEnabledMessageCompanion >>> 16);
            cArr[3] = (char) iCustomTabsCallback.IsEnabledMessageCompanion;
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            cArr2[iCustomTabsCallback.ColorUtilsCompanion * 2] = cArr[0];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 1] = cArr[1];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 2] = cArr[2];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 3] = cArr[3];
            Object[] objArr6 = {iCustomTabsCallback, iCustomTabsCallback};
            Object objColorUtils5 = ICustomTabsService.ColorUtils(-1478229478);
            if (objColorUtils5 == null) {
                objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), View.resolveSize(0, 0) + 132, TextUtils.indexOf((CharSequence) "", '0') + 25, 1549246430, false, "n", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils5).invoke(null, objArr6);
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cBlue = (char) Color.blue(0);
            int i2 = 873 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
            int i3 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 34;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[15], (byte) (-bArr[34]), (byte) (-bArr[18]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cBlue, i2, i3, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) - 24, new int[]{2064791122, -1233411176, 492538967, -2008473215, 42076498, -648039656, -321080397, 2113753454, -80546715, 748101123, -1158428924, -891588359}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) - 31, new int[]{-1972272302, -1435695018, 176103171, 2052150787, -1414248157, -1369772270, 872798570, -1705437295}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0'));
            int iIndexOf = 872 - TextUtils.indexOf("", "", 0);
            int iGreen = 35 - Color.green(0);
            Object[] objArr5 = new Object[1];
            a((byte) (-$$a[23]), r16[22], r16[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iIndexOf, iGreen, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                int i4 = 872 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                int tapTimeout = 35 - (ViewConfiguration.getTapTimeout() >> 16);
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[24], bArr2[15], bArr2[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), i4, tapTimeout, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(6) + 95356438;
            int i7 = 652407364 + ((991483488 | iCodePointAt) * 614);
            int i8 = ~iCodePointAt;
            int i9 = i7 + (((~((-787237331) | i8)) | 705183808 | (~(368353202 | i8))) * (-1228)) + (((~(i8 | 1073537010)) | (~((-82053523) | i8))) * 614) + 564849442;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b((ViewConfiguration.getFadingEdgeLength() >> 16) + 16, new int[]{-1353706971, 488461241, 51001812, 1590179296, -1469180851, -1832059192, 1208330042, 1024860115}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 2, new int[]{-1607672174, 2110999945, 1518219891, -1297113046, 1514788176, 345830487, -1387193834, 1248215558}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1849941433};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.keyCodeFromString(""), 1188 - TextUtils.getOffsetAfter("", 0), TextUtils.indexOf("", "") + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 564849442, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int size = 872 - View.MeasureSpec.getSize(0);
                    int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[24], bArr3[15], bArr3[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatTimeout, size, threadPriority, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Drawable.resolveOpacity(0, 0), 1090 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 51 - TextUtils.indexOf((CharSequence) "", '0')), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
                    int trimmedLength = 872 - TextUtils.getTrimmedLength("");
                    int iGreen2 = Color.green(0) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[24], bArr4[15], bArr4[8], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, trimmedLength, iGreen2, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, new int[]{2064791122, -1233411176, 492538967, -2008473215, 42076498, -648039656, -321080397, 2113753454, -80546715, 748101123, -1158428924, -891588359}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 3, new int[]{-1972272302, -1435695018, 176103171, 2052150787, -1414248157, -1369772270, 872798570, -1705437295}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int iIndexOf2 = 872 - TextUtils.indexOf("", "", 0);
                        int capsMode = TextUtils.getCapsMode("", 0, 0) + 35;
                        Object[] objArr16 = new Object[1];
                        a((byte) (-$$a[23]), r11[22], r11[15], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, iIndexOf2, capsMode, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                        int iGreen3 = Color.green(0) + 872;
                        int maxKeyCode = 35 - (KeyEvent.getMaxKeyCode() >> 16);
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr5[15], (byte) (-bArr5[34]), (byte) (-bArr5[18]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, iGreen3, maxKeyCode, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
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
        int i12 = ((int[]) objArr[3])[0];
        int i13 = ((int[]) objArr[2])[0];
        if (i13 == i12) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i14 = ((int[]) objArr[0])[0];
            int i15 = ((int[]) objArr[2])[0];
            int i16 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i17 = i14 + 1510469400 + (((-34734113) | iIdentityHashCode) * (-381)) + (((~((~iIdentityHashCode) | 1034812628)) | (-983502949)) * 381) + 348794784;
            int i18 = (i17 << 13) ^ i17;
            int i19 = i18 ^ (i18 >>> 17);
            ((int[]) objArr18[0])[0] = i19 ^ (i19 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i20 = FlutterError + 113;
            IsEnabledMessageCompanion = i20 % 128;
            int i21 = 2;
            int i22 = i20 % 2;
            int i23 = 0;
            while (i23 < strArr3.length) {
                int i24 = FlutterError + 31;
                IsEnabledMessageCompanion = i24 % 128;
                if (i24 % i21 != 0) {
                    arrayList.add(strArr3[i23]);
                    i23 += 109;
                } else {
                    arrayList.add(strArr3[i23]);
                    i23++;
                }
                i21 = 2;
            }
        }
        Toast.makeText((Context) null, i13 / (((i13 - 1) * i13) % 2), 0).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i25 = ((int[]) objArr[0])[0];
        int i26 = ((int[]) objArr[2])[0];
        int i27 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iIdentityHashCode2 = System.identityHashCode(this);
        int i28 = ~iIdentityHashCode2;
        int i29 = i25 + ((((~(i28 | 511366007)) | ((~((-644224526) | i28)) | 537134088)) * (-397)) - 428020806) + ((iIdentityHashCode2 | 941409658) * 397);
        int i30 = (i29 << 13) ^ i29;
        int i31 = i30 ^ (i30 >>> 17);
        ((int[]) objArr19[0])[0] = i31 ^ (i31 << 5);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XpFinanceDeepLinkHandlerActivity xpFinanceDeepLinkHandlerActivity = (XpFinanceDeepLinkHandlerActivity) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 == 0) {
            int i4 = 47 / 0;
        }
        int i5 = FlutterError + 7;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return null;
        }
        throw null;
    }

    static void FlutterError() {
        IsEnabledMessage = new int[]{-1204689539, 1609058697, -1167944754, -985202451, 1417059807, -1333773480, -657308738, -1833645165, -5764490, -21249372, 1717933199, -1675627237, -1364312285, -1909124485, -2116720593, -1682940131, 1463031460, 1553820240};
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int iColorUtilsCompanion = CancellableContinuationKt.ColorUtilsCompanion();
        ColorUtilsCompanion(QuestionGroupDTO.ColorUtilsCompanion(), new Object[]{this}, (-1314249128) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(7), CancellableContinuationKt.ColorUtilsCompanion(), -1644050377, iColorUtilsCompanion, 1644050378);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = FlutterError + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        if (i3 != 0) {
            int i4 = 72 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 29;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 43 / 0;
        }
    }

    private final void FlutterError(String p0) {
        ColorUtilsCompanion(CancellableContinuationKt.ColorUtilsCompanion(), new Object[]{this, p0}, QuestionGroupDTO.ColorUtilsCompanion(), QuestionGroupDTO.ColorUtilsCompanion(), 1059851729, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_shareactionprovider_share_with).substring(7, 8).codePointAt(0) - 1081835589, -1059851729);
    }

    public static /* synthetic */ Unit IsEnabledMessage(XpFinanceDeepLinkHandlerActivity xpFinanceDeepLinkHandlerActivity, DeepLinkHandlerCommand deepLinkHandlerCommand) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(xpFinanceDeepLinkHandlerActivity, deepLinkHandlerCommand);
        }
        IsEnabledMessageCompanion(xpFinanceDeepLinkHandlerActivity, deepLinkHandlerCommand);
        throw null;
    }
}
